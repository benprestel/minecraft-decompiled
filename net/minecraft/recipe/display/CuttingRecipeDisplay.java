/*    */ package net.minecraft.recipe.display;
/*    */ public final class CuttingRecipeDisplay<T extends Recipe<?>> extends Record { private final SlotDisplay optionDisplay; private final Optional<RecipeEntry<T>> recipe; public CuttingRecipeDisplay(SlotDisplay slotDisplay, Optional<RecipeEntry<T>> optional) {
/*    */     this.optionDisplay = slotDisplay;
/*    */     this.recipe = optional;
/*    */   }
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay<TT;>;
/*    */   }
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay<TT;>;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay<TT;>;
/*    */   }
/* 15 */   public static <T extends Recipe<?>> PacketCodec<RegistryByteBuf, CuttingRecipeDisplay<T>> codec() { return PacketCodec.tuple(SlotDisplay.PACKET_CODEC, CuttingRecipeDisplay::optionDisplay, display -> new CuttingRecipeDisplay<>(display, Optional.empty())); } public SlotDisplay optionDisplay() { return this.optionDisplay; } public Optional<RecipeEntry<T>> recipe() { return this.recipe; } public static final class GroupEntry<T extends Recipe<?>> extends Record
/*    */   {
/*    */     final Ingredient input; private final CuttingRecipeDisplay<T> recipe; public GroupEntry(Ingredient ingredient, CuttingRecipeDisplay<T> cuttingRecipeDisplay) {
/*    */       this.input = ingredient;
/*    */       this.recipe = cuttingRecipeDisplay;
/*    */     } public static <T extends Recipe<?>> PacketCodec<RegistryByteBuf, GroupEntry<T>> codec() {
/* 21 */       return PacketCodec.tuple(Ingredient.PACKET_CODEC, GroupEntry::input, 
/*    */ 
/*    */           
/* 24 */           CuttingRecipeDisplay.codec(), GroupEntry::recipe, GroupEntry::new); } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry<TT;>; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry<TT;>; } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry<TT;>;
/*    */     } public Ingredient input() {
/*    */       return this.input;
/*    */     } public CuttingRecipeDisplay<T> recipe() {
/*    */       return this.recipe;
/*    */     } }
/*    */   public static final class Grouping<T extends Recipe<?>> extends Record { private final List<CuttingRecipeDisplay.GroupEntry<T>> entries;
/*    */     public static <T extends Recipe<?>> Grouping<T> empty() {
/* 33 */       return new Grouping<>(List.of());
/*    */     }
/*    */     
/*    */     public static <T extends Recipe<?>> PacketCodec<RegistryByteBuf, Grouping<T>> codec() {
/* 37 */       return PacketCodec.tuple(
/* 38 */           CuttingRecipeDisplay.GroupEntry.<T>codec().collect(PacketCodecs.toList()), Grouping::entries, Grouping::new);
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean contains(ItemStack stack) {
/* 43 */       return this.entries.stream().anyMatch(entry -> entry.input.test(itemStack));
/*    */     }
/*    */     
/*    */     public Grouping<T> filter(ItemStack stack) {
/* 47 */       return new Grouping(this.entries.stream().filter(entry -> entry.input.test(itemStack)).toList());
/*    */     }
/*    */     
/*    */     public boolean isEmpty() {
/* 51 */       return this.entries.isEmpty();
/*    */     }
/*    */     
/*    */     public int size() {
/* 55 */       return this.entries.size();
/*    */     }
/*    */     
/*    */     public Grouping(List<CuttingRecipeDisplay.GroupEntry<T>> list) {
/*    */       this.entries = list;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping<TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping<TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping<TT;>;
/*    */     }
/*    */     
/*    */     public List<CuttingRecipeDisplay.GroupEntry<T>> entries() {
/*    */       return this.entries;
/*    */     } }
/*    */    }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\CuttingRecipeDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */