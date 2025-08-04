/*    */ package net.minecraft.util.profiling.jfr.event;
/*    */ 
/*    */ import jdk.jfr.Category;
/*    */ import jdk.jfr.Event;
/*    */ import jdk.jfr.EventType;
/*    */ import jdk.jfr.Label;
/*    */ import jdk.jfr.Name;
/*    */ import jdk.jfr.Period;
/*    */ import jdk.jfr.StackTrace;
/*    */ import jdk.jfr.Timespan;
/*    */ import net.minecraft.obfuscate.DontObfuscate;
/*    */ 
/*    */ @Name("minecraft.ServerTickTime")
/*    */ @Label("Server Tick Time")
/*    */ @Category({"Minecraft", "Ticking"})
/*    */ @StackTrace(false)
/*    */ @Period("1 s")
/*    */ @DontObfuscate
/*    */ public class ServerTickTimeEvent extends Event {
/*    */   public static final String EVENT_NAME = "minecraft.ServerTickTime";
/*    */   public static final EventType TYPE = EventType.getEventType((Class)ServerTickTimeEvent.class);
/*    */   @Name("averageTickDuration")
/*    */   @Label("Average Server Tick Duration")
/*    */   @Timespan
/*    */   public final long averageTickDurationNanos;
/*    */   
/*    */   public ServerTickTimeEvent(float averageTickMilliseconds) {
/* 28 */     this.averageTickDurationNanos = (long)(1000000.0F * averageTickMilliseconds);
/*    */   }
/*    */   
/*    */   public static class Names {
/*    */     public static final String AVERAGE_TICK_DURATION = "averageTickDuration";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\event\ServerTickTimeEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */