/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.recipe.display.RecipeDisplay;
/*     */ import net.minecraft.recipe.display.SlotDisplay;
/*     */ import net.minecraft.recipe.display.SmithingRecipeDisplay;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.recipe.input.SmithingRecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SmithingTransformRecipe implements SmithingRecipe {
/*     */   final Optional<Ingredient> template;
/*     */   final Ingredient base;
/*     */   
/*     */   public SmithingTransformRecipe(Optional<Ingredient> template, Ingredient base, Optional<Ingredient> addition, TransmuteRecipeResult result) {
/*  27 */     this.template = template;
/*  28 */     this.base = base;
/*  29 */     this.addition = addition;
/*  30 */     this.result = result;
/*     */   } final Optional<Ingredient> addition; final TransmuteRecipeResult result; @Nullable
/*     */   private IngredientPlacement ingredientPlacement;
/*     */   public ItemStack craft(SmithingRecipeInput smithingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/*  34 */     return this.result.apply(smithingRecipeInput.base());
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Ingredient> template() {
/*  39 */     return this.template;
/*     */   }
/*     */ 
/*     */   
/*     */   public Ingredient base() {
/*  44 */     return this.base;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Ingredient> addition() {
/*  49 */     return this.addition;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeSerializer<SmithingTransformRecipe> getSerializer() {
/*  54 */     return RecipeSerializer.SMITHING_TRANSFORM;
/*     */   }
/*     */ 
/*     */   
/*     */   public IngredientPlacement getIngredientPlacement() {
/*  59 */     if (this.ingredientPlacement == null) {
/*  60 */       this.ingredientPlacement = IngredientPlacement.forMultipleSlots(List.of(this.template, Optional.of(this.base), this.addition));
/*     */     }
/*     */     
/*  63 */     return this.ingredientPlacement;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<RecipeDisplay> getDisplays() {
/*  68 */     return (List)List.of(new SmithingRecipeDisplay(
/*     */           
/*  70 */           Ingredient.toDisplay(this.template), this.base
/*  71 */           .toDisplay(), 
/*  72 */           Ingredient.toDisplay(this.addition), this.result
/*  73 */           .createSlotDisplay(), (SlotDisplay)new SlotDisplay.ItemSlotDisplay(Items.SMITHING_TABLE)));
/*     */   }
/*     */   
/*     */   public static class Serializer implements RecipeSerializer<SmithingTransformRecipe> {
/*     */     private static final MapCodec<SmithingTransformRecipe> CODEC;
/*     */     public static final PacketCodec<RegistryByteBuf, SmithingTransformRecipe> PACKET_CODEC;
/*     */     
/*     */     static {
/*  81 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Ingredient.CODEC.optionalFieldOf("template").forGetter(()), (App)Ingredient.CODEC.fieldOf("base").forGetter(()), (App)Ingredient.CODEC.optionalFieldOf("addition").forGetter(()), (App)TransmuteRecipeResult.CODEC.fieldOf("result").forGetter(())).apply((Applicative)instance, SmithingTransformRecipe::new)); PACKET_CODEC = PacketCodec.tuple(Ingredient.OPTIONAL_PACKET_CODEC, recipe -> recipe.template, Ingredient.PACKET_CODEC, recipe -> recipe.base, Ingredient.OPTIONAL_PACKET_CODEC, recipe -> recipe.addition, TransmuteRecipeResult.PACKET_CODEC, recipe -> recipe.result, SmithingTransformRecipe::new);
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
/*     */     public MapCodec<SmithingTransformRecipe> codec() {
/* 103 */       return CODEC;
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketCodec<RegistryByteBuf, SmithingTransformRecipe> packetCodec() {
/* 108 */       return PACKET_CODEC;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\SmithingTransformRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */