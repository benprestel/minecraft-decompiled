/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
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
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TransmuteRecipe implements CraftingRecipe {
/*     */   final String group;
/*     */   final CraftingRecipeCategory category;
/*     */   final Ingredient input;
/*     */   
/*     */   public TransmuteRecipe(String group, CraftingRecipeCategory category, Ingredient input, Ingredient material, TransmuteRecipeResult result) {
/*  31 */     this.group = group;
/*  32 */     this.category = category;
/*  33 */     this.input = input;
/*  34 */     this.material = material;
/*  35 */     this.result = result;
/*     */   } final Ingredient material; final TransmuteRecipeResult result; @Nullable
/*     */   private IngredientPlacement ingredientPlacement;
/*     */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/*  39 */     if (craftingRecipeInput.getStackCount() != 2) {
/*  40 */       return false;
/*     */     }
/*  42 */     boolean bl = false;
/*  43 */     boolean bl2 = false;
/*     */     
/*  45 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/*  46 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/*  47 */       if (!itemStack.isEmpty())
/*  48 */         if (!bl && this.input.test(itemStack)) {
/*  49 */           if (this.result.isEqualToResult(itemStack)) {
/*  50 */             return false;
/*     */           }
/*     */           
/*  53 */           bl = true;
/*     */         }
/*  55 */         else if (!bl2 && this.material.test(itemStack)) {
/*     */ 
/*     */ 
/*     */           
/*  59 */           bl2 = true;
/*     */         } else {
/*     */           return false;
/*     */         }  
/*     */     } 
/*  64 */     return (bl && bl2);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/*  69 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/*  70 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/*  71 */       if (!itemStack.isEmpty() && this.input.test(itemStack)) {
/*  72 */         return this.result.apply(itemStack);
/*     */       }
/*     */     } 
/*     */     
/*  76 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<RecipeDisplay> getDisplays() {
/*  81 */     return (List)List.of(new ShapelessCraftingRecipeDisplay(
/*     */           
/*  83 */           List.of(this.input.toDisplay(), this.material.toDisplay()), this.result.createSlotDisplay(), (SlotDisplay)new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecipeSerializer<TransmuteRecipe> getSerializer() {
/*  90 */     return RecipeSerializer.CRAFTING_TRANSMUTE;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getGroup() {
/*  95 */     return this.group;
/*     */   }
/*     */ 
/*     */   
/*     */   public IngredientPlacement getIngredientPlacement() {
/* 100 */     if (this.ingredientPlacement == null) {
/* 101 */       this.ingredientPlacement = IngredientPlacement.forShapeless(List.of(this.input, this.material));
/*     */     }
/*     */     
/* 104 */     return this.ingredientPlacement;
/*     */   }
/*     */ 
/*     */   
/*     */   public CraftingRecipeCategory getCategory() {
/* 109 */     return this.category;
/*     */   }
/*     */   public static class Serializer implements RecipeSerializer<TransmuteRecipe> { private static final MapCodec<TransmuteRecipe> CODEC; public static final PacketCodec<RegistryByteBuf, TransmuteRecipe> PACKET_CODEC;
/*     */     
/*     */     static {
/* 114 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.optionalFieldOf("group", "").forGetter(()), (App)CraftingRecipeCategory.CODEC.fieldOf("category").orElse(CraftingRecipeCategory.MISC).forGetter(()), (App)Ingredient.CODEC.fieldOf("input").forGetter(()), (App)Ingredient.CODEC.fieldOf("material").forGetter(()), (App)TransmuteRecipeResult.CODEC.fieldOf("result").forGetter(())).apply((Applicative)instance, TransmuteRecipe::new)); PACKET_CODEC = PacketCodec.tuple(PacketCodecs.STRING, recipe -> recipe.group, CraftingRecipeCategory.PACKET_CODEC, recipe -> recipe.category, Ingredient.PACKET_CODEC, recipe -> recipe.input, Ingredient.PACKET_CODEC, recipe -> recipe.material, TransmuteRecipeResult.PACKET_CODEC, recipe -> recipe.result, TransmuteRecipe::new);
/*     */     }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public MapCodec<TransmuteRecipe> codec() {
/* 139 */       return CODEC;
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketCodec<RegistryByteBuf, TransmuteRecipe> packetCodec() {
/* 144 */       return PACKET_CODEC;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\TransmuteRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */