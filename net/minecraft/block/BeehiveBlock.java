/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.List;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.entity.BeehiveBlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BlockStateComponent;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.passive.BeeEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.EnchantmentTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BeehiveBlock extends BlockWithEntity {
/*     */   public static final MapCodec<BeehiveBlock> CODEC = createCodec(BeehiveBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   public static final IntProperty HONEY_LEVEL = Properties.HONEY_LEVEL;
/*     */   public static final int FULL_HONEY_LEVEL = 5;
/*     */   private static final int DROPPED_HONEYCOMB_COUNT = 3;
/*     */   
/*     */   public MapCodec<BeehiveBlock> getCodec() {
/*  72 */     return CODEC;
/*     */   }
/*     */   
/*     */   public BeehiveBlock(AbstractBlock.Settings settings) {
/*  76 */     super(settings);
/*  77 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HONEY_LEVEL, Integer.valueOf(0))).with((Property)FACING, (Comparable)Direction.NORTH));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/*  82 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/*  87 */     return ((Integer)state.get((Property)HONEY_LEVEL)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
/*  92 */     super.afterBreak(world, player, pos, state, blockEntity, tool);
/*  93 */     if (!world.isClient && blockEntity instanceof BeehiveBlockEntity) { BeehiveBlockEntity beehiveBlockEntity = (BeehiveBlockEntity)blockEntity;
/*  94 */       if (!EnchantmentHelper.hasAnyEnchantmentsIn(tool, EnchantmentTags.PREVENTS_BEE_SPAWNS_WHEN_MINING)) {
/*  95 */         beehiveBlockEntity.angerBees(player, state, BeehiveBlockEntity.BeeState.EMERGENCY);
/*  96 */         ItemScatterer.onStateReplaced(state, world, pos);
/*  97 */         angerNearbyBees(world, pos);
/*     */       } 
/*     */       
/* 100 */       Criteria.BEE_NEST_DESTROYED.trigger((ServerPlayerEntity)player, state, tool, beehiveBlockEntity.getBeeCount()); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/* 106 */     super.onExploded(state, world, pos, explosion, stackMerger);
/* 107 */     angerNearbyBees((World)world, pos);
/*     */   }
/*     */   
/*     */   private void angerNearbyBees(World world, BlockPos pos) {
/* 111 */     Box box = (new Box(pos)).expand(8.0D, 6.0D, 8.0D);
/* 112 */     List<BeeEntity> list = world.getNonSpectatingEntities(BeeEntity.class, box);
/* 113 */     if (!list.isEmpty()) {
/* 114 */       List<PlayerEntity> list2 = world.getNonSpectatingEntities(PlayerEntity.class, box);
/* 115 */       if (list2.isEmpty()) {
/*     */         return;
/*     */       }
/*     */       
/* 119 */       for (BeeEntity beeEntity : list) {
/* 120 */         if (beeEntity.getTarget() == null) {
/* 121 */           PlayerEntity playerEntity = (PlayerEntity)Util.getRandom(list2, world.random);
/* 122 */           beeEntity.setTarget((LivingEntity)playerEntity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void dropHoneycomb(World world, BlockPos pos) {
/* 129 */     dropStack(world, pos, new ItemStack((ItemConvertible)Items.HONEYCOMB, 3));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/* 134 */     int i = ((Integer)state.get((Property)HONEY_LEVEL)).intValue();
/* 135 */     boolean bl = false;
/* 136 */     if (i >= 5) {
/* 137 */       Item item = stack.getItem();
/* 138 */       if (stack.isOf(Items.SHEARS)) {
/* 139 */         world.playSound((Entity)player, player.getX(), player.getY(), player.getZ(), SoundEvents.BLOCK_BEEHIVE_SHEAR, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 140 */         dropHoneycomb(world, pos);
/* 141 */         stack.damage(1, (LivingEntity)player, LivingEntity.getSlotForHand(hand));
/* 142 */         bl = true;
/* 143 */         world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.SHEAR, pos);
/* 144 */       } else if (stack.isOf(Items.GLASS_BOTTLE)) {
/* 145 */         stack.decrement(1);
/* 146 */         world.playSound((Entity)player, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 147 */         if (stack.isEmpty()) {
/* 148 */           player.setStackInHand(hand, new ItemStack((ItemConvertible)Items.HONEY_BOTTLE));
/* 149 */         } else if (!player.getInventory().insertStack(new ItemStack((ItemConvertible)Items.HONEY_BOTTLE))) {
/* 150 */           player.dropItem(new ItemStack((ItemConvertible)Items.HONEY_BOTTLE), false);
/*     */         } 
/*     */         
/* 153 */         bl = true;
/* 154 */         world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.FLUID_PICKUP, pos);
/*     */       } 
/*     */       
/* 157 */       if (!world.isClient() && bl) {
/* 158 */         player.incrementStat(Stats.USED.getOrCreateStat(item));
/*     */       }
/*     */     } 
/*     */     
/* 162 */     if (bl) {
/* 163 */       if (!CampfireBlock.isLitCampfireInRange(world, pos)) {
/* 164 */         if (hasBees(world, pos)) {
/* 165 */           angerNearbyBees(world, pos);
/*     */         }
/*     */         
/* 168 */         takeHoney(world, state, pos, player, BeehiveBlockEntity.BeeState.EMERGENCY);
/*     */       } else {
/* 170 */         takeHoney(world, state, pos);
/*     */       } 
/*     */       
/* 173 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 175 */     return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasBees(World world, BlockPos pos) {
/* 180 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BeehiveBlockEntity) { BeehiveBlockEntity beehiveBlockEntity = (BeehiveBlockEntity)blockEntity; return !beehiveBlockEntity.hasNoBees(); }  return false;
/*     */   }
/*     */   
/*     */   public void takeHoney(World world, BlockState state, BlockPos pos, @Nullable PlayerEntity player, BeehiveBlockEntity.BeeState beeState) {
/* 184 */     takeHoney(world, state, pos);
/* 185 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BeehiveBlockEntity) { BeehiveBlockEntity beehiveBlockEntity = (BeehiveBlockEntity)blockEntity;
/* 186 */       beehiveBlockEntity.angerBees(player, state, beeState); }
/*     */   
/*     */   }
/*     */   
/*     */   public void takeHoney(World world, BlockState state, BlockPos pos) {
/* 191 */     world.setBlockState(pos, (BlockState)state.with((Property)HONEY_LEVEL, Integer.valueOf(0)), 3);
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 196 */     if (((Integer)state.get((Property)HONEY_LEVEL)).intValue() >= 5) {
/* 197 */       for (int i = 0; i < random.nextInt(1) + 1; i++) {
/* 198 */         spawnHoneyParticles(world, pos, state);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   private void spawnHoneyParticles(World world, BlockPos pos, BlockState state) {
/* 204 */     if (!state.getFluidState().isEmpty() || world.random.nextFloat() < 0.3F)
/* 205 */       return;  VoxelShape voxelShape = state.getCollisionShape((BlockView)world, pos);
/* 206 */     double d = voxelShape.getMax(Direction.Axis.Y);
/* 207 */     if (d >= 1.0D && !state.isIn(BlockTags.IMPERMEABLE)) {
/* 208 */       double e = voxelShape.getMin(Direction.Axis.Y);
/* 209 */       if (e > 0.0D) {
/* 210 */         addHoneyParticle(world, pos, voxelShape, pos.getY() + e - 0.05D);
/*     */       } else {
/* 212 */         BlockPos blockPos = pos.down();
/* 213 */         BlockState blockState = world.getBlockState(blockPos);
/* 214 */         VoxelShape voxelShape2 = blockState.getCollisionShape((BlockView)world, blockPos);
/* 215 */         double f = voxelShape2.getMax(Direction.Axis.Y);
/* 216 */         if ((f < 1.0D || !blockState.isFullCube((BlockView)world, blockPos)) && blockState.getFluidState().isEmpty()) {
/* 217 */           addHoneyParticle(world, pos, voxelShape, pos.getY() - 0.05D);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addHoneyParticle(World world, BlockPos pos, VoxelShape shape, double height) {
/* 225 */     addHoneyParticle(world, pos.getX() + shape.getMin(Direction.Axis.X), pos
/*     */ 
/*     */         
/* 228 */         .getX() + shape.getMax(Direction.Axis.X), pos
/* 229 */         .getZ() + shape.getMin(Direction.Axis.Z), pos
/* 230 */         .getZ() + shape.getMax(Direction.Axis.Z), height);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addHoneyParticle(World world, double minX, double maxX, double minZ, double maxZ, double height) {
/* 236 */     world.addParticleClient((ParticleEffect)ParticleTypes.DRIPPING_HONEY, MathHelper.lerp(world.random.nextDouble(), minX, maxX), height, MathHelper.lerp(world.random.nextDouble(), minZ, maxZ), 0.0D, 0.0D, 0.0D);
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
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 249 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 254 */     builder.add(new Property[] { (Property)HONEY_LEVEL, (Property)FACING });
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 260 */     return (BlockEntity)new BeehiveBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 266 */     return world.isClient ? null : validateTicker(type, BlockEntityType.BEEHIVE, BeehiveBlockEntity::serverTick);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 271 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (player.shouldSkipBlockDrops() && serverWorld.getGameRules().getBoolean(GameRules.DO_TILE_DROPS)) {
/*     */ 
/*     */         
/* 274 */         BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BeehiveBlockEntity) { BeehiveBlockEntity beehiveBlockEntity = (BeehiveBlockEntity)blockEntity;
/* 275 */           int i = ((Integer)state.get((Property)HONEY_LEVEL)).intValue();
/* 276 */           boolean bl = !beehiveBlockEntity.hasNoBees();
/* 277 */           if (bl || i > 0) {
/* 278 */             ItemStack itemStack = new ItemStack(this);
/* 279 */             itemStack.applyComponentsFrom(beehiveBlockEntity.createComponentMap());
/* 280 */             itemStack.set(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT.with((Property)HONEY_LEVEL, Integer.valueOf(i)));
/* 281 */             ItemEntity itemEntity = new ItemEntity(world, pos.getX(), pos.getY(), pos.getZ(), itemStack);
/* 282 */             itemEntity.setToDefaultPickupDelay();
/* 283 */             world.spawnEntity((Entity)itemEntity);
/*     */           }  }
/*     */       
/*     */       }  }
/* 287 */      return super.onBreak(world, pos, state, player);
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) {
/* 292 */     Entity entity = (Entity)builder.getOptional(LootContextParameters.THIS_ENTITY);
/* 293 */     if (entity instanceof net.minecraft.entity.TntEntity || entity instanceof net.minecraft.entity.mob.CreeperEntity || entity instanceof net.minecraft.entity.projectile.WitherSkullEntity || entity instanceof net.minecraft.entity.boss.WitherEntity || entity instanceof net.minecraft.entity.vehicle.TntMinecartEntity) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 298 */       BlockEntity blockEntity = (BlockEntity)builder.getOptional(LootContextParameters.BLOCK_ENTITY);
/* 299 */       if (blockEntity instanceof BeehiveBlockEntity) { BeehiveBlockEntity beehiveBlockEntity = (BeehiveBlockEntity)blockEntity;
/* 300 */         beehiveBlockEntity.angerBees(null, state, BeehiveBlockEntity.BeeState.EMERGENCY); }
/*     */     
/*     */     } 
/*     */     
/* 304 */     return super.getDroppedStacks(state, builder);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 309 */     ItemStack itemStack = super.getPickStack(world, pos, state, includeData);
/* 310 */     if (includeData) {
/* 311 */       itemStack.set(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT.with((Property)HONEY_LEVEL, state.get((Property)HONEY_LEVEL)));
/*     */     }
/*     */     
/* 314 */     return itemStack;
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
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 328 */     if (world.getBlockState(neighborPos).getBlock() instanceof FireBlock) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BeehiveBlockEntity) { BeehiveBlockEntity beehiveBlockEntity = (BeehiveBlockEntity)blockEntity;
/* 329 */         beehiveBlockEntity.angerBees(null, state, BeehiveBlockEntity.BeeState.EMERGENCY); }
/*     */        }
/*     */     
/* 332 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState rotate(BlockState state, BlockRotation rotation) {
/* 337 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState mirror(BlockState state, BlockMirror mirror) {
/* 342 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BeehiveBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */