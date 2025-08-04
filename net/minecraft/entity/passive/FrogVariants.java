/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.entity.spawn.BiomeSpawnCondition;
/*    */ import net.minecraft.entity.spawn.SpawnCondition;
/*    */ import net.minecraft.entity.spawn.SpawnConditionSelectors;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.BiomeTags;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.util.AssetInfo;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public interface FrogVariants
/*    */ {
/*    */   public static final RegistryKey<FrogVariant> TEMPERATE = of(AnimalTemperature.TEMPERATE);
/*    */   
/*    */   private static RegistryKey<FrogVariant> of(Identifier id) {
/* 21 */     return RegistryKey.of(RegistryKeys.FROG_VARIANT, id);
/*    */   }
/*    */   public static final RegistryKey<FrogVariant> WARM = of(AnimalTemperature.WARM); public static final RegistryKey<FrogVariant> COLD = of(AnimalTemperature.COLD);
/*    */   static void bootstrap(Registerable<FrogVariant> registry) {
/* 25 */     register(registry, TEMPERATE, "entity/frog/temperate_frog", SpawnConditionSelectors.createFallback(0));
/* 26 */     register(registry, WARM, "entity/frog/warm_frog", BiomeTags.SPAWNS_WARM_VARIANT_FROGS);
/* 27 */     register(registry, COLD, "entity/frog/cold_frog", BiomeTags.SPAWNS_COLD_VARIANT_FROGS);
/*    */   }
/*    */   
/*    */   private static void register(Registerable<FrogVariant> registry, RegistryKey<FrogVariant> key, String assetId, TagKey<Biome> requiredBiomes) {
/* 31 */     RegistryEntryList.Named named = registry.getRegistryLookup(RegistryKeys.BIOME).getOrThrow(requiredBiomes);
/* 32 */     register(registry, key, assetId, SpawnConditionSelectors.createSingle((SpawnCondition)new BiomeSpawnCondition((RegistryEntryList)named), 1));
/*    */   }
/*    */   
/*    */   private static void register(Registerable<FrogVariant> registry, RegistryKey<FrogVariant> key, String assetId, SpawnConditionSelectors spawnConditions) {
/* 36 */     registry.register(key, new FrogVariant(new AssetInfo(Identifier.ofVanilla(assetId)), spawnConditions));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\FrogVariants.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */