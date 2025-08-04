/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.entity.spawn.BiomeSpawnCondition;
/*    */ import net.minecraft.entity.spawn.SpawnCondition;
/*    */ import net.minecraft.entity.spawn.SpawnConditionSelectors;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.BiomeTags;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.util.AssetInfo;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.biome.BiomeKeys;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WolfVariants
/*    */ {
/*    */   public static final RegistryKey<WolfVariant> PALE = of("pale");
/*    */   public static final RegistryKey<WolfVariant> SPOTTED = of("spotted");
/*    */   public static final RegistryKey<WolfVariant> SNOWY = of("snowy");
/*    */   public static final RegistryKey<WolfVariant> BLACK = of("black");
/*    */   public static final RegistryKey<WolfVariant> ASHEN = of("ashen");
/*    */   
/*    */   private static RegistryKey<WolfVariant> of(String id) {
/* 29 */     return RegistryKey.of(RegistryKeys.WOLF_VARIANT, Identifier.ofVanilla(id));
/*    */   }
/*    */   public static final RegistryKey<WolfVariant> RUSTY = of("rusty"); public static final RegistryKey<WolfVariant> WOODS = of("woods"); public static final RegistryKey<WolfVariant> CHESTNUT = of("chestnut"); public static final RegistryKey<WolfVariant> STRIPED = of("striped"); public static final RegistryKey<WolfVariant> DEFAULT = PALE;
/*    */   private static void register(Registerable<WolfVariant> registry, RegistryKey<WolfVariant> key, String textureName, RegistryKey<Biome> biome) {
/* 33 */     register(registry, key, textureName, createSpawnConditions((RegistryEntryList<Biome>)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)registry.getRegistryLookup(RegistryKeys.BIOME).getOrThrow(biome) })));
/*    */   }
/*    */   
/*    */   private static void register(Registerable<WolfVariant> registry, RegistryKey<WolfVariant> key, String textureName, TagKey<Biome> biomeTag) {
/* 37 */     register(registry, key, textureName, createSpawnConditions((RegistryEntryList<Biome>)registry.getRegistryLookup(RegistryKeys.BIOME).getOrThrow(biomeTag)));
/*    */   }
/*    */   
/*    */   private static SpawnConditionSelectors createSpawnConditions(RegistryEntryList<Biome> requiredBiomes) {
/* 41 */     return SpawnConditionSelectors.createSingle((SpawnCondition)new BiomeSpawnCondition(requiredBiomes), 1);
/*    */   }
/*    */   
/*    */   private static void register(Registerable<WolfVariant> registry, RegistryKey<WolfVariant> key, String textureName, SpawnConditionSelectors spawnConditions) {
/* 45 */     Identifier identifier = Identifier.ofVanilla("entity/wolf/" + textureName);
/* 46 */     Identifier identifier2 = Identifier.ofVanilla("entity/wolf/" + textureName + "_tame");
/* 47 */     Identifier identifier3 = Identifier.ofVanilla("entity/wolf/" + textureName + "_angry");
/* 48 */     registry.register(key, new WolfVariant(new WolfVariant.WolfAssetInfo(new AssetInfo(identifier), new AssetInfo(identifier2), new AssetInfo(identifier3)), spawnConditions));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void bootstrap(Registerable<WolfVariant> registry) {
/* 54 */     register(registry, PALE, "wolf", SpawnConditionSelectors.createFallback(0));
/* 55 */     register(registry, SPOTTED, "wolf_spotted", BiomeTags.IS_SAVANNA);
/* 56 */     register(registry, SNOWY, "wolf_snowy", BiomeKeys.GROVE);
/* 57 */     register(registry, BLACK, "wolf_black", BiomeKeys.OLD_GROWTH_PINE_TAIGA);
/* 58 */     register(registry, ASHEN, "wolf_ashen", BiomeKeys.SNOWY_TAIGA);
/* 59 */     register(registry, RUSTY, "wolf_rusty", BiomeTags.IS_JUNGLE);
/* 60 */     register(registry, WOODS, "wolf_woods", BiomeKeys.FOREST);
/* 61 */     register(registry, CHESTNUT, "wolf_chestnut", BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA);
/* 62 */     register(registry, STRIPED, "wolf_striped", BiomeTags.IS_BADLANDS);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WolfVariants.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */