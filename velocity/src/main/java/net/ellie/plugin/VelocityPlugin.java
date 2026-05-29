package net.ellie.plugin;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;

@Plugin(
    id = "example-plugin",
    name = "ExamplePlugin",
    version = "1.0-SNAPSHOT",
    description = "A base Velocity plugin",
    authors = {"YourName"}
)
public final class VelocityPlugin {

    private final ProxyServer server;
    private final Logger logger;

    @Inject
    public VelocityPlugin(ProxyServer server, Logger logger) {
        this.server = server;
        this.logger = logger;
    }

    public void onEnable() {
        PluginBase.helloWorld();
        logger.info("VelocityPlugin enabled.");
    }

    public void onDisable() {
        logger.info("VelocityPlugin disabled.");
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        onEnable();
    }

    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        onDisable();
    }
}
