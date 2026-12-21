package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class SpeedDisplayModule extends DuskModule {
    public SpeedDisplayModule() { super("speed-display", "Speed Display", "Shows horizontal movement speed", ModuleCategory.MOVEMENT, 0); }
}
