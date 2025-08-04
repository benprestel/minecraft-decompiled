/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.world.gen.feature.size.FeatureSize;
/*     */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*     */ import net.minecraft.world.gen.root.RootPlacer;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*     */ import net.minecraft.world.gen.treedecorator.TreeDecorator;
/*     */ import net.minecraft.world.gen.trunk.TrunkPlacer;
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
/*     */ public class Builder
/*     */ {
/*     */   public final BlockStateProvider trunkProvider;
/*     */   private final TrunkPlacer trunkPlacer;
/*     */   public final BlockStateProvider foliageProvider;
/*     */   private final FoliagePlacer foliagePlacer;
/*     */   private final Optional<RootPlacer> rootPlacer;
/*     */   private BlockStateProvider dirtProvider;
/*     */   private final FeatureSize minimumSize;
/*     */   private List<TreeDecorator> decorators;
/*     */   private boolean ignoreVines;
/*     */   private boolean forceDirt;
/*     */   
/*     */   public Builder(BlockStateProvider trunkProvider, TrunkPlacer trunkPlacer, BlockStateProvider foliageProvider, FoliagePlacer foliagePlacer, Optional<RootPlacer> rootPlacer, FeatureSize minimumSize) {
/*  87 */     this.decorators = (List<TreeDecorator>)ImmutableList.of(); this.trunkProvider = trunkProvider;
/*  88 */     this.trunkPlacer = trunkPlacer;
/*  89 */     this.foliageProvider = foliageProvider;
/*  90 */     this.dirtProvider = (BlockStateProvider)BlockStateProvider.of(Blocks.DIRT);
/*  91 */     this.foliagePlacer = foliagePlacer;
/*  92 */     this.rootPlacer = rootPlacer;
/*  93 */     this.minimumSize = minimumSize;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Builder(BlockStateProvider trunkProvider, TrunkPlacer trunkPlacer, BlockStateProvider foliageProvider, FoliagePlacer foliagePlacer, FeatureSize minimumSize) {
/*  99 */     this(trunkProvider, trunkPlacer, foliageProvider, foliagePlacer, Optional.empty(), minimumSize);
/*     */   }
/*     */   
/*     */   public Builder dirtProvider(BlockStateProvider dirtProvider) {
/* 103 */     this.dirtProvider = dirtProvider;
/* 104 */     return this;
/*     */   }
/*     */   
/*     */   public Builder decorators(List<TreeDecorator> decorators) {
/* 108 */     this.decorators = decorators;
/* 109 */     return this;
/*     */   }
/*     */   
/*     */   public Builder ignoreVines() {
/* 113 */     this.ignoreVines = true;
/* 114 */     return this;
/*     */   }
/*     */   
/*     */   public Builder forceDirt() {
/* 118 */     this.forceDirt = true;
/* 119 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public TreeFeatureConfig build() {
/* 124 */     return new TreeFeatureConfig(this.trunkProvider, this.trunkPlacer, this.foliageProvider, this.foliagePlacer, this.rootPlacer, this.dirtProvider, this.minimumSize, this.decorators, this.ignoreVines, this.forceDirt);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\TreeFeatureConfig$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */