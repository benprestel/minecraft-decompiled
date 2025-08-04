/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class EntityS2CPacket
/*     */   implements Packet<ClientPlayPacketListener> {
/*     */   protected final int id;
/*     */   protected final short deltaX;
/*     */   protected final short deltaY;
/*     */   protected final short deltaZ;
/*     */   protected final byte yaw;
/*     */   protected final byte pitch;
/*     */   protected final boolean onGround;
/*     */   protected final boolean rotate;
/*     */   protected final boolean positionChanged;
/*     */   
/*     */   protected EntityS2CPacket(int entityId, short deltaX, short deltaY, short deltaZ, byte yaw, byte pitch, boolean onGround, boolean rotate, boolean positionChanged) {
/*  28 */     this.id = entityId;
/*  29 */     this.deltaX = deltaX;
/*  30 */     this.deltaY = deltaY;
/*  31 */     this.deltaZ = deltaZ;
/*  32 */     this.yaw = yaw;
/*  33 */     this.pitch = pitch;
/*  34 */     this.onGround = onGround;
/*  35 */     this.rotate = rotate;
/*  36 */     this.positionChanged = positionChanged;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract PacketType<? extends EntityS2CPacket> getPacketType();
/*     */   
/*     */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/*  43 */     clientPlayPacketListener.onEntity(this);
/*     */   }
/*     */   
/*     */   public String toString() {
/*  47 */     return "Entity_" + super.toString();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Entity getEntity(World world) {
/*  52 */     return world.getEntityById(this.id);
/*     */   }
/*     */   
/*     */   public short getDeltaX() {
/*  56 */     return this.deltaX;
/*     */   }
/*     */   
/*     */   public short getDeltaY() {
/*  60 */     return this.deltaY;
/*     */   }
/*     */   
/*     */   public short getDeltaZ() {
/*  64 */     return this.deltaZ;
/*     */   }
/*     */   
/*     */   public float getYaw() {
/*  68 */     return MathHelper.unpackDegrees(this.yaw);
/*     */   }
/*     */   
/*     */   public float getPitch() {
/*  72 */     return MathHelper.unpackDegrees(this.pitch);
/*     */   }
/*     */   
/*     */   public boolean hasRotation() {
/*  76 */     return this.rotate;
/*     */   }
/*     */   
/*     */   public boolean isPositionChanged() {
/*  80 */     return this.positionChanged;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class MoveRelative
/*     */     extends EntityS2CPacket
/*     */   {
/*     */     public static final PacketCodec<PacketByteBuf, MoveRelative> CODEC = Packet.createCodec(MoveRelative::write, MoveRelative::read);
/*     */ 
/*     */ 
/*     */     
/*     */     public MoveRelative(int entityId, short deltaX, short deltaY, short deltaZ, boolean onGround) {
/*  93 */       super(entityId, deltaX, deltaY, deltaZ, (byte)0, (byte)0, onGround, false, true);
/*     */     }
/*     */     
/*     */     private static MoveRelative read(PacketByteBuf buf) {
/*  97 */       int i = buf.readVarInt();
/*  98 */       short s = buf.readShort();
/*  99 */       short t = buf.readShort();
/* 100 */       short u = buf.readShort();
/* 101 */       boolean bl = buf.readBoolean();
/* 102 */       return new MoveRelative(i, s, t, u, bl);
/*     */     }
/*     */     
/*     */     private void write(PacketByteBuf buf) {
/* 106 */       buf.writeVarInt(this.id);
/* 107 */       buf.writeShort(this.deltaX);
/* 108 */       buf.writeShort(this.deltaY);
/* 109 */       buf.writeShort(this.deltaZ);
/* 110 */       buf.writeBoolean(this.onGround);
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketType<MoveRelative> getPacketType() {
/* 115 */       return PlayPackets.MOVE_ENTITY_POS;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Rotate extends EntityS2CPacket {
/*     */     public static final PacketCodec<PacketByteBuf, Rotate> CODEC = Packet.createCodec(Rotate::write, Rotate::read);
/*     */     
/*     */     public Rotate(int entityId, byte yaw, byte pitch, boolean onGround) {
/* 123 */       super(entityId, (short)0, (short)0, (short)0, yaw, pitch, onGround, true, false);
/*     */     }
/*     */     
/*     */     private static Rotate read(PacketByteBuf buf) {
/* 127 */       int i = buf.readVarInt();
/* 128 */       byte b = buf.readByte();
/* 129 */       byte c = buf.readByte();
/* 130 */       boolean bl = buf.readBoolean();
/* 131 */       return new Rotate(i, b, c, bl);
/*     */     }
/*     */     
/*     */     private void write(PacketByteBuf buf) {
/* 135 */       buf.writeVarInt(this.id);
/* 136 */       buf.writeByte(this.yaw);
/* 137 */       buf.writeByte(this.pitch);
/* 138 */       buf.writeBoolean(this.onGround);
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketType<Rotate> getPacketType() {
/* 143 */       return PlayPackets.MOVE_ENTITY_ROT;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class RotateAndMoveRelative
/*     */     extends EntityS2CPacket
/*     */   {
/*     */     public static final PacketCodec<PacketByteBuf, RotateAndMoveRelative> CODEC = Packet.createCodec(RotateAndMoveRelative::write, RotateAndMoveRelative::read);
/*     */     
/*     */     public RotateAndMoveRelative(int entityId, short deltaX, short deltaY, short deltaZ, byte yaw, byte pitch, boolean onGround) {
/* 153 */       super(entityId, deltaX, deltaY, deltaZ, yaw, pitch, onGround, true, true);
/*     */     }
/*     */     
/*     */     private static RotateAndMoveRelative read(PacketByteBuf buf) {
/* 157 */       int i = buf.readVarInt();
/* 158 */       short s = buf.readShort();
/* 159 */       short t = buf.readShort();
/* 160 */       short u = buf.readShort();
/* 161 */       byte b = buf.readByte();
/* 162 */       byte c = buf.readByte();
/* 163 */       boolean bl = buf.readBoolean();
/* 164 */       return new RotateAndMoveRelative(i, s, t, u, b, c, bl);
/*     */     }
/*     */     
/*     */     private void write(PacketByteBuf buf) {
/* 168 */       buf.writeVarInt(this.id);
/* 169 */       buf.writeShort(this.deltaX);
/* 170 */       buf.writeShort(this.deltaY);
/* 171 */       buf.writeShort(this.deltaZ);
/* 172 */       buf.writeByte(this.yaw);
/* 173 */       buf.writeByte(this.pitch);
/* 174 */       buf.writeBoolean(this.onGround);
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketType<RotateAndMoveRelative> getPacketType() {
/* 179 */       return PlayPackets.MOVE_ENTITY_POS_ROT; } } public boolean isOnGround() { return this.onGround; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */