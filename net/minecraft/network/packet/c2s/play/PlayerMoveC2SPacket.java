/*     */ package net.minecraft.network.packet.c2s.play;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public abstract class PlayerMoveC2SPacket implements Packet<ServerPlayPacketListener> {
/*     */   private static final int CHANGE_POSITION_FLAG = 1;
/*     */   private static final int CHANGE_LOOK_FLAG = 2;
/*     */   protected final double x;
/*     */   protected final double y;
/*     */   protected final double z;
/*     */   protected final float yaw;
/*     */   protected final float pitch;
/*     */   protected final boolean onGround;
/*     */   protected final boolean horizontalCollision;
/*     */   protected final boolean changePosition;
/*     */   protected final boolean changeLook;
/*     */   
/*     */   static int toFlag(boolean changePosition, boolean changeLook) {
/*  25 */     int i = 0;
/*  26 */     if (changePosition) {
/*  27 */       i |= 0x1;
/*     */     }
/*     */     
/*  30 */     if (changeLook) {
/*  31 */       i |= 0x2;
/*     */     }
/*     */     
/*  34 */     return i;
/*     */   }
/*     */   
/*     */   static boolean changePosition(int flag) {
/*  38 */     return ((flag & 0x1) != 0);
/*     */   }
/*     */   
/*     */   static boolean changeLook(int flag) {
/*  42 */     return ((flag & 0x2) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected PlayerMoveC2SPacket(double x, double y, double z, float yaw, float pitch, boolean onGround, boolean horizontalCollision, boolean changePosition, boolean changeLook) {
/*  48 */     this.x = x;
/*  49 */     this.y = y;
/*  50 */     this.z = z;
/*  51 */     this.yaw = yaw;
/*  52 */     this.pitch = pitch;
/*  53 */     this.onGround = onGround;
/*  54 */     this.horizontalCollision = horizontalCollision;
/*  55 */     this.changePosition = changePosition;
/*  56 */     this.changeLook = changeLook;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract PacketType<? extends PlayerMoveC2SPacket> getPacketType();
/*     */   
/*     */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/*  63 */     serverPlayPacketListener.onPlayerMove(this);
/*     */   }
/*     */   
/*     */   public double getX(double currentX) {
/*  67 */     return this.changePosition ? this.x : currentX;
/*     */   }
/*     */   
/*     */   public double getY(double currentY) {
/*  71 */     return this.changePosition ? this.y : currentY;
/*     */   }
/*     */   
/*     */   public double getZ(double currentZ) {
/*  75 */     return this.changePosition ? this.z : currentZ;
/*     */   }
/*     */   
/*     */   public float getYaw(float currentYaw) {
/*  79 */     return this.changeLook ? this.yaw : currentYaw;
/*     */   }
/*     */   
/*     */   public float getPitch(float currentPitch) {
/*  83 */     return this.changeLook ? this.pitch : currentPitch;
/*     */   }
/*     */   
/*     */   public boolean isOnGround() {
/*  87 */     return this.onGround;
/*     */   }
/*     */   
/*     */   public boolean horizontalCollision() {
/*  91 */     return this.horizontalCollision;
/*     */   }
/*     */   
/*     */   public boolean changesPosition() {
/*  95 */     return this.changePosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Full
/*     */     extends PlayerMoveC2SPacket
/*     */   {
/*     */     public static final PacketCodec<PacketByteBuf, Full> CODEC = Packet.createCodec(Full::write, Full::read);
/*     */ 
/*     */ 
/*     */     
/*     */     public Full(Vec3d pos, float yaw, float pitch, boolean onGround, boolean horizontalCollision) {
/* 108 */       super(pos.x, pos.y, pos.z, yaw, pitch, onGround, horizontalCollision, true, true);
/*     */     }
/*     */     
/*     */     public Full(double x, double y, double z, float yaw, float pitch, boolean onGround, boolean horizontalCollision) {
/* 112 */       super(x, y, z, yaw, pitch, onGround, horizontalCollision, true, true);
/*     */     }
/*     */     
/*     */     private static Full read(PacketByteBuf buf) {
/* 116 */       double d = buf.readDouble();
/* 117 */       double e = buf.readDouble();
/* 118 */       double f = buf.readDouble();
/* 119 */       float g = buf.readFloat();
/* 120 */       float h = buf.readFloat();
/* 121 */       short s = buf.readUnsignedByte();
/* 122 */       boolean bl = PlayerMoveC2SPacket.changePosition(s);
/* 123 */       boolean bl2 = PlayerMoveC2SPacket.changeLook(s);
/* 124 */       return new Full(d, e, f, g, h, bl, bl2);
/*     */     }
/*     */     
/*     */     private void write(PacketByteBuf buf) {
/* 128 */       buf.writeDouble(this.x);
/* 129 */       buf.writeDouble(this.y);
/* 130 */       buf.writeDouble(this.z);
/* 131 */       buf.writeFloat(this.yaw);
/* 132 */       buf.writeFloat(this.pitch);
/* 133 */       buf.writeByte(PlayerMoveC2SPacket.toFlag(this.onGround, this.horizontalCollision));
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketType<Full> getPacketType() {
/* 138 */       return PlayPackets.MOVE_PLAYER_POS_ROT;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class LookAndOnGround
/*     */     extends PlayerMoveC2SPacket
/*     */   {
/*     */     public static final PacketCodec<PacketByteBuf, LookAndOnGround> CODEC = Packet.createCodec(LookAndOnGround::write, LookAndOnGround::read);
/*     */     
/*     */     public LookAndOnGround(float yaw, float pitch, boolean onGround, boolean horizontalCollision) {
/* 148 */       super(0.0D, 0.0D, 0.0D, yaw, pitch, onGround, horizontalCollision, false, true);
/*     */     }
/*     */     
/*     */     private static LookAndOnGround read(PacketByteBuf buf) {
/* 152 */       float f = buf.readFloat();
/* 153 */       float g = buf.readFloat();
/* 154 */       short s = buf.readUnsignedByte();
/* 155 */       boolean bl = PlayerMoveC2SPacket.changePosition(s);
/* 156 */       boolean bl2 = PlayerMoveC2SPacket.changeLook(s);
/* 157 */       return new LookAndOnGround(f, g, bl, bl2);
/*     */     }
/*     */     
/*     */     private void write(PacketByteBuf buf) {
/* 161 */       buf.writeFloat(this.yaw);
/* 162 */       buf.writeFloat(this.pitch);
/* 163 */       buf.writeByte(PlayerMoveC2SPacket.toFlag(this.onGround, this.horizontalCollision));
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketType<LookAndOnGround> getPacketType() {
/* 168 */       return PlayPackets.MOVE_PLAYER_ROT;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class OnGroundOnly
/*     */     extends PlayerMoveC2SPacket
/*     */   {
/*     */     public static final PacketCodec<PacketByteBuf, OnGroundOnly> CODEC = Packet.createCodec(OnGroundOnly::write, OnGroundOnly::read);
/*     */     
/*     */     public OnGroundOnly(boolean onGround, boolean horizontalCollision) {
/* 178 */       super(0.0D, 0.0D, 0.0D, 0.0F, 0.0F, onGround, horizontalCollision, false, false);
/*     */     }
/*     */     
/*     */     private static OnGroundOnly read(PacketByteBuf buf) {
/* 182 */       short s = buf.readUnsignedByte();
/* 183 */       boolean bl = PlayerMoveC2SPacket.changePosition(s);
/* 184 */       boolean bl2 = PlayerMoveC2SPacket.changeLook(s);
/* 185 */       return new OnGroundOnly(bl, bl2);
/*     */     }
/*     */     
/*     */     private void write(PacketByteBuf buf) {
/* 189 */       buf.writeByte(PlayerMoveC2SPacket.toFlag(this.onGround, this.horizontalCollision));
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketType<OnGroundOnly> getPacketType() {
/* 194 */       return PlayPackets.MOVE_PLAYER_STATUS_ONLY;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class PositionAndOnGround
/*     */     extends PlayerMoveC2SPacket
/*     */   {
/*     */     public static final PacketCodec<PacketByteBuf, PositionAndOnGround> CODEC = Packet.createCodec(PositionAndOnGround::write, PositionAndOnGround::read);
/*     */     
/*     */     public PositionAndOnGround(Vec3d pos, boolean onGround, boolean horizontalCollision) {
/* 204 */       super(pos.x, pos.y, pos.z, 0.0F, 0.0F, onGround, horizontalCollision, true, false);
/*     */     }
/*     */     
/*     */     public PositionAndOnGround(double x, double y, double z, boolean onGround, boolean horizontalCollision) {
/* 208 */       super(x, y, z, 0.0F, 0.0F, onGround, horizontalCollision, true, false);
/*     */     }
/*     */     
/*     */     private static PositionAndOnGround read(PacketByteBuf buf) {
/* 212 */       double d = buf.readDouble();
/* 213 */       double e = buf.readDouble();
/* 214 */       double f = buf.readDouble();
/* 215 */       short s = buf.readUnsignedByte();
/* 216 */       boolean bl = PlayerMoveC2SPacket.changePosition(s);
/* 217 */       boolean bl2 = PlayerMoveC2SPacket.changeLook(s);
/* 218 */       return new PositionAndOnGround(d, e, f, bl, bl2);
/*     */     }
/*     */     
/*     */     private void write(PacketByteBuf buf) {
/* 222 */       buf.writeDouble(this.x);
/* 223 */       buf.writeDouble(this.y);
/* 224 */       buf.writeDouble(this.z);
/* 225 */       buf.writeByte(PlayerMoveC2SPacket.toFlag(this.onGround, this.horizontalCollision));
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketType<PositionAndOnGround> getPacketType() {
/* 230 */       return PlayPackets.MOVE_PLAYER_POS; } } public boolean changesLook() { return this.changeLook; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerMoveC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */