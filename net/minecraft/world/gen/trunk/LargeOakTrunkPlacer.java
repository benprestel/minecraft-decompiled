/*     */ package net.minecraft.world.gen.trunk;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*     */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*     */ 
/*     */ public class LargeOakTrunkPlacer extends TrunkPlacer {
/*     */   public static final MapCodec<LargeOakTrunkPlacer> CODEC;
/*     */   
/*     */   static {
/*  21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).apply((Applicative)instance, LargeOakTrunkPlacer::new));
/*     */   }
/*     */   private static final double field_31524 = 0.618D;
/*     */   private static final double field_31525 = 1.382D;
/*     */   private static final double field_31526 = 0.381D;
/*     */   private static final double field_31527 = 0.328D;
/*     */   
/*     */   public LargeOakTrunkPlacer(int i, int j, int k) {
/*  29 */     super(i, j, k);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TrunkPlacerType<?> getType() {
/*  34 */     return TrunkPlacerType.FANCY_TRUNK_PLACER;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/*  41 */     int i = 5;
/*  42 */     int j = height + 2;
/*  43 */     int k = MathHelper.floor(j * 0.618D);
/*  44 */     setToDirt(world, replacer, random, startPos.down(), config);
/*  45 */     double d = 1.0D;
/*  46 */     int l = Math.min(1, MathHelper.floor(1.382D + Math.pow(1.0D * j / 13.0D, 2.0D)));
/*  47 */     int m = startPos.getY() + k;
/*  48 */     int n = j - 5;
/*  49 */     List<BranchPosition> list = Lists.newArrayList();
/*  50 */     list.add(new BranchPosition(startPos.up(n), m));
/*     */     
/*  52 */     for (; n >= 0; n--) {
/*  53 */       float f = shouldGenerateBranch(j, n);
/*  54 */       if (f >= 0.0F) {
/*  55 */         for (int o = 0; o < l; o++) {
/*  56 */           double e = 1.0D;
/*  57 */           double g = 1.0D * f * (random.nextFloat() + 0.328D);
/*  58 */           double h = (random.nextFloat() * 2.0F) * Math.PI;
/*  59 */           double p = g * Math.sin(h) + 0.5D;
/*  60 */           double q = g * Math.cos(h) + 0.5D;
/*  61 */           BlockPos blockPos = startPos.add(MathHelper.floor(p), n - 1, MathHelper.floor(q));
/*  62 */           BlockPos blockPos2 = blockPos.up(5);
/*  63 */           if (makeOrCheckBranch(world, replacer, random, blockPos, blockPos2, false, config)) {
/*  64 */             int r = startPos.getX() - blockPos.getX();
/*  65 */             int s = startPos.getZ() - blockPos.getZ();
/*  66 */             double t = blockPos.getY() - Math.sqrt((r * r + s * s)) * 0.381D;
/*  67 */             int u = (t > m) ? m : (int)t;
/*  68 */             BlockPos blockPos3 = new BlockPos(startPos.getX(), u, startPos.getZ());
/*  69 */             if (makeOrCheckBranch(world, replacer, random, blockPos3, blockPos, false, config)) {
/*  70 */               list.add(new BranchPosition(blockPos, blockPos3.getY()));
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/*  77 */     makeOrCheckBranch(world, replacer, random, startPos, startPos.up(k), true, config);
/*  78 */     makeBranches(world, replacer, random, j, startPos, list, config);
/*  79 */     List<FoliagePlacer.TreeNode> list2 = Lists.newArrayList();
/*     */     
/*  81 */     for (BranchPosition branchPosition : list) {
/*  82 */       if (isHighEnough(j, branchPosition.getEndY() - startPos.getY())) {
/*  83 */         list2.add(branchPosition.node);
/*     */       }
/*     */     } 
/*     */     
/*  87 */     return list2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean makeOrCheckBranch(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos startPos, BlockPos branchPos, boolean make, TreeFeatureConfig config) {
/*  93 */     if (!make && Objects.equals(startPos, branchPos)) {
/*  94 */       return true;
/*     */     }
/*  96 */     BlockPos blockPos = branchPos.add(-startPos.getX(), -startPos.getY(), -startPos.getZ());
/*  97 */     int i = getLongestSide(blockPos);
/*  98 */     float f = blockPos.getX() / i;
/*  99 */     float g = blockPos.getY() / i;
/* 100 */     float h = blockPos.getZ() / i;
/*     */     
/* 102 */     for (int j = 0; j <= i; j++) {
/* 103 */       BlockPos blockPos2 = startPos.add(MathHelper.floor(0.5F + j * f), MathHelper.floor(0.5F + j * g), MathHelper.floor(0.5F + j * h));
/* 104 */       if (make) {
/* 105 */         getAndSetState(world, replacer, random, blockPos2, config, state -> (BlockState)state.withIfExists((Property)PillarBlock.AXIS, (Comparable)getLogAxis(blockPos, blockPos2)));
/* 106 */       } else if (!canReplaceOrIsLog(world, blockPos2)) {
/* 107 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/* 111 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getLongestSide(BlockPos offset) {
/* 116 */     int i = MathHelper.abs(offset.getX());
/* 117 */     int j = MathHelper.abs(offset.getY());
/* 118 */     int k = MathHelper.abs(offset.getZ());
/* 119 */     return Math.max(i, Math.max(j, k));
/*     */   }
/*     */   
/*     */   private Direction.Axis getLogAxis(BlockPos branchStart, BlockPos branchEnd) {
/* 123 */     Direction.Axis axis = Direction.Axis.Y;
/* 124 */     int i = Math.abs(branchEnd.getX() - branchStart.getX());
/* 125 */     int j = Math.abs(branchEnd.getZ() - branchStart.getZ());
/* 126 */     int k = Math.max(i, j);
/* 127 */     if (k > 0) {
/* 128 */       if (i == k) {
/* 129 */         axis = Direction.Axis.X;
/*     */       } else {
/* 131 */         axis = Direction.Axis.Z;
/*     */       } 
/*     */     }
/*     */     
/* 135 */     return axis;
/*     */   }
/*     */   
/*     */   private boolean isHighEnough(int treeHeight, int height) {
/* 139 */     return (height >= treeHeight * 0.2D);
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
/*     */   private void makeBranches(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int treeHeight, BlockPos startPos, List<BranchPosition> branchPositions, TreeFeatureConfig config) {
/* 151 */     for (BranchPosition branchPosition : branchPositions) {
/* 152 */       int i = branchPosition.getEndY();
/* 153 */       BlockPos blockPos = new BlockPos(startPos.getX(), i, startPos.getZ());
/* 154 */       if (!blockPos.equals(branchPosition.node.getCenter()) && isHighEnough(treeHeight, i - startPos.getY())) {
/* 155 */         makeOrCheckBranch(world, replacer, random, blockPos, branchPosition.node.getCenter(), true, config);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static float shouldGenerateBranch(int treeHeight, int height) {
/* 164 */     if (height < treeHeight * 0.3F) {
/* 165 */       return -1.0F;
/*     */     }
/* 167 */     float f = treeHeight / 2.0F;
/* 168 */     float g = f - height;
/* 169 */     float h = MathHelper.sqrt(f * f - g * g);
/* 170 */     if (g == 0.0F) {
/* 171 */       h = f;
/* 172 */     } else if (Math.abs(g) >= f) {
/* 173 */       return 0.0F;
/*     */     } 
/*     */     
/* 176 */     return h * 0.5F;
/*     */   }
/*     */   
/*     */   private static class BranchPosition
/*     */   {
/*     */     final FoliagePlacer.TreeNode node;
/*     */     private final int endY;
/*     */     
/*     */     public BranchPosition(BlockPos pos, int width) {
/* 185 */       this.node = new FoliagePlacer.TreeNode(pos, 0, false);
/* 186 */       this.endY = width;
/*     */     }
/*     */     
/*     */     public int getEndY() {
/* 190 */       return this.endY;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\LargeOakTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */