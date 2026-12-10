package net.momirealms.sparrow.ui.proxy.minecraft.network.protocol.configuration;

import net.momirealms.sparrow.reflection.proxy.ASMProxyFactory;
import net.momirealms.sparrow.reflection.proxy.annotation.FieldGetter;
import net.momirealms.sparrow.reflection.proxy.annotation.ReflectionProxy;

@ReflectionProxy(name = "net.minecraft.network.protocol.configuration.ConfigurationProtocols")
public interface ConfigurationProtocolsProxy {
    ConfigurationProtocolsProxy INSTANCE = ASMProxyFactory.create(ConfigurationProtocolsProxy.class);

    @FieldGetter(name = "SERVERBOUND_TEMPLATE", isStatic = true)
    Object serverboundTemplate();

    @FieldGetter(name = "CLIENTBOUND_TEMPLATE", isStatic = true)
    Object clientboundTemplate();
}
