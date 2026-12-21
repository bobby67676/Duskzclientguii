package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class LightLevelModule extends DuskModule {
    public LightLevelModule() { super("light-level", "Light Level", "Shows local block light level", ModuleCategory.WORLD, 0); }
}
