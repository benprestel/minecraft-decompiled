/*    */ package net.minecraft.recipe.display;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ 
/*    */ public final class ShapelessCraftingRecipeDisplay extends Record implements RecipeDisplay {
/*    */   private final List<SlotDisplay> ingredients;
/*    */   private final SlotDisplay result;
/* 13 */   public static final PacketCodec<RegistryByteBuf, ShapelessCraftingRecipeDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC.collect(PacketCodecs.toList()), ShapelessCraftingRecipeDisplay::ingredients, SlotDisplay.PACKET_CODEC, ShapelessCraftingRecipeDisplay::result, SlotDisplay.PACKET_CODEC, ShapelessCraftingRecipeDisplay::craftingStation, ShapelessCraftingRecipeDisplay::new); private final SlotDisplay craftingStation; public static final MapCodec<ShapelessCraftingRecipeDisplay> CODEC; public static final RecipeDisplay.Serializer<ShapelessCraftingRecipeDisplay> SERIALIZER = new RecipeDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.listOf().fieldOf("ingredients").forGetter(ShapelessCraftingRecipeDisplay::ingredients), (App)SlotDisplay.CODEC.fieldOf("result").forGetter(ShapelessCraftingRecipeDisplay::result), (App)SlotDisplay.CODEC.fieldOf("crafting_station").forGetter(ShapelessCraftingRecipeDisplay::craftingStation)).apply((Applicative)instance, ShapelessCraftingRecipeDisplay::new)); }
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
/*    */   public RecipeDisplay.Serializer<ShapelessCraftingRecipeDisplay> serializer() {
/* 33 */     return SERIALIZER;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEnabled(FeatureSet features) {
/* 38 */     return (this.ingredients.stream().allMatch(ingredient -> ingredient.isEnabled(featureSet)) && super.isEnabled(features));
/*    */   }
/*    */   
/*    */   public ShapelessCraftingRecipeDisplay(List<SlotDisplay> list, SlotDisplay slotDisplay, SlotDisplay slotDisplay2) {
/*    */     this.ingredients = list;
/*    */     this.result = slotDisplay;
/*    */     this.craftingStation = slotDisplay2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/ShapelessCraftingRecipeDisplay;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/ShapelessCraftingRecipeDisplay;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/ShapelessCraftingRecipeDisplay;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/ShapelessCraftingRecipeDisplay;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/ShapelessCraftingRecipeDisplay;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/ShapelessCraftingRecipeDisplay;
/*    */     //   0	8	1	object	Ljava/lang/Object;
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


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\ShapelessCraftingRecipeDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */