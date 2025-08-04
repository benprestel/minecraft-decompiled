/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function10;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.world.gen.feature.size.FeatureSize;
/*     */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*     */ import net.minecraft.world.gen.root.RootPlacer;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*     */ import net.minecraft.world.gen.treedecorator.TreeDecorator;
/*     */ import net.minecraft.world.gen.trunk.TrunkPlacer;
/*     */ 
/*     */ public class TreeFeatureConfig implements FeatureConfig {
/*     */   static {
/*  18 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("trunk_provider").forGetter(()), (App)TrunkPlacer.TYPE_CODEC.fieldOf("trunk_placer").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("foliage_provider").forGetter(()), (App)FoliagePlacer.TYPE_CODEC.fieldOf("foliage_placer").forGetter(()), (App)RootPlacer.TYPE_CODEC.optionalFieldOf("root_placer").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("dirt_provider").forGetter(()), (App)FeatureSize.TYPE_CODEC.fieldOf("minimum_size").forGetter(()), (App)TreeDecorator.TYPE_CODEC.listOf().fieldOf("decorators").forGetter(()), (App)Codec.BOOL.fieldOf("ignore_vines").orElse(Boolean.valueOf(false)).forGetter(()), (App)Codec.BOOL.fieldOf("force_dirt").orElse(Boolean.valueOf(false)).forGetter(())).apply((Applicative)instance, TreeFeatureConfig::new));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final Codec<TreeFeatureConfig> CODEC;
/*     */ 
/*     */   
/*     */   public final BlockStateProvider trunkProvider;
/*     */ 
/*     */   
/*     */   public final BlockStateProvider dirtProvider;
/*     */ 
/*     */   
/*     */   public final TrunkPlacer trunkPlacer;
/*     */ 
/*     */   
/*     */   public final BlockStateProvider foliageProvider;
/*     */ 
/*     */   
/*     */   public final FoliagePlacer foliagePlacer;
/*     */ 
/*     */   
/*     */   public final Optional<RootPlacer> rootPlacer;
/*     */ 
/*     */   
/*     */   public final FeatureSize minimumSize;
/*     */ 
/*     */   
/*     */   public final List<TreeDecorator> decorators;
/*     */   
/*     */   public final boolean ignoreVines;
/*     */   
/*     */   public final boolean forceDirt;
/*     */ 
/*     */   
/*     */   protected TreeFeatureConfig(BlockStateProvider trunkProvider, TrunkPlacer trunkPlacer, BlockStateProvider foliageProvider, FoliagePlacer foliagePlacer, Optional<RootPlacer> rootPlacer, BlockStateProvider dirtProvider, FeatureSize minimumSize, List<TreeDecorator> decorators, boolean ignoreVines, boolean forceDirt) {
/*  55 */     this.trunkProvider = trunkProvider;
/*  56 */     this.trunkPlacer = trunkPlacer;
/*  57 */     this.foliageProvider = foliageProvider;
/*  58 */     this.foliagePlacer = foliagePlacer;
/*  59 */     this.rootPlacer = rootPlacer;
/*  60 */     this.dirtProvider = dirtProvider;
/*  61 */     this.minimumSize = minimumSize;
/*  62 */     this.decorators = decorators;
/*  63 */     this.ignoreVines = ignoreVines;
/*  64 */     this.forceDirt = forceDirt;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     public final BlockStateProvider trunkProvider;
/*     */     
/*     */     private final TrunkPlacer trunkPlacer;
/*     */     
/*     */     public final BlockStateProvider foliageProvider;
/*     */     
/*     */     private final FoliagePlacer foliagePlacer;
/*     */     
/*     */     private final Optional<RootPlacer> rootPlacer;
/*     */     
/*     */     private BlockStateProvider dirtProvider;
/*     */     private final FeatureSize minimumSize;
/*     */     private List<TreeDecorator> decorators;
/*     */     private boolean ignoreVines;
/*     */     private boolean forceDirt;
/*     */     
/*     */     public Builder(BlockStateProvider trunkProvider, TrunkPlacer trunkPlacer, BlockStateProvider foliageProvider, FoliagePlacer foliagePlacer, Optional<RootPlacer> rootPlacer, FeatureSize minimumSize) {
/*  87 */       this.decorators = (List<TreeDecorator>)ImmutableList.of(); this.trunkProvider = trunkProvider;
/*  88 */       this.trunkPlacer = trunkPlacer;
/*  89 */       this.foliageProvider = foliageProvider;
/*  90 */       this.dirtProvider = (BlockStateProvider)BlockStateProvider.of(Blocks.DIRT);
/*  91 */       this.foliagePlacer = foliagePlacer;
/*  92 */       this.rootPlacer = rootPlacer;
/*  93 */       this.minimumSize = minimumSize;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder(BlockStateProvider trunkProvider, TrunkPlacer trunkPlacer, BlockStateProvider foliageProvider, FoliagePlacer foliagePlacer, FeatureSize minimumSize) {
/*  99 */       this(trunkProvider, trunkPlacer, foliageProvider, foliagePlacer, Optional.empty(), minimumSize);
/*     */     }
/*     */     
/*     */     public Builder dirtProvider(BlockStateProvider dirtProvider) {
/* 103 */       this.dirtProvider = dirtProvider;
/* 104 */       return this;
/*     */     }
/*     */     
/*     */     public Builder decorators(List<TreeDecorator> decorators) {
/* 108 */       this.decorators = decorators;
/* 109 */       return this;
/*     */     }
/*     */     
/*     */     public Builder ignoreVines() {
/* 113 */       this.ignoreVines = true;
/* 114 */       return this;
/*     */     }
/*     */     
/*     */     public Builder forceDirt() {
/* 118 */       this.forceDirt = true;
/* 119 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public TreeFeatureConfig build() {
/* 124 */       return new TreeFeatureConfig(this.trunkProvider, this.trunkPlacer, this.foliageProvider, this.foliagePlacer, this.rootPlacer, this.dirtProvider, this.minimumSize, this.decorators, this.ignoreVines, this.forceDirt);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\TreeFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */