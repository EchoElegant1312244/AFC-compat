package dev.afc.compat.mixin;
import dev.afc.compat.ChairKeys;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
@Mixin(targets="com.hooya.stabilizedturret.client.RadarKeyHandler",remap=false)
public abstract class ChairRadarMixin {
 @Inject(method="onClientTick",at=@At("HEAD"))
 private static void fc3$send(org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci){ChairKeys.transmit();}
 @Redirect(method="onClientTick",at=@At(value="INVOKE",target="Lnet/minecraft/client/KeyMapping;consumeClick()Z"))
 private static boolean fc2$click(KeyMapping key){return ChairKeys.radar(key.consumeClick());}
}
