/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.SortedMap;
/*     */ import java.util.TreeMap;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import net.fabricmc.fabric.api.recipe.v1.FabricServerRecipeManager;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.recipe.display.CuttingRecipeDisplay;
/*     */ import net.minecraft.recipe.display.RecipeDisplay;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.JsonDataLoader;
/*     */ import net.minecraft.resource.ResourceFinder;
/*     */ import net.minecraft.resource.ResourceManager;
/*     */ import net.minecraft.resource.SinglePreparationResourceReloader;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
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
/*     */ public class ServerRecipeManager
/*     */   extends SinglePreparationResourceReloader<PreparedRecipes>
/*     */   implements RecipeManager, FabricServerRecipeManager
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Map<RegistryKey<RecipePropertySet>, SoleIngredientGetter> SOLE_INGREDIENT_GETTERS;
/*     */   private static final ResourceFinder FINDER = ResourceFinder.json(RegistryKeys.RECIPE);
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   private PreparedRecipes preparedRecipes;
/*     */   private Map<RegistryKey<RecipePropertySet>, RecipePropertySet> propertySets;
/*     */   private CuttingRecipeDisplay.Grouping<StonecuttingRecipe> stonecutterRecipes;
/*     */   private List<ServerRecipe> recipes;
/*     */   private Map<RegistryKey<Recipe<?>>, List<ServerRecipe>> recipesByKey;
/*     */   
/*     */   public ServerRecipeManager(RegistryWrapper.WrapperLookup registries) {
/*  73 */     this.preparedRecipes = PreparedRecipes.EMPTY; this.propertySets = Map.of(); this.stonecutterRecipes = CuttingRecipeDisplay.Grouping.empty(); this.recipes = List.of(); this.recipesByKey = Map.of(); this.registries = registries;
/*     */   }
/*     */   
/*     */   protected PreparedRecipes prepare(ResourceManager resourceManager, Profiler profiler) {
/*  77 */     SortedMap<Identifier, Recipe<?>> sortedMap = new TreeMap<>();
/*  78 */     JsonDataLoader.load(resourceManager, FINDER, (DynamicOps)this.registries.getOps((DynamicOps)JsonOps.INSTANCE), Recipe.CODEC, sortedMap);
/*  79 */     List<RecipeEntry<?>> list = new ArrayList<>(sortedMap.size());
/*  80 */     sortedMap.forEach((id, recipe) -> {
/*     */           RegistryKey<Recipe<?>> registryKey = RegistryKey.of(RegistryKeys.RECIPE, id);
/*     */           RecipeEntry<?> recipeEntry = new RecipeEntry(registryKey, recipe);
/*     */           list.add(recipeEntry);
/*     */         });
/*  85 */     return PreparedRecipes.of(list);
/*     */   }
/*     */   
/*     */   protected void apply(PreparedRecipes preparedRecipes, ResourceManager resourceManager, Profiler profiler) {
/*  89 */     this.preparedRecipes = preparedRecipes;
/*  90 */     LOGGER.info("Loaded {} recipes", Integer.valueOf(preparedRecipes.recipes().size()));
/*     */   }
/*     */   
/*     */   public void initialize(FeatureSet features) {
/*  94 */     List<CuttingRecipeDisplay.GroupEntry<StonecuttingRecipe>> list = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     List<PropertySetBuilder> list2 = SOLE_INGREDIENT_GETTERS.entrySet().stream().map(entry -> new PropertySetBuilder((RegistryKey<RecipePropertySet>)entry.getKey(), (SoleIngredientGetter)entry.getValue())).toList();
/*     */ 
/*     */ 
/*     */     
/* 103 */     this.preparedRecipes.recipes().forEach(recipe -> {
/*     */           Recipe<?> recipe2 = recipe.value();
/*     */           
/*     */           if (!recipe2.isIgnoredInRecipeBook() && recipe2.getIngredientPlacement().hasNoPlacement()) {
/*     */             LOGGER.warn("Recipe {} can't be placed due to empty ingredients and will be ignored", recipe.id().getValue());
/*     */             
/*     */             return;
/*     */           } 
/*     */           
/*     */           list.forEach(());
/*     */           
/*     */           if (recipe2 instanceof StonecuttingRecipe) {
/*     */             StonecuttingRecipe stonecuttingRecipe = (StonecuttingRecipe)recipe2;
/*     */             
/*     */             RecipeEntry<Recipe<?>> recipeEntry = recipe;
/*     */             
/*     */             if (isEnabled(featureSet, stonecuttingRecipe.ingredient()) && stonecuttingRecipe.createResultDisplay().isEnabled(featureSet)) {
/*     */               list2.add(new CuttingRecipeDisplay.GroupEntry(stonecuttingRecipe.ingredient(), new CuttingRecipeDisplay(stonecuttingRecipe.createResultDisplay(), Optional.of(recipeEntry))));
/*     */             }
/*     */           } 
/*     */         });
/* 124 */     this.propertySets = (Map<RegistryKey<RecipePropertySet>, RecipePropertySet>)list2.stream().collect(Collectors.toUnmodifiableMap(builder -> builder.propertySetKey, builder -> builder.build(featureSet)));
/*     */     
/* 126 */     this.stonecutterRecipes = new CuttingRecipeDisplay.Grouping(list);
/* 127 */     this.recipes = collectServerRecipes(this.preparedRecipes.recipes(), features);
/*     */ 
/*     */     
/* 130 */     this.recipesByKey = (Map<RegistryKey<Recipe<?>>, List<ServerRecipe>>)this.recipes.stream().collect(Collectors.groupingBy(recipe -> recipe.parent.id(), java.util.IdentityHashMap::new, Collectors.toList()));
/*     */   }
/*     */   
/*     */   static List<Ingredient> filterIngredients(FeatureSet features, List<Ingredient> ingredients) {
/* 134 */     ingredients.removeIf(ingredient -> !isEnabled(featureSet, ingredient));
/* 135 */     return ingredients;
/*     */   }
/*     */   
/*     */   private static boolean isEnabled(FeatureSet features, Ingredient ingredient) {
/* 139 */     return ingredient.getMatchingItems().allMatch(entry -> ((Item)entry.value()).isEnabled(featureSet));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <I extends RecipeInput, T extends Recipe<I>> Optional<RecipeEntry<T>> getFirstMatch(RecipeType<T> type, I input, World world, @Nullable RegistryKey<Recipe<?>> recipe) {
/* 145 */     RecipeEntry<T> recipeEntry = (recipe != null) ? (RecipeEntry)get(type, recipe) : null;
/* 146 */     return getFirstMatch(type, input, world, recipeEntry);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <I extends RecipeInput, T extends Recipe<I>> Optional<RecipeEntry<T>> getFirstMatch(RecipeType<T> type, I input, World world, @Nullable RecipeEntry<T> recipe) {
/* 152 */     return (recipe != null && recipe.value().matches(input, world)) ? Optional.of(recipe) : getFirstMatch(type, input, world);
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
/*     */   public <I extends RecipeInput, T extends Recipe<I>> Optional<RecipeEntry<T>> getFirstMatch(RecipeType<T> type, I input, World world) {
/* 167 */     return this.preparedRecipes.<I, T>find(type, input, world).findFirst();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<RecipeEntry<?>> get(RegistryKey<Recipe<?>> key) {
/* 174 */     return Optional.ofNullable(this.preparedRecipes.get(key));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private <T extends Recipe<?>> RecipeEntry<T> get(RecipeType<T> type, RegistryKey<Recipe<?>> key) {
/* 184 */     RecipeEntry<?> recipeEntry = this.preparedRecipes.get(key);
/* 185 */     return (RecipeEntry)((recipeEntry != null && recipeEntry.value().getType().equals(type)) ? recipeEntry : null);
/*     */   }
/*     */   
/*     */   public Map<RegistryKey<RecipePropertySet>, RecipePropertySet> getPropertySets() {
/* 189 */     return this.propertySets;
/*     */   }
/*     */   
/*     */   public CuttingRecipeDisplay.Grouping<StonecuttingRecipe> getStonecutterRecipeForSync() {
/* 193 */     return this.stonecutterRecipes;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipePropertySet getPropertySet(RegistryKey<RecipePropertySet> key) {
/* 198 */     return this.propertySets.getOrDefault(key, RecipePropertySet.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   public CuttingRecipeDisplay.Grouping<StonecuttingRecipe> getStonecutterRecipes() {
/* 203 */     return this.stonecutterRecipes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<RecipeEntry<?>> values() {
/* 213 */     return this.preparedRecipes.recipes();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ServerRecipe get(NetworkRecipeId id) {
/* 218 */     int i = id.index();
/* 219 */     return (i >= 0 && i < this.recipes.size()) ? this.recipes.get(i) : null;
/*     */   }
/*     */   
/*     */   public void forEachRecipeDisplay(RegistryKey<Recipe<?>> key, Consumer<RecipeDisplayEntry> action) {
/* 223 */     List<ServerRecipe> list = this.recipesByKey.get(key);
/* 224 */     if (list != null) {
/* 225 */       list.forEach(recipe -> consumer.accept(recipe.display));
/*     */     }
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
/*     */   @VisibleForTesting
/*     */   protected static RecipeEntry<?> deserialize(RegistryKey<Recipe<?>> key, JsonObject json, RegistryWrapper.WrapperLookup registries) {
/* 242 */     Recipe<?> recipe = (Recipe)Recipe.CODEC.parse((DynamicOps)registries.getOps((DynamicOps)JsonOps.INSTANCE), json).getOrThrow(com.google.gson.JsonParseException::new);
/* 243 */     return new RecipeEntry(key, recipe);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <I extends RecipeInput, T extends Recipe<I>> MatchGetter<I, T> createCachedMatchGetter(RecipeType<T> type) {
/* 251 */     return new MatchGetter<I, T>(type)
/*     */       {
/*     */         @Nullable
/*     */         private RegistryKey<Recipe<?>> id;
/*     */         
/*     */         public Optional<RecipeEntry<T>> getFirstMatch(I input, ServerWorld world) {
/* 257 */           ServerRecipeManager serverRecipeManager = world.getRecipeManager();
/* 258 */           Optional<RecipeEntry<T>> optional = (Optional)serverRecipeManager.getFirstMatch(this.field_38220, (RecipeInput)input, (World)world, this.id);
/* 259 */           if (optional.isPresent()) {
/* 260 */             RecipeEntry<T> recipeEntry = optional.get();
/* 261 */             this.id = recipeEntry.id();
/* 262 */             return Optional.of(recipeEntry);
/*     */           } 
/* 264 */           return Optional.empty();
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<ServerRecipe> collectServerRecipes(Iterable<RecipeEntry<?>> recipes, FeatureSet enabledFeatures) {
/* 275 */     List<ServerRecipe> list = new ArrayList<>();
/* 276 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/*     */     
/* 278 */     for (RecipeEntry<?> recipeEntry : recipes) {
/* 279 */       OptionalInt optionalInt; Optional<List<Ingredient>> optional; Recipe<?> recipe = (Recipe<?>)recipeEntry.value();
/*     */       
/* 281 */       if (recipe.getGroup().isEmpty()) {
/* 282 */         optionalInt = OptionalInt.empty();
/*     */       } else {
/* 284 */         optionalInt = OptionalInt.of(object2IntOpenHashMap.computeIfAbsent(recipe.getGroup(), group -> object2IntMap.size()));
/*     */       } 
/*     */ 
/*     */       
/* 288 */       if (recipe.isIgnoredInRecipeBook()) {
/* 289 */         optional = Optional.empty();
/*     */       } else {
/* 291 */         optional = Optional.of(recipe.getIngredientPlacement().getIngredients());
/*     */       } 
/*     */       
/* 294 */       for (RecipeDisplay recipeDisplay : recipe.getDisplays()) {
/* 295 */         if (!recipeDisplay.isEnabled(enabledFeatures))
/* 296 */           continue;  int i = list.size();
/* 297 */         NetworkRecipeId networkRecipeId = new NetworkRecipeId(i);
/* 298 */         RecipeDisplayEntry recipeDisplayEntry = new RecipeDisplayEntry(networkRecipeId, recipeDisplay, optionalInt, recipe.getRecipeBookCategory(), optional);
/* 299 */         list.add(new ServerRecipe(recipeDisplayEntry, recipeEntry));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 304 */     return list;
/*     */   }
/*     */   public static final class ServerRecipe extends Record {
/*     */     final RecipeDisplayEntry display;
/*     */     final RecipeEntry<?> parent; public ServerRecipe(RecipeDisplayEntry recipeDisplayEntry, RecipeEntry<?> recipeEntry) { this.display = recipeDisplayEntry; this.parent = recipeEntry; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;
/* 308 */       //   0	8	1	object	Ljava/lang/Object; } public RecipeDisplayEntry display() { return this.display; } public RecipeEntry<?> parent() { return this.parent; } } private static SoleIngredientGetter cookingIngredientGetter(RecipeType<? extends SingleStackRecipe> expectedType) { return recipe -> { SingleStackRecipe singleStackRecipe = (SingleStackRecipe)recipe; return (recipe.getType() == recipeType && recipe instanceof SingleStackRecipe) ? Optional.<Ingredient>of(singleStackRecipe.ingredient()) : Optional.empty();
/*     */       }; }
/*     */    static {
/*     */     SOLE_INGREDIENT_GETTERS = Map.of(RecipePropertySet.SMITHING_ADDITION, recipe -> {
/*     */           SmithingRecipe smithingRecipe = (SmithingRecipe)recipe;
/*     */           return (SoleIngredientGetter)((recipe instanceof SmithingRecipe) ? smithingRecipe.addition() : Optional.empty());
/*     */         }RecipePropertySet.SMITHING_BASE, recipe -> {
/*     */           SmithingRecipe smithingRecipe = (SmithingRecipe)recipe;
/*     */           return (SoleIngredientGetter)((recipe instanceof SmithingRecipe) ? Optional.<Ingredient>of(smithingRecipe.base()) : Optional.empty());
/*     */         }RecipePropertySet.SMITHING_TEMPLATE, recipe -> {
/*     */           SmithingRecipe smithingRecipe = (SmithingRecipe)recipe;
/*     */           return (SoleIngredientGetter)((recipe instanceof SmithingRecipe) ? smithingRecipe.template() : Optional.empty());
/*     */         }RecipePropertySet.FURNACE_INPUT, cookingIngredientGetter((RecipeType)RecipeType.SMELTING), RecipePropertySet.BLAST_FURNACE_INPUT, cookingIngredientGetter((RecipeType)RecipeType.BLASTING), RecipePropertySet.SMOKER_INPUT, cookingIngredientGetter((RecipeType)RecipeType.SMOKING), RecipePropertySet.CAMPFIRE_INPUT, cookingIngredientGetter((RecipeType)RecipeType.CAMPFIRE_COOKING));
/*     */   } @FunctionalInterface
/*     */   public static interface SoleIngredientGetter { Optional<Ingredient> apply(Recipe<?> param1Recipe); } public static class PropertySetBuilder implements Consumer<Recipe<?>> { final RegistryKey<RecipePropertySet> propertySetKey; private final ServerRecipeManager.SoleIngredientGetter ingredientGetter; private final List<Ingredient> ingredients; protected PropertySetBuilder(RegistryKey<RecipePropertySet> propertySetKey, ServerRecipeManager.SoleIngredientGetter ingredientGetter) {
/* 323 */       this.ingredients = new ArrayList<>(); this.propertySetKey = propertySetKey;
/* 324 */       this.ingredientGetter = ingredientGetter;
/*     */     }
/*     */     
/*     */     public void accept(Recipe<?> recipe) {
/* 328 */       Objects.requireNonNull(this.ingredients); this.ingredientGetter.apply(recipe).ifPresent(this.ingredients::add);
/*     */     }
/*     */     
/*     */     public RecipePropertySet build(FeatureSet enabledFeatures) {
/* 332 */       return RecipePropertySet.of(ServerRecipeManager.filterIngredients(enabledFeatures, this.ingredients));
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface MatchGetter<I extends RecipeInput, T extends Recipe<I>> {
/*     */     Optional<RecipeEntry<T>> getFirstMatch(I param1I, ServerWorld param1ServerWorld);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\ServerRecipeManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */