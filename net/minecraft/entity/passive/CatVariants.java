/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.VariantSelectorProvider;
/*    */ import net.minecraft.entity.spawn.MoonBrightnessSpawnCondition;
/*    */ import net.minecraft.entity.spawn.SpawnConditionSelectors;
/*    */ import net.minecraft.entity.spawn.StructureSpawnCondition;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.StructureTags;
/*    */ import net.minecraft.util.AssetInfo;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.gen.structure.Structure;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface CatVariants
/*    */ {
/*    */   public static final RegistryKey<CatVariant> TABBY = of("tabby");
/*    */   public static final RegistryKey<CatVariant> BLACK = of("black");
/*    */   public static final RegistryKey<CatVariant> RED = of("red");
/*    */   public static final RegistryKey<CatVariant> SIAMESE = of("siamese");
/*    */   public static final RegistryKey<CatVariant> BRITISH_SHORTHAIR = of("british_shorthair");
/*    */   
/*    */   private static RegistryKey<CatVariant> of(String id) {
/* 32 */     return RegistryKey.of(RegistryKeys.CAT_VARIANT, Identifier.ofVanilla(id));
/*    */   }
/*    */   public static final RegistryKey<CatVariant> CALICO = of("calico"); public static final RegistryKey<CatVariant> PERSIAN = of("persian"); public static final RegistryKey<CatVariant> RAGDOLL = of("ragdoll"); public static final RegistryKey<CatVariant> WHITE = of("white"); public static final RegistryKey<CatVariant> JELLIE = of("jellie"); public static final RegistryKey<CatVariant> ALL_BLACK = of("all_black");
/*    */   static void bootstrap(Registerable<CatVariant> registry) {
/* 36 */     RegistryEntryLookup<Structure> registryEntryLookup = registry.getRegistryLookup(RegistryKeys.STRUCTURE);
/* 37 */     register(registry, TABBY, "entity/cat/tabby");
/* 38 */     register(registry, BLACK, "entity/cat/black");
/* 39 */     register(registry, RED, "entity/cat/red");
/* 40 */     register(registry, SIAMESE, "entity/cat/siamese");
/* 41 */     register(registry, BRITISH_SHORTHAIR, "entity/cat/british_shorthair");
/* 42 */     register(registry, CALICO, "entity/cat/calico");
/* 43 */     register(registry, PERSIAN, "entity/cat/persian");
/* 44 */     register(registry, RAGDOLL, "entity/cat/ragdoll");
/* 45 */     register(registry, WHITE, "entity/cat/white");
/* 46 */     register(registry, JELLIE, "entity/cat/jellie");
/* 47 */     register(registry, ALL_BLACK, "entity/cat/all_black", new SpawnConditionSelectors(
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 52 */           List.of(new VariantSelectorProvider.Selector((VariantSelectorProvider.SelectorCondition)new StructureSpawnCondition((RegistryEntryList)registryEntryLookup
/* 53 */                 .getOrThrow(StructureTags.CATS_SPAWN_AS_BLACK)), 1), new VariantSelectorProvider.Selector((VariantSelectorProvider.SelectorCondition)new MoonBrightnessSpawnCondition(
/* 54 */                 NumberRange.DoubleRange.atLeast(0.9D)), 0))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void register(Registerable<CatVariant> registry, RegistryKey<CatVariant> key, String assetId) {
/* 61 */     register(registry, key, assetId, SpawnConditionSelectors.createFallback(0));
/*    */   }
/*    */   
/*    */   private static void register(Registerable<CatVariant> registry, RegistryKey<CatVariant> key, String assetId, SpawnConditionSelectors spawnConditions) {
/* 65 */     registry.register(key, new CatVariant(new AssetInfo(Identifier.ofVanilla(assetId)), spawnConditions));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CatVariants.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */