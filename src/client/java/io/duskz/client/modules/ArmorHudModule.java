package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class ArmorHudModule extends DuskModule {
    public ArmorHudModule() { super("armor-hud", "Armor HUD", "Displays equipped armor durability", ModuleCategory.PLAYER, 0); }
}
