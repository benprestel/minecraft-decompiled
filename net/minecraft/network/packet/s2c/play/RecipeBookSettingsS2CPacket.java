/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.recipe.book.RecipeBookOptions;
/*    */ 
/*    */ public final class RecipeBookSettingsS2CPacket
/*    */   extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final RecipeBookOptions bookSettings;
/*    */   
/*    */   public PacketType<RecipeBookSettingsS2CPacket> getPacketType() {
/* 18 */     return PlayPackets.RECIPE_BOOK_SETTINGS;
/*    */   } public static final PacketCodec<PacketByteBuf, RecipeBookSettingsS2CPacket> CODEC = PacketCodec.tuple(RecipeBookOptions.PACKET_CODEC, RecipeBookSettingsS2CPacket::bookSettings, RecipeBookSettingsS2CPacket::new); public RecipeBookSettingsS2CPacket(RecipeBookOptions recipeBookOptions) {
/*    */     this.bookSettings = recipeBookOptions;
/*    */   } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 22 */     clientPlayPacketListener.onRecipeBookSettings(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/RecipeBookSettingsS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookSettingsS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/RecipeBookSettingsS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookSettingsS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/RecipeBookSettingsS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookSettingsS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RecipeBookOptions bookSettings() {
/*    */     return this.bookSettings;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\RecipeBookSettingsS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */