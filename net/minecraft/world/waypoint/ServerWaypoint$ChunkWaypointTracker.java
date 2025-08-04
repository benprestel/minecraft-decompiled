/*     */ package net.minecraft.world.waypoint;
/*     */ 
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.WaypointS2CPacket;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChunkWaypointTracker
/*     */   implements ServerWaypoint.ChebyshevDistanceValidatedTracker
/*     */ {
/*     */   private final LivingEntity source;
/*     */   private final Waypoint.Config config;
/*     */   private final ServerPlayerEntity receiver;
/*     */   private ChunkPos chunkPos;
/*     */   
/*     */   public ChunkWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) {
/*  99 */     this.source = source;
/* 100 */     this.config = config;
/* 101 */     this.receiver = receiver;
/* 102 */     this.chunkPos = source.getChunkPos();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDistanceToOriginalPos() {
/* 107 */     return this.chunkPos.getChebyshevDistance(this.source.getChunkPos());
/*     */   }
/*     */ 
/*     */   
/*     */   public void track() {
/* 112 */     this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.trackChunk(this.source.getUuid(), this.config, this.chunkPos));
/*     */   }
/*     */ 
/*     */   
/*     */   public void untrack() {
/* 117 */     this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.untrack(this.source.getUuid()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/* 122 */     ChunkPos chunkPos = this.source.getChunkPos();
/* 123 */     if (chunkPos.getChebyshevDistance(this.chunkPos) > 0) {
/* 124 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.updateChunk(this.source.getUuid(), this.config, chunkPos));
/* 125 */       this.chunkPos = chunkPos;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInvalid() {
/* 131 */     if (super.isInvalid() || ServerWaypoint.cannotReceive(this.source, this.receiver))
/*     */     {
/* 133 */       return true;
/*     */     }
/*     */     return ServerWaypoint.canReceive(this.chunkPos, this.receiver);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\ServerWaypoint$ChunkWaypointTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */