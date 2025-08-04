/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.AbstractFurnaceBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.SidedInventory;
/*     */ import net.minecraft.item.FuelRegistry;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.recipe.AbstractCookingRecipe;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.RecipeFinder;
/*     */ import net.minecraft.recipe.RecipeInputProvider;
/*     */ import net.minecraft.recipe.RecipeType;
/*     */ import net.minecraft.recipe.RecipeUnlocker;
/*     */ import net.minecraft.recipe.ServerRecipeManager;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.recipe.input.SingleStackRecipeInput;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.screen.PropertyDelegate;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public abstract class AbstractFurnaceBlockEntity
/*     */   extends LockableContainerBlockEntity
/*     */   implements SidedInventory, RecipeUnlocker, RecipeInputProvider
/*     */ {
/*     */   protected static final int INPUT_SLOT_INDEX = 0;
/*     */   protected static final int FUEL_SLOT_INDEX = 1;
/*     */   protected static final int OUTPUT_SLOT_INDEX = 2;
/*     */   public static final int BURN_TIME_PROPERTY_INDEX = 0;
/*     */   private static final int[] TOP_SLOTS = new int[] { 0 };
/*     */   private static final int[] BOTTOM_SLOTS = new int[] { 2, 1 };
/*     */   private static final int[] SIDE_SLOTS = new int[] { 1 };
/*     */   public static final int FUEL_TIME_PROPERTY_INDEX = 1;
/*     */   public static final int COOK_TIME_PROPERTY_INDEX = 2;
/*     */   public static final int COOK_TIME_TOTAL_PROPERTY_INDEX = 3;
/*     */   public static final int PROPERTY_COUNT = 4;
/*     */   public static final int DEFAULT_COOK_TIME = 200;
/*     */   public static final int field_31295 = 2;
/*     */   private static final Codec<Map<RegistryKey<Recipe<?>>, Integer>> CODEC = (Codec<Map<RegistryKey<Recipe<?>>, Integer>>)Codec.unboundedMap(Recipe.KEY_CODEC, (Codec)Codec.INT);
/*     */   private static final short DEFAULT_LIT_TIME_REMAINING = 0;
/*     */   private static final short DEFAULT_LIT_TOTAL_TIME = 0;
/*     */   private static final short DEFAULT_COOKING_TIME_SPENT = 0;
/*     */   private static final short DEFAULT_COOKING_TOTAL_TIME = 0;
/*     */   protected DefaultedList<ItemStack> inventory;
/*     */   int litTimeRemaining;
/*     */   int litTotalTime;
/*     */   int cookingTimeSpent;
/*     */   int cookingTotalTime;
/*     */   protected final PropertyDelegate propertyDelegate;
/*     */   private final Reference2IntOpenHashMap<RegistryKey<Recipe<?>>> recipesUsed;
/*     */   private final ServerRecipeManager.MatchGetter<SingleStackRecipeInput, ? extends AbstractCookingRecipe> matchGetter;
/*     */   
/*     */   protected AbstractFurnaceBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState state, RecipeType<? extends AbstractCookingRecipe> recipeType) {
/* 113 */     super(blockEntityType, pos, state); this.inventory = DefaultedList.ofSize(3, ItemStack.EMPTY); this.propertyDelegate = new PropertyDelegate(this) { public int get(int index) { switch (index) { case 0: return this.field_17375.litTimeRemaining;case 1: return this.field_17375.litTotalTime;case 2: return this.field_17375.cookingTimeSpent;case 3: return this.field_17375.cookingTotalTime; }  return 0; } public void set(int index, int value) { switch (index) { case 0: this.field_17375.litTimeRemaining = value; break;case 1: this.field_17375.litTotalTime = value; break;case 2: this.field_17375.cookingTimeSpent = value; break;case 3: this.field_17375.cookingTotalTime = value; break; }  } public int size() { return 4; } }; this.recipesUsed = new Reference2IntOpenHashMap();
/* 114 */     this.matchGetter = ServerRecipeManager.createCachedMatchGetter(recipeType);
/*     */   }
/*     */   
/*     */   private boolean isBurning() {
/* 118 */     return (this.litTimeRemaining > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 123 */     super.readData(view);
/* 124 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/* 125 */     Inventories.readData(view, this.inventory);
/* 126 */     this.cookingTimeSpent = view.getShort("cooking_time_spent", (short)0);
/* 127 */     this.cookingTotalTime = view.getShort("cooking_total_time", (short)0);
/* 128 */     this.litTimeRemaining = view.getShort("lit_time_remaining", (short)0);
/* 129 */     this.litTotalTime = view.getShort("lit_total_time", (short)0);
/* 130 */     this.recipesUsed.clear();
/* 131 */     this.recipesUsed.putAll(view.read("RecipesUsed", CODEC).orElse(Map.of()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 136 */     super.writeData(view);
/* 137 */     view.putShort("cooking_time_spent", (short)this.cookingTimeSpent);
/* 138 */     view.putShort("cooking_total_time", (short)this.cookingTotalTime);
/* 139 */     view.putShort("lit_time_remaining", (short)this.litTimeRemaining);
/* 140 */     view.putShort("lit_total_time", (short)this.litTotalTime);
/* 141 */     Inventories.writeData(view, this.inventory);
/* 142 */     view.put("RecipesUsed", CODEC, this.recipesUsed);
/*     */   }
/*     */   
/*     */   public static void tick(ServerWorld world, BlockPos pos, BlockState state, AbstractFurnaceBlockEntity blockEntity) {
/* 146 */     boolean bl = blockEntity.isBurning();
/* 147 */     boolean bl2 = false;
/* 148 */     if (blockEntity.isBurning()) {
/* 149 */       blockEntity.litTimeRemaining--;
/*     */     }
/*     */     
/* 152 */     ItemStack itemStack = (ItemStack)blockEntity.inventory.get(1);
/* 153 */     ItemStack itemStack2 = (ItemStack)blockEntity.inventory.get(0);
/* 154 */     boolean bl3 = !itemStack2.isEmpty();
/* 155 */     boolean bl4 = !itemStack.isEmpty();
/* 156 */     if (blockEntity.isBurning() || (bl4 && bl3)) {
/* 157 */       RecipeEntry<? extends AbstractCookingRecipe> recipeEntry; SingleStackRecipeInput singleStackRecipeInput = new SingleStackRecipeInput(itemStack2);
/*     */       
/* 159 */       if (bl3) {
/* 160 */         recipeEntry = blockEntity.matchGetter.getFirstMatch((RecipeInput)singleStackRecipeInput, world).orElse(null);
/*     */       } else {
/* 162 */         recipeEntry = null;
/*     */       } 
/*     */       
/* 165 */       int i = blockEntity.getMaxCountPerStack();
/* 166 */       if (!blockEntity.isBurning() && canAcceptRecipeOutput(world.getRegistryManager(), recipeEntry, singleStackRecipeInput, blockEntity.inventory, i)) {
/* 167 */         blockEntity.litTimeRemaining = blockEntity.getFuelTime(world.getFuelRegistry(), itemStack);
/* 168 */         blockEntity.litTotalTime = blockEntity.litTimeRemaining;
/* 169 */         if (blockEntity.isBurning()) {
/* 170 */           bl2 = true;
/* 171 */           if (bl4) {
/* 172 */             Item item = itemStack.getItem();
/* 173 */             itemStack.decrement(1);
/* 174 */             if (itemStack.isEmpty()) {
/* 175 */               blockEntity.inventory.set(1, item.getRecipeRemainder());
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 181 */       if (blockEntity.isBurning() && canAcceptRecipeOutput(world.getRegistryManager(), recipeEntry, singleStackRecipeInput, blockEntity.inventory, i)) {
/* 182 */         blockEntity.cookingTimeSpent++;
/* 183 */         if (blockEntity.cookingTimeSpent == blockEntity.cookingTotalTime) {
/* 184 */           blockEntity.cookingTimeSpent = 0;
/* 185 */           blockEntity.cookingTotalTime = getCookTime(world, blockEntity);
/* 186 */           if (craftRecipe(world.getRegistryManager(), recipeEntry, singleStackRecipeInput, blockEntity.inventory, i)) {
/* 187 */             blockEntity.setLastRecipe(recipeEntry);
/*     */           }
/*     */           
/* 190 */           bl2 = true;
/*     */         } 
/*     */       } else {
/* 193 */         blockEntity.cookingTimeSpent = 0;
/*     */       } 
/* 195 */     } else if (!blockEntity.isBurning() && blockEntity.cookingTimeSpent > 0) {
/* 196 */       blockEntity.cookingTimeSpent = MathHelper.clamp(blockEntity.cookingTimeSpent - 2, 0, blockEntity.cookingTotalTime);
/*     */     } 
/*     */     
/* 199 */     if (bl != blockEntity.isBurning()) {
/* 200 */       bl2 = true;
/* 201 */       state = (BlockState)state.with((Property)AbstractFurnaceBlock.LIT, Boolean.valueOf(blockEntity.isBurning()));
/* 202 */       world.setBlockState(pos, state, 3);
/*     */     } 
/*     */     
/* 205 */     if (bl2) {
/* 206 */       markDirty((World)world, pos, state);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean canAcceptRecipeOutput(DynamicRegistryManager dynamicRegistryManager, @Nullable RecipeEntry<? extends AbstractCookingRecipe> recipe, SingleStackRecipeInput input, DefaultedList<ItemStack> inventory, int maxCount) {
/* 217 */     if (((ItemStack)inventory.get(0)).isEmpty() || recipe == null)
/*     */     {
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
/* 232 */       return false;
/*     */     }
/*     */     ItemStack itemStack = ((AbstractCookingRecipe)recipe.value()).craft(input, (RegistryWrapper.WrapperLookup)dynamicRegistryManager);
/*     */     if (itemStack.isEmpty())
/*     */       return false; 
/*     */     ItemStack itemStack2 = (ItemStack)inventory.get(2);
/*     */     if (itemStack2.isEmpty())
/*     */       return true; 
/*     */     if (!ItemStack.areItemsAndComponentsEqual(itemStack2, itemStack))
/*     */       return false; 
/*     */     return (itemStack2.getCount() < maxCount && itemStack2.getCount() < itemStack2.getMaxCount()) ? true : ((itemStack2.getCount() < itemStack.getMaxCount()));
/* 243 */   } private static boolean craftRecipe(DynamicRegistryManager dynamicRegistryManager, @Nullable RecipeEntry<? extends AbstractCookingRecipe> recipe, SingleStackRecipeInput input, DefaultedList<ItemStack> inventory, int maxCount) { if (recipe == null || !canAcceptRecipeOutput(dynamicRegistryManager, recipe, input, inventory, maxCount))
/*     */     {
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
/* 260 */       return false; }  ItemStack itemStack = (ItemStack)inventory.get(0); ItemStack itemStack2 = ((AbstractCookingRecipe)recipe.value()).craft(input, (RegistryWrapper.WrapperLookup)dynamicRegistryManager); ItemStack itemStack3 = (ItemStack)inventory.get(2); if (itemStack3.isEmpty()) {
/*     */       inventory.set(2, itemStack2.copy());
/*     */     } else if (ItemStack.areItemsAndComponentsEqual(itemStack3, itemStack2)) {
/*     */       itemStack3.increment(1);
/*     */     }  if (itemStack.isOf(Blocks.WET_SPONGE.asItem()) && !((ItemStack)inventory.get(1)).isEmpty() && ((ItemStack)inventory.get(1)).isOf(Items.BUCKET))
/* 265 */       inventory.set(1, new ItemStack((ItemConvertible)Items.WATER_BUCKET));  itemStack.decrement(1); return true; } protected int getFuelTime(FuelRegistry fuelRegistry, ItemStack stack) { return fuelRegistry.getFuelTicks(stack); }
/*     */ 
/*     */   
/*     */   private static int getCookTime(ServerWorld world, AbstractFurnaceBlockEntity furnace) {
/* 269 */     SingleStackRecipeInput singleStackRecipeInput = new SingleStackRecipeInput(furnace.getStack(0));
/*     */ 
/*     */     
/* 272 */     return ((Integer)furnace.matchGetter.getFirstMatch((RecipeInput)singleStackRecipeInput, world).map(recipe -> Integer.valueOf(((AbstractCookingRecipe)recipe.value()).getCookingTime())).orElse(Integer.valueOf(200))).intValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getAvailableSlots(Direction side) {
/* 278 */     if (side == Direction.DOWN) {
/* 279 */       return BOTTOM_SLOTS;
/*     */     }
/* 281 */     return (side == Direction.UP) ? TOP_SLOTS : SIDE_SLOTS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
/* 287 */     return isValid(slot, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canExtract(int slot, ItemStack stack, Direction dir) {
/* 292 */     return (dir == Direction.DOWN && slot == 1) ? ((stack.isOf(Items.WATER_BUCKET) || stack.isOf(Items.BUCKET))) : true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 297 */     return this.inventory.size();
/*     */   }
/*     */ 
/*     */   
/*     */   protected DefaultedList<ItemStack> getHeldStacks() {
/* 302 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
/* 307 */     this.inventory = inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/* 312 */     ItemStack itemStack = (ItemStack)this.inventory.get(slot);
/* 313 */     boolean bl = (!stack.isEmpty() && ItemStack.areItemsAndComponentsEqual(itemStack, stack));
/* 314 */     this.inventory.set(slot, stack);
/* 315 */     stack.capCount(getMaxCount(stack));
/* 316 */     if (slot == 0 && !bl) { World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 317 */         this.cookingTotalTime = getCookTime(serverWorld, this);
/* 318 */         this.cookingTimeSpent = 0;
/* 319 */         markDirty(); }
/*     */        }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean isValid(int slot, ItemStack stack) {
/* 325 */     if (slot == 2)
/* 326 */       return false; 
/* 327 */     if (slot == 1) {
/*     */ 
/*     */       
/* 330 */       ItemStack itemStack = (ItemStack)this.inventory.get(1);
/* 331 */       return (this.world.getFuelRegistry().isFuel(stack) || (stack.isOf(Items.BUCKET) && !itemStack.isOf(Items.BUCKET)));
/*     */     } 
/*     */     return true;
/*     */   }
/*     */   
/*     */   public void setLastRecipe(@Nullable RecipeEntry<?> recipe) {
/* 337 */     if (recipe != null) {
/* 338 */       RegistryKey<Recipe<?>> registryKey = recipe.id();
/* 339 */       this.recipesUsed.addTo(registryKey, 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public RecipeEntry<?> getLastRecipe() {
/* 346 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void unlockLastRecipe(PlayerEntity player, List<ItemStack> ingredients) {}
/*     */ 
/*     */   
/*     */   public void dropExperienceForRecipesUsed(ServerPlayerEntity player) {
/* 354 */     List<RecipeEntry<?>> list = getRecipesUsedAndDropExperience(player.getWorld(), player.getPos());
/* 355 */     player.unlockRecipes(list);
/*     */     
/* 357 */     for (RecipeEntry<?> recipeEntry : list) {
/* 358 */       if (recipeEntry != null) {
/* 359 */         player.onRecipeCrafted(recipeEntry, (List)this.inventory);
/*     */       }
/*     */     } 
/*     */     
/* 363 */     this.recipesUsed.clear();
/*     */   }
/*     */   
/*     */   public List<RecipeEntry<?>> getRecipesUsedAndDropExperience(ServerWorld world, Vec3d pos) {
/* 367 */     List<RecipeEntry<?>> list = Lists.newArrayList();
/*     */     
/* 369 */     for (ObjectIterator<Reference2IntMap.Entry<RegistryKey<Recipe<?>>>> objectIterator = this.recipesUsed.reference2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Reference2IntMap.Entry<RegistryKey<Recipe<?>>> entry = objectIterator.next();
/* 370 */       world.getRecipeManager().get((RegistryKey)entry.getKey()).ifPresent(recipe -> {
/*     */             list.add(recipe);
/*     */             
/*     */             dropExperience(serverWorld, vec3d, entry.getIntValue(), ((AbstractCookingRecipe)recipe.value()).getExperience());
/*     */           }); }
/*     */     
/* 376 */     return list;
/*     */   }
/*     */   
/*     */   private static void dropExperience(ServerWorld world, Vec3d pos, int multiplier, float experience) {
/* 380 */     int i = MathHelper.floor(multiplier * experience);
/* 381 */     float f = MathHelper.fractionalPart(multiplier * experience);
/* 382 */     if (f != 0.0F && Math.random() < f) {
/* 383 */       i++;
/*     */     }
/*     */     
/* 386 */     ExperienceOrbEntity.spawn(world, pos, i);
/*     */   }
/*     */ 
/*     */   
/*     */   public void provideRecipeInputs(RecipeFinder finder) {
/* 391 */     for (ItemStack itemStack : this.inventory) {
/* 392 */       finder.addInput(itemStack);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {
/* 398 */     super.onBlockReplaced(pos, oldState);
/* 399 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 400 */       getRecipesUsedAndDropExperience(serverWorld, Vec3d.ofCenter((Vec3i)pos)); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\AbstractFurnaceBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */