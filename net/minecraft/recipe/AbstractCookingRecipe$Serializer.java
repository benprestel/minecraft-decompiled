/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.recipe.book.CookingRecipeCategory;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Serializer<T extends AbstractCookingRecipe>
/*     */   implements RecipeSerializer<T>
/*     */ {
/*     */   private final MapCodec<T> codec;
/*     */   private final PacketCodec<RegistryByteBuf, T> packetCodec;
/*     */   
/*     */   public Serializer(AbstractCookingRecipe.RecipeFactory<T> factory, int defaultCookingTime) {
/*  74 */     this.codec = RecordCodecBuilder.mapCodec(instance -> {
/*     */           Objects.requireNonNull(recipeFactory);
/*     */ 
/*     */ 
/*     */           
/*     */           return instance.group((App)Codec.STRING.optionalFieldOf("group", "").forGetter(SingleStackRecipe::getGroup), (App)CookingRecipeCategory.CODEC.fieldOf("category").orElse(CookingRecipeCategory.MISC).forGetter(AbstractCookingRecipe::getCategory), (App)Ingredient.CODEC.fieldOf("ingredient").forGetter(SingleStackRecipe::ingredient), (App)ItemStack.VALIDATED_UNCOUNTED_CODEC.fieldOf("result").forGetter(SingleStackRecipe::result), (App)Codec.FLOAT.fieldOf("experience").orElse(Float.valueOf(0.0F)).forGetter(AbstractCookingRecipe::getExperience), (App)Codec.INT.fieldOf("cookingtime").orElse(Integer.valueOf(i)).forGetter(AbstractCookingRecipe::getCookingTime)).apply((Applicative)instance, recipeFactory::create);
/*     */         });
/*     */ 
/*     */ 
/*     */     
/*  84 */     Objects.requireNonNull(factory); this.packetCodec = PacketCodec.tuple(PacketCodecs.STRING, SingleStackRecipe::getGroup, CookingRecipeCategory.PACKET_CODEC, AbstractCookingRecipe::getCategory, Ingredient.PACKET_CODEC, SingleStackRecipe::ingredient, ItemStack.PACKET_CODEC, SingleStackRecipe::result, PacketCodecs.FLOAT, AbstractCookingRecipe::getExperience, PacketCodecs.INTEGER, AbstractCookingRecipe::getCookingTime, factory::create);
/*     */   }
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
/*     */   public MapCodec<T> codec() {
/* 103 */     return this.codec;
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketCodec<RegistryByteBuf, T> packetCodec() {
/* 108 */     return this.packetCodec;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\AbstractCookingRecipe$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */