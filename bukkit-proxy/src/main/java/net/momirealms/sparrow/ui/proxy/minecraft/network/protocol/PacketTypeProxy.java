package net.momirealms.sparrow.ui.proxy.minecraft.network.protocol;

import net.momirealms.sparrow.reflection.proxy.ASMProxyFactory;
import net.momirealms.sparrow.reflection.proxy.annotation.MethodInvoker;
import net.momirealms.sparrow.reflection.proxy.annotation.ReflectionProxy;

@ReflectionProxy(name = "net.minecraft.network.protocol.PacketType")
public interface PacketTypeProxy {
    PacketTypeProxy INSTANCE = ASMProxyFactory.create(PacketTypeProxy.class);

    @MethodInvoker(name = "id")
    Object id(Object target);
}
