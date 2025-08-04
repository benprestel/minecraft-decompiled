/*    */ package net.minecraft.resource.featuretoggle;
/*    */ 
/*    */ import java.util.Set;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ 
/*    */ 
/*    */ public interface ToggleableFeature
/*    */ {
/*    */   public static final Set<RegistryKey<? extends Registry<? extends ToggleableFeature>>> FEATURE_ENABLED_REGISTRY_KEYS = Set.of(RegistryKeys.ITEM, RegistryKeys.BLOCK, RegistryKeys.ENTITY_TYPE, RegistryKeys.SCREEN_HANDLER, RegistryKeys.POTION, RegistryKeys.STATUS_EFFECT);
/*    */   
/*    */   FeatureSet getRequiredFeatures();
/*    */   
/*    */   default boolean isEnabled(FeatureSet enabledFeatures) {
/* 16 */     return getRequiredFeatures().isSubsetOf(enabledFeatures);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\featuretoggle\ToggleableFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */