/*    */ package net.minecraft.entity.player;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.TeleportTarget;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class PlayerPosition
/*    */   extends Record
/*    */ {
/*    */   private final Vec3d position;
/*    */   private final Vec3d deltaMovement;
/*    */   private final float yaw;
/*    */   
/*    */   public static PlayerPosition fromEntity(Entity entity) {
/* 27 */     if (entity.isInterpolating())
/*    */     {
/* 29 */       return new PlayerPosition(entity.getInterpolator().getLerpedPos(), entity.getMovement(), entity.getInterpolator().getLerpedYaw(), entity.getInterpolator().getLerpedPitch());
/*    */     }
/* 31 */     return new PlayerPosition(entity.getPos(), entity.getMovement(), entity.getYaw(), entity.getPitch());
/*    */   } private final float pitch; public static final PacketCodec<PacketByteBuf, PlayerPosition> PACKET_CODEC = PacketCodec.tuple(Vec3d.PACKET_CODEC, PlayerPosition::position, Vec3d.PACKET_CODEC, PlayerPosition::deltaMovement, PacketCodecs.FLOAT, PlayerPosition::yaw, PacketCodecs.FLOAT, PlayerPosition::pitch, PlayerPosition::new); public PlayerPosition(Vec3d vec3d, Vec3d vec3d2, float f, float g) { this.position = vec3d;
/*    */     this.deltaMovement = vec3d2;
/*    */     this.yaw = f;
/* 35 */     this.pitch = g; } public static PlayerPosition fromTeleportTarget(TeleportTarget teleportTarget) { return new PlayerPosition(teleportTarget.position(), teleportTarget.velocity(), teleportTarget.yaw(), teleportTarget.pitch()); }
/*    */ 
/*    */   
/*    */   public static PlayerPosition apply(PlayerPosition currentPos, PlayerPosition newPos, Set<PositionFlag> flags) {
/* 39 */     double d = flags.contains(PositionFlag.X) ? currentPos.position.x : 0.0D;
/* 40 */     double e = flags.contains(PositionFlag.Y) ? currentPos.position.y : 0.0D;
/* 41 */     double f = flags.contains(PositionFlag.Z) ? currentPos.position.z : 0.0D;
/* 42 */     float g = flags.contains(PositionFlag.Y_ROT) ? currentPos.yaw : 0.0F;
/* 43 */     float h = flags.contains(PositionFlag.X_ROT) ? currentPos.pitch : 0.0F;
/* 44 */     Vec3d vec3d = new Vec3d(d + newPos.position.x, e + newPos.position.y, f + newPos.position.z);
/* 45 */     float i = g + newPos.yaw;
/* 46 */     float j = MathHelper.clamp(h + newPos.pitch, -90.0F, 90.0F);
/* 47 */     Vec3d vec3d2 = currentPos.deltaMovement;
/* 48 */     if (flags.contains(PositionFlag.ROTATE_DELTA)) {
/* 49 */       float k = currentPos.yaw - i;
/* 50 */       float l = currentPos.pitch - j;
/* 51 */       vec3d2 = vec3d2.rotateX((float)Math.toRadians(l));
/* 52 */       vec3d2 = vec3d2.rotateY((float)Math.toRadians(k));
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 58 */     Vec3d vec3d3 = new Vec3d(resolve(vec3d2.x, newPos.deltaMovement.x, flags, PositionFlag.DELTA_X), resolve(vec3d2.y, newPos.deltaMovement.y, flags, PositionFlag.DELTA_Y), resolve(vec3d2.z, newPos.deltaMovement.z, flags, PositionFlag.DELTA_Z));
/*    */     
/* 60 */     return new PlayerPosition(vec3d, vec3d3, i, j);
/*    */   }
/*    */   
/*    */   private static double resolve(double delta, double value, Set<PositionFlag> flags, PositionFlag deltaFlag) {
/* 64 */     return flags.contains(deltaFlag) ? (delta + value) : value;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/player/PlayerPosition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/player/PlayerPosition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/player/PlayerPosition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/player/PlayerPosition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/player/PlayerPosition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/player/PlayerPosition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Vec3d position() {
/*    */     return this.position;
/*    */   }
/*    */   
/*    */   public Vec3d deltaMovement() {
/*    */     return this.deltaMovement;
/*    */   }
/*    */   
/*    */   public float yaw() {
/*    */     return this.yaw;
/*    */   }
/*    */   
/*    */   public float pitch() {
/*    */     return this.pitch;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\PlayerPosition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */