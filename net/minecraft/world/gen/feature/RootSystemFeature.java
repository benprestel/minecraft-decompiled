/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class RootSystemFeature extends Feature<RootSystemFeatureConfig> {
/*     */   public RootSystemFeature(Codec<RootSystemFeatureConfig> codec) {
/*  17 */     super(codec);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<RootSystemFeatureConfig> context) {
/*  22 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  23 */     BlockPos blockPos = context.getOrigin();
/*  24 */     if (!structureWorldAccess.getBlockState(blockPos).isAir()) {
/*  25 */       return false;
/*     */     }
/*  27 */     Random random = context.getRandom();
/*  28 */     BlockPos blockPos2 = context.getOrigin();
/*  29 */     RootSystemFeatureConfig rootSystemFeatureConfig = (RootSystemFeatureConfig)context.getConfig();
/*  30 */     BlockPos.Mutable mutable = blockPos2.mutableCopy();
/*  31 */     if (generateTreeAndRoots(structureWorldAccess, context.getGenerator(), rootSystemFeatureConfig, random, mutable, blockPos2)) {
/*  32 */       generateHangingRoots(structureWorldAccess, rootSystemFeatureConfig, random, blockPos2, mutable);
/*     */     }
/*     */     
/*  35 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean hasSpaceForTree(StructureWorldAccess world, RootSystemFeatureConfig config, BlockPos pos) {
/*  40 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/*  42 */     for (int i = 1; i <= config.requiredVerticalSpaceForTree; i++) {
/*  43 */       mutable.move(Direction.UP);
/*  44 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/*  45 */       if (!isAirOrWater(blockState, i, config.allowedVerticalWaterForTree)) {
/*  46 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  50 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean isAirOrWater(BlockState state, int height, int allowedVerticalWaterForTree) {
/*  54 */     if (state.isAir()) {
/*  55 */       return true;
/*     */     }
/*  57 */     int i = height + 1;
/*  58 */     return (i <= allowedVerticalWaterForTree && state.getFluidState().isIn(FluidTags.WATER));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean generateTreeAndRoots(StructureWorldAccess world, ChunkGenerator generator, RootSystemFeatureConfig config, Random random, BlockPos.Mutable mutablePos, BlockPos pos) {
/*  65 */     for (int i = 0; i < config.maxRootColumnHeight; i++) {
/*  66 */       mutablePos.move(Direction.UP);
/*  67 */       if (config.predicate.test(world, mutablePos) && hasSpaceForTree(world, config, (BlockPos)mutablePos)) {
/*  68 */         BlockPos blockPos = mutablePos.down();
/*  69 */         if (world.getFluidState(blockPos).isIn(FluidTags.LAVA) || !world.getBlockState(blockPos).isSolid()) {
/*  70 */           return false;
/*     */         }
/*     */         
/*  73 */         if (((PlacedFeature)config.feature.value()).generateUnregistered(world, generator, random, (BlockPos)mutablePos)) {
/*  74 */           generateRootsColumn(pos, pos.getY() + i, world, config, random);
/*  75 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  80 */     return false;
/*     */   }
/*     */   
/*     */   private static void generateRootsColumn(BlockPos pos, int maxY, StructureWorldAccess world, RootSystemFeatureConfig config, Random random) {
/*  84 */     int i = pos.getX();
/*  85 */     int j = pos.getZ();
/*  86 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/*  88 */     for (int k = pos.getY(); k < maxY; k++) {
/*  89 */       generateRoots(world, config, random, i, j, mutable.set(i, k, j));
/*     */     }
/*     */   }
/*     */   
/*     */   private static void generateRoots(StructureWorldAccess world, RootSystemFeatureConfig config, Random random, int x, int z, BlockPos.Mutable mutablePos) {
/*  94 */     int i = config.rootRadius;
/*  95 */     Predicate<BlockState> predicate = state -> state.isIn(rootSystemFeatureConfig.rootReplaceable);
/*     */     
/*  97 */     for (int j = 0; j < config.rootPlacementAttempts; j++) {
/*  98 */       mutablePos.set((Vec3i)mutablePos, random.nextInt(i) - random.nextInt(i), 0, random.nextInt(i) - random.nextInt(i));
/*  99 */       if (predicate.test(world.getBlockState((BlockPos)mutablePos))) {
/* 100 */         world.setBlockState((BlockPos)mutablePos, config.rootStateProvider.get(random, (BlockPos)mutablePos), 2);
/*     */       }
/*     */       
/* 103 */       mutablePos.setX(x);
/* 104 */       mutablePos.setZ(z);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void generateHangingRoots(StructureWorldAccess world, RootSystemFeatureConfig config, Random random, BlockPos pos, BlockPos.Mutable mutablePos) {
/* 109 */     int i = config.hangingRootRadius;
/* 110 */     int j = config.hangingRootVerticalSpan;
/*     */     
/* 112 */     for (int k = 0; k < config.hangingRootPlacementAttempts; k++) {
/* 113 */       mutablePos.set((Vec3i)pos, random.nextInt(i) - random.nextInt(i), random.nextInt(j) - random.nextInt(j), random.nextInt(i) - random.nextInt(i));
/* 114 */       if (world.isAir((BlockPos)mutablePos)) {
/* 115 */         BlockState blockState = config.hangingRootStateProvider.get(random, (BlockPos)mutablePos);
/* 116 */         if (blockState.canPlaceAt((WorldView)world, (BlockPos)mutablePos) && world.getBlockState(mutablePos.up()).isSideSolidFullSquare((BlockView)world, (BlockPos)mutablePos, Direction.DOWN))
/* 117 */           world.setBlockState((BlockPos)mutablePos, blockState, 2); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RootSystemFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */