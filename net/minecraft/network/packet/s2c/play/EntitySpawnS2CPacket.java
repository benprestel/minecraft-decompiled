/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.server.network.EntityTrackerEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public class EntitySpawnS2CPacket
/*     */   implements Packet<ClientPlayPacketListener>
/*     */ {
/*     */   public static final PacketCodec<RegistryByteBuf, EntitySpawnS2CPacket> CODEC = Packet.createCodec(EntitySpawnS2CPacket::write, EntitySpawnS2CPacket::new);
/*     */   private static final double VELOCITY_SCALE = 8000.0D;
/*     */   private static final double MAX_ABSOLUTE_VELOCITY = 3.9D;
/*     */   private final int entityId;
/*     */   private final UUID uuid;
/*     */   private final EntityType<?> entityType;
/*     */   private final double x;
/*     */   private final double y;
/*     */   private final double z;
/*     */   private final int velocityX;
/*     */   private final int velocityY;
/*     */   private final int velocityZ;
/*     */   private final byte pitch;
/*     */   private final byte yaw;
/*     */   private final byte headYaw;
/*     */   private final int entityData;
/*     */   
/*     */   public EntitySpawnS2CPacket(Entity entity, EntityTrackerEntry entityTrackerEntry) {
/*  42 */     this(entity, entityTrackerEntry, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntitySpawnS2CPacket(Entity entity, EntityTrackerEntry entityTrackerEntry, int entityData) {
/*  47 */     this(entity.getId(), entity.getUuid(), entityTrackerEntry.getPos().getX(), entityTrackerEntry.getPos().getY(), entityTrackerEntry.getPos().getZ(), entityTrackerEntry.getPitch(), entityTrackerEntry.getYaw(), entity.getType(), entityData, entityTrackerEntry.getVelocity(), entityTrackerEntry.getHeadYaw());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntitySpawnS2CPacket(Entity entity, int entityData, BlockPos pos) {
/*  63 */     this(entity.getId(), entity.getUuid(), pos.getX(), pos.getY(), pos.getZ(), entity.getPitch(), entity.getYaw(), entity.getType(), entityData, entity.getVelocity(), entity.getHeadYaw());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntitySpawnS2CPacket(int entityId, UUID uuid, double x, double y, double z, float pitch, float yaw, EntityType<?> entityType, int entityData, Vec3d velocity, double headYaw) {
/*  80 */     this.entityId = entityId;
/*  81 */     this.uuid = uuid;
/*  82 */     this.x = x;
/*  83 */     this.y = y;
/*  84 */     this.z = z;
/*  85 */     this.pitch = MathHelper.packDegrees(pitch);
/*  86 */     this.yaw = MathHelper.packDegrees(yaw);
/*  87 */     this.headYaw = MathHelper.packDegrees((float)headYaw);
/*  88 */     this.entityType = entityType;
/*  89 */     this.entityData = entityData;
/*  90 */     this.velocityX = (int)(MathHelper.clamp(velocity.x, -3.9D, 3.9D) * 8000.0D);
/*  91 */     this.velocityY = (int)(MathHelper.clamp(velocity.y, -3.9D, 3.9D) * 8000.0D);
/*  92 */     this.velocityZ = (int)(MathHelper.clamp(velocity.z, -3.9D, 3.9D) * 8000.0D);
/*     */   }
/*     */   
/*     */   private EntitySpawnS2CPacket(RegistryByteBuf buf) {
/*  96 */     this.entityId = buf.readVarInt();
/*  97 */     this.uuid = buf.readUuid();
/*  98 */     this.entityType = (EntityType)PacketCodecs.registryValue(RegistryKeys.ENTITY_TYPE).decode(buf);
/*  99 */     this.x = buf.readDouble();
/* 100 */     this.y = buf.readDouble();
/* 101 */     this.z = buf.readDouble();
/* 102 */     this.pitch = buf.readByte();
/* 103 */     this.yaw = buf.readByte();
/* 104 */     this.headYaw = buf.readByte();
/* 105 */     this.entityData = buf.readVarInt();
/* 106 */     this.velocityX = buf.readShort();
/* 107 */     this.velocityY = buf.readShort();
/* 108 */     this.velocityZ = buf.readShort();
/*     */   }
/*     */   
/*     */   private void write(RegistryByteBuf buf) {
/* 112 */     buf.writeVarInt(this.entityId);
/* 113 */     buf.writeUuid(this.uuid);
/* 114 */     PacketCodecs.registryValue(RegistryKeys.ENTITY_TYPE).encode(buf, this.entityType);
/* 115 */     buf.writeDouble(this.x);
/* 116 */     buf.writeDouble(this.y);
/* 117 */     buf.writeDouble(this.z);
/* 118 */     buf.writeByte(this.pitch);
/* 119 */     buf.writeByte(this.yaw);
/* 120 */     buf.writeByte(this.headYaw);
/* 121 */     buf.writeVarInt(this.entityData);
/* 122 */     buf.writeShort(this.velocityX);
/* 123 */     buf.writeShort(this.velocityY);
/* 124 */     buf.writeShort(this.velocityZ);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<EntitySpawnS2CPacket> getPacketType() {
/* 129 */     return PlayPackets.ADD_ENTITY;
/*     */   }
/*     */   
/*     */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 133 */     clientPlayPacketListener.onEntitySpawn(this);
/*     */   }
/*     */   
/*     */   public int getEntityId() {
/* 137 */     return this.entityId;
/*     */   }
/*     */   
/*     */   public UUID getUuid() {
/* 141 */     return this.uuid;
/*     */   }
/*     */   
/*     */   public EntityType<?> getEntityType() {
/* 145 */     return this.entityType;
/*     */   }
/*     */   
/*     */   public double getX() {
/* 149 */     return this.x;
/*     */   }
/*     */   
/*     */   public double getY() {
/* 153 */     return this.y;
/*     */   }
/*     */   
/*     */   public double getZ() {
/* 157 */     return this.z;
/*     */   }
/*     */   
/*     */   public double getVelocityX() {
/* 161 */     return this.velocityX / 8000.0D;
/*     */   }
/*     */   
/*     */   public double getVelocityY() {
/* 165 */     return this.velocityY / 8000.0D;
/*     */   }
/*     */   
/*     */   public double getVelocityZ() {
/* 169 */     return this.velocityZ / 8000.0D;
/*     */   }
/*     */   
/*     */   public float getPitch() {
/* 173 */     return MathHelper.unpackDegrees(this.pitch);
/*     */   }
/*     */   
/*     */   public float getYaw() {
/* 177 */     return MathHelper.unpackDegrees(this.yaw);
/*     */   }
/*     */   
/*     */   public float getHeadYaw() {
/* 181 */     return MathHelper.unpackDegrees(this.headYaw);
/*     */   }
/*     */   
/*     */   public int getEntityData() {
/* 185 */     return this.entityData;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntitySpawnS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */