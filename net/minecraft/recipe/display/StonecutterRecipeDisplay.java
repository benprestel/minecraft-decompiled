/*    */ package net.minecraft.recipe.display;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public final class StonecutterRecipeDisplay extends Record implements RecipeDisplay {
/*    */   private final SlotDisplay input;
/*    */   private final SlotDisplay result;
/* 10 */   public static final PacketCodec<RegistryByteBuf, StonecutterRecipeDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC, StonecutterRecipeDisplay::input, SlotDisplay.PACKET_CODEC, StonecutterRecipeDisplay::result, SlotDisplay.PACKET_CODEC, StonecutterRecipeDisplay::craftingStation, StonecutterRecipeDisplay::new); private final SlotDisplay craftingStation; public static final MapCodec<StonecutterRecipeDisplay> CODEC; public static final RecipeDisplay.Serializer<StonecutterRecipeDisplay> SERIALIZER = new RecipeDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.fieldOf("input").forGetter(StonecutterRecipeDisplay::input), (App)SlotDisplay.CODEC.fieldOf("result").forGetter(StonecutterRecipeDisplay::result), (App)SlotDisplay.CODEC.fieldOf("crafting_station").forGetter(StonecutterRecipeDisplay::craftingStation)).apply((Applicative)instance, StonecutterRecipeDisplay::new)); }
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
/*    */   public SlotDisplay input() {
/*    */     return this.input;
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeDisplay.Serializer<StonecutterRecipeDisplay> serializer() {
/* 30 */     return SERIALIZER;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/StonecutterRecipeDisplay;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/StonecutterRecipeDisplay;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/StonecutterRecipeDisplay;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/StonecutterRecipeDisplay;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/StonecutterRecipeDisplay;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/StonecutterRecipeDisplay;
/*    */   }
/*    */   
/*    */   public StonecutterRecipeDisplay(SlotDisplay slotDisplay, SlotDisplay slotDisplay2, SlotDisplay slotDisplay3) {
/*    */     this.input = slotDisplay;
/*    */     this.result = slotDisplay2;
/*    */     this.craftingStation = slotDisplay3;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\StonecutterRecipeDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */