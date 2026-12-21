package io.duskz.client.hud;

import io.duskz.client.DuskZClientEntrypoint;
import io.duskz.client.module.DuskModule;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.resources.Identifier;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.Items;

public final class DuskHud {
    private DuskHud(){}
    public static void register(){HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,Identifier.fromNamespaceAndPath("duskz","status_hud"),DuskHud::render);}
    private static boolean enabled(String id){DuskModule m=DuskZClientEntrypoint.MODULES.byId(id);return m!=null&&m.enabled();}
    private static void render(GuiGraphics g,DeltaTracker tickDelta){
        Minecraft mc=Minecraft.getInstance();if(mc.player==null||!DuskZClientEntrypoint.hudVisible()||mc.options.hideGui)return;
        boolean any=enabled("coordinates")||enabled("direction")||enabled("fps-counter")||enabled("cps-counter")||enabled("sprint-status")||enabled("speed-display")||enabled("totem-counter")||enabled("crystal-counter")||enabled("nether-calculator")||enabled("light-level");
        if(!any)return;int x=10,y=10;g.fill(x-5,y-5,x+190,y+130,0xB80B0B10);g.fill(x-5,y-5,x+190,y-3,0xFF8B5CF6);g.drawString(mc.font,"DUSKZ  /  STATUS",x,y,0xFF06B6D4);y+=14;
        if(enabled("coordinates")){var p=mc.player.blockPosition();y=line(g,mc,"XYZ  "+p.getX()+"  "+p.getY()+"  "+p.getZ(),x,y);String dim=mc.level.dimension().identifier().getPath();y=line(g,mc,"DIM  "+dim,x,y);}
        if(enabled("direction"))y=line(g,mc,"FACING  "+mc.player.getDirection().getName().toUpperCase(),x,y);
        if(enabled("fps-counter"))y=line(g,mc,"FPS  "+mc.getFps(),x,y);
        if(enabled("cps-counter"))y=line(g,mc,"CPS  "+DuskZClientEntrypoint.cps(),x,y);
        if(enabled("sprint-status"))y=line(g,mc,"SPRINT  "+(mc.player.isSprinting()?"ON":"OFF"),x,y);
        if(enabled("speed-display")){double speed=mc.player.getDeltaMovement().horizontalDistance()*20.0;y=line(g,mc,String.format(java.util.Locale.ROOT,"SPEED  %.2f m/s",speed),x,y);}
        if(enabled("totem-counter"))y=line(g,mc,"TOTEMS  "+mc.player.getInventory().countItem(Items.TOTEM_OF_UNDYING),x,y);
        if(enabled("crystal-counter")||enabled("crystal-practice-hud"))y=line(g,mc,"CRYSTALS  "+mc.player.getInventory().countItem(Items.END_CRYSTAL),x,y);
        if(enabled("nether-calculator")){var p=mc.player.blockPosition();if(mc.level.dimension().identifier().getPath().equals("the_nether"))y=line(g,mc,"OVERWORLD  "+(p.getX()*8)+" / "+(p.getZ()*8),x,y);else y=line(g,mc,"NETHER  "+Math.floorDiv(p.getX(),8)+" / "+Math.floorDiv(p.getZ(),8),x,y);}
        if(enabled("light-level"))line(g,mc,"BLOCK LIGHT  "+mc.level.getBrightness(net.minecraft.world.level.LightLayer.BLOCK,mc.player.blockPosition()),x,y);
    }
    private static int line(GuiGraphics g,Minecraft mc,String text,int x,int y){g.drawString(mc.font,text,x,y,0xFFE8E8F0);return y+12;}
}
