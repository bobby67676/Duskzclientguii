package io.duskz.client.module;

public abstract class DuskModule {
    private final String id, name, description;
    private final ModuleCategory category;
    private boolean enabled;
    private int keyCode;
    protected DuskModule(String id, String name, String description, ModuleCategory category, int keyCode) {
        this.id=id; this.name=name; this.description=description; this.category=category; this.keyCode=keyCode;
    }
    public final void toggle() { setEnabled(!enabled); }
    public final void setEnabled(boolean value) { if (enabled == value) return; enabled=value; if(value) onEnable(); else onDisable(); }
    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick() {}
    public String id(){return id;} public String name(){return name;} public String description(){return description;}
    public ModuleCategory category(){return category;} public boolean enabled(){return enabled;}
    public int keyCode(){return keyCode;} public void keyCode(int code){keyCode=code;}
}
