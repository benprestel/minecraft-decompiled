/*    */ package net.minecraft.enchantment.provider;
/*    */ 
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.enchantment.Enchantments;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.EnchantmentTags;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public interface EnchantmentProviders
/*    */ {
/*    */   public static final RegistryKey<EnchantmentProvider> MOB_SPAWN_EQUIPMENT = of("mob_spawn_equipment");
/*    */   public static final RegistryKey<EnchantmentProvider> PILLAGER_SPAWN_CROSSBOW = of("pillager_spawn_crossbow");
/*    */   public static final RegistryKey<EnchantmentProvider> PILLAGER_POST_WAVE_3_RAID = of("raid/pillager_post_wave_3");
/*    */   
/*    */   static void bootstrap(Registerable<EnchantmentProvider> registry) {
/* 23 */     RegistryEntryLookup<Enchantment> registryEntryLookup = registry.getRegistryLookup(RegistryKeys.ENCHANTMENT);
/* 24 */     registry.register(MOB_SPAWN_EQUIPMENT, new ByCostWithDifficultyEnchantmentProvider((RegistryEntryList<Enchantment>)registryEntryLookup
/* 25 */           .getOrThrow(EnchantmentTags.ON_MOB_SPAWN_EQUIPMENT), 5, 17));
/*    */     
/* 27 */     registry.register(PILLAGER_SPAWN_CROSSBOW, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup
/* 28 */           .getOrThrow(Enchantments.PIERCING), (IntProvider)ConstantIntProvider.create(1)));
/*    */     
/* 30 */     registry.register(PILLAGER_POST_WAVE_3_RAID, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup
/* 31 */           .getOrThrow(Enchantments.QUICK_CHARGE), (IntProvider)ConstantIntProvider.create(1)));
/*    */     
/* 33 */     registry.register(PILLAGER_POST_WAVE_5_RAID, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup
/* 34 */           .getOrThrow(Enchantments.QUICK_CHARGE), (IntProvider)ConstantIntProvider.create(2)));
/*    */     
/* 36 */     registry.register(VINDICATOR_RAID, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.SHARPNESS), (IntProvider)ConstantIntProvider.create(1)));
/* 37 */     registry.register(VINDICATOR_POST_WAVE_5_RAID, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup
/* 38 */           .getOrThrow(Enchantments.SHARPNESS), (IntProvider)ConstantIntProvider.create(2)));
/*    */     
/* 40 */     registry.register(ENDERMAN_LOOT_DROP, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.SILK_TOUCH), (IntProvider)ConstantIntProvider.create(1)));
/*    */   }
/*    */   public static final RegistryKey<EnchantmentProvider> PILLAGER_POST_WAVE_5_RAID = of("raid/pillager_post_wave_5"); public static final RegistryKey<EnchantmentProvider> VINDICATOR_RAID = of("raid/vindicator"); public static final RegistryKey<EnchantmentProvider> VINDICATOR_POST_WAVE_5_RAID = of("raid/vindicator_post_wave_5"); public static final RegistryKey<EnchantmentProvider> ENDERMAN_LOOT_DROP = of("enderman_loot_drop");
/*    */   static RegistryKey<EnchantmentProvider> of(String id) {
/* 44 */     return RegistryKey.of(RegistryKeys.ENCHANTMENT_PROVIDER, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\provider\EnchantmentProviders.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */