package dev.afc.compat;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
@Mod("afc_compat")
public final class AfcCompat {
 public AfcCompat(IEventBus bus){bus.addListener(ChairSignal::register);}
}
