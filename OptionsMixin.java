package dev.afc.compat.mixin;
import com.verr1.synaxis.foundation.input.ClientControlChairManager;
import com.hooya.stabilizedturret.client.ClientAimState;
import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(value=Options.class,priority=1600,remap=false)
public abstract class OptionsMixin {
 @Shadow private CameraType cameraType;
 @Inject(method="setCameraType",at=@At("HEAD"),order=800,cancellable=true)
 private void afc$ordinary(CameraType requested,CallbackInfo ci){
  if((requested==CameraType.THIRD_PERSON_BACK||requested==CameraType.THIRD_PERSON_FRONT)
      &&ClientControlChairManager.hasActiveChair()&&ClientAimState.isSeatedAtBoundController()){
   cameraType=requested;
   ci.cancel();
  }
 }
}
