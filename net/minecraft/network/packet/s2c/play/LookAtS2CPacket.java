/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class LookAtS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, LookAtS2CPacket> CODEC = Packet.createCodec(LookAtS2CPacket::write, LookAtS2CPacket::new);
/*    */   private final double targetX;
/*    */   private final double targetY;
/*    */   private final double targetZ;
/*    */   
/*    */   public LookAtS2CPacket(EntityAnchorArgumentType.EntityAnchor selfAnchor, double targetX, double targetY, double targetZ) {
/* 26 */     this.selfAnchor = selfAnchor;
/* 27 */     this.targetX = targetX;
/* 28 */     this.targetY = targetY;
/* 29 */     this.targetZ = targetZ;
/* 30 */     this.entityId = 0;
/* 31 */     this.lookAtEntity = false;
/* 32 */     this.targetAnchor = null;
/*    */   }
/*    */   private final int entityId; private final EntityAnchorArgumentType.EntityAnchor selfAnchor; private final EntityAnchorArgumentType.EntityAnchor targetAnchor; private final boolean lookAtEntity;
/*    */   public LookAtS2CPacket(EntityAnchorArgumentType.EntityAnchor selfAnchor, Entity entity, EntityAnchorArgumentType.EntityAnchor targetAnchor) {
/* 36 */     this.selfAnchor = selfAnchor;
/* 37 */     this.entityId = entity.getId();
/* 38 */     this.targetAnchor = targetAnchor;
/* 39 */     Vec3d vec3d = targetAnchor.positionAt(entity);
/* 40 */     this.targetX = vec3d.x;
/* 41 */     this.targetY = vec3d.y;
/* 42 */     this.targetZ = vec3d.z;
/* 43 */     this.lookAtEntity = true;
/*    */   }
/*    */   
/*    */   private LookAtS2CPacket(PacketByteBuf buf) {
/* 47 */     this.selfAnchor = (EntityAnchorArgumentType.EntityAnchor)buf.readEnumConstant(EntityAnchorArgumentType.EntityAnchor.class);
/* 48 */     this.targetX = buf.readDouble();
/* 49 */     this.targetY = buf.readDouble();
/* 50 */     this.targetZ = buf.readDouble();
/* 51 */     this.lookAtEntity = buf.readBoolean();
/* 52 */     if (this.lookAtEntity) {
/* 53 */       this.entityId = buf.readVarInt();
/* 54 */       this.targetAnchor = (EntityAnchorArgumentType.EntityAnchor)buf.readEnumConstant(EntityAnchorArgumentType.EntityAnchor.class);
/*    */     } else {
/* 56 */       this.entityId = 0;
/* 57 */       this.targetAnchor = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 62 */     buf.writeEnumConstant((Enum)this.selfAnchor);
/* 63 */     buf.writeDouble(this.targetX);
/* 64 */     buf.writeDouble(this.targetY);
/* 65 */     buf.writeDouble(this.targetZ);
/* 66 */     buf.writeBoolean(this.lookAtEntity);
/* 67 */     if (this.lookAtEntity) {
/* 68 */       buf.writeVarInt(this.entityId);
/* 69 */       buf.writeEnumConstant((Enum)this.targetAnchor);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<LookAtS2CPacket> getPacketType() {
/* 75 */     return PlayPackets.PLAYER_LOOK_AT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 79 */     clientPlayPacketListener.onLookAt(this);
/*    */   }
/*    */   
/*    */   public EntityAnchorArgumentType.EntityAnchor getSelfAnchor() {
/* 83 */     return this.selfAnchor;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Vec3d getTargetPosition(World world) {
/* 88 */     if (this.lookAtEntity) {
/* 89 */       Entity entity = world.getEntityById(this.entityId);
/* 90 */       return (entity == null) ? new Vec3d(this.targetX, this.targetY, this.targetZ) : this.targetAnchor.positionAt(entity);
/*    */     } 
/* 92 */     return new Vec3d(this.targetX, this.targetY, this.targetZ);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\LookAtS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */