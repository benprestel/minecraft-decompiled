/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class HealthUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, HealthUpdateS2CPacket> CODEC = Packet.createCodec(HealthUpdateS2CPacket::write, HealthUpdateS2CPacket::new);
/*    */   private final float health;
/*    */   
/*    */   public HealthUpdateS2CPacket(float health, int food, float saturation) {
/* 17 */     this.health = health;
/* 18 */     this.food = food;
/* 19 */     this.saturation = saturation;
/*    */   }
/*    */   private final int food; private final float saturation;
/*    */   private HealthUpdateS2CPacket(PacketByteBuf buf) {
/* 23 */     this.health = buf.readFloat();
/* 24 */     this.food = buf.readVarInt();
/* 25 */     this.saturation = buf.readFloat();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 29 */     buf.writeFloat(this.health);
/* 30 */     buf.writeVarInt(this.food);
/* 31 */     buf.writeFloat(this.saturation);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<HealthUpdateS2CPacket> getPacketType() {
/* 36 */     return PlayPackets.SET_HEALTH;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 40 */     clientPlayPacketListener.onHealthUpdate(this);
/*    */   }
/*    */   
/*    */   public float getHealth() {
/* 44 */     return this.health;
/*    */   }
/*    */   
/*    */   public int getFood() {
/* 48 */     return this.food;
/*    */   }
/*    */   
/*    */   public float getSaturation() {
/* 52 */     return this.saturation;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\HealthUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */