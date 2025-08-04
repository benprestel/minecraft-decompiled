/*    */ package net.minecraft.resource.featuretoggle;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Set;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FeatureFlags
/*    */ {
/*    */   public static final FeatureFlag VANILLA;
/*    */   public static final FeatureFlag TRADE_REBALANCE;
/*    */   public static final FeatureFlag REDSTONE_EXPERIMENTS;
/*    */   public static final FeatureFlag MINECART_IMPROVEMENTS;
/*    */   public static final FeatureManager FEATURE_MANAGER;
/*    */   
/*    */   public static String printMissingFlags(FeatureSet featuresToCheck, FeatureSet features) {
/* 19 */     return printMissingFlags(FEATURE_MANAGER, featuresToCheck, features);
/*    */   }
/*    */   
/*    */   public static String printMissingFlags(FeatureManager featureManager, FeatureSet featuresToCheck, FeatureSet features) {
/* 23 */     Set<Identifier> set = featureManager.toId(features);
/* 24 */     Set<Identifier> set2 = featureManager.toId(featuresToCheck);
/* 25 */     return set.stream().filter(id -> !set.contains(id)).map(Identifier::toString).collect(Collectors.joining(", "));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static {
/* 33 */     FeatureManager.Builder builder = new FeatureManager.Builder("main");
/* 34 */     VANILLA = builder.addVanillaFlag("vanilla");
/* 35 */     TRADE_REBALANCE = builder.addVanillaFlag("trade_rebalance");
/* 36 */     REDSTONE_EXPERIMENTS = builder.addVanillaFlag("redstone_experiments");
/* 37 */     MINECART_IMPROVEMENTS = builder.addVanillaFlag("minecart_improvements");
/* 38 */     FEATURE_MANAGER = builder.build();
/* 39 */   } public static final Codec<FeatureSet> CODEC = FEATURE_MANAGER.getCodec();
/* 40 */   public static final FeatureSet VANILLA_FEATURES = FeatureSet.of(VANILLA);
/* 41 */   public static final FeatureSet DEFAULT_ENABLED_FEATURES = VANILLA_FEATURES; public static boolean isNotVanilla(FeatureSet features) { return !features.isSubsetOf(VANILLA_FEATURES); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\featuretoggle\FeatureFlags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */