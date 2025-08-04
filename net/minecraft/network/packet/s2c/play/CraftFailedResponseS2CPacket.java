/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.recipe.display.RecipeDisplay;
/*    */ 
/*    */ 
/*    */ public final class CraftFailedResponseS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final int syncId;
/*    */   private final RecipeDisplay recipeDisplay;
/*    */   
/*    */   public PacketType<CraftFailedResponseS2CPacket> getPacketType() {
/* 23 */     return PlayPackets.PLACE_GHOST_RECIPE; } public static final PacketCodec<RegistryByteBuf, CraftFailedResponseS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.SYNC_ID, CraftFailedResponseS2CPacket::syncId, RecipeDisplay.PACKET_CODEC, CraftFailedResponseS2CPacket::recipeDisplay, CraftFailedResponseS2CPacket::new); public CraftFailedResponseS2CPacket(int i, RecipeDisplay recipeDisplay) {
/*    */     this.syncId = i;
/*    */     this.recipeDisplay = recipeDisplay;
/*    */   } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 27 */     clientPlayPacketListener.onCraftFailedResponse(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/CraftFailedResponseS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CraftFailedResponseS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/CraftFailedResponseS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CraftFailedResponseS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/CraftFailedResponseS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/CraftFailedResponseS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int syncId() {
/*    */     return this.syncId;
/*    */   }
/*    */   
/*    */   public RecipeDisplay recipeDisplay() {
/*    */     return this.recipeDisplay;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\CraftFailedResponseS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */