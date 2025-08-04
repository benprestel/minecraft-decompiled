/*    */ package net.minecraft.util.profiling.jfr.event;
/*    */ 
/*    */ import java.net.SocketAddress;
/*    */ import jdk.jfr.EventType;
/*    */ import jdk.jfr.Label;
/*    */ import jdk.jfr.Name;
/*    */ import net.minecraft.obfuscate.DontObfuscate;
/*    */ 
/*    */ @Name("minecraft.PacketReceived")
/*    */ @Label("Network Packet Received")
/*    */ @DontObfuscate
/*    */ public class PacketReceivedEvent extends PacketEvent {
/*    */   public static final String NAME = "minecraft.PacketReceived";
/*    */   public static final EventType TYPE = EventType.getEventType((Class)PacketReceivedEvent.class);
/*    */   
/*    */   public PacketReceivedEvent(String string, String string2, String string3, SocketAddress socketAddress, int i) {
/* 17 */     super(string, string2, string3, socketAddress, i);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\event\PacketReceivedEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */