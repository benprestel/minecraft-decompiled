/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*    */ import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public final class TeleportTarget
/*    */   extends Record {
/*    */   private final ServerWorld world;
/*    */   private final Vec3d position;
/*    */   private final Vec3d velocity;
/*    */   private final float yaw;
/*    */   private final float pitch;
/*    */   private final boolean missingRespawnBlock;
/*    */   private final boolean asPassenger;
/*    */   private final Set<PositionFlag> relatives;
/*    */   private final PostDimensionTransition postTeleportTransition;
/*    */   public static final PostDimensionTransition NO_OP = entity -> {
/*    */     
/*    */     };
/*    */   public static final PostDimensionTransition SEND_TRAVEL_THROUGH_PORTAL_PACKET = TeleportTarget::sendTravelThroughPortalPacket;
/*    */   public static final PostDimensionTransition ADD_PORTAL_CHUNK_TICKET = TeleportTarget::addPortalChunkTicket;
/*    */   
/*    */   public TeleportTarget(ServerWorld world, Vec3d pos, Vec3d velocity, float yaw, float pitch, PostDimensionTransition postDimensionTransition) {
/* 32 */     this(world, pos, velocity, yaw, pitch, Set.of(), postDimensionTransition);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public TeleportTarget(ServerWorld world, Vec3d pos, Vec3d velocity, float yaw, float pitch, Set<PositionFlag> flags, PostDimensionTransition postDimensionTransition) {
/* 38 */     this(world, pos, velocity, yaw, pitch, false, false, flags, postDimensionTransition);
/*    */   }
/*    */   
/*    */   public TeleportTarget(ServerWorld world, Entity entity, PostDimensionTransition postDimensionTransition) {
/* 42 */     this(world, getWorldSpawnPos(world, entity), Vec3d.ZERO, world.getSpawnAngle(), 0.0F, false, false, Set.of(), postDimensionTransition);
/*    */   }
/*    */   
/*    */   private static void sendTravelThroughPortalPacket(Entity entity) {
/* 46 */     if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 47 */       serverPlayerEntity.networkHandler.sendPacket((Packet)new WorldEventS2CPacket(1032, BlockPos.ORIGIN, 0, false)); }
/*    */   
/*    */   } public TeleportTarget(ServerWorld serverWorld, Vec3d vec3d, Vec3d vec3d2, float f, float g, boolean bl, boolean bl2, Set<PositionFlag> set, PostDimensionTransition postDimensionTransition) { this.world = serverWorld; this.position = vec3d; this.velocity = vec3d2; this.yaw = f; this.pitch = g; this.missingRespawnBlock = bl;
/*    */     this.asPassenger = bl2;
/*    */     this.relatives = set;
/* 52 */     this.postTeleportTransition = postDimensionTransition; } private static void addPortalChunkTicket(Entity entity) { entity.addPortalChunkTicketAt(BlockPos.ofFloored((Position)entity.getPos())); }
/*    */ 
/*    */   
/*    */   public static TeleportTarget missingSpawnBlock(ServerWorld world, Entity entity, PostDimensionTransition postDimensionTransition) {
/* 56 */     return new TeleportTarget(world, getWorldSpawnPos(world, entity), Vec3d.ZERO, world.getSpawnAngle(), 0.0F, true, false, Set.of(), postDimensionTransition);
/*    */   }
/*    */   
/*    */   private static Vec3d getWorldSpawnPos(ServerWorld world, Entity entity) {
/* 60 */     return entity.getWorldSpawnPos(world, world.getSpawnPos()).toBottomCenterPos();
/*    */   }
/*    */   
/*    */   public TeleportTarget withRotation(float yaw, float pitch) {
/* 64 */     return new TeleportTarget(
/* 65 */         world(), position(), velocity(), yaw, pitch, missingRespawnBlock(), asPassenger(), relatives(), postTeleportTransition());
/*    */   }
/*    */ 
/*    */   
/*    */   public TeleportTarget withPosition(Vec3d position) {
/* 70 */     return new TeleportTarget(
/* 71 */         world(), position, 
/*    */         
/* 73 */         velocity(), 
/* 74 */         yaw(), 
/* 75 */         pitch(), 
/* 76 */         missingRespawnBlock(), 
/* 77 */         asPassenger(), 
/* 78 */         relatives(), 
/* 79 */         postTeleportTransition());
/*    */   }
/*    */ 
/*    */   
/*    */   public TeleportTarget asPassenger() {
/* 84 */     return new TeleportTarget(
/* 85 */         world(), position(), velocity(), yaw(), pitch(), missingRespawnBlock(), true, relatives(), 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 97 */         postTeleportTransition());
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/TeleportTarget;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/TeleportTarget;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/TeleportTarget;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/TeleportTarget;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/TeleportTarget;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/TeleportTarget;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ServerWorld world() {
/*    */     return this.world;
/*    */   }
/*    */   
/*    */   public Vec3d position() {
/*    */     return this.position;
/*    */   }
/*    */   
/*    */   public Vec3d velocity() {
/*    */     return this.velocity;
/*    */   }
/*    */   
/*    */   public float yaw() {
/*    */     return this.yaw;
/*    */   }
/*    */   
/*    */   public float pitch() {
/*    */     return this.pitch;
/*    */   }
/*    */   
/*    */   public boolean missingRespawnBlock() {
/*    */     return this.missingRespawnBlock;
/*    */   }
/*    */   
/*    */   public boolean asPassenger() {
/*    */     return this.asPassenger;
/*    */   }
/*    */   
/*    */   public Set<PositionFlag> relatives() {
/*    */     return this.relatives;
/*    */   }
/*    */   
/*    */   public PostDimensionTransition postTeleportTransition() {
/*    */     return this.postTeleportTransition;
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface PostDimensionTransition {
/*    */     void onTransition(Entity param1Entity);
/*    */     
/*    */     default PostDimensionTransition then(PostDimensionTransition next) {
/*    */       return entity -> {
/*    */           onTransition(entity);
/*    */           postDimensionTransition.onTransition(entity);
/*    */         };
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\TeleportTarget.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */