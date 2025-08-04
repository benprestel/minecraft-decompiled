/*     */ package net.minecraft.block.entity;
/*     */ import java.util.Arrays;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.CampfireBlock;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ContainerComponent;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.recipe.CampfireCookingRecipe;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.ServerRecipeManager;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.recipe.input.SingleStackRecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Clearable;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class CampfireBlockEntity extends BlockEntity implements Clearable {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int field_31330 = 2;
/*     */   private static final int field_31331 = 4;
/*     */   private final DefaultedList<ItemStack> itemsBeingCooked;
/*     */   private final int[] cookingTimes;
/*     */   private final int[] cookingTotalTimes;
/*     */   
/*     */   public CampfireBlockEntity(BlockPos pos, BlockState state) {
/*  51 */     super(BlockEntityType.CAMPFIRE, pos, state); this.itemsBeingCooked = DefaultedList.ofSize(4, ItemStack.EMPTY); this.cookingTimes = new int[4]; this.cookingTotalTimes = new int[4];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void litServerTick(ServerWorld world, BlockPos pos, BlockState state, CampfireBlockEntity blockEntity, ServerRecipeManager.MatchGetter<SingleStackRecipeInput, CampfireCookingRecipe> recipeMatchGetter) {
/*  61 */     boolean bl = false;
/*     */     
/*  63 */     for (int i = 0; i < blockEntity.itemsBeingCooked.size(); i++) {
/*  64 */       ItemStack itemStack = (ItemStack)blockEntity.itemsBeingCooked.get(i);
/*  65 */       if (!itemStack.isEmpty()) {
/*  66 */         bl = true;
/*  67 */         blockEntity.cookingTimes[i] = blockEntity.cookingTimes[i] + 1;
/*  68 */         if (blockEntity.cookingTimes[i] >= blockEntity.cookingTotalTimes[i]) {
/*  69 */           SingleStackRecipeInput singleStackRecipeInput = new SingleStackRecipeInput(itemStack);
/*     */           
/*  71 */           ItemStack itemStack2 = recipeMatchGetter.getFirstMatch((RecipeInput)singleStackRecipeInput, world).map(recipe -> ((CampfireCookingRecipe)recipe.value()).craft(singleStackRecipeInput, (RegistryWrapper.WrapperLookup)serverWorld.getRegistryManager())).orElse(itemStack);
/*     */           
/*  73 */           if (itemStack2.isItemEnabled(world.getEnabledFeatures())) {
/*  74 */             ItemScatterer.spawn((World)world, pos.getX(), pos.getY(), pos.getZ(), itemStack2);
/*  75 */             blockEntity.itemsBeingCooked.set(i, ItemStack.EMPTY);
/*  76 */             world.updateListeners(pos, state, state, 3);
/*  77 */             world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(state));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  83 */     if (bl) {
/*  84 */       markDirty((World)world, pos, state);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void unlitServerTick(World world, BlockPos pos, BlockState state, CampfireBlockEntity campfire) {
/*  89 */     boolean bl = false;
/*     */     
/*  91 */     for (int i = 0; i < campfire.itemsBeingCooked.size(); i++) {
/*  92 */       if (campfire.cookingTimes[i] > 0) {
/*  93 */         bl = true;
/*  94 */         campfire.cookingTimes[i] = MathHelper.clamp(campfire.cookingTimes[i] - 2, 0, campfire.cookingTotalTimes[i]);
/*     */       } 
/*     */     } 
/*     */     
/*  98 */     if (bl) {
/*  99 */       markDirty(world, pos, state);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void clientTick(World world, BlockPos pos, BlockState state, CampfireBlockEntity campfire) {
/* 104 */     Random random = world.random;
/* 105 */     if (random.nextFloat() < 0.11F) {
/* 106 */       for (int k = 0; k < random.nextInt(2) + 2; k++) {
/* 107 */         CampfireBlock.spawnSmokeParticle(world, pos, ((Boolean)state.get((Property)CampfireBlock.SIGNAL_FIRE)).booleanValue(), false);
/*     */       }
/*     */     }
/*     */     
/* 111 */     int i = ((Direction)state.get((Property)CampfireBlock.FACING)).getHorizontalQuarterTurns();
/*     */     
/* 113 */     for (int j = 0; j < campfire.itemsBeingCooked.size(); j++) {
/* 114 */       if (!((ItemStack)campfire.itemsBeingCooked.get(j)).isEmpty() && random.nextFloat() < 0.2F) {
/* 115 */         Direction direction = Direction.fromHorizontalQuarterTurns(Math.floorMod(j + i, 4));
/* 116 */         float f = 0.3125F;
/* 117 */         double d = pos.getX() + 0.5D - (direction.getOffsetX() * 0.3125F) + (direction.rotateYClockwise().getOffsetX() * 0.3125F);
/* 118 */         double e = pos.getY() + 0.5D;
/* 119 */         double g = pos.getZ() + 0.5D - (direction.getOffsetZ() * 0.3125F) + (direction.rotateYClockwise().getOffsetZ() * 0.3125F);
/*     */         
/* 121 */         for (int k = 0; k < 4; k++) {
/* 122 */           world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d, e, g, 0.0D, 5.0E-4D, 0.0D);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public DefaultedList<ItemStack> getItemsBeingCooked() {
/* 129 */     return this.itemsBeingCooked;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 134 */     super.readData(view);
/* 135 */     this.itemsBeingCooked.clear();
/* 136 */     Inventories.readData(view, this.itemsBeingCooked);
/* 137 */     view.getOptionalIntArray("CookingTimes").ifPresentOrElse(is -> System.arraycopy(is, 0, this.cookingTimes, 0, Math.min(this.cookingTotalTimes.length, is.length)), () -> Arrays.fill(this.cookingTimes, 0));
/*     */ 
/*     */ 
/*     */     
/* 141 */     view.getOptionalIntArray("CookingTotalTimes").ifPresentOrElse(is -> System.arraycopy(is, 0, this.cookingTotalTimes, 0, Math.min(this.cookingTotalTimes.length, is.length)), () -> Arrays.fill(this.cookingTotalTimes, 0));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 149 */     super.writeData(view);
/* 150 */     Inventories.writeData(view, this.itemsBeingCooked, true);
/* 151 */     view.putIntArray("CookingTimes", this.cookingTimes);
/* 152 */     view.putIntArray("CookingTotalTimes", this.cookingTotalTimes);
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 156 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 162 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(getReporterContext(), LOGGER); 
/* 163 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, registries);
/* 164 */       Inventories.writeData((WriteView)nbtWriteView, this.itemsBeingCooked, true);
/*     */ 
/*     */ 
/*     */       
/* 168 */       NbtCompound nbtCompound = nbtWriteView.getNbt(); logging.close(); return nbtCompound; }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 172 */      } public boolean addItem(ServerWorld world, @Nullable LivingEntity entity, ItemStack stack) { for (int i = 0; i < this.itemsBeingCooked.size(); i++) {
/* 173 */       ItemStack itemStack = (ItemStack)this.itemsBeingCooked.get(i);
/* 174 */       if (itemStack.isEmpty()) {
/* 175 */         Optional<RecipeEntry<CampfireCookingRecipe>> optional = world.getRecipeManager().getFirstMatch(RecipeType.CAMPFIRE_COOKING, (RecipeInput)new SingleStackRecipeInput(stack), (World)world);
/*     */         
/* 177 */         if (optional.isEmpty()) {
/* 178 */           return false;
/*     */         }
/*     */         
/* 181 */         this.cookingTotalTimes[i] = ((CampfireCookingRecipe)((RecipeEntry)optional.get()).value()).getCookingTime();
/* 182 */         this.cookingTimes[i] = 0;
/* 183 */         this.itemsBeingCooked.set(i, stack.splitUnlessCreative(1, entity));
/* 184 */         world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, getPos(), GameEvent.Emitter.of((Entity)entity, getCachedState()));
/* 185 */         updateListeners();
/* 186 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 190 */     return false; }
/*     */ 
/*     */   
/*     */   private void updateListeners() {
/* 194 */     markDirty();
/* 195 */     getWorld().updateListeners(getPos(), getCachedState(), getCachedState(), 3);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 200 */     this.itemsBeingCooked.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {
/* 205 */     if (this.world != null) {
/* 206 */       ItemScatterer.spawn(this.world, pos, getItemsBeingCooked());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/* 212 */     super.readComponents(components);
/* 213 */     ((ContainerComponent)components.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)).copyTo(getItemsBeingCooked());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 218 */     super.addComponents(builder);
/* 219 */     builder.add(DataComponentTypes.CONTAINER, ContainerComponent.fromStacks((List)getItemsBeingCooked()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 224 */     view.remove("Items");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\CampfireBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */