/*     */ package net.minecraft.enchantment.provider;
/*     */ 
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.Enchantments;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface TradeRebalanceEnchantmentProviders
/*     */ {
/*     */   public static final RegistryKey<EnchantmentProvider> DESERT_ARMORER_BOOTS_4 = EnchantmentProviders.of("trades/desert_armorer_boots_4");
/*     */   public static final RegistryKey<EnchantmentProvider> DESERT_ARMORER_LEGGINGS_4 = EnchantmentProviders.of("trades/desert_armorer_leggings_4");
/*     */   public static final RegistryKey<EnchantmentProvider> DESERT_ARMORER_CHESTPLATE_4 = EnchantmentProviders.of("trades/desert_armorer_chestplate_4");
/*     */   public static final RegistryKey<EnchantmentProvider> DESERT_ARMORER_HELMET_4 = EnchantmentProviders.of("trades/desert_armorer_helmet_4");
/*     */   public static final RegistryKey<EnchantmentProvider> DESERT_ARMORER_LEGGINGS_5 = EnchantmentProviders.of("trades/desert_armorer_leggings_5");
/*     */   public static final RegistryKey<EnchantmentProvider> DESERT_ARMORER_CHESTPLATE_5 = EnchantmentProviders.of("trades/desert_armorer_chestplate_5");
/*     */   public static final RegistryKey<EnchantmentProvider> PLAINS_ARMORER_BOOTS_4 = EnchantmentProviders.of("trades/plains_armorer_boots_4");
/*     */   public static final RegistryKey<EnchantmentProvider> PLAINS_ARMORER_LEGGINGS_4 = EnchantmentProviders.of("trades/plains_armorer_leggings_4");
/*     */   public static final RegistryKey<EnchantmentProvider> PLAINS_ARMORER_CHESTPLATE_4 = EnchantmentProviders.of("trades/plains_armorer_chestplate_4");
/*     */   public static final RegistryKey<EnchantmentProvider> PLAINS_ARMORER_HELMET_4 = EnchantmentProviders.of("trades/plains_armorer_helmet_4");
/*     */   public static final RegistryKey<EnchantmentProvider> PLAINS_ARMORER_BOOTS_5 = EnchantmentProviders.of("trades/plains_armorer_boots_5");
/*     */   public static final RegistryKey<EnchantmentProvider> PLAINS_ARMORER_LEGGINGS_5 = EnchantmentProviders.of("trades/plains_armorer_leggings_5");
/*     */   public static final RegistryKey<EnchantmentProvider> SAVANNA_ARMORER_BOOTS_4 = EnchantmentProviders.of("trades/savanna_armorer_boots_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SAVANNA_ARMORER_LEGGINGS_4 = EnchantmentProviders.of("trades/savanna_armorer_leggings_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SAVANNA_ARMORER_CHESTPLATE_4 = EnchantmentProviders.of("trades/savanna_armorer_chestplate_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SAVANNA_ARMORER_HELMET_4 = EnchantmentProviders.of("trades/savanna_armorer_helmet_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SAVANNA_ARMORER_CHESTPLATE_5 = EnchantmentProviders.of("trades/savanna_armorer_chestplate_5");
/*     */   public static final RegistryKey<EnchantmentProvider> SAVANNA_ARMORER_HELMET_5 = EnchantmentProviders.of("trades/savanna_armorer_helmet_5");
/*     */   
/*     */   static void bootstrap(Registerable<EnchantmentProvider> registry) {
/*  50 */     RegistryEntryLookup<Enchantment> registryEntryLookup = registry.getRegistryLookup(RegistryKeys.ENCHANTMENT);
/*  51 */     registry.register(DESERT_ARMORER_BOOTS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.THORNS), (IntProvider)ConstantIntProvider.create(1)));
/*  52 */     registry.register(DESERT_ARMORER_LEGGINGS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.THORNS), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  55 */     registry.register(DESERT_ARMORER_CHESTPLATE_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.THORNS), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  58 */     registry.register(DESERT_ARMORER_HELMET_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.THORNS), (IntProvider)ConstantIntProvider.create(1)));
/*  59 */     registry.register(DESERT_ARMORER_LEGGINGS_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.THORNS), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  62 */     registry.register(DESERT_ARMORER_CHESTPLATE_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.THORNS), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  65 */     registry.register(PLAINS_ARMORER_BOOTS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  68 */     registry.register(PLAINS_ARMORER_LEGGINGS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  71 */     registry.register(PLAINS_ARMORER_CHESTPLATE_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  74 */     registry.register(PLAINS_ARMORER_HELMET_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  77 */     registry.register(PLAINS_ARMORER_BOOTS_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  80 */     registry.register(PLAINS_ARMORER_LEGGINGS_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  83 */     registry.register(SAVANNA_ARMORER_BOOTS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.BINDING_CURSE), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  86 */     registry.register(SAVANNA_ARMORER_LEGGINGS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.BINDING_CURSE), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  89 */     registry.register(SAVANNA_ARMORER_CHESTPLATE_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.BINDING_CURSE), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  92 */     registry.register(SAVANNA_ARMORER_HELMET_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.BINDING_CURSE), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  95 */     registry.register(SAVANNA_ARMORER_CHESTPLATE_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.BINDING_CURSE), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/*  98 */     registry.register(SAVANNA_ARMORER_HELMET_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.BINDING_CURSE), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 101 */     registry.register(SNOW_ARMORER_BOOTS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.FROST_WALKER), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 104 */     registry.register(SNOW_ARMORER_HELMET_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.AQUA_AFFINITY), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 107 */     registry.register(SNOW_ARMORER_BOOTS_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.FROST_WALKER), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 110 */     registry.register(SNOW_ARMORER_HELMET_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.AQUA_AFFINITY), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 113 */     registry.register(JUNGLE_ARMORER_BOOTS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.UNBREAKING), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 116 */     registry.register(JUNGLE_ARMORER_LEGGINGS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.UNBREAKING), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 119 */     registry.register(JUNGLE_ARMORER_CHESTPLATE_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.UNBREAKING), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 122 */     registry.register(JUNGLE_ARMORER_HELMET_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.UNBREAKING), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 125 */     registry.register(JUNGLE_ARMORER_BOOTS_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.FEATHER_FALLING), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 128 */     registry.register(JUNGLE_ARMORER_HELMET_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.PROJECTILE_PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 131 */     registry.register(SWAMP_ARMORER_BOOTS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.MENDING), (IntProvider)ConstantIntProvider.create(1)));
/* 132 */     registry.register(SWAMP_ARMORER_LEGGINGS_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.MENDING), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 135 */     registry.register(SWAMP_ARMORER_CHESTPLATE_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.MENDING), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 138 */     registry.register(SWAMP_ARMORER_HELMET_4, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.MENDING), (IntProvider)ConstantIntProvider.create(1)));
/* 139 */     registry.register(SWAMP_ARMORER_BOOTS_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.DEPTH_STRIDER), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 142 */     registry.register(SWAMP_ARMORER_HELMET_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.RESPIRATION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 145 */     registry.register(TAIGA_ARMORER_LEGGINGS_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.BLAST_PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */ 
/*     */     
/* 148 */     registry.register(TAIGA_ARMORER_CHESTPLATE_5, new SingleEnchantmentProvider((RegistryEntry<Enchantment>)registryEntryLookup.getOrThrow(Enchantments.BLAST_PROTECTION), (IntProvider)ConstantIntProvider.create(1)));
/*     */   }
/*     */   
/*     */   public static final RegistryKey<EnchantmentProvider> SNOW_ARMORER_BOOTS_4 = EnchantmentProviders.of("trades/snow_armorer_boots_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SNOW_ARMORER_HELMET_4 = EnchantmentProviders.of("trades/snow_armorer_helmet_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SNOW_ARMORER_BOOTS_5 = EnchantmentProviders.of("trades/snow_armorer_boots_5");
/*     */   public static final RegistryKey<EnchantmentProvider> SNOW_ARMORER_HELMET_5 = EnchantmentProviders.of("trades/snow_armorer_helmet_5");
/*     */   public static final RegistryKey<EnchantmentProvider> JUNGLE_ARMORER_BOOTS_4 = EnchantmentProviders.of("trades/jungle_armorer_boots_4");
/*     */   public static final RegistryKey<EnchantmentProvider> JUNGLE_ARMORER_LEGGINGS_4 = EnchantmentProviders.of("trades/jungle_armorer_leggings_4");
/*     */   public static final RegistryKey<EnchantmentProvider> JUNGLE_ARMORER_CHESTPLATE_4 = EnchantmentProviders.of("trades/jungle_armorer_chestplate_4");
/*     */   public static final RegistryKey<EnchantmentProvider> JUNGLE_ARMORER_HELMET_4 = EnchantmentProviders.of("trades/jungle_armorer_helmet_4");
/*     */   public static final RegistryKey<EnchantmentProvider> JUNGLE_ARMORER_BOOTS_5 = EnchantmentProviders.of("trades/jungle_armorer_boots_5");
/*     */   public static final RegistryKey<EnchantmentProvider> JUNGLE_ARMORER_HELMET_5 = EnchantmentProviders.of("trades/jungle_armorer_helmet_5");
/*     */   public static final RegistryKey<EnchantmentProvider> SWAMP_ARMORER_BOOTS_4 = EnchantmentProviders.of("trades/swamp_armorer_boots_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SWAMP_ARMORER_LEGGINGS_4 = EnchantmentProviders.of("trades/swamp_armorer_leggings_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SWAMP_ARMORER_CHESTPLATE_4 = EnchantmentProviders.of("trades/swamp_armorer_chestplate_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SWAMP_ARMORER_HELMET_4 = EnchantmentProviders.of("trades/swamp_armorer_helmet_4");
/*     */   public static final RegistryKey<EnchantmentProvider> SWAMP_ARMORER_BOOTS_5 = EnchantmentProviders.of("trades/swamp_armorer_boots_5");
/*     */   public static final RegistryKey<EnchantmentProvider> SWAMP_ARMORER_HELMET_5 = EnchantmentProviders.of("trades/swamp_armorer_helmet_5");
/*     */   public static final RegistryKey<EnchantmentProvider> TAIGA_ARMORER_LEGGINGS_5 = EnchantmentProviders.of("trades/taiga_armorer_leggings_5");
/*     */   public static final RegistryKey<EnchantmentProvider> TAIGA_ARMORER_CHESTPLATE_5 = EnchantmentProviders.of("trades/taiga_armorer_chestplate_5");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\provider\TradeRebalanceEnchantmentProviders.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */