package io.duskz.client.modules;

import io.duskz.client.module.DuskModule;
import io.duskz.client.module.ModuleCategory;

public final class SprintStatusModule extends DuskModule {
    public SprintStatusModule() { super("sprint-status", "Sprint Status", "Shows whether sprint is active", ModuleCategory.MOVEMENT, 0); }
}
