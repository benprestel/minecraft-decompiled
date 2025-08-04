/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.damage.DamageType;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public final class EntityDamageS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final int entityId;
/*    */   private final RegistryEntry<DamageType> sourceType;
/*    */   private final int sourceCauseId;
/*    */   
/*    */   public EntityDamageS2CPacket(Entity entity, DamageSource damageSource) {
/* 23 */     this(entity
/* 24 */         .getId(), damageSource
/* 25 */         .getTypeRegistryEntry(), 
/* 26 */         (damageSource.getAttacker() != null) ? damageSource.getAttacker().getId() : -1, 
/* 27 */         (damageSource.getSource() != null) ? damageSource.getSource().getId() : -1, 
/* 28 */         Optional.ofNullable(damageSource.getStoredPosition()));
/*    */   }
/*    */   private final int sourceDirectId; private final Optional<Vec3d> sourcePosition; public static final PacketCodec<RegistryByteBuf, EntityDamageS2CPacket> CODEC = Packet.createCodec(EntityDamageS2CPacket::write, EntityDamageS2CPacket::new);
/*    */   
/*    */   private EntityDamageS2CPacket(RegistryByteBuf buf) {
/* 33 */     this(buf
/* 34 */         .readVarInt(), (RegistryEntry<DamageType>)DamageType.ENTRY_PACKET_CODEC
/* 35 */         .decode(buf), 
/* 36 */         readOffsetVarInt((PacketByteBuf)buf), 
/* 37 */         readOffsetVarInt((PacketByteBuf)buf), buf
/* 38 */         .readOptional(pos -> new Vec3d(pos.readDouble(), pos.readDouble(), pos.readDouble())));
/*    */   }
/*    */ 
/*    */   
/*    */   private static void writeOffsetVarInt(PacketByteBuf buf, int value) {
/* 43 */     buf.writeVarInt(value + 1);
/*    */   }
/*    */   
/*    */   private static int readOffsetVarInt(PacketByteBuf buf) {
/* 47 */     return buf.readVarInt() - 1;
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 51 */     buf.writeVarInt(this.entityId);
/* 52 */     DamageType.ENTRY_PACKET_CODEC.encode(buf, this.sourceType);
/* 53 */     writeOffsetVarInt((PacketByteBuf)buf, this.sourceCauseId);
/* 54 */     writeOffsetVarInt((PacketByteBuf)buf, this.sourceDirectId);
/* 55 */     buf.writeOptional(this.sourcePosition, (bufx, pos) -> {
/*    */           bufx.writeDouble(pos.getX());
/*    */           bufx.writeDouble(pos.getY());
/*    */           bufx.writeDouble(pos.getZ());
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityDamageS2CPacket> getPacketType() {
/* 64 */     return PlayPackets.DAMAGE_EVENT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 68 */     clientPlayPacketListener.onEntityDamage(this);
/*    */   }
/*    */   
/*    */   public DamageSource createDamageSource(World world) {
/* 72 */     if (this.sourcePosition.isPresent()) {
/* 73 */       return new DamageSource(this.sourceType, this.sourcePosition.get());
/*    */     }
/* 75 */     Entity entity = world.getEntityById(this.sourceCauseId);
/* 76 */     Entity entity2 = world.getEntityById(this.sourceDirectId);
/* 77 */     return new DamageSource(this.sourceType, entity2, entity);
/*    */   }
/*    */   
/*    */   public EntityDamageS2CPacket(int i, RegistryEntry<DamageType> registryEntry, int j, int k, Optional<Vec3d> optional) {
/*    */     this.entityId = i;
/*    */     this.sourceType = registryEntry;
/*    */     this.sourceCauseId = j;
/*    */     this.sourceDirectId = k;
/*    */     this.sourcePosition = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/EntityDamageS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/EntityDamageS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/EntityDamageS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/EntityDamageS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/EntityDamageS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/EntityDamageS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int entityId() {
/*    */     return this.entityId;
/*    */   }
/*    */   
/*    */   public RegistryEntry<DamageType> sourceType() {
/*    */     return this.sourceType;
/*    */   }
/*    */   
/*    */   public int sourceCauseId() {
/*    */     return this.sourceCauseId;
/*    */   }
/*    */   
/*    */   public int sourceDirectId() {
/*    */     return this.sourceDirectId;
/*    */   }
/*    */   
/*    */   public Optional<Vec3d> sourcePosition() {
/*    */     return this.sourcePosition;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityDamageS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */