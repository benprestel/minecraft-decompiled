/*    */ package net.minecraft.recipe.display;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ 
/*    */ public final class FurnaceRecipeDisplay extends Record implements RecipeDisplay {
/*    */   private final SlotDisplay ingredient;
/*    */   private final SlotDisplay fuel;
/*    */   private final SlotDisplay result;
/* 14 */   public static final PacketCodec<RegistryByteBuf, FurnaceRecipeDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC, FurnaceRecipeDisplay::ingredient, SlotDisplay.PACKET_CODEC, FurnaceRecipeDisplay::fuel, SlotDisplay.PACKET_CODEC, FurnaceRecipeDisplay::result, SlotDisplay.PACKET_CODEC, FurnaceRecipeDisplay::craftingStation, PacketCodecs.VAR_INT, FurnaceRecipeDisplay::duration, PacketCodecs.FLOAT, FurnaceRecipeDisplay::experience, FurnaceRecipeDisplay::new); private final SlotDisplay craftingStation; private final int duration; private final float experience; public static final MapCodec<FurnaceRecipeDisplay> CODEC; public static final RecipeDisplay.Serializer<FurnaceRecipeDisplay> SERIALIZER = new RecipeDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.fieldOf("ingredient").forGetter(FurnaceRecipeDisplay::ingredient), (App)SlotDisplay.CODEC.fieldOf("fuel").forGetter(FurnaceRecipeDisplay::fuel), (App)SlotDisplay.CODEC.fieldOf("result").forGetter(FurnaceRecipeDisplay::result), (App)SlotDisplay.CODEC.fieldOf("crafting_station").forGetter(FurnaceRecipeDisplay::craftingStation), (App)Codec.INT.fieldOf("duration").forGetter(FurnaceRecipeDisplay::duration), (App)Codec.FLOAT.fieldOf("experience").forGetter(FurnaceRecipeDisplay::experience)).apply((Applicative)instance, FurnaceRecipeDisplay::new)); }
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
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RecipeDisplay.Serializer<FurnaceRecipeDisplay> serializer() {
/* 43 */     return SERIALIZER;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEnabled(FeatureSet features) {
/* 48 */     return (this.ingredient.isEnabled(features) && fuel().isEnabled(features) && super.isEnabled(features));
/*    */   }
/*    */   
/*    */   public FurnaceRecipeDisplay(SlotDisplay slotDisplay, SlotDisplay slotDisplay2, SlotDisplay slotDisplay3, SlotDisplay slotDisplay4, int i, float f) {
/*    */     this.ingredient = slotDisplay;
/*    */     this.fuel = slotDisplay2;
/*    */     this.result = slotDisplay3;
/*    */     this.craftingStation = slotDisplay4;
/*    */     this.duration = i;
/*    */     this.experience = f;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/FurnaceRecipeDisplay;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/FurnaceRecipeDisplay;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/FurnaceRecipeDisplay;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/FurnaceRecipeDisplay;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/FurnaceRecipeDisplay;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/FurnaceRecipeDisplay;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public SlotDisplay ingredient() {
/*    */     return this.ingredient;
/*    */   }
/*    */   
/*    */   public SlotDisplay fuel() {
/*    */     return this.fuel;
/*    */   }
/*    */   
/*    */   public SlotDisplay result() {
/*    */     return this.result;
/*    */   }
/*    */   
/*    */   public SlotDisplay craftingStation() {
/*    */     return this.craftingStation;
/*    */   }
/*    */   
/*    */   public int duration() {
/*    */     return this.duration;
/*    */   }
/*    */   
/*    */   public float experience() {
/*    */     return this.experience;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\FurnaceRecipeDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */