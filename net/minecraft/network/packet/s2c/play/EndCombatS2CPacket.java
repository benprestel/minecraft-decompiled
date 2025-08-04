/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.entity.damage.DamageTracker;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class EndCombatS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, EndCombatS2CPacket> CODEC = Packet.createCodec(EndCombatS2CPacket::write, EndCombatS2CPacket::new);
/*    */   
/*    */   public EndCombatS2CPacket(DamageTracker damageTracker) {
/* 16 */     this(damageTracker.getTimeSinceLastAttack());
/*    */   }
/*    */   private final int timeSinceLastAttack;
/*    */   public EndCombatS2CPacket(int timeSinceLastAttack) {
/* 20 */     this.timeSinceLastAttack = timeSinceLastAttack;
/*    */   }
/*    */   
/*    */   private EndCombatS2CPacket(PacketByteBuf buf) {
/* 24 */     this.timeSinceLastAttack = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeVarInt(this.timeSinceLastAttack);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EndCombatS2CPacket> getPacketType() {
/* 33 */     return PlayPackets.PLAYER_COMBAT_END;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 37 */     clientPlayPacketListener.onEndCombat(this);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EndCombatS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */