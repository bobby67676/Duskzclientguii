package io.duskz.client.module;

public enum ModuleCategory {
    COMBAT("Combat"), MOVEMENT("Movement"), PLAYER("Player"), VISUAL("Visual"), CPVP("CPvP"), WORLD("World");
    private final String displayName;
    ModuleCategory(String displayName) { this.displayName = displayName; }
    public String displayName() { return displayName; }
}
