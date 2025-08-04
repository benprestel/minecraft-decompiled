/*    */ package net.minecraft.recipe.display;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ 
/*    */ public interface RecipeDisplay
/*    */ {
/*    */   public static final Codec<RecipeDisplay> CODEC = Registries.RECIPE_DISPLAY.getCodec().dispatch(RecipeDisplay::serializer, Serializer::codec);
/*    */   public static final PacketCodec<RegistryByteBuf, RecipeDisplay> PACKET_CODEC = PacketCodecs.registryValue(RegistryKeys.RECIPE_DISPLAY).dispatch(RecipeDisplay::serializer, Serializer::streamCodec);
/*    */   
/*    */   SlotDisplay result();
/*    */   
/*    */   SlotDisplay craftingStation();
/*    */   
/*    */   Serializer<? extends RecipeDisplay> serializer();
/*    */   
/*    */   default boolean isEnabled(FeatureSet features) {
/* 24 */     return (result().isEnabled(features) && craftingStation().isEnabled(features)); } public static final class Serializer<T extends RecipeDisplay> extends Record { private final MapCodec<T> codec; private final PacketCodec<RegistryByteBuf, T> streamCodec; public Serializer(MapCodec<T> mapCodec, PacketCodec<RegistryByteBuf, T> packetCodec) { this.codec = mapCodec; this.streamCodec = packetCodec; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/RecipeDisplay$Serializer;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #24	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/RecipeDisplay$Serializer;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/* 24 */       //   0	7	0	this	Lnet/minecraft/recipe/display/RecipeDisplay$Serializer<TT;>; } public MapCodec<T> codec() { return this.codec; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/RecipeDisplay$Serializer;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #24	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/RecipeDisplay$Serializer;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/RecipeDisplay$Serializer<TT;>; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/RecipeDisplay$Serializer;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #24	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/recipe/display/RecipeDisplay$Serializer;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/* 24 */       //   0	8	0	this	Lnet/minecraft/recipe/display/RecipeDisplay$Serializer<TT;>; } public PacketCodec<RegistryByteBuf, T> streamCodec() { return this.streamCodec; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\RecipeDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */