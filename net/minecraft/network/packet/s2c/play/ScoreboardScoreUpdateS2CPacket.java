/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.scoreboard.number.NumberFormat;
/*    */ import net.minecraft.scoreboard.number.NumberFormatTypes;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ 
/*    */ public final class ScoreboardScoreUpdateS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final String scoreHolderName;
/*    */   private final String objectiveName;
/*    */   private final int score;
/*    */   private final Optional<Text> display;
/*    */   private final Optional<NumberFormat> numberFormat;
/*    */   public static final PacketCodec<RegistryByteBuf, ScoreboardScoreUpdateS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.STRING, ScoreboardScoreUpdateS2CPacket::scoreHolderName, PacketCodecs.STRING, ScoreboardScoreUpdateS2CPacket::objectiveName, PacketCodecs.VAR_INT, ScoreboardScoreUpdateS2CPacket::score, TextCodecs.OPTIONAL_UNLIMITED_REGISTRY_PACKET_CODEC, ScoreboardScoreUpdateS2CPacket::display, NumberFormatTypes.OPTIONAL_PACKET_CODEC, ScoreboardScoreUpdateS2CPacket::numberFormat, ScoreboardScoreUpdateS2CPacket::new);
/*    */   
/*    */   public ScoreboardScoreUpdateS2CPacket(String string, String string2, int i, Optional<Text> optional, Optional<NumberFormat> optional2) {
/*    */     this.scoreHolderName = string;
/*    */     this.objectiveName = string2;
/*    */     this.score = i;
/*    */     this.display = optional;
/*    */     this.numberFormat = optional2;
/*    */   }
/*    */   
/*    */   public PacketType<ScoreboardScoreUpdateS2CPacket> getPacketType() {
/* 35 */     return PlayPackets.SET_SCORE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 39 */     clientPlayPacketListener.onScoreboardScoreUpdate(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreUpdateS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreUpdateS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreUpdateS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreUpdateS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreUpdateS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/ScoreboardScoreUpdateS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String scoreHolderName() {
/*    */     return this.scoreHolderName;
/*    */   }
/*    */   
/*    */   public String objectiveName() {
/*    */     return this.objectiveName;
/*    */   }
/*    */   
/*    */   public int score() {
/*    */     return this.score;
/*    */   }
/*    */   
/*    */   public Optional<Text> display() {
/*    */     return this.display;
/*    */   }
/*    */   
/*    */   public Optional<NumberFormat> numberFormat() {
/*    */     return this.numberFormat;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ScoreboardScoreUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */