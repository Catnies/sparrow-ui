package net.momirealms.sparrow.ui.state;

import org.jetbrains.annotations.NotNull;

/**
 * 为 {@link Signal#external} 接入外部变更通知, 当前值由配套的 getter 读取.
 */
@FunctionalInterface
public interface ExternalSource {

    /**
     * 为本次订阅注册回调. <strong>来源必须先让 getter 能读到新状态, 再调用回调.</strong>
     *
     * @param onChange 值可能变化时调用, 通知沿触发它的线程同步派发
     * @return 解除本次注册的动作, 下次订阅会重新注册
     */
    @NotNull
    Runnable subscribe(@NotNull Runnable onChange);
}
