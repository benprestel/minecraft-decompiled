/*     */ package net.minecraft.resource.featuretoggle;
/*     */ 
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class FeatureManager
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final FeatureUniverse universe;
/*     */   
/*     */   FeatureManager(FeatureUniverse universe, FeatureSet featureSet, Map<Identifier, FeatureFlag> featureFlags) {
/*  24 */     this.universe = universe;
/*  25 */     this.featureFlags = featureFlags;
/*  26 */     this.featureSet = featureSet;
/*     */   }
/*     */   private final Map<Identifier, FeatureFlag> featureFlags; private final FeatureSet featureSet;
/*     */   public boolean contains(FeatureSet features) {
/*  30 */     return features.isSubsetOf(this.featureSet);
/*     */   }
/*     */   
/*     */   public FeatureSet getFeatureSet() {
/*  34 */     return this.featureSet;
/*     */   }
/*     */   
/*     */   public FeatureSet featureSetOf(Iterable<Identifier> features) {
/*  38 */     return featureSetOf(features, feature -> LOGGER.warn("Unknown feature flag: {}", feature));
/*     */   }
/*     */   
/*     */   public FeatureSet featureSetOf(FeatureFlag... features) {
/*  42 */     return FeatureSet.of(this.universe, Arrays.asList(features));
/*     */   }
/*     */   
/*     */   public FeatureSet featureSetOf(Iterable<Identifier> features, Consumer<Identifier> unknownFlagConsumer) {
/*  46 */     Set<FeatureFlag> set = Sets.newIdentityHashSet();
/*     */     
/*  48 */     for (Identifier identifier : features) {
/*  49 */       FeatureFlag featureFlag = this.featureFlags.get(identifier);
/*  50 */       if (featureFlag == null) {
/*  51 */         unknownFlagConsumer.accept(identifier); continue;
/*     */       } 
/*  53 */       set.add(featureFlag);
/*     */     } 
/*     */ 
/*     */     
/*  57 */     return FeatureSet.of(this.universe, set);
/*     */   }
/*     */   
/*     */   public Set<Identifier> toId(FeatureSet features) {
/*  61 */     Set<Identifier> set = new HashSet<>();
/*  62 */     this.featureFlags.forEach((identifier, featureFlag) -> {
/*     */           if (featureSet.contains(featureFlag)) {
/*     */             set.add(identifier);
/*     */           }
/*     */         });
/*  67 */     return set;
/*     */   }
/*     */   
/*     */   public Codec<FeatureSet> getCodec() {
/*  71 */     return Identifier.CODEC.listOf().comapFlatMap(featureIds -> {
/*     */           Set<Identifier> set = new HashSet<>();
/*     */           Objects.requireNonNull(set);
/*     */           FeatureSet featureSet = featureSetOf(featureIds, set::add);
/*     */           return !set.isEmpty() ? DataResult.error((), featureSet) : DataResult.success(featureSet);
/*     */         }features -> List.copyOf(toId(features)));
/*     */   }
/*     */   
/*     */   public static class Builder { private final FeatureUniverse universe;
/*     */     private int id;
/*     */     private final Map<Identifier, FeatureFlag> featureFlags;
/*     */     
/*     */     public Builder(String universe) {
/*  84 */       this.featureFlags = new LinkedHashMap<>(); this.universe = new FeatureUniverse(universe);
/*     */     }
/*     */     
/*     */     public FeatureFlag addVanillaFlag(String feature) {
/*  88 */       return addFlag(Identifier.ofVanilla(feature));
/*     */     }
/*     */     
/*     */     public FeatureFlag addFlag(Identifier feature) {
/*  92 */       if (this.id >= 64) {
/*  93 */         throw new IllegalStateException("Too many feature flags");
/*     */       }
/*  95 */       FeatureFlag featureFlag = new FeatureFlag(this.universe, this.id++);
/*  96 */       FeatureFlag featureFlag2 = this.featureFlags.put(feature, featureFlag);
/*  97 */       if (featureFlag2 != null) {
/*  98 */         throw new IllegalStateException("Duplicate feature flag " + String.valueOf(feature));
/*     */       }
/* 100 */       return featureFlag;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public FeatureManager build() {
/* 106 */       FeatureSet featureSet = FeatureSet.of(this.universe, this.featureFlags.values());
/* 107 */       return new FeatureManager(this.universe, featureSet, Map.copyOf(this.featureFlags));
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\featuretoggle\FeatureManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */