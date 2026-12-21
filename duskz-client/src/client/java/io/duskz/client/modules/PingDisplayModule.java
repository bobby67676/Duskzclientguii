package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class PingDisplayModule extends DuskModule {
    public PingDisplayModule() { super("ping-display", "Ping Display", "Connection latency display placeholder", ModuleCategory.WORLD, 0); }
}
