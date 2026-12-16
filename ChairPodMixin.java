package dev.afc.compat.mixin;
import net.minecraft.client.Minecraft;
import com.hooya.stabilizedturret.client.ClientAimState;
import com.verr1.synaxis.foundation.input.ClientControlChairManager;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Pseudo @Mixin(targets="com.verr1.synaxis.foundation.input.ControlChairClientInput",remap=false)
public abstract class ChairPodMixin {
 @Shadow private static volatile boolean hasLockedMouseBaseline;
 @Shadow private static volatile double lastLockedMouseX;
 @Shadow private static volatile double lastLockedMouseY;
 @Inject(method="captureLockedMouseTurn",at=@At("HEAD"),cancellable=true)
 private static void fc2$pod(double x,double y,CallbackInfo ci){
  Minecraft mc=Minecraft.getInstance();
  if(!ClientAimState.isPodView()||!ClientControlChairManager.shouldCancelMouseTurn()||mc.player==null)return;
  boolean valid=hasLockedMouseBaseline&&mc.screen==null&&mc.isWindowActive();
  double dx=x-lastLockedMouseX,dy=y-lastLockedMouseY;
  lastLockedMouseX=x;lastLockedMouseY=y;hasLockedMouseBaseline=mc.screen==null&&mc.isWindowActive();
  if(valid&&(dx!=0||dy!=0)){
   double f=(Double)mc.options.sensitivity().get()*0.6+0.2;
   double gain=f*f*f*8;
   ClientAimState.turnStableFirstPerson(mc.player,dx*gain,dy*gain*((Boolean)mc.options.invertYMouse().get()?-1:1));
  }
  ci.cancel();
 }
}
