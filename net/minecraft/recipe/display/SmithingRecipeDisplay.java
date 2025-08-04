/*    */ package net.minecraft.recipe.display;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public final class SmithingRecipeDisplay extends Record implements RecipeDisplay {
/*    */   private final SlotDisplay template;
/*    */   private final SlotDisplay base;
/*    */   private final SlotDisplay addition;
/* 11 */   public static final PacketCodec<RegistryByteBuf, SmithingRecipeDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC, SmithingRecipeDisplay::template, SlotDisplay.PACKET_CODEC, SmithingRecipeDisplay::base, SlotDisplay.PACKET_CODEC, SmithingRecipeDisplay::addition, SlotDisplay.PACKET_CODEC, SmithingRecipeDisplay::result, SlotDisplay.PACKET_CODEC, SmithingRecipeDisplay::craftingStation, SmithingRecipeDisplay::new); private final SlotDisplay result; private final SlotDisplay craftingStation; public static final MapCodec<SmithingRecipeDisplay> CODEC; public static final RecipeDisplay.Serializer<SmithingRecipeDisplay> SERIALIZER = new RecipeDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.fieldOf("template").forGetter(SmithingRecipeDisplay::template), (App)SlotDisplay.CODEC.fieldOf("base").forGetter(SmithingRecipeDisplay::base), (App)SlotDisplay.CODEC.fieldOf("addition").forGetter(SmithingRecipeDisplay::addition), (App)SlotDisplay.CODEC.fieldOf("result").forGetter(SmithingRecipeDisplay::result), (App)SlotDisplay.CODEC.fieldOf("crafting_station").forGetter(SmithingRecipeDisplay::craftingStation)).apply((Applicative)instance, SmithingRecipeDisplay::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SlotDisplay craftingStation() {
/*    */     return this.craftingStation;
/*    */   }
/*    */ 
/*    */   
/*    */   public SlotDisplay result() {
/*    */     return this.result;
/*    */   }
/*    */ 
/*    */   
/*    */   public SlotDisplay addition() {
/*    */     return this.addition;
/*    */   }
/*    */ 
/*    */   
/*    */   public SlotDisplay base() {
/*    */     return this.base;
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeDisplay.Serializer<SmithingRecipeDisplay> serializer() {
/* 37 */     return SERIALIZER;
/*    */   }
/*    */   
/*    */   public SlotDisplay template() {
/*    */     return this.template;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SmithingRecipeDisplay;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/SmithingRecipeDisplay;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SmithingRecipeDisplay;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/SmithingRecipeDisplay;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SmithingRecipeDisplay;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/SmithingRecipeDisplay;
/*    */   }
/*    */   
/*    */   public SmithingRecipeDisplay(SlotDisplay slotDisplay, SlotDisplay slotDisplay2, SlotDisplay slotDisplay3, SlotDisplay slotDisplay4, SlotDisplay slotDisplay5) {
/*    */     this.template = slotDisplay;
/*    */     this.base = slotDisplay2;
/*    */     this.addition = slotDisplay3;
/*    */     this.result = slotDisplay4;
/*    */     this.craftingStation = slotDisplay5;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\SmithingRecipeDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */