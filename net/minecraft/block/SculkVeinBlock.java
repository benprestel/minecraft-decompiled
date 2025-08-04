/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Collection;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.SculkSpreadManager;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ 
/*     */ public class SculkVeinBlock extends MultifaceGrowthBlock implements SculkSpreadable {
/*     */   public static final MapCodec<SculkVeinBlock> CODEC = createCodec(SculkVeinBlock::new);
/*     */   private final MultifaceGrower allGrowTypeGrower;
/*     */   private final MultifaceGrower samePositionOnlyGrower;
/*     */   
/*     */   public MapCodec<SculkVeinBlock> getCodec() {
/*  27 */     return CODEC;
/*     */   }
/*     */   
/*     */   public SculkVeinBlock(AbstractBlock.Settings settings) {
/*  31 */     super(settings); this.allGrowTypeGrower = new MultifaceGrower(new SculkVeinGrowChecker(this, MultifaceGrower.GROW_TYPES)); this.samePositionOnlyGrower = new MultifaceGrower(new SculkVeinGrowChecker(this, new MultifaceGrower.GrowType[] { MultifaceGrower.GrowType.SAME_POSITION }));
/*     */   }
/*     */ 
/*     */   
/*     */   public MultifaceGrower getGrower() {
/*  36 */     return this.allGrowTypeGrower;
/*     */   }
/*     */   
/*     */   public MultifaceGrower getSamePositionOnlyGrower() {
/*  40 */     return this.samePositionOnlyGrower;
/*     */   }
/*     */   
/*     */   public static boolean place(WorldAccess world, BlockPos pos, BlockState state, Collection<Direction> directions) {
/*  44 */     boolean bl = false;
/*  45 */     BlockState blockState = Blocks.SCULK_VEIN.getDefaultState();
/*     */     
/*  47 */     for (Direction direction : directions) {
/*  48 */       if (canGrowOn((BlockView)world, pos, direction)) {
/*  49 */         blockState = (BlockState)blockState.with((Property)getProperty(direction), Boolean.valueOf(true));
/*  50 */         bl = true;
/*     */       } 
/*     */     } 
/*     */     
/*  54 */     if (!bl) {
/*  55 */       return false;
/*     */     }
/*  57 */     if (!state.getFluidState().isEmpty()) {
/*  58 */       blockState = (BlockState)blockState.with((Property)MultifaceBlock.WATERLOGGED, Boolean.valueOf(true));
/*     */     }
/*     */     
/*  61 */     world.setBlockState(pos, blockState, 3);
/*  62 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void spreadAtSamePosition(WorldAccess world, BlockState state, BlockPos pos, Random random) {
/*  68 */     if (!state.isOf(this))
/*  69 */       return;  for (Direction direction : DIRECTIONS) {
/*  70 */       BooleanProperty booleanProperty = getProperty(direction);
/*  71 */       if (((Boolean)state.get((Property)booleanProperty)).booleanValue() && world.getBlockState(pos.offset(direction)).isOf(Blocks.SCULK)) {
/*  72 */         state = (BlockState)state.with((Property)booleanProperty, Boolean.valueOf(false));
/*     */       }
/*     */     } 
/*     */     
/*  76 */     if (!hasAnyDirection(state)) {
/*  77 */       FluidState fluidState = world.getFluidState(pos);
/*  78 */       state = (fluidState.isEmpty() ? Blocks.AIR : Blocks.WATER).getDefaultState();
/*     */     } 
/*     */     
/*  81 */     world.setBlockState(pos, state, 3);
/*  82 */     super.spreadAtSamePosition(world, state, pos, random);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int spread(SculkSpreadManager.Cursor cursor, WorldAccess world, BlockPos catalystPos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock) {
/*  90 */     if (shouldConvertToBlock && convertToBlock(spreadManager, world, cursor.getPos(), random)) {
/*  91 */       return cursor.getCharge() - 1;
/*     */     }
/*  93 */     return (random.nextInt(spreadManager.getSpreadChance()) == 0) ? MathHelper.floor(cursor.getCharge() * 0.5F) : cursor.getCharge();
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean convertToBlock(SculkSpreadManager spreadManager, WorldAccess world, BlockPos pos, Random random) {
/*  98 */     BlockState blockState = world.getBlockState(pos);
/*  99 */     TagKey<Block> tagKey = spreadManager.getReplaceableTag();
/*     */     
/* 101 */     for (Direction direction : Direction.shuffle(random)) {
/* 102 */       if (!hasDirection(blockState, direction))
/* 103 */         continue;  BlockPos blockPos = pos.offset(direction);
/* 104 */       BlockState blockState2 = world.getBlockState(blockPos);
/* 105 */       if (!blockState2.isIn(tagKey))
/* 106 */         continue;  BlockState blockState3 = Blocks.SCULK.getDefaultState();
/* 107 */       world.setBlockState(blockPos, blockState3, 3);
/* 108 */       Block.pushEntitiesUpBeforeBlockChange(blockState2, blockState3, world, blockPos);
/* 109 */       world.playSound(null, blockPos, SoundEvents.BLOCK_SCULK_SPREAD, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 110 */       this.allGrowTypeGrower.grow(blockState3, world, blockPos, spreadManager.isWorldGen());
/* 111 */       Direction direction2 = direction.getOpposite();
/*     */       
/* 113 */       for (Direction direction3 : DIRECTIONS) {
/* 114 */         if (direction3 != direction2) {
/* 115 */           BlockPos blockPos2 = blockPos.offset(direction3);
/* 116 */           BlockState blockState4 = world.getBlockState(blockPos2);
/* 117 */           if (blockState4.isOf(this)) {
/* 118 */             spreadAtSamePosition(world, blockState4, blockPos2, random);
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 123 */       return true;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 128 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean veinCoversSculkReplaceable(WorldAccess world, BlockState state, BlockPos pos) {
/* 132 */     if (!state.isOf(Blocks.SCULK_VEIN)) {
/* 133 */       return false;
/*     */     }
/* 135 */     for (Direction direction : DIRECTIONS) {
/* 136 */       if (hasDirection(state, direction) && world.getBlockState(pos.offset(direction)).isIn(BlockTags.SCULK_REPLACEABLE)) {
/* 137 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 141 */     return false;
/*     */   }
/*     */   
/*     */   private class SculkVeinGrowChecker
/*     */     extends MultifaceGrower.LichenGrowChecker {
/*     */     private final MultifaceGrower.GrowType[] growTypes;
/*     */     
/*     */     public SculkVeinGrowChecker(SculkVeinBlock block, MultifaceGrower.GrowType... growTypes) {
/* 149 */       super(block);
/* 150 */       this.growTypes = growTypes;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canGrow(BlockView world, BlockPos pos, BlockPos growPos, Direction direction, BlockState state) {
/* 155 */       BlockState blockState = world.getBlockState(growPos.offset(direction));
/* 156 */       if (blockState.isOf(Blocks.SCULK) || blockState.isOf(Blocks.SCULK_CATALYST) || blockState.isOf(Blocks.MOVING_PISTON))
/*     */       {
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
/* 171 */         return false; }  if (pos.getManhattanDistance((Vec3i)growPos) == 2) {
/*     */         BlockPos blockPos = pos.offset(direction.getOpposite()); if (world.getBlockState(blockPos).isSideSolidFullSquare(world, blockPos, direction))
/*     */           return false; 
/*     */       }  FluidState fluidState = state.getFluidState();
/*     */       if (!fluidState.isEmpty() && !fluidState.isOf((Fluid)Fluids.WATER))
/*     */         return false; 
/* 177 */       return state.isIn(BlockTags.FIRE) ? false : ((state.isReplaceable() || super.canGrow(world, pos, growPos, direction, state))); } public MultifaceGrower.GrowType[] getGrowTypes() { return this.growTypes; }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean canGrow(BlockState state) {
/* 182 */       return !state.isOf(Blocks.SCULK_VEIN);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SculkVeinBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */