/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.recipe.book.RecipeBookCategory;
/*     */ import net.minecraft.recipe.display.RecipeDisplay;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.world.World;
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
/*     */ public interface Recipe<T extends net.minecraft.recipe.input.RecipeInput>
/*     */ {
/*     */   public static final Codec<Recipe<?>> CODEC = Registries.RECIPE_SERIALIZER.getCodec().dispatch(Recipe::getSerializer, RecipeSerializer::codec);
/*     */   public static final Codec<RegistryKey<Recipe<?>>> KEY_CODEC = RegistryKey.createCodec(RegistryKeys.RECIPE);
/*     */   public static final PacketCodec<RegistryByteBuf, Recipe<?>> PACKET_CODEC = PacketCodecs.registryValue(RegistryKeys.RECIPE_SERIALIZER).dispatch(Recipe::getSerializer, RecipeSerializer::packetCodec);
/*     */   
/*     */   boolean matches(T paramT, World paramWorld);
/*     */   
/*     */   ItemStack craft(T paramT, RegistryWrapper.WrapperLookup paramWrapperLookup);
/*     */   
/*     */   default boolean isIgnoredInRecipeBook() {
/*  72 */     return false;
/*     */   }
/*     */   
/*     */   default boolean showNotification() {
/*  76 */     return true;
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
/*     */   default String getGroup() {
/*  89 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   RecipeSerializer<? extends Recipe<T>> getSerializer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   RecipeType<? extends Recipe<T>> getType();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   IngredientPlacement getIngredientPlacement();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default List<RecipeDisplay> getDisplays() {
/* 114 */     return List.of();
/*     */   }
/*     */   
/*     */   RecipeBookCategory getRecipeBookCategory();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\Recipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */