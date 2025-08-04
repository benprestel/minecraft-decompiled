/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.structure.rule.BlockMatchRuleTest;
/*     */ import net.minecraft.structure.rule.RuleTest;
/*     */ import net.minecraft.structure.rule.TagMatchRuleTest;
/*     */ 
/*     */ public class OreConfiguredFeatures {
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_MAGMA = ConfiguredFeatures.of("ore_magma");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_SOUL_SAND = ConfiguredFeatures.of("ore_soul_sand");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_NETHER_GOLD = ConfiguredFeatures.of("ore_nether_gold");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_QUARTZ = ConfiguredFeatures.of("ore_quartz");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_GRAVEL_NETHER = ConfiguredFeatures.of("ore_gravel_nether");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_BLACKSTONE = ConfiguredFeatures.of("ore_blackstone");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_DIRT = ConfiguredFeatures.of("ore_dirt");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_GRAVEL = ConfiguredFeatures.of("ore_gravel");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_GRANITE = ConfiguredFeatures.of("ore_granite");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_DIORITE = ConfiguredFeatures.of("ore_diorite");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_ANDESITE = ConfiguredFeatures.of("ore_andesite");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_TUFF = ConfiguredFeatures.of("ore_tuff");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_COAL = ConfiguredFeatures.of("ore_coal");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_COAL_BURIED = ConfiguredFeatures.of("ore_coal_buried");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_IRON = ConfiguredFeatures.of("ore_iron");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_IRON_SMALL = ConfiguredFeatures.of("ore_iron_small");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_GOLD = ConfiguredFeatures.of("ore_gold");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_GOLD_BURIED = ConfiguredFeatures.of("ore_gold_buried");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_REDSTONE = ConfiguredFeatures.of("ore_redstone");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_DIAMOND_SMALL = ConfiguredFeatures.of("ore_diamond_small");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_DIAMOND_MEDIUM = ConfiguredFeatures.of("ore_diamond_medium");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_DIAMOND_LARGE = ConfiguredFeatures.of("ore_diamond_large");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_DIAMOND_BURIED = ConfiguredFeatures.of("ore_diamond_buried");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_LAPIS = ConfiguredFeatures.of("ore_lapis");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_LAPIS_BURIED = ConfiguredFeatures.of("ore_lapis_buried");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_INFESTED = ConfiguredFeatures.of("ore_infested");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_EMERALD = ConfiguredFeatures.of("ore_emerald");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_ANCIENT_DEBRIS_LARGE = ConfiguredFeatures.of("ore_ancient_debris_large");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_ANCIENT_DEBRIS_SMALL = ConfiguredFeatures.of("ore_ancient_debris_small");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_COPPER_SMALL = ConfiguredFeatures.of("ore_copper_small");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_COPPER_LARGE = ConfiguredFeatures.of("ore_copper_large");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_CLAY = ConfiguredFeatures.of("ore_clay");
/*     */   
/*     */   public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
/*  47 */     TagMatchRuleTest tagMatchRuleTest1 = new TagMatchRuleTest(BlockTags.BASE_STONE_OVERWORLD);
/*  48 */     TagMatchRuleTest tagMatchRuleTest2 = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
/*  49 */     TagMatchRuleTest tagMatchRuleTest3 = new TagMatchRuleTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
/*  50 */     BlockMatchRuleTest blockMatchRuleTest = new BlockMatchRuleTest(Blocks.NETHERRACK);
/*  51 */     TagMatchRuleTest tagMatchRuleTest4 = new TagMatchRuleTest(BlockTags.BASE_STONE_NETHER);
/*  52 */     List<OreFeatureConfig.Target> list = List.of(
/*  53 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.IRON_ORE.getDefaultState()), 
/*  54 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.DEEPSLATE_IRON_ORE.getDefaultState()));
/*     */     
/*  56 */     List<OreFeatureConfig.Target> list2 = List.of(
/*  57 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.GOLD_ORE.getDefaultState()), 
/*  58 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.DEEPSLATE_GOLD_ORE.getDefaultState()));
/*     */     
/*  60 */     List<OreFeatureConfig.Target> list3 = List.of(
/*  61 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.DIAMOND_ORE.getDefaultState()), 
/*  62 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.DEEPSLATE_DIAMOND_ORE.getDefaultState()));
/*     */     
/*  64 */     List<OreFeatureConfig.Target> list4 = List.of(
/*  65 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.LAPIS_ORE.getDefaultState()), 
/*  66 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.DEEPSLATE_LAPIS_ORE.getDefaultState()));
/*     */     
/*  68 */     List<OreFeatureConfig.Target> list5 = List.of(
/*  69 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.COPPER_ORE.getDefaultState()), 
/*  70 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.DEEPSLATE_COPPER_ORE.getDefaultState()));
/*     */     
/*  72 */     List<OreFeatureConfig.Target> list6 = List.of(
/*  73 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.COAL_ORE.getDefaultState()), 
/*  74 */         OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.DEEPSLATE_COAL_ORE.getDefaultState()));
/*     */     
/*  76 */     ConfiguredFeatures.register(featureRegisterable, ORE_MAGMA, Feature.ORE, new OreFeatureConfig((RuleTest)blockMatchRuleTest, Blocks.MAGMA_BLOCK.getDefaultState(), 33));
/*  77 */     ConfiguredFeatures.register(featureRegisterable, ORE_SOUL_SAND, Feature.ORE, new OreFeatureConfig((RuleTest)blockMatchRuleTest, Blocks.SOUL_SAND.getDefaultState(), 12));
/*  78 */     ConfiguredFeatures.register(featureRegisterable, ORE_NETHER_GOLD, Feature.ORE, new OreFeatureConfig((RuleTest)blockMatchRuleTest, Blocks.NETHER_GOLD_ORE.getDefaultState(), 10));
/*  79 */     ConfiguredFeatures.register(featureRegisterable, ORE_QUARTZ, Feature.ORE, new OreFeatureConfig((RuleTest)blockMatchRuleTest, Blocks.NETHER_QUARTZ_ORE.getDefaultState(), 14));
/*  80 */     ConfiguredFeatures.register(featureRegisterable, ORE_GRAVEL_NETHER, Feature.ORE, new OreFeatureConfig((RuleTest)blockMatchRuleTest, Blocks.GRAVEL.getDefaultState(), 33));
/*  81 */     ConfiguredFeatures.register(featureRegisterable, ORE_BLACKSTONE, Feature.ORE, new OreFeatureConfig((RuleTest)blockMatchRuleTest, Blocks.BLACKSTONE.getDefaultState(), 33));
/*  82 */     ConfiguredFeatures.register(featureRegisterable, ORE_DIRT, Feature.ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest1, Blocks.DIRT.getDefaultState(), 33));
/*  83 */     ConfiguredFeatures.register(featureRegisterable, ORE_GRAVEL, Feature.ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest1, Blocks.GRAVEL.getDefaultState(), 33));
/*  84 */     ConfiguredFeatures.register(featureRegisterable, ORE_GRANITE, Feature.ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest1, Blocks.GRANITE.getDefaultState(), 64));
/*  85 */     ConfiguredFeatures.register(featureRegisterable, ORE_DIORITE, Feature.ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest1, Blocks.DIORITE.getDefaultState(), 64));
/*  86 */     ConfiguredFeatures.register(featureRegisterable, ORE_ANDESITE, Feature.ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest1, Blocks.ANDESITE.getDefaultState(), 64));
/*  87 */     ConfiguredFeatures.register(featureRegisterable, ORE_TUFF, Feature.ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest1, Blocks.TUFF.getDefaultState(), 64));
/*  88 */     ConfiguredFeatures.register(featureRegisterable, ORE_COAL, Feature.ORE, new OreFeatureConfig(list6, 17));
/*  89 */     ConfiguredFeatures.register(featureRegisterable, ORE_COAL_BURIED, Feature.ORE, new OreFeatureConfig(list6, 17, 0.5F));
/*  90 */     ConfiguredFeatures.register(featureRegisterable, ORE_IRON, Feature.ORE, new OreFeatureConfig(list, 9));
/*  91 */     ConfiguredFeatures.register(featureRegisterable, ORE_IRON_SMALL, Feature.ORE, new OreFeatureConfig(list, 4));
/*  92 */     ConfiguredFeatures.register(featureRegisterable, ORE_GOLD, Feature.ORE, new OreFeatureConfig(list2, 9));
/*  93 */     ConfiguredFeatures.register(featureRegisterable, ORE_GOLD_BURIED, Feature.ORE, new OreFeatureConfig(list2, 9, 0.5F));
/*  94 */     ConfiguredFeatures.register(featureRegisterable, ORE_REDSTONE, Feature.ORE, new OreFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  99 */           List.of(
/* 100 */             OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.REDSTONE_ORE.getDefaultState()), 
/* 101 */             OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.DEEPSLATE_REDSTONE_ORE.getDefaultState())), 8));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     ConfiguredFeatures.register(featureRegisterable, ORE_DIAMOND_SMALL, Feature.ORE, new OreFeatureConfig(list3, 4, 0.5F));
/* 107 */     ConfiguredFeatures.register(featureRegisterable, ORE_DIAMOND_LARGE, Feature.ORE, new OreFeatureConfig(list3, 12, 0.7F));
/* 108 */     ConfiguredFeatures.register(featureRegisterable, ORE_DIAMOND_BURIED, Feature.ORE, new OreFeatureConfig(list3, 8, 1.0F));
/* 109 */     ConfiguredFeatures.register(featureRegisterable, ORE_DIAMOND_MEDIUM, Feature.ORE, new OreFeatureConfig(list3, 8, 0.5F));
/* 110 */     ConfiguredFeatures.register(featureRegisterable, ORE_LAPIS, Feature.ORE, new OreFeatureConfig(list4, 7));
/* 111 */     ConfiguredFeatures.register(featureRegisterable, ORE_LAPIS_BURIED, Feature.ORE, new OreFeatureConfig(list4, 7, 1.0F));
/* 112 */     ConfiguredFeatures.register(featureRegisterable, ORE_INFESTED, Feature.ORE, new OreFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 117 */           List.of(
/* 118 */             OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.INFESTED_STONE.getDefaultState()), 
/* 119 */             OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.INFESTED_DEEPSLATE.getDefaultState())), 9));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 124 */     ConfiguredFeatures.register(featureRegisterable, ORE_EMERALD, Feature.ORE, new OreFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 129 */           List.of(
/* 130 */             OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest2, Blocks.EMERALD_ORE.getDefaultState()), 
/* 131 */             OreFeatureConfig.createTarget((RuleTest)tagMatchRuleTest3, Blocks.DEEPSLATE_EMERALD_ORE.getDefaultState())), 3));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 136 */     ConfiguredFeatures.register(featureRegisterable, ORE_ANCIENT_DEBRIS_LARGE, Feature.SCATTERED_ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest4, Blocks.ANCIENT_DEBRIS
/* 137 */           .getDefaultState(), 3, 1.0F));
/*     */     
/* 139 */     ConfiguredFeatures.register(featureRegisterable, ORE_ANCIENT_DEBRIS_SMALL, Feature.SCATTERED_ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest4, Blocks.ANCIENT_DEBRIS
/* 140 */           .getDefaultState(), 2, 1.0F));
/*     */     
/* 142 */     ConfiguredFeatures.register(featureRegisterable, ORE_COPPER_SMALL, Feature.ORE, new OreFeatureConfig(list5, 10));
/* 143 */     ConfiguredFeatures.register(featureRegisterable, ORE_COPPER_LARGE, Feature.ORE, new OreFeatureConfig(list5, 20));
/* 144 */     ConfiguredFeatures.register(featureRegisterable, ORE_CLAY, Feature.ORE, new OreFeatureConfig((RuleTest)tagMatchRuleTest1, Blocks.CLAY.getDefaultState(), 33));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\OreConfiguredFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */