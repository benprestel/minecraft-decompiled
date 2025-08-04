/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.OptionalInt;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.recipe.book.RecipeBookCategory;
/*    */ import net.minecraft.recipe.display.RecipeDisplay;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.context.ContextParameterMap;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class RecipeDisplayEntry
/*    */   extends Record
/*    */ {
/*    */   private final NetworkRecipeId id;
/*    */   private final RecipeDisplay display;
/*    */   private final OptionalInt group;
/*    */   private final RecipeBookCategory category;
/*    */   private final Optional<List<Ingredient>> craftingRequirements;
/*    */   public static final PacketCodec<RegistryByteBuf, RecipeDisplayEntry> PACKET_CODEC = PacketCodec.tuple(NetworkRecipeId.PACKET_CODEC, RecipeDisplayEntry::id, RecipeDisplay.PACKET_CODEC, RecipeDisplayEntry::display, PacketCodecs.OPTIONAL_INT, RecipeDisplayEntry::group, PacketCodecs.registryValue(RegistryKeys.RECIPE_BOOK_CATEGORY), RecipeDisplayEntry::category, Ingredient.PACKET_CODEC.collect(PacketCodecs.toList()).collect(PacketCodecs::optional), RecipeDisplayEntry::craftingRequirements, RecipeDisplayEntry::new);
/*    */   
/*    */   public RecipeDisplayEntry(NetworkRecipeId networkRecipeId, RecipeDisplay recipeDisplay, OptionalInt optionalInt, RecipeBookCategory recipeBookCategory, Optional<List<Ingredient>> optional) {
/*    */     this.id = networkRecipeId;
/*    */     this.display = recipeDisplay;
/*    */     this.group = optionalInt;
/*    */     this.category = recipeBookCategory;
/*    */     this.craftingRequirements = optional;
/*    */   }
/*    */   
/*    */   public List<ItemStack> getStacks(ContextParameterMap context) {
/* 40 */     return this.display.result().getStacks(context);
/*    */   }
/*    */   
/*    */   public boolean isCraftable(RecipeFinder finder) {
/* 44 */     if (this.craftingRequirements.isEmpty())
/* 45 */       return false; 
/* 46 */     return finder.isCraftable((List<? extends RecipeMatcher.RawIngredient<RegistryEntry<Item>>>)this.craftingRequirements.get(), (RecipeMatcher.ItemCallback<RegistryEntry<Item>>)null);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/RecipeDisplayEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/RecipeDisplayEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/RecipeDisplayEntry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/RecipeDisplayEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/RecipeDisplayEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/RecipeDisplayEntry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public NetworkRecipeId id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public RecipeDisplay display() {
/*    */     return this.display;
/*    */   }
/*    */   
/*    */   public OptionalInt group() {
/*    */     return this.group;
/*    */   }
/*    */   
/*    */   public RecipeBookCategory category() {
/*    */     return this.category;
/*    */   }
/*    */   
/*    */   public Optional<List<Ingredient>> craftingRequirements() {
/*    */     return this.craftingRequirements;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeDisplayEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */