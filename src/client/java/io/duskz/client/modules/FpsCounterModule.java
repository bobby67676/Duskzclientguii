package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class FpsCounterModule extends DuskModule {
    public FpsCounterModule() { super("fps-counter", "FPS Counter", "Displays client frame rate", ModuleCategory.WORLD, 0); }
}
