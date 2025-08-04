/*     */ package net.minecraft.world.waypoint;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.encoding.VarInts;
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
/*     */ class Positional
/*     */   extends TrackedWaypoint
/*     */ {
/*     */   private Vec3i pos;
/*     */   
/*     */   public Positional(UUID uuid, Waypoint.Config config, Vec3i pos) {
/* 236 */     super(Either.left(uuid), config, TrackedWaypoint.Type.VEC3I);
/* 237 */     this.pos = pos;
/*     */   }
/*     */   
/*     */   public Positional(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) {
/* 241 */     super(source, config, TrackedWaypoint.Type.VEC3I);
/* 242 */     this.pos = new Vec3i(buf.readVarInt(), buf.readVarInt(), buf.readVarInt());
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleUpdate(TrackedWaypoint waypoint) {
/* 247 */     if (waypoint instanceof Positional) { Positional positional = (Positional)waypoint;
/* 248 */       this.pos = positional.pos; }
/*     */     else
/* 250 */     { TrackedWaypoint.LOGGER.warn("Unsupported Waypoint update operation: {}", waypoint.getClass()); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeAdditionalDataToBuf(ByteBuf buf) {
/* 256 */     VarInts.write(buf, this.pos.getX());
/* 257 */     VarInts.write(buf, this.pos.getY());
/* 258 */     VarInts.write(buf, this.pos.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Vec3d getSourcePos(World world) {
/* 264 */     Objects.requireNonNull(world); return this.source.left().map(world::getEntity).map(entity -> (entity.getBlockPos().getManhattanDistance(this.pos) > 3) ? null : entity.getEyePos())
/*     */       
/* 266 */       .orElseGet(() -> Vec3d.ofCenter(this.pos));
/*     */   }
/*     */ 
/*     */   
/*     */   public double getRelativeYaw(World world, TrackedWaypoint.YawProvider yawProvider) {
/* 271 */     Vec3d vec3d = yawProvider.getCameraPos().subtract(getSourcePos(world)).rotateYClockwise();
/* 272 */     float f = (float)MathHelper.atan2(vec3d.getZ(), vec3d.getX()) * 57.295776F;
/* 273 */     return MathHelper.subtractAngles(yawProvider.getCameraYaw(), f);
/*     */   }
/*     */ 
/*     */   
/*     */   public TrackedWaypoint.Pitch getPitch(World world, TrackedWaypoint.PitchProvider cameraProvider) {
/* 278 */     Vec3d vec3d = cameraProvider.project(getSourcePos(world));
/* 279 */     boolean bl = (vec3d.z > 1.0D);
/* 280 */     double d = bl ? -vec3d.y : vec3d.y;
/* 281 */     if (d < -1.0D)
/* 282 */       return TrackedWaypoint.Pitch.DOWN; 
/* 283 */     if (d > 1.0D) {
/* 284 */       return TrackedWaypoint.Pitch.UP;
/*     */     }
/* 286 */     if (bl) {
/* 287 */       if (vec3d.y > 0.0D) {
/* 288 */         return TrackedWaypoint.Pitch.UP;
/*     */       }
/*     */       
/* 291 */       if (vec3d.y < 0.0D) {
/* 292 */         return TrackedWaypoint.Pitch.DOWN;
/*     */       }
/*     */     } 
/*     */     
/* 296 */     return TrackedWaypoint.Pitch.NONE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double squaredDistanceTo(Entity receiver) {
/* 302 */     return receiver.squaredDistanceTo(Vec3d.ofCenter(this.pos));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\TrackedWaypoint$Positional.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */