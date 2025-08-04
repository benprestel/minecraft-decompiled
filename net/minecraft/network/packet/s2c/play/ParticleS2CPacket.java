/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ 
/*     */ public class ParticleS2CPacket implements Packet<ClientPlayPacketListener> {
/*     */   public static final PacketCodec<RegistryByteBuf, ParticleS2CPacket> CODEC = Packet.createCodec(ParticleS2CPacket::write, ParticleS2CPacket::new);
/*     */   private final double x;
/*     */   private final double y;
/*     */   private final double z;
/*     */   private final float offsetX;
/*     */   private final float offsetY;
/*     */   private final float offsetZ;
/*     */   private final float speed;
/*     */   private final int count;
/*     */   private final boolean forceSpawn;
/*     */   private final boolean important;
/*     */   private final ParticleEffect parameters;
/*     */   
/*     */   public <T extends ParticleEffect> ParticleS2CPacket(T parameters, boolean forceSpawn, boolean important, double x, double y, double z, float offsetX, float offsetY, float offsetZ, float speed, int count) {
/*  29 */     this.parameters = (ParticleEffect)parameters;
/*  30 */     this.forceSpawn = forceSpawn;
/*  31 */     this.important = important;
/*  32 */     this.x = x;
/*  33 */     this.y = y;
/*  34 */     this.z = z;
/*  35 */     this.offsetX = offsetX;
/*  36 */     this.offsetY = offsetY;
/*  37 */     this.offsetZ = offsetZ;
/*  38 */     this.speed = speed;
/*  39 */     this.count = count;
/*     */   }
/*     */   
/*     */   private ParticleS2CPacket(RegistryByteBuf buf) {
/*  43 */     this.forceSpawn = buf.readBoolean();
/*  44 */     this.important = buf.readBoolean();
/*  45 */     this.x = buf.readDouble();
/*  46 */     this.y = buf.readDouble();
/*  47 */     this.z = buf.readDouble();
/*  48 */     this.offsetX = buf.readFloat();
/*  49 */     this.offsetY = buf.readFloat();
/*  50 */     this.offsetZ = buf.readFloat();
/*  51 */     this.speed = buf.readFloat();
/*  52 */     this.count = buf.readInt();
/*  53 */     this.parameters = (ParticleEffect)ParticleTypes.PACKET_CODEC.decode(buf);
/*     */   }
/*     */   
/*     */   private void write(RegistryByteBuf buf) {
/*  57 */     buf.writeBoolean(this.forceSpawn);
/*  58 */     buf.writeBoolean(this.important);
/*  59 */     buf.writeDouble(this.x);
/*  60 */     buf.writeDouble(this.y);
/*  61 */     buf.writeDouble(this.z);
/*  62 */     buf.writeFloat(this.offsetX);
/*  63 */     buf.writeFloat(this.offsetY);
/*  64 */     buf.writeFloat(this.offsetZ);
/*  65 */     buf.writeFloat(this.speed);
/*  66 */     buf.writeInt(this.count);
/*  67 */     ParticleTypes.PACKET_CODEC.encode(buf, this.parameters);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<ParticleS2CPacket> getPacketType() {
/*  72 */     return PlayPackets.LEVEL_PARTICLES;
/*     */   }
/*     */   
/*     */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/*  76 */     clientPlayPacketListener.onParticle(this);
/*     */   }
/*     */   
/*     */   public boolean shouldForceSpawn() {
/*  80 */     return this.forceSpawn;
/*     */   }
/*     */   
/*     */   public boolean isImportant() {
/*  84 */     return this.important;
/*     */   }
/*     */   
/*     */   public double getX() {
/*  88 */     return this.x;
/*     */   }
/*     */   
/*     */   public double getY() {
/*  92 */     return this.y;
/*     */   }
/*     */   
/*     */   public double getZ() {
/*  96 */     return this.z;
/*     */   }
/*     */   
/*     */   public float getOffsetX() {
/* 100 */     return this.offsetX;
/*     */   }
/*     */   
/*     */   public float getOffsetY() {
/* 104 */     return this.offsetY;
/*     */   }
/*     */   
/*     */   public float getOffsetZ() {
/* 108 */     return this.offsetZ;
/*     */   }
/*     */   
/*     */   public float getSpeed() {
/* 112 */     return this.speed;
/*     */   }
/*     */   
/*     */   public int getCount() {
/* 116 */     return this.count;
/*     */   }
/*     */   
/*     */   public ParticleEffect getParameters() {
/* 120 */     return this.parameters;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ParticleS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */