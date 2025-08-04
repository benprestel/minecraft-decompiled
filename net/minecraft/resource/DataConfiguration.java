/*    */ package net.minecraft.resource;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ 
/*    */ public final class DataConfiguration extends Record {
/*    */   private final DataPackSettings dataPacks;
/*    */   private final FeatureSet enabledFeatures;
/* 12 */   public static final Codec<DataConfiguration> CODEC = MAP_CODEC.codec(); public static final String ENABLED_FEATURES_KEY = "enabled_features"; public static final MapCodec<DataConfiguration> MAP_CODEC; public static final DataConfiguration SAFE_MODE = new DataConfiguration(DataPackSettings.SAFE_MODE, FeatureFlags.DEFAULT_ENABLED_FEATURES); static { MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DataPackSettings.CODEC.lenientOptionalFieldOf("DataPacks", DataPackSettings.SAFE_MODE).forGetter(DataConfiguration::dataPacks), (App)FeatureFlags.CODEC.lenientOptionalFieldOf("enabled_features", FeatureFlags.DEFAULT_ENABLED_FEATURES).forGetter(DataConfiguration::enabledFeatures)).apply((Applicative)instance, DataConfiguration::new)); }
/*    */   
/*    */   public FeatureSet enabledFeatures() {
/*    */     return this.enabledFeatures;
/*    */   }
/*    */   public DataPackSettings dataPacks() {
/*    */     return this.dataPacks;
/*    */   }
/*    */   
/*    */   public DataConfiguration withFeaturesAdded(FeatureSet features) {
/* 22 */     return new DataConfiguration(this.dataPacks, this.enabledFeatures.combine(features));
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/resource/DataConfiguration;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/resource/DataConfiguration;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/DataConfiguration;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/DataConfiguration;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/resource/DataConfiguration;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/DataConfiguration;
/*    */   }
/*    */   
/*    */   public DataConfiguration(DataPackSettings dataPackSettings, FeatureSet featureSet) {
/*    */     this.dataPacks = dataPackSettings;
/*    */     this.enabledFeatures = featureSet;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\DataConfiguration.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */