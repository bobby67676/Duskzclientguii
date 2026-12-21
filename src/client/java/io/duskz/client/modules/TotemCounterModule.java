package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class TotemCounterModule extends DuskModule {
    public TotemCounterModule() { super("totem-counter", "Totem Counter", "Counts totems in your inventory", ModuleCategory.PLAYER, 0); }
}
