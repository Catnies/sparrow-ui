package net.momirealms.sparrow.ui.window.handle;

import net.momirealms.sparrow.ui.proxy.minecraft.world.inventory.RemoteSlotProxy;

// 远端状态是 NMS RemoteSlot.
final class RemoteSlotUtils {
    private RemoteSlotUtils() {
    }

    // 发送后保存独立快照, 返回本次提交后的远端状态.
    static Object force(Object remote, Object item) {
        RemoteSlotProxy.INSTANCE.force(remote, item);
        return remote;
    }

    // 接收客户端预测, 返回更新后的远端状态.
    static Object receive(Object remote, Object prediction) {
        RemoteSlotProxy.INSTANCE.receive(remote, prediction);
        return remote;
    }

    static boolean matches(Object remote, Object item) {
        return RemoteSlotProxy.INSTANCE.matches(remote, item);
    }
}
