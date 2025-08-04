/*     */ package net.minecraft.resource.featuretoggle;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.HashCommon;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class FeatureSet {
/*     */   private static final FeatureSet EMPTY = new FeatureSet(null, 0L);
/*     */   public static final int MAX_FEATURE_FLAGS = 64;
/*     */   @Nullable
/*     */   private final FeatureUniverse universe;
/*     */   private final long featuresMask;
/*     */   
/*     */   private FeatureSet(@Nullable FeatureUniverse universe, long featuresMask) {
/*  16 */     this.universe = universe;
/*  17 */     this.featuresMask = featuresMask;
/*     */   }
/*     */   
/*     */   static FeatureSet of(FeatureUniverse universe, Collection<FeatureFlag> features) {
/*  21 */     if (features.isEmpty()) {
/*  22 */       return EMPTY;
/*     */     }
/*  24 */     long l = combineMask(universe, 0L, features);
/*  25 */     return new FeatureSet(universe, l);
/*     */   }
/*     */ 
/*     */   
/*     */   public static FeatureSet empty() {
/*  30 */     return EMPTY;
/*     */   }
/*     */   
/*     */   public static FeatureSet of(FeatureFlag feature) {
/*  34 */     return new FeatureSet(feature.universe, feature.mask);
/*     */   }
/*     */   
/*     */   public static FeatureSet of(FeatureFlag feature1, FeatureFlag... features) {
/*  38 */     long l = (features.length == 0) ? feature1.mask : combineMask(feature1.universe, feature1.mask, Arrays.asList(features));
/*  39 */     return new FeatureSet(feature1.universe, l);
/*     */   }
/*     */   
/*     */   private static long combineMask(FeatureUniverse universe, long featuresMask, Iterable<FeatureFlag> newFeatures) {
/*  43 */     for (FeatureFlag featureFlag : newFeatures) {
/*  44 */       if (universe != featureFlag.universe) {
/*  45 */         throw new IllegalStateException("Mismatched feature universe, expected '" + String.valueOf(universe) + "', but got '" + String.valueOf(featureFlag.universe) + "'");
/*     */       }
/*     */       
/*  48 */       featuresMask |= featureFlag.mask;
/*     */     } 
/*     */     
/*  51 */     return featuresMask;
/*     */   }
/*     */   
/*     */   public boolean contains(FeatureFlag feature) {
/*  55 */     return (this.universe != feature.universe) ? false : (((this.featuresMask & feature.mask) != 0L));
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  59 */     return equals(EMPTY);
/*     */   }
/*     */   
/*     */   public boolean isSubsetOf(FeatureSet features) {
/*  63 */     if (this.universe == null) {
/*  64 */       return true;
/*     */     }
/*  66 */     return (this.universe != features.universe) ? false : (((this.featuresMask & (features.featuresMask ^ 0xFFFFFFFFFFFFFFFFL)) == 0L));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean intersects(FeatureSet features) {
/*  71 */     return (this.universe == null || features.universe == null || this.universe != features.universe) ? false : (((this.featuresMask & features.featuresMask) != 0L));
/*     */   }
/*     */   
/*     */   public FeatureSet combine(FeatureSet features) {
/*  75 */     if (this.universe == null)
/*  76 */       return features; 
/*  77 */     if (features.universe == null)
/*  78 */       return this; 
/*  79 */     if (this.universe != features.universe) {
/*  80 */       throw new IllegalArgumentException("Mismatched set elements: '" + String.valueOf(this.universe) + "' != '" + String.valueOf(features.universe) + "'");
/*     */     }
/*  82 */     return new FeatureSet(this.universe, this.featuresMask | features.featuresMask);
/*     */   }
/*     */ 
/*     */   
/*     */   public FeatureSet subtract(FeatureSet features) {
/*  87 */     if (this.universe == null || features.universe == null)
/*  88 */       return this; 
/*  89 */     if (this.universe != features.universe) {
/*  90 */       throw new IllegalArgumentException("Mismatched set elements: '" + String.valueOf(this.universe) + "' != '" + String.valueOf(features.universe) + "'");
/*     */     }
/*  92 */     long l = this.featuresMask & (features.featuresMask ^ 0xFFFFFFFFFFFFFFFFL);
/*  93 */     return (l == 0L) ? EMPTY : new FeatureSet(this.universe, l);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  98 */     if (this == o) return true;  if (o instanceof FeatureSet) { FeatureSet featureSet = (FeatureSet)o; if (this.universe == featureSet.universe && this.featuresMask == featureSet.featuresMask); }  return false;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 102 */     return (int)HashCommon.mix(this.featuresMask);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\featuretoggle\FeatureSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */