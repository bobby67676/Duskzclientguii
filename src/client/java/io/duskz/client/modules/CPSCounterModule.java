package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class CPSCounterModule extends DuskModule {
    public CPSCounterModule() { super("cps-counter", "CPS Counter", "Displays your local clicks per second", ModuleCategory.COMBAT, 0); }
}
