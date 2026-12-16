package dev.afc.compat;
import com.hooya.stabilizedturret.content.controller.*;
import com.simibubi.create.content.redstone.link.IRedstoneLinkable;
import java.lang.reflect.Method;
public final class Actions {
 static final int COUNT=count();
 static final int PAGES=(COUNT+7)/8;
 private static int count(){
  try{
   int n=FireControlWeaponInputs.class.getField("ACTION_COUNT").getInt(null);
   if(n==46||n==47)return n;
   throw new IllegalStateException("AFC Compat: unverified FC action layout "+n);
  }catch(ReflectiveOperationException e){throw new IllegalStateException(e);}
 }
 private static final class Lookup {
  static final Method method=find();
  static Method find(){
   try{
    Method m=StabilizerControllerBlockEntity.class.getDeclaredMethod("receiverForChannel",int.class);
    if(!IRedstoneLinkable.class.isAssignableFrom(m.getReturnType())||!m.trySetAccessible())throw new IllegalStateException("FC receiver unavailable");
    return m;
   }catch(ReflectiveOperationException e){throw new IllegalStateException(e);}
  }
 }
 static IRedstoneLinkable receiver(StabilizerControllerBlockEntity owner,int action){
  try{return (IRedstoneLinkable)Lookup.method.invoke(owner,action);}
  catch(ReflectiveOperationException e){throw new IllegalStateException(e);}
 }
 static final String[] ids=makeIds();
 static String[] makeIds(){
  String[] names=new String[COUNT+1];
  names[0]="direct_radar";
  for(int i=0;i<COUNT;i++){
   if(i==8)continue;
   String id="fc.action."+i;
   if(FireControlWeaponInputs.isSelection(i)){
    try{
     boolean ground=i<20;
     Enum<?> type=(Enum<?>)FireControlWeaponInputs.class.getMethod(ground?"groundWeapon":"aircraftWeapon",int.class).invoke(null,i);
     id=(ground?"ground.":"air.")+type.name();
    }catch(ReflectiveOperationException e){throw new IllegalStateException(e);}
   }
   names[i+1]=id;
  }
  return names;
 }
}
