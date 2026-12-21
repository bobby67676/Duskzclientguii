package io.duskz.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

/** In-game DuskZ home overlay, opened with F6. */
public final class DuskZHomeScreen extends Screen {
    private static final Identifier BACKGROUND=Identifier.fromNamespaceAndPath("duskz","textures/gui/home_background.png");
    public DuskZHomeScreen(){super(Component.literal("DuskZ Client"));}
    @Override public void render(GuiGraphics g,int mx,int my,float delta){
        g.fill(0,0,width,height,0xFF09090D);
        g.blit(RenderPipelines.GUI_TEXTURED,BACKGROUND,0,0,0.0F,0.0F,width,height,1648,928); g.fill(0,0,width,height,0x9907070B);
        int pw=Math.min(620,width-32),px=(width-pw)/2;g.fill(px,18,px+pw,64,0xC90B0B12);g.fill(px,18,px+3,64,0xFF8B5CF6);
        g.drawString(font,"DUSKZ CLIENT",px+18,29,0xFFF4F4F4,false);g.drawString(font,"PVP  /  1.21.11",px+18,44,0xFF9A9A9A,false);
        String user=Minecraft.getInstance().getUser().getName();g.drawString(font,user,px+pw-font.width(user)-18,35,0xFFF4F4F4,false);
        String logo="DUSKZ";g.drawString(font,logo,(width-font.width(logo))/2,height/2-112,0xFFFFFFFF,false);g.fill(width/2-78,height/2-76,width/2+78,height/2-73,0xFF06B6D4);
        String sub="YOUR CLIENT. YOUR GAME.";g.drawString(font,sub,(width-font.width(sub))/2,height/2-61,0xFFB8B8C8,false);
        String[] labels={"OPEN CLICK GUI  [RIGHT SHIFT]","BACK TO GAME  [ESC]"};for(int i=0;i<labels.length;i++){int w=250,x=(width-w)/2,y=height/2+8+i*43;g.fill(x,y,x+w,y+32,0xE9101018);g.fill(x,y,x+2,y+32,0xFF8B5CF6);g.drawString(font,labels[i],x+(w-font.width(labels[i]))/2,y+12,0xFFF4F4F4,false);}
        super.render(g,mx,my,delta);
    }
    @Override public boolean mouseClicked(net.minecraft.client.input.MouseButtonEvent event,boolean doubled){if(event.button()==0){int x=(width-250)/2;if(event.x()>=x&&event.x()<=x+250){if(event.y()>=height/2+8&&event.y()<=height/2+40){Minecraft.getInstance().setScreen(new ClickGuiScreen());return true;}if(event.y()>=height/2+51&&event.y()<=height/2+83){onClose();return true;}}}return super.mouseClicked(event,doubled);}
    @Override public boolean keyPressed(net.minecraft.client.input.KeyEvent event){int keyCode=event.key();if(keyCode==GLFW.GLFW_KEY_ESCAPE){onClose();return true;}return super.keyPressed(event);}
    @Override public boolean isPauseScreen(){return false;}
}
