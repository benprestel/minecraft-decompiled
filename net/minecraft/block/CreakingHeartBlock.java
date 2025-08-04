/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.CreakingHeartBlockEntity;
/*     */ import net.minecraft.block.enums.CreakingHeartState;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.explosion.ExplosionImpl;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class CreakingHeartBlock extends BlockWithEntity {
/*     */   public static final MapCodec<CreakingHeartBlock> CODEC = createCodec(CreakingHeartBlock::new);
/*     */   public static final EnumProperty<Direction.Axis> AXIS = Properties.AXIS;
/*     */   public static final EnumProperty<CreakingHeartState> ACTIVE = Properties.CREAKING_HEART_STATE;
/*     */   public static final BooleanProperty NATURAL = Properties.NATURAL;
/*     */   
/*     */   public MapCodec<CreakingHeartBlock> getCodec() {
/*  43 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CreakingHeartBlock(AbstractBlock.Settings settings) {
/*  47 */     super(settings);
/*  48 */     setDefaultState((BlockState)((BlockState)((BlockState)getDefaultState().with((Property)AXIS, (Comparable)Direction.Axis.Y)).with((Property)ACTIVE, (Comparable)CreakingHeartState.UPROOTED)).with((Property)NATURAL, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  53 */     return (BlockEntity)new CreakingHeartBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/*  59 */     if (world.isClient) {
/*  60 */       return null;
/*     */     }
/*  62 */     if (state.get((Property)ACTIVE) != CreakingHeartState.UPROOTED)
/*  63 */       return validateTicker(type, BlockEntityType.CREAKING_HEART, CreakingHeartBlockEntity::tick); 
/*  64 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isNightAndNatural(World world) {
/*  69 */     return world.isNightAndNatural();
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  74 */     if (!isNightAndNatural(world))
/*  75 */       return;  if (state.get((Property)ACTIVE) == CreakingHeartState.UPROOTED)
/*  76 */       return;  if (random.nextInt(16) == 0 && isSurroundedByPaleOakLogs((WorldAccess)world, pos)) {
/*  77 */       world.playSoundClient(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BLOCK_CREAKING_HEART_IDLE, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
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
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  94 */     tickView.scheduleBlockTick(pos, this, 1);
/*  95 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 100 */     BlockState blockState = enableIfValid(state, (World)world, pos);
/* 101 */     if (blockState != state) {
/* 102 */       world.setBlockState(pos, blockState, 3);
/*     */     }
/*     */   }
/*     */   
/*     */   private static BlockState enableIfValid(BlockState state, World world, BlockPos pos) {
/* 107 */     boolean bl = shouldBeEnabled(state, (WorldView)world, pos);
/* 108 */     boolean bl2 = (state.get((Property)ACTIVE) == CreakingHeartState.UPROOTED);
/* 109 */     return (bl && bl2) ? (BlockState)state.with((Property)ACTIVE, isNightAndNatural(world) ? (Comparable)CreakingHeartState.AWAKE : (Comparable)CreakingHeartState.DORMANT) : state;
/*     */   }
/*     */   
/*     */   public static boolean shouldBeEnabled(BlockState state, WorldView world, BlockPos pos) {
/* 113 */     Direction.Axis axis = (Direction.Axis)state.get((Property)AXIS);
/*     */     
/* 115 */     for (Direction direction : axis.getDirections()) {
/* 116 */       BlockState blockState = world.getBlockState(pos.offset(direction));
/* 117 */       if (!blockState.isIn(BlockTags.PALE_OAK_LOGS) || blockState.get((Property)AXIS) != axis) {
/* 118 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 122 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean isSurroundedByPaleOakLogs(WorldAccess world, BlockPos pos) {
/* 126 */     for (Direction direction : Direction.values()) {
/* 127 */       BlockPos blockPos = pos.offset(direction);
/* 128 */       BlockState blockState = world.getBlockState(blockPos);
/* 129 */       if (!blockState.isIn(BlockTags.PALE_OAK_LOGS)) {
/* 130 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 134 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 140 */     return enableIfValid((BlockState)getDefaultState().with((Property)AXIS, (Comparable)ctx.getSide().getAxis()), ctx.getWorld(), ctx.getBlockPos());
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 145 */     return PillarBlock.changeRotation(state, rotation);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 150 */     builder.add(new Property[] { (Property)AXIS, (Property)ACTIVE, (Property)NATURAL });
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 155 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/* 160 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CreakingHeartBlockEntity) { CreakingHeartBlockEntity creakingHeartBlockEntity = (CreakingHeartBlockEntity)blockEntity; if (explosion instanceof ExplosionImpl) { ExplosionImpl explosionImpl = (ExplosionImpl)explosion; if (explosion.getDestructionType().destroysBlocks()) {
/*     */ 
/*     */           
/* 163 */           creakingHeartBlockEntity.killPuppet(explosionImpl.getDamageSource());
/* 164 */           LivingEntity livingEntity = explosion.getCausingEntity(); if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity; if (explosion.getDestructionType().destroysBlocks())
/* 165 */               dropExperienceOnBreak(playerEntity, state, (World)world, pos);  }
/*     */         
/*     */         }  }
/*     */        }
/* 169 */      super.onExploded(state, world, pos, explosion, stackMerger);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 174 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CreakingHeartBlockEntity) { CreakingHeartBlockEntity creakingHeartBlockEntity = (CreakingHeartBlockEntity)blockEntity;
/* 175 */       creakingHeartBlockEntity.killPuppet(player.getDamageSources().playerAttack(player));
/* 176 */       dropExperienceOnBreak(player, state, world, pos); }
/*     */ 
/*     */     
/* 179 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */   
/*     */   private void dropExperienceOnBreak(PlayerEntity player, BlockState state, World world, BlockPos pos) {
/* 183 */     if (!player.shouldSkipBlockDrops() && !player.isSpectator() && ((Boolean)state.get((Property)NATURAL)).booleanValue() && world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 184 */       dropExperience(serverWorld, pos, world.random.nextBetween(20, 24)); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 190 */     return true;
/*     */   }
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/*     */     CreakingHeartBlockEntity creakingHeartBlockEntity;
/* 195 */     if (state.get((Property)ACTIVE) == CreakingHeartState.UPROOTED) {
/* 196 */       return 0;
/*     */     }
/* 198 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CreakingHeartBlockEntity) { creakingHeartBlockEntity = (CreakingHeartBlockEntity)blockEntity; } else { return 0; }  return creakingHeartBlockEntity.getComparatorOutput();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CreakingHeartBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */