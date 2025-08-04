/*    */ package net.minecraft.recipe;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ 
/*    */ public abstract class SpecialCraftingRecipe implements CraftingRecipe {
/*    */   public SpecialCraftingRecipe(CraftingRecipeCategory category) {
/* 13 */     this.category = category;
/*    */   }
/*    */   private final CraftingRecipeCategory category;
/*    */   
/*    */   public boolean isIgnoredInRecipeBook() {
/* 18 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public CraftingRecipeCategory getCategory() {
/* 23 */     return this.category;
/*    */   }
/*    */ 
/*    */   
/*    */   public IngredientPlacement getIngredientPlacement() {
/* 28 */     return IngredientPlacement.NONE;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract RecipeSerializer<? extends SpecialCraftingRecipe> getSerializer();
/*    */ 
/*    */ 
/*    */   
/*    */   public static class SpecialRecipeSerializer<T extends CraftingRecipe>
/*    */     implements RecipeSerializer<T>
/*    */   {
/*    */     private final MapCodec<T> codec;
/*    */ 
/*    */     
/*    */     private final PacketCodec<RegistryByteBuf, T> packetCodec;
/*    */ 
/*    */ 
/*    */     
/*    */     public SpecialRecipeSerializer(Factory<T> factory) {
/* 49 */       this.codec = RecordCodecBuilder.mapCodec(instance -> {
/*    */             Objects.requireNonNull(factory); return instance.group((App)CraftingRecipeCategory.CODEC.fieldOf("category").orElse(CraftingRecipeCategory.MISC).forGetter(CraftingRecipe::getCategory)).apply((Applicative)instance, factory::create);
/*    */           });
/* 52 */       Objects.requireNonNull(factory); this.packetCodec = PacketCodec.tuple(CraftingRecipeCategory.PACKET_CODEC, CraftingRecipe::getCategory, factory::create);
/*    */     }
/*    */ 
/*    */     
/*    */     public MapCodec<T> codec() {
/* 57 */       return this.codec;
/*    */     }
/*    */ 
/*    */     
/*    */     public PacketCodec<RegistryByteBuf, T> packetCodec() {
/* 62 */       return this.packetCodec;
/*    */     }
/*    */     
/*    */     @FunctionalInterface
/*    */     public static interface Factory<T extends CraftingRecipe> {
/*    */       T create(CraftingRecipeCategory param2CraftingRecipeCategory);
/*    */     }
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Factory<T extends CraftingRecipe> {
/*    */     T create(CraftingRecipeCategory param1CraftingRecipeCategory);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\SpecialCraftingRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */