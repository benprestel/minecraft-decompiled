/*    */ package net.minecraft.recipe.display;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ 
/*    */ public final class ShapedCraftingRecipeDisplay extends Record implements RecipeDisplay {
/*    */   private final int width;
/*    */   private final int height;
/*    */   private final List<SlotDisplay> ingredients;
/* 15 */   public static final PacketCodec<RegistryByteBuf, ShapedCraftingRecipeDisplay> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, ShapedCraftingRecipeDisplay::width, PacketCodecs.VAR_INT, ShapedCraftingRecipeDisplay::height, SlotDisplay.PACKET_CODEC.collect(PacketCodecs.toList()), ShapedCraftingRecipeDisplay::ingredients, SlotDisplay.PACKET_CODEC, ShapedCraftingRecipeDisplay::result, SlotDisplay.PACKET_CODEC, ShapedCraftingRecipeDisplay::craftingStation, ShapedCraftingRecipeDisplay::new); private final SlotDisplay result; private final SlotDisplay craftingStation; public static final MapCodec<ShapedCraftingRecipeDisplay> CODEC; public static final RecipeDisplay.Serializer<ShapedCraftingRecipeDisplay> SERIALIZER = new RecipeDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("width").forGetter(ShapedCraftingRecipeDisplay::width), (App)Codec.INT.fieldOf("height").forGetter(ShapedCraftingRecipeDisplay::height), (App)SlotDisplay.CODEC.listOf().fieldOf("ingredients").forGetter(ShapedCraftingRecipeDisplay::ingredients), (App)SlotDisplay.CODEC.fieldOf("result").forGetter(ShapedCraftingRecipeDisplay::result), (App)SlotDisplay.CODEC.fieldOf("crafting_station").forGetter(ShapedCraftingRecipeDisplay::craftingStation)).apply((Applicative)instance, ShapedCraftingRecipeDisplay::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ShapedCraftingRecipeDisplay(int i, int j, List<SlotDisplay> list, SlotDisplay slotDisplay, SlotDisplay slotDisplay2) {
/* 40 */     if (list.size() != i * j) {
/* 41 */       throw new IllegalArgumentException("Invalid shaped recipe display contents");
/*    */     }
/* 43 */     this.width = i; this.height = j; this.ingredients = list; this.result = slotDisplay; this.craftingStation = slotDisplay2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RecipeDisplay.Serializer<ShapedCraftingRecipeDisplay> serializer() {
/* 53 */     return SERIALIZER;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEnabled(FeatureSet features) {
/* 58 */     return (this.ingredients.stream().allMatch(ingredient -> ingredient.isEnabled(featureSet)) && super.isEnabled(features));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/ShapedCraftingRecipeDisplay;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/ShapedCraftingRecipeDisplay;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/ShapedCraftingRecipeDisplay;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/ShapedCraftingRecipeDisplay;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/ShapedCraftingRecipeDisplay;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/ShapedCraftingRecipeDisplay;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int width() {
/*    */     return this.width;
/*    */   }
/*    */   
/*    */   public int height() {
/*    */     return this.height;
/*    */   }
/*    */   
/*    */   public List<SlotDisplay> ingredients() {
/*    */     return this.ingredients;
/*    */   }
/*    */   
/*    */   public SlotDisplay result() {
/*    */     return this.result;
/*    */   }
/*    */   
/*    */   public SlotDisplay craftingStation() {
/*    */     return this.craftingStation;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\ShapedCraftingRecipeDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */