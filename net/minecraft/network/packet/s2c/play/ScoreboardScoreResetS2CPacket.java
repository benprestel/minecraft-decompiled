/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ScoreboardScoreResetS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final String scoreHolderName;
/*    */   @Nullable
/*    */   private final String objectiveName;
/*    */   public static final PacketCodec<PacketByteBuf, ScoreboardScoreResetS2CPacket> CODEC = Packet.createCodec(ScoreboardScoreResetS2CPacket::write, ScoreboardScoreResetS2CPacket::new);
/*    */   
/* 17 */   private ScoreboardScoreResetS2CPacket(PacketByteBuf buf) { this(buf.readString(), (String)buf.readNullable(PacketByteBuf::readString)); }
/*    */ 
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 21 */     buf.writeString(this.scoreHolderName);
/* 22 */     buf.writeNullable(this.objectiveName, PacketByteBuf::writeString);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ScoreboardScoreResetS2CPacket> getPacketType() {
/* 27 */     return PlayPackets.RESET_SCORE; } public ScoreboardScoreResetS2CPacket(String string, @Nullable String string2) {
/*    */     this.scoreHolderName = string;
/*    */     this.objectiveName = string2;
/*    */   } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 31 */     clientPlayPacketListener.onScoreboardScoreReset(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreResetS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreResetS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreResetS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreResetS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreResetS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreResetS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String scoreHolderName() {
/*    */     return this.scoreHolderName;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String objectiveName() {
/*    */     return this.objectiveName;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ScoreboardScoreResetS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */