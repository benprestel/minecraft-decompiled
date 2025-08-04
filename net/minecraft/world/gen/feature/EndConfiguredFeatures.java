/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ 
/*    */ public class EndConfiguredFeatures
/*    */ {
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> END_PLATFORM = ConfiguredFeatures.of("end_platform");
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> END_SPIKE = ConfiguredFeatures.of("end_spike");
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> END_GATEWAY_RETURN = ConfiguredFeatures.of("end_gateway_return");
/*    */   
/*    */   public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
/* 17 */     ConfiguredFeatures.register(featureRegisterable, END_PLATFORM, Feature.END_PLATFORM);
/* 18 */     ConfiguredFeatures.register(featureRegisterable, END_SPIKE, Feature.END_SPIKE, new EndSpikeFeatureConfig(false, (List<EndSpikeFeature.Spike>)ImmutableList.of(), null));
/* 19 */     ConfiguredFeatures.register(featureRegisterable, END_GATEWAY_RETURN, Feature.END_GATEWAY, 
/* 20 */         EndGatewayFeatureConfig.createConfig(ServerWorld.END_SPAWN_POS, true));
/*    */     
/* 22 */     ConfiguredFeatures.register(featureRegisterable, END_GATEWAY_DELAYED, Feature.END_GATEWAY, EndGatewayFeatureConfig.createConfig());
/* 23 */     ConfiguredFeatures.register(featureRegisterable, CHORUS_PLANT, Feature.CHORUS_PLANT);
/* 24 */     ConfiguredFeatures.register(featureRegisterable, END_ISLAND, Feature.END_ISLAND);
/*    */   }
/*    */   
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> END_GATEWAY_DELAYED = ConfiguredFeatures.of("end_gateway_delayed");
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> CHORUS_PLANT = ConfiguredFeatures.of("chorus_plant");
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> END_ISLAND = ConfiguredFeatures.of("end_island");
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndConfiguredFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */