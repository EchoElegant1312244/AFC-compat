package dev.afc.compat.mixin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import dev.afc.compat.ChairPage;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Pseudo @Mixin(targets="com.verr1.synaxis.content.gui.screens.ControlChairBindingsScreen",remap=false)
public abstract class ChairMenuMixin {
 @Shadow private int guiLeft;
 @Shadow private int guiTop;
 @Inject(method="render",at=@At("TAIL"))
 private void fc2$render(GuiGraphics g,int x,int y,float t,CallbackInfo ci){
  int l=Math.max(guiLeft+9,3),top=Math.max(guiTop+4,2);
  g.fill(l,top,l+82,top+16,x>=l&&x<l+82&&y>=top&&y<top+16?0xFF426278:0xFF203549);
  g.drawString(Minecraft.getInstance().font,"Fire Control",l+5,top+4,0xFFD67C,false);
 }
 @Inject(method="mouseClicked",at=@At("HEAD"),cancellable=true)
 private void fc2$click(double x,double y,int b,CallbackInfoReturnable<Boolean> ci){
  int l=Math.max(guiLeft+9,3),top=Math.max(guiTop+4,2);
  if(b==0&&x>=l&&x<l+82&&y>=top&&y<top+16){
   Minecraft.getInstance().setScreen(new ChairPage((Screen)(Object)this));ci.setReturnValue(true);
  }
 }
}
