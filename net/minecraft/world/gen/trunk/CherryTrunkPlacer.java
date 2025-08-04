/*     */ package net.minecraft.world.gen.trunk;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.PillarBlock;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*     */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*     */ 
/*     */ public class CherryTrunkPlacer extends TrunkPlacer {
/*     */   private static final Codec<UniformIntProvider> BRANCH_START_OFFSET_FROM_TOP_CODEC;
/*     */   
/*     */   static {
/*  31 */     BRANCH_START_OFFSET_FROM_TOP_CODEC = UniformIntProvider.CODEC.codec().validate(branchStartOffsetFromTop -> (branchStartOffsetFromTop.getMax() - branchStartOffsetFromTop.getMin() < 1) ? DataResult.error(()) : DataResult.success(branchStartOffsetFromTop)); CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).and(instance.group((App)IntProvider.createValidatingCodec(1, 3).fieldOf("branch_count").forGetter(()), (App)IntProvider.createValidatingCodec(2, 16).fieldOf("branch_horizontal_length").forGetter(()), (App)IntProvider.createValidatingCodec(-16, 0, BRANCH_START_OFFSET_FROM_TOP_CODEC).fieldOf("branch_start_offset_from_top").forGetter(()), (App)IntProvider.createValidatingCodec(-16, 16).fieldOf("branch_end_offset_from_top").forGetter(()))).apply((Applicative)instance, CherryTrunkPlacer::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<CherryTrunkPlacer> CODEC;
/*     */ 
/*     */ 
/*     */   
/*     */   private final IntProvider branchCount;
/*     */ 
/*     */ 
/*     */   
/*     */   private final IntProvider branchHorizontalLength;
/*     */ 
/*     */   
/*     */   private final UniformIntProvider branchStartOffsetFromTop;
/*     */ 
/*     */   
/*     */   private final UniformIntProvider secondBranchStartOffsetFromTop;
/*     */ 
/*     */   
/*     */   private final IntProvider branchEndOffsetFromTop;
/*     */ 
/*     */ 
/*     */   
/*     */   public CherryTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight, IntProvider branchCount, IntProvider branchHorizontalLength, UniformIntProvider branchStartOffsetFromTop, IntProvider branchEndOffsetFromTop) {
/*  59 */     super(baseHeight, firstRandomHeight, secondRandomHeight);
/*  60 */     this.branchCount = branchCount;
/*  61 */     this.branchHorizontalLength = branchHorizontalLength;
/*  62 */     this.branchStartOffsetFromTop = branchStartOffsetFromTop;
/*  63 */     this.secondBranchStartOffsetFromTop = UniformIntProvider.create(branchStartOffsetFromTop.getMin(), branchStartOffsetFromTop.getMax() - 1);
/*  64 */     this.branchEndOffsetFromTop = branchEndOffsetFromTop;
/*     */   }
/*     */ 
/*     */   
/*     */   protected TrunkPlacerType<?> getType() {
/*  69 */     return TrunkPlacerType.CHERRY_TRUNK_PLACER;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/*     */     int l;
/*  76 */     setToDirt(world, replacer, random, startPos.down(), config);
/*  77 */     int i = Math.max(0, height - 1 + this.branchStartOffsetFromTop.get(random));
/*  78 */     int j = Math.max(0, height - 1 + this.secondBranchStartOffsetFromTop.get(random));
/*  79 */     if (j >= i) {
/*  80 */       j++;
/*     */     }
/*     */     
/*  83 */     int k = this.branchCount.get(random);
/*  84 */     boolean bl = (k == 3);
/*  85 */     boolean bl2 = (k >= 2);
/*     */     
/*  87 */     if (bl) {
/*  88 */       l = height;
/*  89 */     } else if (bl2) {
/*  90 */       l = Math.max(i, j) + 1;
/*     */     } else {
/*  92 */       l = i + 1;
/*     */     } 
/*     */     
/*  95 */     for (int m = 0; m < l; m++) {
/*  96 */       getAndSetState(world, replacer, random, startPos.up(m), config);
/*     */     }
/*     */     
/*  99 */     List<FoliagePlacer.TreeNode> list = new ArrayList<>();
/* 100 */     if (bl) {
/* 101 */       list.add(new FoliagePlacer.TreeNode(startPos.up(l), 0, false));
/*     */     }
/*     */     
/* 104 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 105 */     Direction direction = Direction.Type.HORIZONTAL.random(random);
/* 106 */     Function<BlockState, BlockState> function = state -> (BlockState)state.withIfExists((Property)PillarBlock.AXIS, (Comparable)direction.getAxis());
/* 107 */     list.add(generateBranch(world, replacer, random, height, startPos, config, function, direction, i, (i < l - 1), mutable));
/* 108 */     if (bl2) {
/* 109 */       list.add(generateBranch(world, replacer, random, height, startPos, config, function, direction.getOpposite(), j, (j < l - 1), mutable));
/*     */     }
/*     */     
/* 112 */     return list;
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
/*     */   private FoliagePlacer.TreeNode generateBranch(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config, Function<BlockState, BlockState> withAxisFunction, Direction direction, int branchStartOffset, boolean branchBelowHeight, BlockPos.Mutable mutablePos) {
/* 128 */     mutablePos.set((Vec3i)startPos).move(Direction.UP, branchStartOffset);
/* 129 */     int i = height - 1 + this.branchEndOffsetFromTop.get(random);
/* 130 */     boolean bl = (branchBelowHeight || i < branchStartOffset);
/* 131 */     int j = this.branchHorizontalLength.get(random) + (bl ? 1 : 0);
/* 132 */     BlockPos blockPos = startPos.offset(direction, j).up(i);
/* 133 */     int k = bl ? 2 : 1;
/*     */     
/* 135 */     for (int l = 0; l < k; l++) {
/* 136 */       getAndSetState(world, replacer, random, (BlockPos)mutablePos.move(direction), config, withAxisFunction);
/*     */     }
/*     */     
/* 139 */     Direction direction2 = (blockPos.getY() > mutablePos.getY()) ? Direction.UP : Direction.DOWN;
/*     */     
/*     */     while (true)
/* 142 */     { int m = mutablePos.getManhattanDistance((Vec3i)blockPos);
/* 143 */       if (m == 0) {
/*     */         break;
/*     */       }
/*     */       
/* 147 */       float f = Math.abs(blockPos.getY() - mutablePos.getY()) / m;
/* 148 */       boolean bl2 = (random.nextFloat() < f);
/* 149 */       mutablePos.move(bl2 ? direction2 : direction);
/* 150 */       getAndSetState(world, replacer, random, (BlockPos)mutablePos, config, bl2 ? Function.<BlockState>identity() : withAxisFunction); }  return new FoliagePlacer.TreeNode(blockPos.up(), 0, false);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\CherryTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */