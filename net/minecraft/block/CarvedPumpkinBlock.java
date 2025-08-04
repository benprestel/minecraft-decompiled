/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.pattern.BlockPattern;
/*     */ import net.minecraft.block.pattern.BlockPatternBuilder;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.passive.SnowGolemEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.predicate.block.BlockStatePredicate;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CarvedPumpkinBlock
/*     */   extends HorizontalFacingBlock
/*     */ {
/*  37 */   public static final MapCodec<CarvedPumpkinBlock> CODEC = createCodec(CarvedPumpkinBlock::new); public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; @Nullable private BlockPattern snowGolemDispenserPattern; @Nullable private BlockPattern snowGolemPattern; static { IS_GOLEM_HEAD_PREDICATE = (state -> (state != null && (state.isOf(Blocks.CARVED_PUMPKIN) || state.isOf(Blocks.JACK_O_LANTERN)))); }
/*     */    @Nullable
/*     */   private BlockPattern ironGolemDispenserPattern; @Nullable
/*     */   private BlockPattern ironGolemPattern; private static final Predicate<BlockState> IS_GOLEM_HEAD_PREDICATE;
/*     */   public MapCodec<? extends CarvedPumpkinBlock> getCodec() {
/*  42 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CarvedPumpkinBlock(AbstractBlock.Settings settings) {
/*  46 */     super(settings);
/*  47 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  52 */     if (oldState.isOf(state.getBlock()))
/*  53 */       return;  trySpawnEntity(world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canDispense(WorldView world, BlockPos pos) {
/*  58 */     return (getSnowGolemDispenserPattern().searchAround(world, pos) != null || getIronGolemDispenserPattern().searchAround(world, pos) != null);
/*     */   }
/*     */   
/*     */   private void trySpawnEntity(World world, BlockPos pos) {
/*  62 */     BlockPattern.Result result = getSnowGolemPattern().searchAround((WorldView)world, pos);
/*  63 */     if (result != null) {
/*  64 */       SnowGolemEntity snowGolemEntity = (SnowGolemEntity)EntityType.SNOW_GOLEM.create(world, SpawnReason.TRIGGERED);
/*  65 */       if (snowGolemEntity != null) {
/*  66 */         spawnEntity(world, result, (Entity)snowGolemEntity, result.translate(0, 2, 0).getBlockPos());
/*     */       }
/*     */     } else {
/*  69 */       BlockPattern.Result result2 = getIronGolemPattern().searchAround((WorldView)world, pos);
/*  70 */       if (result2 != null) {
/*  71 */         IronGolemEntity ironGolemEntity = (IronGolemEntity)EntityType.IRON_GOLEM.create(world, SpawnReason.TRIGGERED);
/*  72 */         if (ironGolemEntity != null) {
/*  73 */           ironGolemEntity.setPlayerCreated(true);
/*  74 */           spawnEntity(world, result2, (Entity)ironGolemEntity, result2.translate(1, 2, 0).getBlockPos());
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void spawnEntity(World world, BlockPattern.Result patternResult, Entity entity, BlockPos pos) {
/*  81 */     breakPatternBlocks(world, patternResult);
/*  82 */     entity.refreshPositionAndAngles(pos.getX() + 0.5D, pos.getY() + 0.05D, pos.getZ() + 0.5D, 0.0F, 0.0F);
/*  83 */     world.spawnEntity(entity);
/*     */     
/*  85 */     for (ServerPlayerEntity serverPlayerEntity : world.getNonSpectatingEntities(ServerPlayerEntity.class, entity.getBoundingBox().expand(5.0D))) {
/*  86 */       Criteria.SUMMONED_ENTITY.trigger(serverPlayerEntity, entity);
/*     */     }
/*     */     
/*  89 */     updatePatternBlocks(world, patternResult);
/*     */   }
/*     */   
/*     */   public static void breakPatternBlocks(World world, BlockPattern.Result patternResult) {
/*  93 */     for (int i = 0; i < patternResult.getWidth(); i++) {
/*  94 */       for (int j = 0; j < patternResult.getHeight(); j++) {
/*  95 */         CachedBlockPosition cachedBlockPosition = patternResult.translate(i, j, 0);
/*  96 */         world.setBlockState(cachedBlockPosition.getBlockPos(), Blocks.AIR.getDefaultState(), 2);
/*  97 */         world.syncWorldEvent(2001, cachedBlockPosition.getBlockPos(), Block.getRawIdFromState(cachedBlockPosition.getBlockState()));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updatePatternBlocks(World world, BlockPattern.Result patternResult) {
/* 103 */     for (int i = 0; i < patternResult.getWidth(); i++) {
/* 104 */       for (int j = 0; j < patternResult.getHeight(); j++) {
/* 105 */         CachedBlockPosition cachedBlockPosition = patternResult.translate(i, j, 0);
/* 106 */         world.updateNeighbors(cachedBlockPosition.getBlockPos(), Blocks.AIR);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 113 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 118 */     builder.add(new Property[] { (Property)FACING });
/*     */   }
/*     */   
/*     */   private BlockPattern getSnowGolemDispenserPattern() {
/* 122 */     if (this.snowGolemDispenserPattern == null) {
/* 123 */       this
/*     */ 
/*     */         
/* 126 */         .snowGolemDispenserPattern = BlockPatternBuilder.start().aisle(new String[] { " ", "#", "#" }).where('#', CachedBlockPosition.matchesBlockState((Predicate)BlockStatePredicate.forBlock(Blocks.SNOW_BLOCK))).build();
/*     */     }
/*     */     
/* 129 */     return this.snowGolemDispenserPattern;
/*     */   }
/*     */   
/*     */   private BlockPattern getSnowGolemPattern() {
/* 133 */     if (this.snowGolemPattern == null) {
/* 134 */       this
/*     */ 
/*     */ 
/*     */         
/* 138 */         .snowGolemPattern = BlockPatternBuilder.start().aisle(new String[] { "^", "#", "#" }).where('^', CachedBlockPosition.matchesBlockState(IS_GOLEM_HEAD_PREDICATE)).where('#', CachedBlockPosition.matchesBlockState((Predicate)BlockStatePredicate.forBlock(Blocks.SNOW_BLOCK))).build();
/*     */     }
/*     */     
/* 141 */     return this.snowGolemPattern;
/*     */   }
/*     */   
/*     */   private BlockPattern getIronGolemDispenserPattern() {
/* 145 */     if (this.ironGolemDispenserPattern == null) {
/* 146 */       this
/*     */ 
/*     */ 
/*     */         
/* 150 */         .ironGolemDispenserPattern = BlockPatternBuilder.start().aisle(new String[] { "~ ~", "###", "~#~" }).where('#', CachedBlockPosition.matchesBlockState((Predicate)BlockStatePredicate.forBlock(Blocks.IRON_BLOCK))).where('~', pos -> pos.getBlockState().isAir()).build();
/*     */     }
/*     */     
/* 153 */     return this.ironGolemDispenserPattern;
/*     */   }
/*     */   
/*     */   private BlockPattern getIronGolemPattern() {
/* 157 */     if (this.ironGolemPattern == null) {
/* 158 */       this
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 163 */         .ironGolemPattern = BlockPatternBuilder.start().aisle(new String[] { "~^~", "###", "~#~" }).where('^', CachedBlockPosition.matchesBlockState(IS_GOLEM_HEAD_PREDICATE)).where('#', CachedBlockPosition.matchesBlockState((Predicate)BlockStatePredicate.forBlock(Blocks.IRON_BLOCK))).where('~', pos -> pos.getBlockState().isAir()).build();
/*     */     }
/*     */     
/* 166 */     return this.ironGolemPattern;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CarvedPumpkinBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */