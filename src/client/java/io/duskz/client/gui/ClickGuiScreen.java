package io.duskz.client.gui;

import io.duskz.client.DuskZClientEntrypoint;
import io.duskz.client.module.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import org.lwjgl.glfw.GLFW;

/** Port of the supplied six-column Duskz ClickGUI, integrated with the DuskZ module registry. */
public final class ClickGuiScreen extends Screen {
    private static final int WHITE=0xFFF4F4F4, MUTED=0xFF9A9A9A, DIM=0xFF777783;
    private static final int PANEL=0xE90B0B10, PANEL_ALT=0xFF17151F, LINE=0xFF343044, PURPLE=0xFF8B5CF6, CYAN=0xFF06B6D4;
    private String search=""; private boolean searchFocused; private int scroll;
    public ClickGuiScreen(){ super(Component.literal("DuskZ Client")); }
    private int gap(){return 7;} private int margin(){return 12;}
    private int panelWidth(){return Math.max(76,(width-margin()*2-gap()*5)/6);}
    private int totalWidth(){return panelWidth()*6+gap()*5;}
    private int startX(){return (width-totalWidth())/2;}
    private int panelHeight(){return Math.min(258,Math.max(190,height-92));}
    private int startY(){return Math.max(18,(height-panelHeight())/2-7);}
    @Override public void render(GuiGraphics g,int mouseX,int mouseY,float delta){
        g.fill(0,0,width,height,0xC9000000);
        int i=0; for(ModuleCategory category:ModuleCategory.values()){int x=startX()+i*(panelWidth()+gap());drawPanel(g,x,startY(),panelWidth(),panelHeight(),category,mouseX,mouseY);i++;}
        drawSearch(g,startX(),startY()+panelHeight()+12,totalWidth());
        String footer="DUSKZ CLIENT  •  RIGHT SHIFT / ESC TO CLOSE"; g.drawString(font,footer,(width-font.width(footer))/2,Math.min(height-10,startY()+panelHeight()+43),DIM,false);
        super.render(g,mouseX,mouseY,delta);
    }
    private void drawPanel(GuiGraphics g,int x,int y,int w,int h,ModuleCategory category,int mx,int my){
        g.fill(x,y,x+w,y+h,PANEL); g.fill(x,y,x+w,y+2,PURPLE); g.fill(x,y+h-1,x+w,y+h,LINE); g.fill(x,y,x+1,y+h,LINE); g.fill(x+w-1,y,x+w,y+h,LINE);
        g.fill(x+1,y+2,x+w-1,y+25,PANEL_ALT); String title=category.displayName(); g.drawString(font,title,x+8,y+9,WHITE,false);
        g.fill(x+8,y+29,x+w-8,y+30,LINE); int rowY=y+37-scroll;
        for(DuskModule module:DuskZClientEntrypoint.MODULES.category(category)){if(!matches(module))continue; int bottom=rowY+39;
            if(rowY>=y+29&&rowY<=y+h-8){boolean hover=mx>=x+4&&mx<=x+w-4&&my>=rowY-3&&my<=bottom; if(hover)g.fill(x+4,rowY-3,x+w-4,bottom,0xFF242131);
                g.drawString(font,trim(module.name(),w-29),x+8,rowY+1,WHITE,false); boolean on=module.enabled();
                g.fill(x+w-15,rowY+2,x+w-10,rowY+7,on?CYAN:0xFF55545E);
                g.drawString(font,trim(module.description(),w-16),x+8,rowY+16,MUTED,false); g.fill(x+8,rowY+32,x+w-8,rowY+33,0xFF292735); } rowY+=42;
        }
    }
    private boolean matches(DuskModule m){String q=search.toLowerCase();return q.isBlank()||m.name().toLowerCase().contains(q)||m.description().toLowerCase().contains(q)||m.category().displayName().toLowerCase().contains(q);}
    private void drawSearch(GuiGraphics g,int x,int y,int w){int bw=Math.min(220,w),bx=x+(w-bw)/2;g.fill(bx,y,bx+bw,y+22,0xE9101018);g.fill(bx,y,bx+bw,y+1,searchFocused?CYAN:LINE);g.fill(bx,y+21,bx+bw,y+22,LINE);String v=search.isEmpty()?"Search modules...":search;g.drawString(font,v,bx+9,y+7,search.isEmpty()?DIM:WHITE,false);}
    private String trim(String value,int max){if(font.width(value)<=max)return value;String out=value;while(!out.isEmpty()&&font.width(out+"…")>max)out=out.substring(0,out.length()-1);return out+"…";}
    @Override public boolean mouseClicked(MouseButtonEvent event,boolean doubled){if(event.button()!=0)return super.mouseClicked(event,doubled);double mx=event.x(),my=event.y();int bw=Math.min(220,totalWidth()),bx=startX()+(totalWidth()-bw)/2,sy=startY()+panelHeight()+12;searchFocused=mx>=bx&&mx<=bx+bw&&my>=sy&&my<=sy+22;if(searchFocused)return true;int i=0;for(ModuleCategory c:ModuleCategory.values()){int x=startX()+i*(panelWidth()+gap()),rowY=startY()+37-scroll;for(DuskModule m:DuskZClientEntrypoint.MODULES.category(c)){if(!matches(m))continue;if(mx>=x+4&&mx<=x+panelWidth()-4&&my>=rowY-3&&my<=rowY+39){m.toggle();DuskZClientEntrypoint.saveConfig();return true;}rowY+=42;}i++;}return super.mouseClicked(event,doubled);}
    @Override public boolean charTyped(CharacterEvent event){char chr=(char)event.codepoint();if(searchFocused&&!Character.isISOControl(chr)){search+=chr;scroll=0;return true;}return super.charTyped(event);}
    @Override public boolean keyPressed(KeyEvent event){int keyCode=event.key();if(searchFocused&&keyCode==GLFW.GLFW_KEY_BACKSPACE&&!search.isEmpty()){search=search.substring(0,search.length()-1);scroll=0;return true;}if(keyCode==GLFW.GLFW_KEY_RIGHT_SHIFT||keyCode==GLFW.GLFW_KEY_ESCAPE){onClose();return true;}if(keyCode==GLFW.GLFW_KEY_ENTER){searchFocused=false;return true;}return super.keyPressed(event);}
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){scroll=Math.max(0,Math.min(1200,scroll-(int)(vertical*24)));return true;}
    @Override public boolean isPauseScreen(){return false;}
}
