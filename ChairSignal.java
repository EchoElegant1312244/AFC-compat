package dev.afc.compat;
import com.hooya.stabilizedturret.content.controller.*;
import com.simibubi.create.content.redstone.link.IRedstoneLinkable;
import java.util.*;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import com.simibubi.create.content.redstone.link.controller.LinkedControllerServerHandler;
import net.createmod.catnip.data.Couple;
public record ChairSignal(long bits) implements CustomPacketPayload {
 static final Type<ChairSignal> TYPE=new Type<>(ResourceLocation.fromNamespaceAndPath("afc_compat","chair_inputs"));
 public Type<ChairSignal> type(){return TYPE;}
 public static void register(RegisterPayloadHandlersEvent e){
  e.registrar("1").playToServer(TYPE,ByteBufCodecs.VAR_LONG.map(ChairSignal::new,ChairSignal::bits),
    (msg,ctx)->{ctx.enqueueWork(()->{if(ctx.player() instanceof ServerPlayer p)msg.accept(p);});});
 }
 private record State(Level world,BlockPos pos,Set<Couple> pairs){}
 private static final Map<ServerPlayer,State> sessions=new WeakHashMap<>();
 public void accept(ServerPlayer p){
  Level level=p.level();
  var owner=bits==0||p.isSpectator()||!p.isAlive()?null:ControllerTracker.findForVehicle(level,p.getVehicle());
  Set<Couple> next=new LinkedHashSet<>();
  if(owner!=null)for(int i=0;i<Actions.COUNT;i++){
   if(i==8||(bits&(1L<<i))==0)continue;
   var receiver=Actions.receiver(owner,i);
   if(receiver!=null&&receiver.isListening())next.add(receiver.getNetworkKey());
  }
  State old=sessions.remove(p);
  if(old!=null&&old.world==level){
   var removed=new HashSet<>(old.pairs);removed.removeAll(next);
   if(!removed.isEmpty())LinkedControllerServerHandler.receivePressed(level,old.pos,p.getUUID(),new ArrayList(removed),false);
  }
  if(!next.isEmpty()){
   var pos=owner.getBlockPos();
   LinkedControllerServerHandler.receivePressed(level,pos,p.getUUID(),new ArrayList(next),true);
   sessions.put(p,new State(level,pos,next));
  }
 }
}
