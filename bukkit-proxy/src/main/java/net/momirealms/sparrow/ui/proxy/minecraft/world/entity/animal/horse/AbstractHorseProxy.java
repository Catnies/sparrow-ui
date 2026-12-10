package net.momirealms.sparrow.ui.proxy.minecraft.world.entity.animal.horse;

import net.momirealms.sparrow.reflection.proxy.ASMProxyFactory;
import net.momirealms.sparrow.reflection.proxy.annotation.FieldGetter;
import net.momirealms.sparrow.reflection.proxy.annotation.ReflectionProxy;

@ReflectionProxy(name = "net.minecraft.world.entity.animal.equine.AbstractHorse")
public interface AbstractHorseProxy {
    AbstractHorseProxy INSTANCE = ASMProxyFactory.create(AbstractHorseProxy.class);

    @FieldGetter(name = "inventory")
    Object inventory(Object target);
}
