/*    */ package net.minecraft.world.gen.feature.util;
/*    */ 
/*    */ import com.google.common.cache.CacheBuilder;
/*    */ import com.google.common.cache.CacheLoader;
/*    */ import com.google.common.cache.LoadingCache;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import java.util.Locale;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*    */ import net.minecraft.world.gen.feature.PlacedFeature;
/*    */ import org.apache.commons.lang3.mutable.MutableInt;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class FeatureDebugLogger
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   private static final LoadingCache<ServerWorld, Features> FEATURES = CacheBuilder.newBuilder().weakKeys().expireAfterAccess(5L, TimeUnit.MINUTES).build(new CacheLoader<ServerWorld, Features>()
/*    */       {
/* 29 */         public FeatureDebugLogger.Features load(ServerWorld serverWorld) { return new FeatureDebugLogger.Features(Object2IntMaps.synchronize((Object2IntMap)new Object2IntOpenHashMap()), new MutableInt(0)); }
/*    */       
/*    */       });
/*    */   
/*    */   public static void incrementTotalChunksCount(ServerWorld world) {
/*    */     
/* 35 */     try { ((Features)FEATURES.get(world)).chunksWithFeatures().increment(); }
/* 36 */     catch (Exception exception)
/* 37 */     { LOGGER.error("Failed to increment chunk count", exception); } 
/*    */   }
/*    */   private static final class Features extends Record {
/*    */     private final Object2IntMap<FeatureDebugLogger.FeatureData> featureData;
/*    */     private final MutableInt chunksWithFeatures;
/*    */     Features(Object2IntMap<FeatureDebugLogger.FeatureData> object2IntMap, MutableInt mutableInt) { this.featureData = object2IntMap; this.chunksWithFeatures = mutableInt; }
/*    */     public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;
/*    */       //   0	8	1	object	Ljava/lang/Object; } public Object2IntMap<FeatureDebugLogger.FeatureData> featureData() { return this.featureData; } public MutableInt chunksWithFeatures() { return this.chunksWithFeatures; } } private static final class FeatureData extends Record {
/*    */     private final ConfiguredFeature<?, ?> feature; private final Optional<PlacedFeature> topFeature; FeatureData(ConfiguredFeature<?, ?> configuredFeature, Optional<PlacedFeature> optional) { this.feature = configuredFeature; this.topFeature = optional; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;
/* 45 */       //   0	8	1	object	Ljava/lang/Object; } public ConfiguredFeature<?, ?> feature() { return this.feature; } public Optional<PlacedFeature> topFeature() { return this.topFeature; } } public static void incrementFeatureCount(ServerWorld world, ConfiguredFeature<?, ?> configuredFeature, Optional<PlacedFeature> placedFeature) { try { ((Features)FEATURES.get(world)).featureData().computeInt(new FeatureData(configuredFeature, placedFeature), (featureData, count) -> Integer.valueOf((count == null) ? 1 : (count.intValue() + 1))); }
/* 46 */     catch (Exception exception)
/* 47 */     { LOGGER.error("Failed to increment feature count", exception); }
/*    */      }
/*    */ 
/*    */   
/*    */   public static void clear() {
/* 52 */     FEATURES.invalidateAll();
/* 53 */     LOGGER.debug("Cleared feature counts");
/*    */   }
/*    */   
/*    */   public static void dump() {
/* 57 */     LOGGER.debug("Logging feature counts:");
/* 58 */     FEATURES.asMap().forEach((world, features) -> {
/*    */           String string = world.getRegistryKey().getValue().toString();
/*    */           boolean bl = world.getServer().isRunning();
/*    */           Registry<PlacedFeature> registry = world.getRegistryManager().getOrThrow(RegistryKeys.PLACED_FEATURE);
/*    */           String string2 = (bl ? "running" : "dead") + " " + (bl ? "running" : "dead");
/*    */           Integer integer = features.chunksWithFeatures().getValue();
/*    */           LOGGER.debug(string2 + " total_chunks: " + string2);
/*    */           features.featureData().forEach(());
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\FeatureDebugLogger.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */