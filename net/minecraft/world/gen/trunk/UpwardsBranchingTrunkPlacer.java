/*     */ package net.minecraft.world.gen.trunk;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*     */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*     */ 
/*     */ public class UpwardsBranchingTrunkPlacer extends TrunkPlacer {
/*     */   public static final MapCodec<UpwardsBranchingTrunkPlacer> CODEC;
/*     */   private final IntProvider extraBranchSteps;
/*     */   private final float placeBranchPerLogProbability;
/*     */   private final IntProvider extraBranchLength;
/*     */   private final RegistryEntryList<Block> canGrowThrough;
/*     */   
/*     */   static {
/*  24 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).and(instance.group((App)IntProvider.POSITIVE_CODEC.fieldOf("extra_branch_steps").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("place_branch_per_log_probability").forGetter(()), (App)IntProvider.NON_NEGATIVE_CODEC.fieldOf("extra_branch_length").forGetter(()), (App)RegistryCodecs.entryList(RegistryKeys.BLOCK).fieldOf("can_grow_through").forGetter(()))).apply((Applicative)instance, UpwardsBranchingTrunkPlacer::new));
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UpwardsBranchingTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight, IntProvider extraBranchSteps, float placeBranchPerLogProbability, IntProvider extraBranchLength, RegistryEntryList<Block> canGrowThrough) {
/*  49 */     super(baseHeight, firstRandomHeight, secondRandomHeight);
/*  50 */     this.extraBranchSteps = extraBranchSteps;
/*  51 */     this.placeBranchPerLogProbability = placeBranchPerLogProbability;
/*  52 */     this.extraBranchLength = extraBranchLength;
/*  53 */     this.canGrowThrough = canGrowThrough;
/*     */   }
/*     */ 
/*     */   
/*     */   protected TrunkPlacerType<?> getType() {
/*  58 */     return TrunkPlacerType.UPWARDS_BRANCHING_TRUNK_PLACER;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/*  65 */     List<FoliagePlacer.TreeNode> list = Lists.newArrayList();
/*  66 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/*  68 */     for (int i = 0; i < height; i++) {
/*  69 */       int j = startPos.getY() + i;
/*  70 */       if (getAndSetState(world, replacer, random, (BlockPos)mutable.set(startPos.getX(), j, startPos.getZ()), config) && 
/*  71 */         i < height - 1 && random.nextFloat() < this.placeBranchPerLogProbability) {
/*     */         
/*  73 */         Direction direction = Direction.Type.HORIZONTAL.random(random);
/*  74 */         int k = this.extraBranchLength.get(random);
/*  75 */         int l = Math.max(0, k - this.extraBranchLength.get(random) - 1);
/*  76 */         int m = this.extraBranchSteps.get(random);
/*  77 */         generateExtraBranch(world, replacer, random, height, config, list, mutable, j, direction, l, m);
/*     */       } 
/*     */       
/*  80 */       if (i == height - 1) {
/*  81 */         list.add(new FoliagePlacer.TreeNode((BlockPos)mutable.set(startPos.getX(), j + 1, startPos.getZ()), 0, false));
/*     */       }
/*     */     } 
/*     */     
/*  85 */     return list;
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
/*     */   private void generateExtraBranch(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, TreeFeatureConfig config, List<FoliagePlacer.TreeNode> nodes, BlockPos.Mutable pos, int yOffset, Direction direction, int length, int steps) {
/* 101 */     int i = yOffset + length;
/* 102 */     int j = pos.getX();
/* 103 */     int k = pos.getZ();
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
/* 119 */     for (int l = length; l < height && steps > 0; ) { if (l >= 1) { int m = yOffset + l; j += direction.getOffsetX(); k += direction.getOffsetZ(); i = m; if (getAndSetState(world, replacer, random, (BlockPos)pos.set(j, m, k), config)) i++;  nodes.add(new FoliagePlacer.TreeNode(pos.toImmutable(), 0, false)); }  l++; steps--; }
/*     */ 
/*     */ 
/*     */     
/* 123 */     if (i - yOffset > 1) {
/* 124 */       BlockPos blockPos = new BlockPos(j, i, k);
/* 125 */       nodes.add(new FoliagePlacer.TreeNode(blockPos, 0, false));
/* 126 */       nodes.add(new FoliagePlacer.TreeNode(blockPos.down(2), 0, false));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canReplace(TestableWorld world, BlockPos pos) {
/* 132 */     return (super.canReplace(world, pos) || world.testBlockState(pos, state -> state.isIn(this.canGrowThrough)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\UpwardsBranchingTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */