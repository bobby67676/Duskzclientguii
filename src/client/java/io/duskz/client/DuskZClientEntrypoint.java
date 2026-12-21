package io.duskz.client;

import io.duskz.client.config.ModuleConfigStore;
import io.duskz.client.gui.ClickGuiScreen;
import io.duskz.client.gui.DuskZHomeScreen;
import io.duskz.client.hud.DuskHud;
import io.duskz.client.module.ModuleRegistry;
import io.duskz.client.modules.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DuskZClientEntrypoint implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("DuskZ");
    public static final ModuleRegistry MODULES = new ModuleRegistry();
    private static KeyMapping openGui, openHome, toggleHud;
    private static final Category KEY_CATEGORY = Category.register(Identifier.fromNamespaceAndPath("duskz", "controls"));
    private static boolean hudVisible = true;
    private static final ClickTracker CLICKS = new ClickTracker();

    @Override public void onInitializeClient() {
        registerModules();
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.duskz.open_gui", Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KEY_CATEGORY));
        openHome = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.duskz.open_home", Type.KEYSYM, GLFW.GLFW_KEY_F6, KEY_CATEGORY));
        toggleHud = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.duskz.toggle_hud", Type.KEYSYM, GLFW.GLFW_KEY_H, KEY_CATEGORY));
        ModuleConfigStore.load();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) if (client.screen == null) client.setScreen(new ClickGuiScreen());
            while (openHome.consumeClick()) if (client.screen == null) client.setScreen(new DuskZHomeScreen());
            while (toggleHud.consumeClick()) hudVisible = !hudVisible;
            if (client.player != null) CLICKS.tick(client);
            MODULES.tick();
        });
        DuskHud.register();
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STOPPING.register(client -> ModuleConfigStore.save());
        LOGGER.info("DuskZ Client v0.3.0 initialized with {} modules", MODULES.all().size());
    }

    private void registerModules() {
        MODULES.register(new CPSCounterModule()); MODULES.register(new HitCounterModule()); MODULES.register(new ComboCounterModule()); MODULES.register(new AttackIndicatorModule());
        MODULES.register(new SprintStatusModule()); MODULES.register(new SpeedDisplayModule()); MODULES.register(new ToggleSneakModule()); MODULES.register(new FreecamModule()); MODULES.register(new FreelookModule());
        MODULES.register(new ArmorHudModule()); MODULES.register(new DurabilityModule()); MODULES.register(new PotionEffectsModule()); MODULES.register(new CoordinatesModule()); MODULES.register(new TotemCounterModule());
        MODULES.register(new PlayerEspModule()); MODULES.register(new MobEspModule()); MODULES.register(new ItemEspModule()); MODULES.register(new TracersModule()); MODULES.register(new StorageEspModule()); MODULES.register(new CustomCrosshairModule());
        MODULES.register(new CrystalPracticeHudModule()); MODULES.register(new CrystalCounterModule()); MODULES.register(new CrystalEspModule()); MODULES.register(new HoleEspModule()); MODULES.register(new ObsidianHighlightModule()); MODULES.register(new ExplosionDamagePreviewModule());
        MODULES.register(new KeystrokesModule()); MODULES.register(new FpsCounterModule()); MODULES.register(new PingDisplayModule()); MODULES.register(new DirectionModule()); MODULES.register(new LightLevelModule()); MODULES.register(new NetherCalculatorModule());
        MODULES.byId("coordinates").setEnabled(true); MODULES.byId("direction").setEnabled(true); MODULES.byId("fps-counter").setEnabled(true);
    }
    public static boolean hudVisible() { return hudVisible; }
    public static int cps() { return CLICKS.getCps(); }
    public static void saveConfig() { ModuleConfigStore.save(); }
}
