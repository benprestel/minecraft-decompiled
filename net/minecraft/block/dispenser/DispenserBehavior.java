/*     */ package net.minecraft.block.dispenser;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.AbstractFireBlock;
/*     */ import net.minecraft.block.BeehiveBlock;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CampfireBlock;
/*     */ import net.minecraft.block.CandleBlock;
/*     */ import net.minecraft.block.CandleCakeBlock;
/*     */ import net.minecraft.block.CarvedPumpkinBlock;
/*     */ import net.minecraft.block.DispenserBlock;
/*     */ import net.minecraft.block.FluidDrainable;
/*     */ import net.minecraft.block.RespawnAnchorBlock;
/*     */ import net.minecraft.block.SkullBlock;
/*     */ import net.minecraft.block.WitherSkullBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.SkullBlockEntity;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.TntEntity;
/*     */ import net.minecraft.entity.decoration.ArmorStandEntity;
/*     */ import net.minecraft.entity.passive.AbstractDonkeyEntity;
/*     */ import net.minecraft.entity.passive.ArmadilloEntity;
/*     */ import net.minecraft.item.BoneMealItem;
/*     */ import net.minecraft.item.FluidModificationItem;
/*     */ import net.minecraft.item.HoneycombItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.SpawnEggItem;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.math.BlockPointer;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.RotationPropertyHelper;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public interface DispenserBehavior {
/*  65 */   public static final Logger LOGGER = LogUtils.getLogger(); public static final DispenserBehavior NOOP; static { NOOP = ((pointer, stack) -> stack); }
/*     */ 
/*     */ 
/*     */   
/*     */   static void registerDefaults() {
/*  70 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.ARROW);
/*  71 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.TIPPED_ARROW);
/*  72 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.SPECTRAL_ARROW);
/*  73 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.EGG);
/*  74 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.BLUE_EGG);
/*  75 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.BROWN_EGG);
/*  76 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.SNOWBALL);
/*  77 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.EXPERIENCE_BOTTLE);
/*  78 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.SPLASH_POTION);
/*  79 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.LINGERING_POTION);
/*  80 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.FIREWORK_ROCKET);
/*  81 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.FIRE_CHARGE);
/*  82 */     DispenserBlock.registerProjectileBehavior((ItemConvertible)Items.WIND_CHARGE);
/*  83 */     ItemDispenserBehavior itemDispenserBehavior = new ItemDispenserBehavior()
/*     */       {
/*     */         public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/*  86 */           Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/*  87 */           EntityType<?> entityType = ((SpawnEggItem)stack.getItem()).getEntityType((RegistryWrapper.WrapperLookup)pointer.world().getRegistryManager(), stack);
/*     */           
/*     */           try {
/*  90 */             entityType.spawnFromItemStack(pointer.world(), stack, null, pointer.pos().offset(direction), SpawnReason.DISPENSER, (direction != Direction.UP), false);
/*  91 */           } catch (Exception exception) {
/*  92 */             LOGGER.error("Error while dispensing spawn egg from dispenser at {}", pointer.pos(), exception);
/*  93 */             return ItemStack.EMPTY;
/*     */           } 
/*     */           
/*  96 */           stack.decrement(1);
/*  97 */           pointer.world().emitGameEvent(null, (RegistryEntry)GameEvent.ENTITY_PLACE, pointer.pos());
/*  98 */           return stack;
/*     */         }
/*     */       };
/*     */     
/* 102 */     for (SpawnEggItem spawnEggItem : SpawnEggItem.getAll()) {
/* 103 */       DispenserBlock.registerBehavior((ItemConvertible)spawnEggItem, itemDispenserBehavior);
/*     */     }
/*     */ 
/*     */     
/* 107 */     DispenserBlock.registerBehavior((ItemConvertible)Items.ARMOR_STAND, new ItemDispenserBehavior()
/*     */         {
/*     */           public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack)
/*     */           {
/* 111 */             Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 112 */             BlockPos blockPos = pointer.pos().offset(direction);
/* 113 */             ServerWorld serverWorld = pointer.world();
/*     */             
/* 115 */             Consumer<ArmorStandEntity> consumer = EntityType.copier(armorStand -> armorStand.setYaw(direction.getPositiveHorizontalDegrees()), (World)serverWorld, stack, null);
/*     */             
/* 117 */             ArmorStandEntity armorStandEntity = (ArmorStandEntity)EntityType.ARMOR_STAND.spawn(serverWorld, consumer, blockPos, SpawnReason.DISPENSER, false, false);
/* 118 */             if (armorStandEntity != null) {
/* 119 */               stack.decrement(1);
/*     */             }
/*     */             
/* 122 */             return stack;
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 127 */     DispenserBlock.registerBehavior((ItemConvertible)Items.CHEST, new FallibleItemDispenserBehavior()
/*     */         {
/*     */           public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack)
/*     */           {
/* 131 */             BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/*     */ 
/*     */             
/* 134 */             List<AbstractDonkeyEntity> list = pointer.world().getEntitiesByClass(AbstractDonkeyEntity.class, new Box(blockPos), donkey -> (donkey.isAlive() && !donkey.hasChest())); for (AbstractDonkeyEntity abstractDonkeyEntity : list) {
/* 135 */               if (abstractDonkeyEntity.isTame() && abstractDonkeyEntity.getStackReference(499).set(stack)) {
/* 136 */                 stack.decrement(1);
/* 137 */                 setSuccess(true);
/* 138 */                 return stack;
/*     */               } 
/*     */             } 
/*     */             
/* 142 */             return super.dispenseSilently(pointer, stack);
/*     */           }
/*     */         });
/*     */     
/* 146 */     DispenserBlock.registerBehavior((ItemConvertible)Items.OAK_BOAT, new BoatDispenserBehavior(EntityType.OAK_BOAT));
/* 147 */     DispenserBlock.registerBehavior((ItemConvertible)Items.SPRUCE_BOAT, new BoatDispenserBehavior(EntityType.SPRUCE_BOAT));
/* 148 */     DispenserBlock.registerBehavior((ItemConvertible)Items.BIRCH_BOAT, new BoatDispenserBehavior(EntityType.BIRCH_BOAT));
/* 149 */     DispenserBlock.registerBehavior((ItemConvertible)Items.JUNGLE_BOAT, new BoatDispenserBehavior(EntityType.JUNGLE_BOAT));
/* 150 */     DispenserBlock.registerBehavior((ItemConvertible)Items.DARK_OAK_BOAT, new BoatDispenserBehavior(EntityType.DARK_OAK_BOAT));
/* 151 */     DispenserBlock.registerBehavior((ItemConvertible)Items.ACACIA_BOAT, new BoatDispenserBehavior(EntityType.ACACIA_BOAT));
/* 152 */     DispenserBlock.registerBehavior((ItemConvertible)Items.CHERRY_BOAT, new BoatDispenserBehavior(EntityType.CHERRY_BOAT));
/* 153 */     DispenserBlock.registerBehavior((ItemConvertible)Items.MANGROVE_BOAT, new BoatDispenserBehavior(EntityType.MANGROVE_BOAT));
/* 154 */     DispenserBlock.registerBehavior((ItemConvertible)Items.PALE_OAK_BOAT, new BoatDispenserBehavior(EntityType.PALE_OAK_BOAT));
/* 155 */     DispenserBlock.registerBehavior((ItemConvertible)Items.BAMBOO_RAFT, new BoatDispenserBehavior(EntityType.BAMBOO_RAFT));
/* 156 */     DispenserBlock.registerBehavior((ItemConvertible)Items.OAK_CHEST_BOAT, new BoatDispenserBehavior(EntityType.OAK_CHEST_BOAT));
/* 157 */     DispenserBlock.registerBehavior((ItemConvertible)Items.SPRUCE_CHEST_BOAT, new BoatDispenserBehavior(EntityType.SPRUCE_CHEST_BOAT));
/* 158 */     DispenserBlock.registerBehavior((ItemConvertible)Items.BIRCH_CHEST_BOAT, new BoatDispenserBehavior(EntityType.BIRCH_CHEST_BOAT));
/* 159 */     DispenserBlock.registerBehavior((ItemConvertible)Items.JUNGLE_CHEST_BOAT, new BoatDispenserBehavior(EntityType.JUNGLE_CHEST_BOAT));
/* 160 */     DispenserBlock.registerBehavior((ItemConvertible)Items.DARK_OAK_CHEST_BOAT, new BoatDispenserBehavior(EntityType.DARK_OAK_CHEST_BOAT));
/* 161 */     DispenserBlock.registerBehavior((ItemConvertible)Items.ACACIA_CHEST_BOAT, new BoatDispenserBehavior(EntityType.ACACIA_CHEST_BOAT));
/* 162 */     DispenserBlock.registerBehavior((ItemConvertible)Items.CHERRY_CHEST_BOAT, new BoatDispenserBehavior(EntityType.CHERRY_CHEST_BOAT));
/* 163 */     DispenserBlock.registerBehavior((ItemConvertible)Items.MANGROVE_CHEST_BOAT, new BoatDispenserBehavior(EntityType.MANGROVE_CHEST_BOAT));
/* 164 */     DispenserBlock.registerBehavior((ItemConvertible)Items.PALE_OAK_CHEST_BOAT, new BoatDispenserBehavior(EntityType.PALE_OAK_CHEST_BOAT));
/* 165 */     DispenserBlock.registerBehavior((ItemConvertible)Items.BAMBOO_CHEST_RAFT, new BoatDispenserBehavior(EntityType.BAMBOO_CHEST_RAFT));
/* 166 */     DispenserBehavior dispenserBehavior = new ItemDispenserBehavior() { private final ItemDispenserBehavior fallback = new ItemDispenserBehavior();
/*     */ 
/*     */ 
/*     */         
/*     */         public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 171 */           FluidModificationItem fluidModificationItem = (FluidModificationItem)stack.getItem();
/* 172 */           BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 173 */           ServerWorld serverWorld = pointer.world();
/* 174 */           if (fluidModificationItem.placeFluid(null, (World)serverWorld, blockPos, null)) {
/* 175 */             fluidModificationItem.onEmptied(null, (World)serverWorld, stack, blockPos);
/* 176 */             return decrementStackWithRemainder(pointer, stack, new ItemStack((ItemConvertible)Items.BUCKET));
/*     */           } 
/* 178 */           return this.fallback.dispense(pointer, stack);
/*     */         } }
/*     */       ;
/*     */     
/* 182 */     DispenserBlock.registerBehavior((ItemConvertible)Items.LAVA_BUCKET, dispenserBehavior);
/* 183 */     DispenserBlock.registerBehavior((ItemConvertible)Items.WATER_BUCKET, dispenserBehavior);
/* 184 */     DispenserBlock.registerBehavior((ItemConvertible)Items.POWDER_SNOW_BUCKET, dispenserBehavior);
/* 185 */     DispenserBlock.registerBehavior((ItemConvertible)Items.SALMON_BUCKET, dispenserBehavior);
/* 186 */     DispenserBlock.registerBehavior((ItemConvertible)Items.COD_BUCKET, dispenserBehavior);
/* 187 */     DispenserBlock.registerBehavior((ItemConvertible)Items.PUFFERFISH_BUCKET, dispenserBehavior);
/* 188 */     DispenserBlock.registerBehavior((ItemConvertible)Items.TROPICAL_FISH_BUCKET, dispenserBehavior);
/* 189 */     DispenserBlock.registerBehavior((ItemConvertible)Items.AXOLOTL_BUCKET, dispenserBehavior);
/* 190 */     DispenserBlock.registerBehavior((ItemConvertible)Items.TADPOLE_BUCKET, dispenserBehavior);
/* 191 */     DispenserBlock.registerBehavior((ItemConvertible)Items.BUCKET, new ItemDispenserBehavior() {
/*     */           public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/*     */             Item item;
/* 194 */             ServerWorld serverWorld = pointer.world();
/* 195 */             BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 196 */             BlockState blockState = serverWorld.getBlockState(blockPos);
/* 197 */             Block block = blockState.getBlock(); if (block instanceof FluidDrainable) { FluidDrainable fluidDrainable = (FluidDrainable)block;
/* 198 */               ItemStack itemStack = fluidDrainable.tryDrainFluid(null, (WorldAccess)serverWorld, blockPos, blockState);
/* 199 */               if (itemStack.isEmpty()) {
/* 200 */                 return super.dispenseSilently(pointer, stack);
/*     */               }
/* 202 */               serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PICKUP, blockPos);
/* 203 */               item = itemStack.getItem(); }
/*     */             
/*     */             else
/*     */             
/* 207 */             { return super.dispenseSilently(pointer, stack); }
/*     */             
/*     */             return decrementStackWithRemainder(pointer, stack, new ItemStack((ItemConvertible)item)); }
/*     */         });
/* 211 */     DispenserBlock.registerBehavior((ItemConvertible)Items.FLINT_AND_STEEL, new FallibleItemDispenserBehavior()
/*     */         {
/*     */           protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 214 */             ServerWorld serverWorld = pointer.world();
/* 215 */             setSuccess(true);
/* 216 */             Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 217 */             BlockPos blockPos = pointer.pos().offset(direction);
/* 218 */             BlockState blockState = serverWorld.getBlockState(blockPos);
/* 219 */             if (AbstractFireBlock.canPlaceAt((World)serverWorld, blockPos, direction)) {
/* 220 */               serverWorld.setBlockState(blockPos, AbstractFireBlock.getState((BlockView)serverWorld, blockPos));
/* 221 */               serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_PLACE, blockPos);
/* 222 */             } else if (CampfireBlock.canBeLit(blockState) || CandleBlock.canBeLit(blockState) || CandleCakeBlock.canBeLit(blockState)) {
/* 223 */               serverWorld.setBlockState(blockPos, (BlockState)blockState.with((Property)Properties.LIT, Boolean.valueOf(true)));
/* 224 */               serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos);
/* 225 */             } else if (blockState.getBlock() instanceof TntBlock) {
/* 226 */               if (TntBlock.primeTnt((World)serverWorld, blockPos)) {
/* 227 */                 serverWorld.removeBlock(blockPos, false);
/*     */               } else {
/* 229 */                 setSuccess(false);
/*     */               } 
/*     */             } else {
/* 232 */               setSuccess(false);
/*     */             } 
/*     */             
/* 235 */             if (isSuccess())
/* 236 */               stack.damage(1, serverWorld, null, item -> {
/*     */                   
/*     */                   }); 
/* 239 */             return stack;
/*     */           }
/*     */         });
/* 242 */     DispenserBlock.registerBehavior((ItemConvertible)Items.BONE_MEAL, new FallibleItemDispenserBehavior()
/*     */         {
/*     */           protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 245 */             setSuccess(true);
/* 246 */             ServerWorld serverWorld = pointer.world();
/* 247 */             BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 248 */             if (BoneMealItem.useOnFertilizable(stack, (World)serverWorld, blockPos) || BoneMealItem.useOnGround(stack, (World)serverWorld, blockPos, null)) {
/*     */               
/* 250 */               if (!((World)serverWorld).isClient)
/* 251 */                 serverWorld.syncWorldEvent(1505, blockPos, 15); 
/*     */             } else {
/*     */               setSuccess(false);
/* 254 */             }  return stack;
/*     */           }
/*     */         });
/* 257 */     DispenserBlock.registerBehavior((ItemConvertible)Blocks.TNT, new FallibleItemDispenserBehavior()
/*     */         {
/*     */           protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 260 */             ServerWorld serverWorld = pointer.world();
/* 261 */             if (!serverWorld.getGameRules().getBoolean(GameRules.TNT_EXPLODES)) {
/* 262 */               setSuccess(false);
/* 263 */               return stack;
/*     */             } 
/* 265 */             BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 266 */             TntEntity tntEntity = new TntEntity((World)serverWorld, blockPos.getX() + 0.5D, blockPos.getY(), blockPos.getZ() + 0.5D, null);
/* 267 */             serverWorld.spawnEntity((Entity)tntEntity);
/* 268 */             serverWorld.playSound(null, tntEntity.getX(), tntEntity.getY(), tntEntity.getZ(), SoundEvents.ENTITY_TNT_PRIMED, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 269 */             serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.ENTITY_PLACE, blockPos);
/* 270 */             stack.decrement(1);
/* 271 */             setSuccess(true);
/* 272 */             return stack;
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 277 */     DispenserBlock.registerBehavior((ItemConvertible)Items.WITHER_SKELETON_SKULL, new FallibleItemDispenserBehavior()
/*     */         {
/*     */           protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack)
/*     */           {
/* 281 */             ServerWorld serverWorld = pointer.world();
/* 282 */             Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 283 */             BlockPos blockPos = pointer.pos().offset(direction);
/* 284 */             if (serverWorld.isAir(blockPos) && WitherSkullBlock.canDispense((World)serverWorld, blockPos, stack)) {
/* 285 */               serverWorld.setBlockState(blockPos, (BlockState)Blocks.WITHER_SKELETON_SKULL.getDefaultState().with((Property)SkullBlock.ROTATION, Integer.valueOf(RotationPropertyHelper.fromDirection(direction))), 3);
/*     */ 
/*     */               
/* 288 */               serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_PLACE, blockPos);
/* 289 */               BlockEntity blockEntity = serverWorld.getBlockEntity(blockPos);
/* 290 */               if (blockEntity instanceof SkullBlockEntity) {
/* 291 */                 WitherSkullBlock.onPlaced((World)serverWorld, blockPos, (SkullBlockEntity)blockEntity);
/*     */               }
/*     */               
/* 294 */               stack.decrement(1);
/* 295 */               setSuccess(true);
/*     */             } else {
/* 297 */               setSuccess(EquippableDispenserBehavior.dispense(pointer, stack));
/*     */             } 
/*     */             
/* 300 */             return stack;
/*     */           }
/*     */         });
/*     */     
/* 304 */     DispenserBlock.registerBehavior((ItemConvertible)Blocks.CARVED_PUMPKIN, new FallibleItemDispenserBehavior()
/*     */         {
/*     */           protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 307 */             ServerWorld serverWorld = pointer.world();
/* 308 */             BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 309 */             CarvedPumpkinBlock carvedPumpkinBlock = (CarvedPumpkinBlock)Blocks.CARVED_PUMPKIN;
/* 310 */             if (serverWorld.isAir(blockPos) && carvedPumpkinBlock.canDispense((WorldView)serverWorld, blockPos)) {
/* 311 */               if (!((World)serverWorld).isClient) {
/* 312 */                 serverWorld.setBlockState(blockPos, carvedPumpkinBlock.getDefaultState(), 3);
/* 313 */                 serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_PLACE, blockPos);
/*     */               } 
/*     */               
/* 316 */               stack.decrement(1);
/* 317 */               setSuccess(true);
/*     */             } else {
/* 319 */               setSuccess(EquippableDispenserBehavior.dispense(pointer, stack));
/*     */             } 
/*     */             
/* 322 */             return stack;
/*     */           }
/*     */         });
/* 325 */     DispenserBlock.registerBehavior((ItemConvertible)Blocks.SHULKER_BOX.asItem(), new BlockPlacementDispenserBehavior());
/*     */     
/* 327 */     for (DyeColor dyeColor : DyeColor.values()) {
/* 328 */       DispenserBlock.registerBehavior((ItemConvertible)ShulkerBoxBlock.get(dyeColor).asItem(), new BlockPlacementDispenserBehavior());
/*     */     }
/*     */ 
/*     */     
/* 332 */     DispenserBlock.registerBehavior((ItemConvertible)Items.GLASS_BOTTLE.asItem(), new FallibleItemDispenserBehavior()
/*     */         {
/*     */           private ItemStack pickUpFluid(BlockPointer pointer, ItemStack inputStack, ItemStack outputStack) {
/* 335 */             pointer.world().emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PICKUP, pointer.pos());
/* 336 */             return decrementStackWithRemainder(pointer, inputStack, outputStack);
/*     */           }
/*     */ 
/*     */           
/*     */           public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 341 */             setSuccess(false);
/* 342 */             ServerWorld serverWorld = pointer.world();
/* 343 */             BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 344 */             BlockState blockState = serverWorld.getBlockState(blockPos);
/* 345 */             if (blockState.isIn(BlockTags.BEEHIVES, state -> (state.contains((Property)BeehiveBlock.HONEY_LEVEL) && state.getBlock() instanceof BeehiveBlock)) && ((Integer)blockState.get((Property)BeehiveBlock.HONEY_LEVEL)).intValue() >= 5) {
/*     */               
/* 347 */               ((BeehiveBlock)blockState.getBlock()).takeHoney((World)serverWorld, blockState, blockPos, null, BeehiveBlockEntity.BeeState.BEE_RELEASED);
/* 348 */               setSuccess(true);
/* 349 */               return pickUpFluid(pointer, stack, new ItemStack((ItemConvertible)Items.HONEY_BOTTLE));
/* 350 */             }  if (serverWorld.getFluidState(blockPos).isIn(FluidTags.WATER)) {
/* 351 */               setSuccess(true);
/* 352 */               return pickUpFluid(pointer, stack, PotionContentsComponent.createStack(Items.POTION, Potions.WATER));
/*     */             } 
/* 354 */             return super.dispenseSilently(pointer, stack);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 359 */     DispenserBlock.registerBehavior((ItemConvertible)Items.GLOWSTONE, new FallibleItemDispenserBehavior()
/*     */         {
/*     */           public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 362 */             Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 363 */             BlockPos blockPos = pointer.pos().offset(direction);
/* 364 */             ServerWorld serverWorld = pointer.world();
/* 365 */             BlockState blockState = serverWorld.getBlockState(blockPos);
/* 366 */             setSuccess(true);
/* 367 */             if (blockState.isOf(Blocks.RESPAWN_ANCHOR)) {
/* 368 */               if (((Integer)blockState.get((Property)RespawnAnchorBlock.CHARGES)).intValue() != 4) {
/* 369 */                 RespawnAnchorBlock.charge(null, (World)serverWorld, blockPos, blockState);
/* 370 */                 stack.decrement(1);
/*     */               } else {
/* 372 */                 setSuccess(false);
/*     */               } 
/*     */               
/* 375 */               return stack;
/*     */             } 
/* 377 */             return super.dispenseSilently(pointer, stack);
/*     */           }
/*     */         });
/*     */     
/* 381 */     DispenserBlock.registerBehavior((ItemConvertible)Items.SHEARS.asItem(), new ShearsDispenserBehavior());
/* 382 */     DispenserBlock.registerBehavior((ItemConvertible)Items.BRUSH.asItem(), new FallibleItemDispenserBehavior()
/*     */         {
/*     */           protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 385 */             ServerWorld serverWorld = pointer.world();
/* 386 */             BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 387 */             List<ArmadilloEntity> list = serverWorld.getEntitiesByClass(ArmadilloEntity.class, new Box(blockPos), EntityPredicates.EXCEPT_SPECTATOR);
/* 388 */             if (list.isEmpty()) {
/* 389 */               setSuccess(false);
/* 390 */               return stack;
/*     */             } 
/* 392 */             for (ArmadilloEntity armadilloEntity : list) {
/* 393 */               if (armadilloEntity.brushScute()) {
/* 394 */                 stack.damage(16, serverWorld, null, item -> { 
/* 395 */                     }); return stack;
/*     */               } 
/*     */             } 
/*     */             
/* 399 */             setSuccess(false);
/* 400 */             return stack;
/*     */           }
/*     */         });
/*     */     
/* 404 */     DispenserBlock.registerBehavior((ItemConvertible)Items.HONEYCOMB, new FallibleItemDispenserBehavior()
/*     */         {
/*     */           public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 407 */             BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 408 */             ServerWorld serverWorld = pointer.world();
/* 409 */             BlockState blockState = serverWorld.getBlockState(blockPos);
/* 410 */             Optional<BlockState> optional = HoneycombItem.getWaxedState(blockState);
/* 411 */             if (optional.isPresent()) {
/* 412 */               serverWorld.setBlockState(blockPos, optional.get());
/* 413 */               serverWorld.syncWorldEvent(3003, blockPos, 0);
/* 414 */               stack.decrement(1);
/* 415 */               setSuccess(true);
/* 416 */               return stack;
/*     */             } 
/* 418 */             return super.dispenseSilently(pointer, stack);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 423 */     DispenserBlock.registerBehavior((ItemConvertible)Items.POTION, new ItemDispenserBehavior() { private final ItemDispenserBehavior fallbackBehavior = new ItemDispenserBehavior();
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 429 */             PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
/* 430 */             if (!potionContentsComponent.matches(Potions.WATER)) {
/* 431 */               return this.fallbackBehavior.dispense(pointer, stack);
/*     */             }
/* 433 */             ServerWorld serverWorld = pointer.world();
/* 434 */             BlockPos blockPos = pointer.pos();
/* 435 */             BlockPos blockPos2 = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 436 */             if (serverWorld.getBlockState(blockPos2).isIn(BlockTags.CONVERTABLE_TO_MUD)) {
/*     */ 
/*     */               
/* 439 */               if (!serverWorld.isClient) {
/* 440 */                 for (int i = 0; i < 5; i++) {
/* 441 */                   serverWorld.spawnParticles((ParticleEffect)ParticleTypes.SPLASH, blockPos.getX() + serverWorld.random.nextDouble(), (blockPos.getY() + 1), blockPos.getZ() + serverWorld.random.nextDouble(), 1, 0.0D, 0.0D, 0.0D, 1.0D);
/*     */                 }
/*     */               }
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
/* 455 */               serverWorld.playSound(null, blockPos, SoundEvents.ITEM_BOTTLE_EMPTY, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 456 */               serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PLACE, blockPos);
/* 457 */               serverWorld.setBlockState(blockPos2, Blocks.MUD.getDefaultState());
/* 458 */               return decrementStackWithRemainder(pointer, stack, new ItemStack((ItemConvertible)Items.GLASS_BOTTLE));
/*     */             } 
/*     */             
/*     */             return this.fallbackBehavior.dispense(pointer, stack);
/*     */           } }
/*     */       );
/* 464 */     DispenserBlock.registerBehavior((ItemConvertible)Items.MINECART, new MinecartDispenserBehavior(EntityType.MINECART));
/* 465 */     DispenserBlock.registerBehavior((ItemConvertible)Items.CHEST_MINECART, new MinecartDispenserBehavior(EntityType.CHEST_MINECART));
/* 466 */     DispenserBlock.registerBehavior((ItemConvertible)Items.FURNACE_MINECART, new MinecartDispenserBehavior(EntityType.FURNACE_MINECART));
/* 467 */     DispenserBlock.registerBehavior((ItemConvertible)Items.TNT_MINECART, new MinecartDispenserBehavior(EntityType.TNT_MINECART));
/* 468 */     DispenserBlock.registerBehavior((ItemConvertible)Items.HOPPER_MINECART, new MinecartDispenserBehavior(EntityType.HOPPER_MINECART));
/* 469 */     DispenserBlock.registerBehavior((ItemConvertible)Items.COMMAND_BLOCK_MINECART, new MinecartDispenserBehavior(EntityType.COMMAND_BLOCK_MINECART));
/*     */   }
/*     */   
/*     */   ItemStack dispense(BlockPointer paramBlockPointer, ItemStack paramItemStack);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\DispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */