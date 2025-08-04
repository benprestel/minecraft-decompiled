/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.recipe.RecipePropertySet;
/*    */ import net.minecraft.recipe.StonecuttingRecipe;
/*    */ import net.minecraft.recipe.display.CuttingRecipeDisplay;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ 
/*    */ public final class SynchronizeRecipesS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final Map<RegistryKey<RecipePropertySet>, RecipePropertySet> itemSets;
/*    */   private final CuttingRecipeDisplay.Grouping<StonecuttingRecipe> stonecutterRecipes;
/*    */   public static final PacketCodec<RegistryByteBuf, SynchronizeRecipesS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.map(java.util.HashMap::new, RegistryKey.createPacketCodec(RecipePropertySet.REGISTRY), RecipePropertySet.PACKET_CODEC), SynchronizeRecipesS2CPacket::itemSets, CuttingRecipeDisplay.Grouping.codec(), SynchronizeRecipesS2CPacket::stonecutterRecipes, SynchronizeRecipesS2CPacket::new);
/*    */   
/*    */   public SynchronizeRecipesS2CPacket(Map<RegistryKey<RecipePropertySet>, RecipePropertySet> map, CuttingRecipeDisplay.Grouping<StonecuttingRecipe> grouping) {
/*    */     this.itemSets = map;
/*    */     this.stonecutterRecipes = grouping;
/*    */   }
/*    */   
/*    */   public PacketType<SynchronizeRecipesS2CPacket> getPacketType() {
/* 30 */     return PlayPackets.UPDATE_RECIPES;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 34 */     clientPlayPacketListener.onSynchronizeRecipes(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/SynchronizeRecipesS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/SynchronizeRecipesS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/SynchronizeRecipesS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/SynchronizeRecipesS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/SynchronizeRecipesS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/SynchronizeRecipesS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<RegistryKey<RecipePropertySet>, RecipePropertySet> itemSets() {
/*    */     return this.itemSets;
/*    */   }
/*    */   
/*    */   public CuttingRecipeDisplay.Grouping<StonecuttingRecipe> stonecutterRecipes() {
/*    */     return this.stonecutterRecipes;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\SynchronizeRecipesS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */