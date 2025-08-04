/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class VegetationPatchFeature extends Feature<VegetationPatchFeatureConfig> {
/*     */   public VegetationPatchFeature(Codec<VegetationPatchFeatureConfig> codec) {
/*  19 */     super(codec);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<VegetationPatchFeatureConfig> context) {
/*  24 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  25 */     VegetationPatchFeatureConfig vegetationPatchFeatureConfig = (VegetationPatchFeatureConfig)context.getConfig();
/*  26 */     Random random = context.getRandom();
/*  27 */     BlockPos blockPos = context.getOrigin();
/*  28 */     Predicate<BlockState> predicate = state -> state.isIn(vegetationPatchFeatureConfig.replaceable);
/*  29 */     int i = vegetationPatchFeatureConfig.horizontalRadius.get(random) + 1;
/*  30 */     int j = vegetationPatchFeatureConfig.horizontalRadius.get(random) + 1;
/*  31 */     Set<BlockPos> set = placeGroundAndGetPositions(structureWorldAccess, vegetationPatchFeatureConfig, random, blockPos, predicate, i, j);
/*  32 */     generateVegetation(context, structureWorldAccess, vegetationPatchFeatureConfig, random, set, i, j);
/*  33 */     return !set.isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Set<BlockPos> placeGroundAndGetPositions(StructureWorldAccess world, VegetationPatchFeatureConfig config, Random random, BlockPos pos, Predicate<BlockState> replaceable, int radiusX, int radiusZ) {
/*  39 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*  40 */     BlockPos.Mutable mutable2 = mutable.mutableCopy();
/*  41 */     Direction direction = config.surface.getDirection();
/*  42 */     Direction direction2 = direction.getOpposite();
/*  43 */     Set<BlockPos> set = new HashSet<>();
/*     */     
/*  45 */     for (int i = -radiusX; i <= radiusX; i++) {
/*  46 */       boolean bl = (i == -radiusX || i == radiusX);
/*     */       
/*  48 */       for (int j = -radiusZ; j <= radiusZ; j++) {
/*  49 */         boolean bl2 = (j == -radiusZ || j == radiusZ);
/*  50 */         boolean bl3 = (bl || bl2);
/*  51 */         boolean bl4 = (bl && bl2);
/*  52 */         boolean bl5 = (bl3 && !bl4);
/*  53 */         if (!bl4 && (!bl5 || (config.extraEdgeColumnChance != 0.0F && random.nextFloat() <= config.extraEdgeColumnChance))) {
/*  54 */           mutable.set((Vec3i)pos, i, 0, j);
/*     */           int k;
/*  56 */           for (k = 0; world.testBlockState((BlockPos)mutable, AbstractBlock.AbstractBlockState::isAir) && k < config.verticalRange; k++) {
/*  57 */             mutable.move(direction);
/*     */           }
/*     */           
/*  60 */           for (k = 0; world.testBlockState((BlockPos)mutable, state -> !state.isAir()) && k < config.verticalRange; k++) {
/*  61 */             mutable.move(direction2);
/*     */           }
/*     */           
/*  64 */           mutable2.set((Vec3i)mutable, config.surface.getDirection());
/*  65 */           BlockState blockState = world.getBlockState((BlockPos)mutable2);
/*  66 */           if (world.isAir((BlockPos)mutable) && blockState.isSideSolidFullSquare((BlockView)world, (BlockPos)mutable2, config.surface.getDirection().getOpposite())) {
/*  67 */             int l = config.depth.get(random) + ((config.extraBottomBlockChance > 0.0F && random.nextFloat() < config.extraBottomBlockChance) ? 1 : 0);
/*  68 */             BlockPos blockPos = mutable2.toImmutable();
/*  69 */             boolean bl6 = placeGround(world, config, replaceable, random, mutable2, l);
/*  70 */             if (bl6) {
/*  71 */               set.add(blockPos);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  78 */     return set;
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
/*     */   protected void generateVegetation(FeatureContext<VegetationPatchFeatureConfig> context, StructureWorldAccess world, VegetationPatchFeatureConfig config, Random random, Set<BlockPos> positions, int radiusX, int radiusZ) {
/*  90 */     for (BlockPos blockPos : positions) {
/*  91 */       if (config.vegetationChance > 0.0F && random.nextFloat() < config.vegetationChance) {
/*  92 */         generateVegetationFeature(world, config, context.getGenerator(), random, blockPos);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean generateVegetationFeature(StructureWorldAccess world, VegetationPatchFeatureConfig config, ChunkGenerator generator, Random random, BlockPos pos) {
/* 100 */     return ((PlacedFeature)config.vegetationFeature.value()).generateUnregistered(world, generator, random, pos.offset(config.surface.getDirection().getOpposite()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean placeGround(StructureWorldAccess world, VegetationPatchFeatureConfig config, Predicate<BlockState> replaceable, Random random, BlockPos.Mutable pos, int depth) {
/* 106 */     for (int i = 0; i < depth; i++) {
/* 107 */       BlockState blockState = config.groundState.get(random, (BlockPos)pos);
/* 108 */       BlockState blockState2 = world.getBlockState((BlockPos)pos);
/* 109 */       if (!blockState.isOf(blockState2.getBlock())) {
/* 110 */         if (!replaceable.test(blockState2)) {
/* 111 */           return (i != 0);
/*     */         }
/*     */         
/* 114 */         world.setBlockState((BlockPos)pos, blockState, 2);
/* 115 */         pos.move(config.surface.getDirection());
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\VegetationPatchFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */