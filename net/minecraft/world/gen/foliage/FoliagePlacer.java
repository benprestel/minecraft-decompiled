/*     */ package net.minecraft.world.gen.foliage;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*     */ 
/*     */ public abstract class FoliagePlacer {
/*     */   public static final Codec<FoliagePlacer> TYPE_CODEC = Registries.FOLIAGE_PLACER_TYPE.getCodec().dispatch(FoliagePlacer::getType, FoliagePlacerType::getCodec);
/*     */   protected final IntProvider radius;
/*     */   protected final IntProvider offset;
/*     */   
/*     */   protected static <P extends FoliagePlacer> Products.P2<RecordCodecBuilder.Mu<P>, IntProvider, IntProvider> fillFoliagePlacerFields(RecordCodecBuilder.Instance<P> instance) {
/*  25 */     return instance.group(
/*  26 */         (App)IntProvider.createValidatingCodec(0, 16).fieldOf("radius").forGetter(placer -> placer.radius), 
/*  27 */         (App)IntProvider.createValidatingCodec(0, 16).fieldOf("offset").forGetter(placer -> placer.offset));
/*     */   }
/*     */ 
/*     */   
/*     */   public FoliagePlacer(IntProvider radius, IntProvider offset) {
/*  32 */     this.radius = radius;
/*  33 */     this.offset = offset;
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
/*     */   public void generate(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, TreeNode treeNode, int foliageHeight, int radius) {
/*  48 */     generate(world, placer, random, config, trunkHeight, treeNode, foliageHeight, radius, getRandomOffset(random));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRandomRadius(Random random, int baseHeight) {
/*  69 */     return this.radius.get(random);
/*     */   }
/*     */   
/*     */   private int getRandomOffset(Random random) {
/*  73 */     return this.offset.get(random);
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
/*     */   protected boolean isPositionInvalid(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/*     */     int i;
/*     */     int j;
/*  87 */     if (giantTrunk) {
/*  88 */       i = Math.min(Math.abs(dx), Math.abs(dx - 1));
/*  89 */       j = Math.min(Math.abs(dz), Math.abs(dz - 1));
/*     */     } else {
/*  91 */       i = Math.abs(dx);
/*  92 */       j = Math.abs(dz);
/*     */     } 
/*     */     
/*  95 */     return isInvalidForLeaves(random, i, y, j, radius, giantTrunk);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void generateSquare(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, BlockPos centerPos, int radius, int y, boolean giantTrunk) {
/* 104 */     int i = giantTrunk ? 1 : 0;
/* 105 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 107 */     for (int j = -radius; j <= radius + i; j++) {
/* 108 */       for (int k = -radius; k <= radius + i; k++) {
/* 109 */         if (!isPositionInvalid(random, j, y, k, radius, giantTrunk)) {
/* 110 */           mutable.set((Vec3i)centerPos, j, y, k);
/* 111 */           placeFoliageBlock(world, placer, random, config, (BlockPos)mutable);
/*     */         } 
/*     */       } 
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
/*     */   protected final void generateSquareWithHangingLeaves(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, BlockPos centerPos, int radius, int y, boolean giantTrunk, float hangingLeavesChance, float hangingLeavesExtensionChance)
/*     */   {
/* 129 */     generateSquare(world, placer, random, config, centerPos, radius, y, giantTrunk);
/* 130 */     int i = giantTrunk ? 1 : 0;
/* 131 */     BlockPos blockPos = centerPos.down();
/* 132 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 134 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 135 */       Direction direction2 = direction.rotateYClockwise();
/* 136 */       int j = (direction2.getDirection() == Direction.AxisDirection.POSITIVE) ? (radius + i) : radius;
/* 137 */       mutable.set((Vec3i)centerPos, 0, y - 1, 0).move(direction2, j).move(direction, -radius);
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
/* 149 */       for (int k = -radius; k < radius + i; ) {
/*     */         boolean bl = placer.hasPlacedBlock((BlockPos)mutable.move(Direction.UP));
/*     */         mutable.move(Direction.DOWN);
/*     */         if (bl && placeFoliageBlock(world, placer, random, config, hangingLeavesChance, blockPos, mutable)) {
/*     */           mutable.move(Direction.DOWN);
/*     */           placeFoliageBlock(world, placer, random, config, hangingLeavesExtensionChance, blockPos, mutable);
/*     */           mutable.move(Direction.UP);
/*     */         } 
/*     */       } 
/* 158 */     }  } private static boolean placeFoliageBlock(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, float chance, BlockPos origin, BlockPos.Mutable pos) { if (pos.getManhattanDistance((Vec3i)origin) >= 7) {
/* 159 */       return false;
/*     */     }
/* 161 */     return (random.nextFloat() > chance) ? false : placeFoliageBlock(world, placer, random, config, (BlockPos)pos); }
/*     */   
/*     */   protected abstract FoliagePlacerType<?> getType();
/*     */   
/*     */   protected static boolean placeFoliageBlock(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, BlockPos pos) {
/* 166 */     boolean bl = world.testBlockState(pos, state -> ((Boolean)state.get((Property)Properties.PERSISTENT, Boolean.valueOf(false))).booleanValue());
/* 167 */     if (bl || !TreeFeature.canReplace(world, pos))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 176 */       return false; } 
/*     */     BlockState blockState = config.foliageProvider.get(random, pos);
/*     */     if (blockState.contains((Property)Properties.WATERLOGGED))
/*     */       blockState = (BlockState)blockState.with((Property)Properties.WATERLOGGED, Boolean.valueOf(world.testFluidState(pos, fluidState -> fluidState.isEqualAndStill((Fluid)Fluids.WATER)))); 
/*     */     placer.placeBlock(pos, blockState);
/*     */     return true;
/*     */   }
/*     */   protected abstract void generate(TestableWorld paramTestableWorld, BlockPlacer paramBlockPlacer, Random paramRandom, TreeFeatureConfig paramTreeFeatureConfig, int paramInt1, TreeNode paramTreeNode, int paramInt2, int paramInt3, int paramInt4);
/*     */   public abstract int getRandomHeight(Random paramRandom, int paramInt, TreeFeatureConfig paramTreeFeatureConfig);
/*     */   protected abstract boolean isInvalidForLeaves(Random paramRandom, int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean);
/*     */   
/*     */   public static interface BlockPlacer {
/*     */     void placeBlock(BlockPos param1BlockPos, BlockState param1BlockState);
/*     */     
/*     */     boolean hasPlacedBlock(BlockPos param1BlockPos); }
/*     */   
/*     */   public static final class TreeNode { private final BlockPos center;
/*     */     
/*     */     public TreeNode(BlockPos center, int foliageRadius, boolean giantTrunk) {
/* 195 */       this.center = center;
/* 196 */       this.foliageRadius = foliageRadius;
/* 197 */       this.giantTrunk = giantTrunk;
/*     */     }
/*     */     private final int foliageRadius; private final boolean giantTrunk;
/*     */     public BlockPos getCenter() {
/* 201 */       return this.center;
/*     */     }
/*     */     
/*     */     public int getFoliageRadius() {
/* 205 */       return this.foliageRadius;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isGiantTrunk() {
/* 212 */       return this.giantTrunk;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\FoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */