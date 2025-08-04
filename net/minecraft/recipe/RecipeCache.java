/*    */ package net.minecraft.recipe;
/*    */ import java.lang.ref.WeakReference;
/*    */ import java.util.Arrays;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.collection.DefaultedList;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class RecipeCache {
/*    */   private final CachedRecipe[] cache;
/*    */   private WeakReference<ServerRecipeManager> recipeManagerRef;
/*    */   
/*    */   public RecipeCache(int size) {
/* 17 */     this.recipeManagerRef = new WeakReference<>(null); this.cache = new CachedRecipe[size];
/*    */   }
/*    */   
/*    */   public Optional<RecipeEntry<CraftingRecipe>> getRecipe(ServerWorld world, CraftingRecipeInput input) {
/* 21 */     if (input.isEmpty()) {
/* 22 */       return Optional.empty();
/*    */     }
/* 24 */     validateRecipeManager(world);
/*    */     
/* 26 */     for (int i = 0; i < this.cache.length; i++) {
/* 27 */       CachedRecipe cachedRecipe = this.cache[i];
/* 28 */       if (cachedRecipe != null && cachedRecipe.matches(input)) {
/* 29 */         sendToFront(i);
/* 30 */         return Optional.ofNullable(cachedRecipe.value());
/*    */       } 
/*    */     } 
/*    */     
/* 34 */     return getAndCacheRecipe(input, world);
/*    */   }
/*    */ 
/*    */   
/*    */   private void validateRecipeManager(ServerWorld world) {
/* 39 */     ServerRecipeManager serverRecipeManager = world.getRecipeManager();
/* 40 */     if (serverRecipeManager != this.recipeManagerRef.get()) {
/* 41 */       this.recipeManagerRef = new WeakReference<>(serverRecipeManager);
/* 42 */       Arrays.fill((Object[])this.cache, (Object)null);
/*    */     } 
/*    */   }
/*    */   
/*    */   private Optional<RecipeEntry<CraftingRecipe>> getAndCacheRecipe(CraftingRecipeInput input, ServerWorld world) {
/* 47 */     Optional<RecipeEntry<CraftingRecipe>> optional = world.getRecipeManager().getFirstMatch(RecipeType.CRAFTING, input, (World)world);
/* 48 */     cache(input, optional.orElse(null));
/* 49 */     return optional;
/*    */   }
/*    */   
/*    */   private void sendToFront(int index) {
/* 53 */     if (index > 0) {
/* 54 */       CachedRecipe cachedRecipe = this.cache[index];
/* 55 */       System.arraycopy(this.cache, 0, this.cache, 1, index);
/* 56 */       this.cache[0] = cachedRecipe;
/*    */     } 
/*    */   }
/*    */   
/*    */   private void cache(CraftingRecipeInput input, @Nullable RecipeEntry<CraftingRecipe> recipe) {
/* 61 */     DefaultedList<ItemStack> defaultedList = DefaultedList.ofSize(input.size(), ItemStack.EMPTY);
/*    */     
/* 63 */     for (int i = 0; i < input.size(); i++) {
/* 64 */       defaultedList.set(i, input.getStackInSlot(i).copyWithCount(1));
/*    */     }
/*    */     
/* 67 */     System.arraycopy(this.cache, 0, this.cache, 1, this.cache.length - 1);
/* 68 */     this.cache[0] = new CachedRecipe(defaultedList, input.getWidth(), input.getHeight(), recipe);
/*    */   }
/*    */   private static final class CachedRecipe extends Record { private final DefaultedList<ItemStack> key; private final int width;
/*    */     
/*    */     public boolean matches(CraftingRecipeInput input) {
/* 73 */       if (this.width != input.getWidth() || this.height != input.getHeight())
/*    */       {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 82 */         return false; }  for (int i = 0; i < this.key.size(); i++) { if (!ItemStack.areItemsAndComponentsEqual((ItemStack)this.key.get(i), input.getStackInSlot(i))) return false;  }  return true;
/*    */     }
/*    */     
/*    */     private final int height;
/*    */     @Nullable
/*    */     private final RecipeEntry<CraftingRecipe> value;
/*    */     
/*    */     CachedRecipe(DefaultedList<ItemStack> defaultedList, int i, int j, @Nullable RecipeEntry<CraftingRecipe> recipeEntry) {
/*    */       this.key = defaultedList;
/*    */       this.width = i;
/*    */       this.height = j;
/*    */       this.value = recipeEntry;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/RecipeCache$CachedRecipe;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/RecipeCache$CachedRecipe;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/RecipeCache$CachedRecipe;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/recipe/RecipeCache$CachedRecipe;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/RecipeCache$CachedRecipe;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/recipe/RecipeCache$CachedRecipe;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public DefaultedList<ItemStack> key() {
/*    */       return this.key;
/*    */     }
/*    */     
/*    */     public int width() {
/*    */       return this.width;
/*    */     }
/*    */     
/*    */     public int height() {
/*    */       return this.height;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public RecipeEntry<CraftingRecipe> value() {
/*    */       return this.value;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */