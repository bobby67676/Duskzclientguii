package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class AttackIndicatorModule extends DuskModule {
    public AttackIndicatorModule() { super("attack-indicator", "Attack Indicator", "Shows vanilla attack cooldown information", ModuleCategory.COMBAT, 0); }
}
