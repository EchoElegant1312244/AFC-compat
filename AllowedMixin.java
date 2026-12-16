package dev.afc.compat.mixin;
import com.verr1.synaxis.foundation.input.ClientControlChairManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(targets="com.hooya.stabilizedturret.client.ClientAimState",remap=false)
public abstract class AllowedMixin {
 @Inject(method="isAllowedCameraType",at=@At("HEAD"),cancellable=true)
 private static void afc$allow(CallbackInfoReturnable<Boolean> ci){
  if(ClientControlChairManager.hasActiveChair())ci.setReturnValue(true);
 }
}
