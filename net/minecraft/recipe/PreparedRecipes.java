/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.google.common.collect.ImmutableMultimap;
/*    */ import com.google.common.collect.Multimap;
/*    */ import java.util.Collection;
/*    */ import java.util.Map;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PreparedRecipes
/*    */ {
/*    */   public static final PreparedRecipes EMPTY = new PreparedRecipes((Multimap<RecipeType<?>, RecipeEntry<?>>)ImmutableMultimap.of(), Map.of());
/*    */   private final Multimap<RecipeType<?>, RecipeEntry<?>> byType;
/*    */   private final Map<RegistryKey<Recipe<?>>, RecipeEntry<?>> byKey;
/*    */   
/*    */   private PreparedRecipes(Multimap<RecipeType<?>, RecipeEntry<?>> byType, Map<RegistryKey<Recipe<?>>, RecipeEntry<?>> byKey) {
/* 21 */     this.byType = byType;
/* 22 */     this.byKey = byKey;
/*    */   }
/*    */   
/*    */   public static PreparedRecipes of(Iterable<RecipeEntry<?>> recipes) {
/* 26 */     ImmutableMultimap.Builder<RecipeType<?>, RecipeEntry<?>> builder = ImmutableMultimap.builder();
/* 27 */     ImmutableMap.Builder<RegistryKey<Recipe<?>>, RecipeEntry<?>> builder2 = ImmutableMap.builder();
/*    */     
/* 29 */     for (RecipeEntry<?> recipeEntry : recipes) {
/* 30 */       builder.put(recipeEntry.value().getType(), recipeEntry);
/* 31 */       builder2.put(recipeEntry.id(), recipeEntry);
/*    */     } 
/*    */     
/* 34 */     return new PreparedRecipes((Multimap<RecipeType<?>, RecipeEntry<?>>)builder.build(), (Map<RegistryKey<Recipe<?>>, RecipeEntry<?>>)builder2.build());
/*    */   }
/*    */   
/*    */   public <I extends RecipeInput, T extends Recipe<I>> Collection<RecipeEntry<T>> getAll(RecipeType<T> type) {
/* 38 */     return this.byType.get(type);
/*    */   }
/*    */   
/*    */   public Collection<RecipeEntry<?>> recipes() {
/* 42 */     return this.byKey.values();
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public RecipeEntry<?> get(RegistryKey<Recipe<?>> key) {
/* 47 */     return this.byKey.get(key);
/*    */   }
/*    */   
/*    */   public <I extends RecipeInput, T extends Recipe<I>> Stream<RecipeEntry<T>> find(RecipeType<T> type, I input, World world) {
/* 51 */     return input.isEmpty() ? Stream.empty() : getAll(type).stream().filter(entry -> entry.value().matches(recipeInput, world));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\PreparedRecipes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */