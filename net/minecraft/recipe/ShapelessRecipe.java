/*     */ package net.minecraft.recipe;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*     */ import net.minecraft.recipe.display.RecipeDisplay;
/*     */ import net.minecraft.recipe.display.ShapelessCraftingRecipeDisplay;
/*     */ import net.minecraft.recipe.display.SlotDisplay;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ShapelessRecipe implements CraftingRecipe {
/*     */   final String group;
/*     */   final CraftingRecipeCategory category;
/*     */   
/*     */   public ShapelessRecipe(String group, CraftingRecipeCategory category, ItemStack result, List<Ingredient> ingredients) {
/*  30 */     this.group = group;
/*  31 */     this.category = category;
/*  32 */     this.result = result;
/*  33 */     this.ingredients = ingredients;
/*     */   }
/*     */   final ItemStack result; final List<Ingredient> ingredients; @Nullable
/*     */   private IngredientPlacement ingredientPlacement;
/*     */   public RecipeSerializer<ShapelessRecipe> getSerializer() {
/*  38 */     return RecipeSerializer.SHAPELESS;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getGroup() {
/*  43 */     return this.group;
/*     */   }
/*     */ 
/*     */   
/*     */   public CraftingRecipeCategory getCategory() {
/*  48 */     return this.category;
/*     */   }
/*     */ 
/*     */   
/*     */   public IngredientPlacement getIngredientPlacement() {
/*  53 */     if (this.ingredientPlacement == null) {
/*  54 */       this.ingredientPlacement = IngredientPlacement.forShapeless(this.ingredients);
/*     */     }
/*     */     
/*  57 */     return this.ingredientPlacement;
/*     */   }
/*     */   
/*     */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/*  61 */     if (craftingRecipeInput.getStackCount() != this.ingredients.size()) {
/*  62 */       return false;
/*     */     }
/*  64 */     if (craftingRecipeInput.size() == 1 && this.ingredients.size() == 1)
/*  65 */       return ((Ingredient)this.ingredients.getFirst()).test(craftingRecipeInput.getStackInSlot(0)); 
/*  66 */     return craftingRecipeInput.getRecipeMatcher().isCraftable(this, (RecipeMatcher.ItemCallback<RegistryEntry<Item>>)null);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/*  71 */     return this.result.copy();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<RecipeDisplay> getDisplays() {
/*  76 */     return (List)List.of(new ShapelessCraftingRecipeDisplay(this.ingredients
/*     */           
/*  78 */           .stream().map(Ingredient::toDisplay).toList(), (SlotDisplay)new SlotDisplay.StackSlotDisplay(this.result), (SlotDisplay)new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)));
/*     */   }
/*     */   
/*     */   public static class Serializer
/*     */     implements RecipeSerializer<ShapelessRecipe> {
/*     */     private static final MapCodec<ShapelessRecipe> CODEC;
/*     */     public static final PacketCodec<RegistryByteBuf, ShapelessRecipe> PACKET_CODEC;
/*     */     
/*     */     static {
/*  87 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.optionalFieldOf("group", "").forGetter(()), (App)CraftingRecipeCategory.CODEC.fieldOf("category").orElse(CraftingRecipeCategory.MISC).forGetter(()), (App)ItemStack.VALIDATED_CODEC.fieldOf("result").forGetter(()), (App)Ingredient.CODEC.listOf(1, 9).fieldOf("ingredients").forGetter(())).apply((Applicative)instance, ShapelessRecipe::new));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 103 */       PACKET_CODEC = PacketCodec.tuple(PacketCodecs.STRING, recipe -> recipe.group, CraftingRecipeCategory.PACKET_CODEC, recipe -> recipe.category, ItemStack.PACKET_CODEC, recipe -> recipe.result, Ingredient.PACKET_CODEC.collect(PacketCodecs.toList()), recipe -> recipe.ingredients, ShapelessRecipe::new);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public MapCodec<ShapelessRecipe> codec() {
/* 109 */       return CODEC;
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketCodec<RegistryByteBuf, ShapelessRecipe> packetCodec() {
/* 114 */       return PACKET_CODEC;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\ShapelessRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */