/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerAbilities;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class PlayerAbilitiesS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, PlayerAbilitiesS2CPacket> CODEC = Packet.createCodec(PlayerAbilitiesS2CPacket::write, PlayerAbilitiesS2CPacket::new);
/*    */   private static final int INVULNERABLE_MASK = 1;
/*    */   private static final int FLYING_MASK = 2;
/*    */   private static final int ALLOW_FLYING_MASK = 4;
/*    */   private static final int CREATIVE_MODE_MASK = 8;
/*    */   private final boolean invulnerable;
/*    */   private final boolean flying;
/*    */   private final boolean allowFlying;
/*    */   private final boolean creativeMode;
/*    */   private final float flySpeed;
/*    */   private final float walkSpeed;
/*    */   
/*    */   public PlayerAbilitiesS2CPacket(PlayerAbilities abilities) {
/* 27 */     this.invulnerable = abilities.invulnerable;
/* 28 */     this.flying = abilities.flying;
/* 29 */     this.allowFlying = abilities.allowFlying;
/* 30 */     this.creativeMode = abilities.creativeMode;
/* 31 */     this.flySpeed = abilities.getFlySpeed();
/* 32 */     this.walkSpeed = abilities.getWalkSpeed();
/*    */   }
/*    */   
/*    */   private PlayerAbilitiesS2CPacket(PacketByteBuf buf) {
/* 36 */     byte b = buf.readByte();
/* 37 */     this.invulnerable = ((b & 0x1) != 0);
/* 38 */     this.flying = ((b & 0x2) != 0);
/* 39 */     this.allowFlying = ((b & 0x4) != 0);
/* 40 */     this.creativeMode = ((b & 0x8) != 0);
/* 41 */     this.flySpeed = buf.readFloat();
/* 42 */     this.walkSpeed = buf.readFloat();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 46 */     byte b = 0;
/* 47 */     if (this.invulnerable) {
/* 48 */       b = (byte)(b | 0x1);
/*    */     }
/*    */     
/* 51 */     if (this.flying) {
/* 52 */       b = (byte)(b | 0x2);
/*    */     }
/*    */     
/* 55 */     if (this.allowFlying) {
/* 56 */       b = (byte)(b | 0x4);
/*    */     }
/*    */     
/* 59 */     if (this.creativeMode) {
/* 60 */       b = (byte)(b | 0x8);
/*    */     }
/*    */     
/* 63 */     buf.writeByte(b);
/* 64 */     buf.writeFloat(this.flySpeed);
/* 65 */     buf.writeFloat(this.walkSpeed);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlayerAbilitiesS2CPacket> getPacketType() {
/* 70 */     return PlayPackets.PLAYER_ABILITIES_S2C;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 74 */     clientPlayPacketListener.onPlayerAbilities(this);
/*    */   }
/*    */   
/*    */   public boolean isInvulnerable() {
/* 78 */     return this.invulnerable;
/*    */   }
/*    */   
/*    */   public boolean isFlying() {
/* 82 */     return this.flying;
/*    */   }
/*    */   
/*    */   public boolean allowFlying() {
/* 86 */     return this.allowFlying;
/*    */   }
/*    */   
/*    */   public boolean isCreativeMode() {
/* 90 */     return this.creativeMode;
/*    */   }
/*    */   
/*    */   public float getFlySpeed() {
/* 94 */     return this.flySpeed;
/*    */   }
/*    */   
/*    */   public float getWalkSpeed() {
/* 98 */     return this.walkSpeed;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerAbilitiesS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */