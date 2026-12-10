package net.momirealms.sparrow.ui.proxy.minecraft.world.entity;

import net.momirealms.sparrow.reflection.proxy.ASMProxyFactory;
import net.momirealms.sparrow.reflection.proxy.annotation.FieldGetter;
import net.momirealms.sparrow.reflection.proxy.annotation.ReflectionProxy;

@ReflectionProxy(name = "net.minecraft.world.entity.EquipmentSlot")
public interface EquipmentSlotProxy {
    EquipmentSlotProxy INSTANCE = ASMProxyFactory.create(EquipmentSlotProxy.class);

    @FieldGetter(name = "SADDLE", isStatic = true)
    Object saddle();

    @FieldGetter(name = "BODY", isStatic = true)
    Object body();
}
