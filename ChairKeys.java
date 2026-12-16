package dev.afc.compat;
import java.nio.file.*;
import java.io.*;
import java.util.*;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import com.verr1.synaxis.foundation.input.ClientControlChairManager;
public final class ChairKeys {
 static final Path FILE=Path.of("config","afc-compat.properties");
 static final Properties map=new Properties();
 static String notice="";
 static {
  Path old=FILE.resolveSibling("fire-control-chair-v3.properties");
  try{
   if(Files.exists(FILE)){try(var in=Files.newInputStream(FILE)){map.load(in);}}
   else if(Files.exists(old)){
    Properties legacy=new Properties();
    try(var in=Files.newInputStream(old)){legacy.load(in);}
    for(int i=0;i<=46;i++){
     String code=legacy.getProperty("input."+i);
     if(i!=9&&code!=null)map.setProperty(id(i,false),code);
    }
    write(map);notice="V3 bindings imported";
   }
  }catch(Exception e){notice="Check binding files in config";}
 }
 static String id(int row,boolean target){return "bind."+Actions.ids[row];}
 static void write(Properties next)throws IOException{
   Files.createDirectories(FILE.getParent());
   Path tmp=Files.createTempFile(FILE.getParent(),"fc-chair",".tmp");
   try(var out=Files.newOutputStream(tmp)){next.store(out,"Chair shortcuts | positive GLFW key, negative -(mouse button + 1)");}
   Files.move(tmp,FILE,StandardCopyOption.REPLACE_EXISTING);
 }
 static int read(int row,boolean target){
  try{return Integer.parseInt(map.getProperty(id(row,target),"0"));}catch(NumberFormatException e){return 0;}
 }
 static void save(int row,boolean target,int code){
  Properties next=new Properties();next.putAll(map);next.setProperty(id(row,target),""+code);
  try{
   write(next);
   map.putAll(next);notice="Saved";
  }catch(IOException e){notice="Save failed - check config folder";}
 }
 private static final boolean SYNAXIS=installed();
 private static boolean installed(){try{Class.forName("com.verr1.synaxis.foundation.input.ClientControlChairManager",false,ChairKeys.class.getClassLoader());return true;}catch(ClassNotFoundException|LinkageError e){return false;}}
 static boolean enabled(){
  Minecraft mc=Minecraft.getInstance();
  return SYNAXIS && mc.player!=null && mc.screen==null && mc.isWindowActive() && ClientControlChairManager.isInputCaptured();
 }
 static boolean down(int key){
  long w=Minecraft.getInstance().getWindow().getWindow();
  return key<0 && key>=-8 ? GLFW.glfwGetMouseButton(w,-key-1)==1 : key>=32 && key<=348 && GLFW.glfwGetKey(w,key)==1;
 }
 static long previous;
 static int ticks;
 public static void transmit(){
  if(Minecraft.getInstance().player==null){previous=0;ticks=0;return;}
  long bits=0;
  if(enabled())for(int action=0;action<Actions.COUNT;action++){
   if(action!=8&&down(read(action+1,false)))bits|=1L<<action;
  }
  if(bits!=previous||(bits!=0&&++ticks>=5)){
   net.neoforged.neoforge.network.PacketDistributor.sendToServer(new dev.afc.compat.ChairSignal(bits));
   previous=bits;ticks=0;
  }
 }
 private static boolean held;
 public static boolean radar(boolean original){
  boolean now=enabled() && down(read(0,false));
  boolean click=now&&!held; held=now;
  return original||click;
 }
}
