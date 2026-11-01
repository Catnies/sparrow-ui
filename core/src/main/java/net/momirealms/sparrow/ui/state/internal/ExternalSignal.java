package net.momirealms.sparrow.ui.state.internal;

import net.momirealms.sparrow.ui.state.ExternalSource;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Iterator;
import java.util.Objects;
import java.util.function.Supplier;

// 有订阅时由外部通知推进版本, 无订阅时在拉取值或版本时检查变化
@ApiStatus.Internal
public final class ExternalSignal<T> extends AbstractSignal<T> {
    private final Supplier<? extends T> getter;
    private final ExternalSource source;
    private long generation;  // 每次激活取得新编号, 外部回调保留注册时的编号
    private long revision;    // 派生节点用它判断缓存是否仍然有效
    private T baseline;
    @Nullable private Runnable unsubscribe;

    public ExternalSignal(@NotNull Supplier<? extends T> getter, @NotNull ExternalSource source) {
        this.getter = getter;
        this.source = source;
    }

    // getter 在锁外调用, 锁里只比较基线和推进版本. 外部通知也要拿这把锁, 不能被一次慢的读取挡住
    @Override
    public T get() {
        T value = this.getter.get();
        synchronized (this) {
            if (this.unsubscribe == null) {
                this.align(value);
            }
        }
        return value;
    }

    @Override
    public long version() {
        synchronized (this) {
            if (this.unsubscribe != null) return this.revision;
        }
        // map 等派生节点先查版本再决定是否读取值, 空闲期间的变化也要在这里可见
        T value = this.getter.get();
        synchronized (this) {
            if (this.unsubscribe == null) {
                this.align(value);
            }
            return this.revision;
        }
    }

    private void align(T value) {
        if (!Objects.equals(this.baseline, value)) {
            this.baseline = value;
            this.revision++;
        }
    }

    @Override
    protected void onActive() {
        long cycle;
        synchronized (this) {
            cycle = ++this.generation;
        }
        Runnable cancel = this.source.subscribe(() -> this.changed(cycle));
        try {
            // 注册期间可能同步收到通知, 先把这段时间的变化读进基线, 再开始转发后续通知
            T value = this.getter.get();
            synchronized (this) {
                this.baseline = value;
                this.revision++;
                this.unsubscribe = cancel;
            }
        } catch (RuntimeException | Error exception) {
            cancel.run();
            throw exception;
        }
    }

    private void changed(long cycle) {
        Iterator<Entry> listeners;
        synchronized (this) {
            if (this.unsubscribe == null || cycle != this.generation) return;
            // 先推进版本再取本轮的订阅列表, 稍后挂载的格子在首绘时就能读到新版本
            this.revision++;
            listeners = this.snapshotListeners();
        }
        this.dispatchDirty(listeners);
    }

    @Override
    protected void onInactive() {
        Runnable cancel;
        synchronized (this) {
            cancel = this.unsubscribe;
            // 先停用本轮回调, 外部取消动作执行期间仍可能有通知到达
            this.unsubscribe = null;
            this.baseline = null;
            this.revision++;
        }
        cancel.run();
    }
}
