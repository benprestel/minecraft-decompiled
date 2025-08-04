/*     */ package net.minecraft.world.waypoint;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.encoding.VarInts;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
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
/*     */ class ChunkBased
/*     */   extends TrackedWaypoint
/*     */ {
/*     */   private ChunkPos chunkPos;
/*     */   
/*     */   public ChunkBased(UUID source, Waypoint.Config config, ChunkPos chunkPos) {
/* 135 */     super(Either.left(source), config, TrackedWaypoint.Type.CHUNK);
/* 136 */     this.chunkPos = chunkPos;
/*     */   }
/*     */   
/*     */   public ChunkBased(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) {
/* 140 */     super(source, config, TrackedWaypoint.Type.CHUNK);
/* 141 */     this.chunkPos = new ChunkPos(buf.readVarInt(), buf.readVarInt());
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleUpdate(TrackedWaypoint waypoint) {
/* 146 */     if (waypoint instanceof ChunkBased) { ChunkBased chunkBased = (ChunkBased)waypoint;
/* 147 */       this.chunkPos = chunkBased.chunkPos; }
/*     */     else
/* 149 */     { TrackedWaypoint.LOGGER.warn("Unsupported Waypoint update operation: {}", waypoint.getClass()); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeAdditionalDataToBuf(ByteBuf buf) {
/* 155 */     VarInts.write(buf, this.chunkPos.x);
/* 156 */     VarInts.write(buf, this.chunkPos.z);
/*     */   }
/*     */   
/*     */   private Vec3d getChunkCenterPos(double y) {
/* 160 */     return Vec3d.ofCenter((Vec3i)this.chunkPos.getCenterAtY((int)y));
/*     */   }
/*     */ 
/*     */   
/*     */   public double getRelativeYaw(World world, TrackedWaypoint.YawProvider yawProvider) {
/* 165 */     Vec3d vec3d = yawProvider.getCameraPos();
/* 166 */     Vec3d vec3d2 = vec3d.subtract(getChunkCenterPos(vec3d.getY())).rotateYClockwise();
/* 167 */     float f = (float)MathHelper.atan2(vec3d2.getZ(), vec3d2.getX()) * 57.295776F;
/* 168 */     return MathHelper.subtractAngles(yawProvider.getCameraYaw(), f);
/*     */   }
/*     */ 
/*     */   
/*     */   public TrackedWaypoint.Pitch getPitch(World world, TrackedWaypoint.PitchProvider cameraProvider) {
/* 173 */     double d = cameraProvider.getPitch();
/* 174 */     if (d < -1.0D) {
/* 175 */       return TrackedWaypoint.Pitch.DOWN;
/*     */     }
/* 177 */     return (d > 1.0D) ? TrackedWaypoint.Pitch.UP : TrackedWaypoint.Pitch.NONE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double squaredDistanceTo(Entity receiver) {
/* 183 */     return receiver.squaredDistanceTo(Vec3d.ofCenter((Vec3i)this.chunkPos.getCenterAtY(receiver.getBlockY())));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\TrackedWaypoint$ChunkBased.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */