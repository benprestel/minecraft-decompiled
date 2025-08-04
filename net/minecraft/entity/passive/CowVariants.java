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
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.ModelAndTexture;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public class CowVariants
/*    */ {
/*    */   public static final RegistryKey<CowVariant> TEMPERATE = of(AnimalTemperature.TEMPERATE);
/*    */   public static final RegistryKey<CowVariant> WARM = of(AnimalTemperature.WARM);
/*    */   
/*    */   private static RegistryKey<CowVariant> of(Identifier id) {
/* 22 */     return RegistryKey.of(RegistryKeys.COW_VARIANT, id);
/*    */   }
/*    */   public static final RegistryKey<CowVariant> COLD = of(AnimalTemperature.COLD); public static final RegistryKey<CowVariant> DEFAULT = TEMPERATE;
/*    */   public static void bootstrap(Registerable<CowVariant> registry) {
/* 26 */     register(registry, TEMPERATE, CowVariant.Model.NORMAL, "temperate_cow", SpawnConditionSelectors.createFallback(0));
/* 27 */     register(registry, WARM, CowVariant.Model.WARM, "warm_cow", BiomeTags.SPAWNS_WARM_VARIANT_FARM_ANIMALS);
/* 28 */     register(registry, COLD, CowVariant.Model.COLD, "cold_cow", BiomeTags.SPAWNS_COLD_VARIANT_FARM_ANIMALS);
/*    */   }
/*    */   
/*    */   private static void register(Registerable<CowVariant> registry, RegistryKey<CowVariant> key, CowVariant.Model model, String textureName, TagKey<Biome> biomes) {
/* 32 */     RegistryEntryList.Named named = registry.getRegistryLookup(RegistryKeys.BIOME).getOrThrow(biomes);
/* 33 */     register(registry, key, model, textureName, SpawnConditionSelectors.createSingle((SpawnCondition)new BiomeSpawnCondition((RegistryEntryList)named), 1));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static void register(Registerable<CowVariant> registry, RegistryKey<CowVariant> key, CowVariant.Model model, String textureName, SpawnConditionSelectors spawnConditions) {
/* 39 */     Identifier identifier = Identifier.ofVanilla("entity/cow/" + textureName);
/* 40 */     registry.register(key, new CowVariant(new ModelAndTexture(model, identifier), spawnConditions));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CowVariants.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */