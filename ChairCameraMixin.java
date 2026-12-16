package dev.afc.compat.mixin;
import com.hooya.stabilizedturret.client.ClientAimState;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Pseudo @Mixin(targets="com.verr1.synaxis.foundation.input.ClientControlChairManager",remap=false)
public abstract class ChairCameraMixin {
 @Inject(method="shouldOwnCameraRotation",at=@At("HEAD"),cancellable=true)
 private static void fc2$yield(CallbackInfoReturnable<Boolean> ci){
  if(ClientAimState.isPodView())ci.setReturnValue(false);
 }
}
