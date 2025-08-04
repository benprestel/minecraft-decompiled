/*    */ package net.minecraft.server;
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ import java.util.Queue;
/*    */ import java.util.Set;
/*    */ import net.minecraft.network.packet.s2c.play.DebugSampleS2CPacket;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.profiler.log.DebugSampleType;
/*    */ 
/*    */ public class SampleSubscriptionTracker {
/*    */   public static final int STOP_TRACK_TICK = 200;
/*    */   public static final int STOP_TRACK_MS = 10000;
/*    */   private final PlayerManager playerManager;
/*    */   private final Map<DebugSampleType, Map<ServerPlayerEntity, MeasureTimeTick>> subscriptionMap;
/*    */   private final Queue<PlayerSubscriptionData> pendingQueue;
/*    */   
/*    */   public SampleSubscriptionTracker(PlayerManager playerManager) {
/* 20 */     this.pendingQueue = new LinkedList<>(); this.playerManager = playerManager;
/* 21 */     this.subscriptionMap = Util.mapEnum(DebugSampleType.class, type -> Maps.newHashMap());
/*    */   }
/*    */   
/*    */   public boolean shouldPush(DebugSampleType type) {
/* 25 */     return !((Map)this.subscriptionMap.get(type)).isEmpty();
/*    */   }
/*    */   
/*    */   public void sendPacket(DebugSampleS2CPacket packet) {
/* 29 */     Set<ServerPlayerEntity> set = ((Map)this.subscriptionMap.get(packet.debugSampleType())).keySet(); for (ServerPlayerEntity serverPlayerEntity : set) {
/* 30 */       serverPlayerEntity.networkHandler.sendPacket((Packet)packet);
/*    */     }
/*    */   }
/*    */   
/*    */   public void addPlayer(ServerPlayerEntity player, DebugSampleType type) {
/* 35 */     if (this.playerManager.isOperator(player.getGameProfile())) {
/* 36 */       this.pendingQueue.add(new PlayerSubscriptionData(player, type));
/*    */     }
/*    */   }
/*    */   
/*    */   public void tick(int tick) {
/* 41 */     long l = Util.getMeasuringTimeMs();
/* 42 */     onSubscription(l, tick);
/* 43 */     onUnsubscription(l, tick);
/*    */   }
/*    */   
/*    */   private void onSubscription(long time, int tick) {
/* 47 */     for (PlayerSubscriptionData playerSubscriptionData : this.pendingQueue) {
/* 48 */       ((Map<ServerPlayerEntity, MeasureTimeTick>)this.subscriptionMap.get(playerSubscriptionData.sampleType())).put(playerSubscriptionData.player(), new MeasureTimeTick(time, tick));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   private void onUnsubscription(long measuringTimeMs, int tick) {
/* 54 */     for (Iterator<Map<ServerPlayerEntity, MeasureTimeTick>> iterator = this.subscriptionMap.values().iterator(); iterator.hasNext(); ) { Map<ServerPlayerEntity, MeasureTimeTick> map = iterator.next();
/* 55 */       map.entrySet().removeIf(entry -> {
/*    */             boolean bl = !this.playerManager.isOperator(((ServerPlayerEntity)entry.getKey()).getGameProfile());
/*    */             MeasureTimeTick measureTimeTick = (MeasureTimeTick)entry.getValue();
/* 58 */             return (bl || (i > measureTimeTick.tick() + 200 && l > measureTimeTick.millis() + 10000L));
/*    */           }); }
/*    */   
/* 61 */   } private static final class PlayerSubscriptionData extends Record { private final ServerPlayerEntity player; private final DebugSampleType sampleType; PlayerSubscriptionData(ServerPlayerEntity serverPlayerEntity, DebugSampleType debugSampleType) { this.player = serverPlayerEntity; this.sampleType = debugSampleType; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/SampleSubscriptionTracker$PlayerSubscriptionData;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 61 */       //   0	7	0	this	Lnet/minecraft/server/SampleSubscriptionTracker$PlayerSubscriptionData; } public ServerPlayerEntity player() { return this.player; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SampleSubscriptionTracker$PlayerSubscriptionData;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SampleSubscriptionTracker$PlayerSubscriptionData; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/SampleSubscriptionTracker$PlayerSubscriptionData;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/SampleSubscriptionTracker$PlayerSubscriptionData;
/* 61 */       //   0	8	1	object	Ljava/lang/Object; } public DebugSampleType sampleType() { return this.sampleType; } } private static final class MeasureTimeTick extends Record { private final long millis; private final int tick; MeasureTimeTick(long l, int i) { this.millis = l; this.tick = i; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/SampleSubscriptionTracker$MeasureTimeTick;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SampleSubscriptionTracker$MeasureTimeTick; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SampleSubscriptionTracker$MeasureTimeTick;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SampleSubscriptionTracker$MeasureTimeTick; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/SampleSubscriptionTracker$MeasureTimeTick;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/SampleSubscriptionTracker$MeasureTimeTick;
/* 61 */       //   0	8	1	object	Ljava/lang/Object; } public long millis() { return this.millis; } public int tick() { return this.tick; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\SampleSubscriptionTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */