package io.duskz.client.module;

import java.util.*;

public final class ModuleRegistry {
    private final List<DuskModule> modules = new ArrayList<>();
    public void register(DuskModule module) { if (byId(module.id()) != null) throw new IllegalArgumentException("Duplicate module: " + module.id()); modules.add(module); }
    public List<DuskModule> all() { return Collections.unmodifiableList(modules); }
    public List<DuskModule> category(ModuleCategory category) { return modules.stream().filter(m -> m.category() == category).toList(); }
    public DuskModule byId(String id) { return modules.stream().filter(m -> m.id().equals(id)).findFirst().orElse(null); }
    public void tick() { for (DuskModule module : modules) if (module.enabled()) module.onTick(); }
}
