package net.momirealms.sparrow.ui.proxy.minecraft.world.item.component;

import net.momirealms.sparrow.reflection.proxy.ASMProxyFactory;
import net.momirealms.sparrow.reflection.proxy.annotation.ConstructorInvoker;
import net.momirealms.sparrow.reflection.proxy.annotation.ReflectionProxy;
import net.momirealms.sparrow.reflection.proxy.annotation.Type;

@ReflectionProxy(name = "net.minecraft.world.item.component.TooltipDisplay")
public interface TooltipDisplayProxy {
    TooltipDisplayProxy INSTANCE = ASMProxyFactory.create(TooltipDisplayProxy.class);

    @ConstructorInvoker(activeIf = "max_version=26.3")
    Object newInstance(
            boolean hideTooltip,
            @Type(name = "java.util.SequencedSet") Object hiddenComponents
    );

    @ConstructorInvoker(activeIf = "min_version=26.4")
    Object newInstance$0(
            boolean splitLines,
            boolean hideTooltip,
            @Type(name = "java.util.SequencedSet") Object hiddenComponents
    );
}
