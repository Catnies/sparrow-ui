package net.momirealms.sparrow.ui.proxy.bukkit.craftbukkit.inventory;

import net.momirealms.sparrow.reflection.clazz.SparrowClass;
import net.momirealms.sparrow.reflection.proxy.ASMProxyFactory;
import net.momirealms.sparrow.reflection.proxy.annotation.MethodInvoker;
import net.momirealms.sparrow.reflection.proxy.annotation.ReflectionProxy;

@ReflectionProxy(name = "org.bukkit.craftbukkit.inventory.CraftInventorySaddledMount", activeIf = "has_patch=paper")
public interface CraftInventorySaddledMountProxy {
    CraftInventorySaddledMountProxy INSTANCE = ASMProxyFactory.create(CraftInventorySaddledMountProxy.class);
    Class<?> CLASS = SparrowClass.find("org.bukkit.craftbukkit.inventory.CraftInventorySaddledMount");

    @MethodInvoker(name = "getSaddleInventory", activeIf = "has_patch=paper")
    Object getSaddleInventory(Object target);

    @MethodInvoker(name = "getArmorInventory", activeIf = "has_patch=paper")
    Object getArmorInventory(Object target);

    @MethodInvoker(name = "getMainInventory", activeIf = "has_patch=paper")
    Object getMainInventory(Object target);
}
