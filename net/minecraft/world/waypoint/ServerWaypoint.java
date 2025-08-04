/*     */ package net.minecraft.world.waypoint;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.WaypointS2CPacket;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ 
/*     */ public interface ServerWaypoint
/*     */   extends Waypoint {
/*     */   public static final int AZIMUTH_THRESHOLD = 332;
/*     */   
/*     */   boolean hasWaypoint();
/*     */   
/*     */   static boolean cannotReceive(LivingEntity source, ServerPlayerEntity receiver) {
/*  23 */     if (receiver.isSpectator())
/*  24 */       return false; 
/*  25 */     if (source.isSpectator() || source.hasPassengerDeep((Entity)receiver))
/*     */     {
/*     */ 
/*     */       
/*  29 */       return true; } 
/*     */     double d = Math.min(source.getAttributeValue(EntityAttributes.WAYPOINT_TRANSMIT_RANGE), receiver.getAttributeValue(EntityAttributes.WAYPOINT_RECEIVE_RANGE));
/*     */     return (source.distanceTo((Entity)receiver) >= d);
/*     */   } Optional<WaypointTracker> createTracker(ServerPlayerEntity paramServerPlayerEntity); Waypoint.Config getWaypointConfig();
/*     */   static boolean canReceive(ChunkPos source, ServerPlayerEntity receiver) {
/*  34 */     return receiver.getChunkFilter().isWithinDistanceExcludingEdge(source.x, source.z);
/*     */   }
/*     */   
/*     */   static boolean shouldUseAzimuth(LivingEntity source, ServerPlayerEntity receiver) {
/*  38 */     return (source.distanceTo((Entity)receiver) > 332.0F);
/*     */   }
/*     */   
/*     */   public static class AzimuthWaypointTracker implements WaypointTracker {
/*     */     private final LivingEntity source;
/*     */     private final Waypoint.Config config;
/*     */     private final ServerPlayerEntity receiver;
/*     */     private float azimuth;
/*     */     
/*     */     public AzimuthWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) {
/*  48 */       this.source = source;
/*  49 */       this.config = config;
/*  50 */       this.receiver = receiver;
/*  51 */       Vec3d vec3d = receiver.getPos().subtract(source.getPos()).rotateYClockwise();
/*  52 */       this.azimuth = (float)MathHelper.atan2(vec3d.getZ(), vec3d.getX());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isInvalid() {
/*  57 */       return (ServerWaypoint.cannotReceive(this.source, this.receiver) || ServerWaypoint.canReceive(this.source.getChunkPos(), this.receiver) || !ServerWaypoint.shouldUseAzimuth(this.source, this.receiver));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void track() {
/*  64 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.trackAzimuth(this.source.getUuid(), this.config, this.azimuth));
/*     */     }
/*     */ 
/*     */     
/*     */     public void untrack() {
/*  69 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.untrack(this.source.getUuid()));
/*     */     }
/*     */ 
/*     */     
/*     */     public void update() {
/*  74 */       Vec3d vec3d = this.receiver.getPos().subtract(this.source.getPos()).rotateYClockwise();
/*  75 */       float f = (float)MathHelper.atan2(vec3d.getZ(), vec3d.getX());
/*  76 */       if (MathHelper.abs(f - this.azimuth) > 0.008726646F) {
/*  77 */         this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.updateAzimuth(this.source.getUuid(), this.config, f));
/*  78 */         this.azimuth = f;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface ChebyshevDistanceValidatedTracker
/*     */     extends WaypointTracker {
/*     */     int getDistanceToOriginalPos();
/*     */     
/*     */     default boolean isInvalid() {
/*  88 */       return (getDistanceToOriginalPos() > 1);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class ChunkWaypointTracker implements ChebyshevDistanceValidatedTracker {
/*     */     private final LivingEntity source;
/*     */     private final Waypoint.Config config;
/*     */     private final ServerPlayerEntity receiver;
/*     */     private ChunkPos chunkPos;
/*     */     
/*     */     public ChunkWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) {
/*  99 */       this.source = source;
/* 100 */       this.config = config;
/* 101 */       this.receiver = receiver;
/* 102 */       this.chunkPos = source.getChunkPos();
/*     */     }
/*     */ 
/*     */     
/*     */     public int getDistanceToOriginalPos() {
/* 107 */       return this.chunkPos.getChebyshevDistance(this.source.getChunkPos());
/*     */     }
/*     */ 
/*     */     
/*     */     public void track() {
/* 112 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.trackChunk(this.source.getUuid(), this.config, this.chunkPos));
/*     */     }
/*     */ 
/*     */     
/*     */     public void untrack() {
/* 117 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.untrack(this.source.getUuid()));
/*     */     }
/*     */ 
/*     */     
/*     */     public void update() {
/* 122 */       ChunkPos chunkPos = this.source.getChunkPos();
/* 123 */       if (chunkPos.getChebyshevDistance(this.chunkPos) > 0) {
/* 124 */         this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.updateChunk(this.source.getUuid(), this.config, chunkPos));
/* 125 */         this.chunkPos = chunkPos;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isInvalid() {
/* 131 */       if (super.isInvalid() || ServerWaypoint.cannotReceive(this.source, this.receiver))
/*     */       {
/* 133 */         return true; } 
/*     */       return ServerWaypoint.canReceive(this.chunkPos, this.receiver);
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface ManhattanDistanceValidatedTracker extends WaypointTracker {
/*     */     int getDistanceToOriginalPos();
/*     */     
/*     */     default boolean isInvalid() {
/* 142 */       return (getDistanceToOriginalPos() > 1);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class PositionalWaypointTracker implements ManhattanDistanceValidatedTracker {
/*     */     private final LivingEntity source;
/*     */     private final Waypoint.Config config;
/*     */     private final ServerPlayerEntity receiver;
/*     */     private BlockPos pos;
/*     */     
/*     */     public PositionalWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) {
/* 153 */       this.source = source;
/* 154 */       this.receiver = receiver;
/* 155 */       this.config = config;
/* 156 */       this.pos = source.getBlockPos();
/*     */     }
/*     */ 
/*     */     
/*     */     public void track() {
/* 161 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.trackPos(this.source.getUuid(), this.config, (Vec3i)this.pos));
/*     */     }
/*     */ 
/*     */     
/*     */     public void untrack() {
/* 166 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.untrack(this.source.getUuid()));
/*     */     }
/*     */ 
/*     */     
/*     */     public void update() {
/* 171 */       BlockPos blockPos = this.source.getBlockPos();
/* 172 */       if (blockPos.getManhattanDistance((Vec3i)this.pos) > 0) {
/* 173 */         this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.updatePos(this.source.getUuid(), this.config, (Vec3i)blockPos));
/* 174 */         this.pos = blockPos;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public int getDistanceToOriginalPos() {
/* 180 */       return this.pos.getManhattanDistance((Vec3i)this.source.getBlockPos());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isInvalid() {
/* 185 */       return (super.isInvalid() || ServerWaypoint.cannotReceive(this.source, this.receiver));
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface WaypointTracker {
/*     */     void track();
/*     */     
/*     */     void untrack();
/*     */     
/*     */     void update();
/*     */     
/*     */     boolean isInvalid();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\ServerWaypoint.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */