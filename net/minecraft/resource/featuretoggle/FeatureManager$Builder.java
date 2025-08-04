/*     */ package net.minecraft.resource.featuretoggle;
/*     */ 
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.util.Identifier;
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
/*     */   private final FeatureUniverse universe;
/*     */   private int id;
/*     */   private final Map<Identifier, FeatureFlag> featureFlags;
/*     */   
/*     */   public Builder(String universe) {
/*  84 */     this.featureFlags = new LinkedHashMap<>(); this.universe = new FeatureUniverse(universe);
/*     */   }
/*     */   
/*     */   public FeatureFlag addVanillaFlag(String feature) {
/*  88 */     return addFlag(Identifier.ofVanilla(feature));
/*     */   }
/*     */   
/*     */   public FeatureFlag addFlag(Identifier feature) {
/*  92 */     if (this.id >= 64) {
/*  93 */       throw new IllegalStateException("Too many feature flags");
/*     */     }
/*  95 */     FeatureFlag featureFlag = new FeatureFlag(this.universe, this.id++);
/*  96 */     FeatureFlag featureFlag2 = this.featureFlags.put(feature, featureFlag);
/*  97 */     if (featureFlag2 != null) {
/*  98 */       throw new IllegalStateException("Duplicate feature flag " + String.valueOf(feature));
/*     */     }
/* 100 */     return featureFlag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FeatureManager build() {
/* 106 */     FeatureSet featureSet = FeatureSet.of(this.universe, this.featureFlags.values());
/* 107 */     return new FeatureManager(this.universe, featureSet, Map.copyOf(this.featureFlags));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\featuretoggle\FeatureManager$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */