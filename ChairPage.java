package dev.afc.compat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import com.verr1.synaxis.foundation.input.ClientControlChairManager;
import org.lwjgl.glfw.GLFW;
import java.util.Locale;
public final class ChairPage extends Screen {
 private final Screen parent;
 private int capture=-1; private int page=0;
 public ChairPage(Screen parent){super(Component.literal("Fire Control"));this.parent=parent;}
 public void onClose(){Minecraft.getInstance().setScreen(parent);}
 public boolean isPauseScreen(){return false;}
 public void tick(){if(!ClientControlChairManager.hasActiveChair())Minecraft.getInstance().setScreen(null);}
 static String name(int k){
  if(k==0)return "Unassigned";
  if(k<0)return "Mouse "+(-k);
  String n=GLFW.glfwGetKeyName(k,0);
  if(n!=null)return n.toUpperCase(Locale.ROOT);
  return switch(k){case 32->"Space";case 340->"Left Shift";case 341->"Left Ctrl";case 342->"Left Alt";case 258->"Tab";case 257->"Enter";default->k>=290&&k<=314?"F"+(k-289):"Key "+k;};
 }
 void text(GuiGraphics g,String s,int x,int y,int color){g.drawString(font,s,x,y,color,false);}
 static int row(int page,int index){
  int n=page*8+index;
  return n<9?n:n+1;
 }
 public void render(GuiGraphics g,int mx,int my,float t){
  int x=width/2-153,y=height/2-115;
  g.fill(0,0,width,height,0xCC080E14);g.fill(x,y,x+306,y+230,0xFF192431);
  text(g,"FIRE CONTROL   /   Create links",x+9,y+8,0xFFD67C);
  text(g,"Done",x+268,y+8,0x84E6D2);
  text(g,"Action",x+10,y+26,0xB2CBD9);text(g,"Chair input",x+207,y+26,0xB2CBD9);
  for(int i=0;i<8;i++){
   int id=row(page,i);if(id>Actions.COUNT)break;
   int top=y+39+18*i;
   String label=id==0?"Radar lock (direct)":com.hooya.stabilizedturret.content.controller.FireControlWeaponInputs.label(id-1).getString();
   text(g,font.plainSubstrByWidth(label,187),x+10,top+4,0xFFFFFF);
   boolean over=mx>=x+202&&mx<x+298&&my>=top&&my<top+16;
   g.fill(x+202,top,x+298,top+16,capture==id?0xFF976733:over?0xFF426278:0xFF2A3D50);
   text(g,capture==id?"Press input":name(ChairKeys.read(id,false)),x+207,top+4,0xFFFFFF);
  }
  text(g,"< Prev",x+10,y+186,0x84E6D2);text(g,(page+1)+" / "+Actions.PAGES,x+137,y+186,0xFFFFFF);text(g,"Next >",x+257,y+186,0x84E6D2);
  text(g,"Set item pairs on the bound FC computer.",x+9,y+202,0xB2CBD9);
  text(g,capture>=0?"Key or mouse  /  Del clears  /  Esc cancels":ChairKeys.notice.isEmpty()?"Click to bind  /  Esc returns":ChairKeys.notice,x+9,y+215,0x84E6D2);
 }
 void bind(int code){ChairKeys.save(capture,false,code);capture=-1;}
 public boolean keyPressed(int k,int scan,int mods){
  if(k==256){if(capture>=0)capture=-1;else onClose();}
  else if(capture>=0&&k>=32)bind(k==261?0:k);
  else if(k==263)page=Math.max(0,page-1);
  else if(k==262)page=Math.min(Actions.PAGES-1,page+1);
  return true;
 }
 public boolean mouseClicked(double mx,double my,int b){
  if(capture>=0){bind(-b-1);return true;}
  double x=mx-width/2+153,y=my-height/2+115;
  if(x>=260&&x<306&&y>=0&&y<22){onClose();return true;}
  if(y>=182&&y<200){
   if(x>=0&&x<60)page=Math.max(0,page-1);
   if(x>=246&&x<306)page=Math.min(Actions.PAGES-1,page+1);
  }
  if(y>=39&&y<182&&(y-39)%18<16&&x>=202&&x<298){
   int id=row(page,(int)((y-39)/18));if(id<=Actions.COUNT)capture=id;
  }
  return true;
 }
}
