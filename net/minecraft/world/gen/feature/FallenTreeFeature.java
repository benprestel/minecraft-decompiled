/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.PillarBlock;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ import net.minecraft.world.gen.treedecorator.TreeDecorator;
/*     */ 
/*     */ public class FallenTreeFeature
/*     */   extends Feature<FallenTreeFeatureConfig> {
/*     */   private static final int field_57808 = 1;
/*     */   private static final int field_57811 = 2;
/*     */   private static final int field_57812 = 5;
/*     */   
/*     */   public FallenTreeFeature(Codec<FallenTreeFeatureConfig> codec) {
/*  29 */     super(codec);
/*     */   }
/*     */   private static final int field_57813 = 2; private static final int field_57809 = 2; private static final int field_57810 = 19;
/*     */   
/*     */   public boolean generate(FeatureContext<FallenTreeFeatureConfig> context) {
/*  34 */     generate((FallenTreeFeatureConfig)context.getConfig(), context.getOrigin(), context.getWorld(), context.getRandom());
/*  35 */     return true;
/*     */   }
/*     */   
/*     */   private void generate(FallenTreeFeatureConfig config, BlockPos pos, StructureWorldAccess world, Random random) {
/*  39 */     generateStump(config, world, random, pos.mutableCopy());
/*  40 */     Direction direction = Direction.Type.HORIZONTAL.random(random);
/*  41 */     int i = config.logLength.get(random) - 2;
/*  42 */     BlockPos.Mutable mutable = pos.offset(direction, 2 + random.nextInt(2)).mutableCopy();
/*  43 */     moveToGroundPos(world, mutable);
/*  44 */     if (canPlaceLog(world, i, mutable, direction)) {
/*  45 */       generateLog(config, world, random, i, mutable, direction);
/*     */     }
/*     */   }
/*     */   
/*     */   private void moveToGroundPos(StructureWorldAccess world, BlockPos.Mutable pos) {
/*  50 */     pos.move(Direction.UP, 1);
/*     */     
/*  52 */     for (int i = 0; i < 6; i++) {
/*  53 */       if (canReplaceAndHasSolidBelow((WorldAccess)world, (BlockPos)pos)) {
/*     */         return;
/*     */       }
/*     */       
/*  57 */       pos.move(Direction.DOWN);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateStump(FallenTreeFeatureConfig config, StructureWorldAccess world, Random random, BlockPos.Mutable pos) {
/*  62 */     BlockPos blockPos = setBlockStateAndGetPos(config, world, random, pos, Function.identity());
/*  63 */     applyDecorators(world, random, Set.of(blockPos), config.stumpDecorators);
/*     */   }
/*     */   
/*     */   private boolean canPlaceLog(StructureWorldAccess world, int length, BlockPos.Mutable pos, Direction direction) {
/*  67 */     int i = 0;
/*     */     
/*  69 */     for (int j = 0; j < length; j++) {
/*  70 */       if (!TreeFeature.canReplace((TestableWorld)world, (BlockPos)pos)) {
/*  71 */         return false;
/*     */       }
/*     */       
/*  74 */       if (!isSolidBelow((WorldAccess)world, (BlockPos)pos)) {
/*  75 */         if (++i > 2) {
/*  76 */           return false;
/*     */         }
/*     */       } else {
/*  79 */         i = 0;
/*     */       } 
/*     */       
/*  82 */       pos.move(direction);
/*     */     } 
/*     */     
/*  85 */     pos.move(direction.getOpposite(), length);
/*  86 */     return true;
/*     */   }
/*     */   
/*     */   private void generateLog(FallenTreeFeatureConfig config, StructureWorldAccess world, Random random, int length, BlockPos.Mutable pos, Direction direction) {
/*  90 */     Set<BlockPos> set = new HashSet<>();
/*     */     
/*  92 */     for (int i = 0; i < length; i++) {
/*  93 */       set.add(setBlockStateAndGetPos(config, world, random, pos, createAxisApplier(direction)));
/*  94 */       pos.move(direction);
/*     */     } 
/*     */     
/*  97 */     applyDecorators(world, random, set, config.logDecorators);
/*     */   }
/*     */   
/*     */   private boolean canReplaceAndHasSolidBelow(WorldAccess world, BlockPos pos) {
/* 101 */     return (TreeFeature.canReplace((TestableWorld)world, pos) && isSolidBelow(world, pos));
/*     */   }
/*     */   
/*     */   private boolean isSolidBelow(WorldAccess world, BlockPos pos) {
/* 105 */     return world.getBlockState(pos.down()).isSideSolidFullSquare((BlockView)world, pos, Direction.UP);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private BlockPos setBlockStateAndGetPos(FallenTreeFeatureConfig config, StructureWorldAccess world, Random random, BlockPos.Mutable pos, Function<BlockState, BlockState> stateFunction) {
/* 111 */     world.setBlockState((BlockPos)pos, stateFunction.apply(config.trunkProvider.get(random, (BlockPos)pos)), 3);
/* 112 */     markBlocksAboveForPostProcessing(world, (BlockPos)pos);
/* 113 */     return pos.toImmutable();
/*     */   }
/*     */   
/*     */   private void applyDecorators(StructureWorldAccess world, Random random, Set<BlockPos> positions, List<TreeDecorator> decorators) {
/* 117 */     if (!decorators.isEmpty()) {
/* 118 */       TreeDecorator.Generator generator = new TreeDecorator.Generator((TestableWorld)world, createStatePlacer(world), random, positions, Set.of(), Set.of());
/* 119 */       decorators.forEach(decorator -> decorator.generate(generator));
/*     */     } 
/*     */   }
/*     */   
/*     */   private BiConsumer<BlockPos, BlockState> createStatePlacer(StructureWorldAccess world) {
/* 124 */     return (pos, state) -> structureWorldAccess.setBlockState(pos, state, 19);
/*     */   }
/*     */   
/*     */   private static Function<BlockState, BlockState> createAxisApplier(Direction direction) {
/* 128 */     return state -> (BlockState)state.withIfExists((Property)PillarBlock.AXIS, (Comparable)direction.getAxis());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FallenTreeFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */