/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface EnchantmentTags {
/*    */   public static final TagKey<Enchantment> TOOLTIP_ORDER = of("tooltip_order");
/*    */   public static final TagKey<Enchantment> ARMOR_EXCLUSIVE_SET = of("exclusive_set/armor");
/*    */   public static final TagKey<Enchantment> BOOTS_EXCLUSIVE_SET = of("exclusive_set/boots");
/*    */   public static final TagKey<Enchantment> BOW_EXCLUSIVE_SET = of("exclusive_set/bow");
/*    */   public static final TagKey<Enchantment> CROSSBOW_EXCLUSIVE_SET = of("exclusive_set/crossbow");
/*    */   public static final TagKey<Enchantment> DAMAGE_EXCLUSIVE_SET = of("exclusive_set/damage");
/*    */   public static final TagKey<Enchantment> MINING_EXCLUSIVE_SET = of("exclusive_set/mining");
/*    */   public static final TagKey<Enchantment> RIPTIDE_EXCLUSIVE_SET = of("exclusive_set/riptide");
/*    */   public static final TagKey<Enchantment> TRADEABLE = of("tradeable");
/*    */   public static final TagKey<Enchantment> DOUBLE_TRADE_PRICE = of("double_trade_price");
/*    */   public static final TagKey<Enchantment> IN_ENCHANTING_TABLE = of("in_enchanting_table");
/*    */   public static final TagKey<Enchantment> ON_MOB_SPAWN_EQUIPMENT = of("on_mob_spawn_equipment");
/*    */   public static final TagKey<Enchantment> ON_TRADED_EQUIPMENT = of("on_traded_equipment");
/*    */   public static final TagKey<Enchantment> ON_RANDOM_LOOT = of("on_random_loot");
/*    */   public static final TagKey<Enchantment> CURSE = of("curse");
/*    */   public static final TagKey<Enchantment> SMELTS_LOOT = of("smelts_loot");
/*    */   public static final TagKey<Enchantment> PREVENTS_BEE_SPAWNS_WHEN_MINING = of("prevents_bee_spawns_when_mining");
/*    */   public static final TagKey<Enchantment> PREVENTS_DECORATED_POT_SHATTERING = of("prevents_decorated_pot_shattering");
/*    */   public static final TagKey<Enchantment> PREVENTS_ICE_MELTING = of("prevents_ice_melting");
/*    */   public static final TagKey<Enchantment> PREVENTS_INFESTED_SPAWNS = of("prevents_infested_spawns");
/*    */   public static final TagKey<Enchantment> TREASURE = of("treasure");
/*    */   public static final TagKey<Enchantment> NON_TREASURE = of("non_treasure");
/*    */   public static final TagKey<Enchantment> DESERT_COMMON_TRADE = of("trades/desert_common");
/*    */   public static final TagKey<Enchantment> JUNGLE_COMMON_TRADE = of("trades/jungle_common");
/*    */   public static final TagKey<Enchantment> PLAINS_COMMON_TRADE = of("trades/plains_common");
/*    */   public static final TagKey<Enchantment> SAVANNA_COMMON_TRADE = of("trades/savanna_common");
/*    */   public static final TagKey<Enchantment> SNOW_COMMON_TRADE = of("trades/snow_common");
/*    */   public static final TagKey<Enchantment> SWAMP_COMMON_TRADE = of("trades/swamp_common");
/*    */   public static final TagKey<Enchantment> TAIGA_COMMON_TRADE = of("trades/taiga_common");
/*    */   public static final TagKey<Enchantment> DESERT_SPECIAL_TRADE = of("trades/desert_special");
/*    */   public static final TagKey<Enchantment> JUNGLE_SPECIAL_TRADE = of("trades/jungle_special");
/*    */   public static final TagKey<Enchantment> PLAINS_SPECIAL_TRADE = of("trades/plains_special");
/*    */   public static final TagKey<Enchantment> SAVANNA_SPECIAL_TRADE = of("trades/savanna_special");
/*    */   public static final TagKey<Enchantment> SNOW_SPECIAL_TRADE = of("trades/snow_special");
/*    */   public static final TagKey<Enchantment> SWAMP_SPECIAL_TRADE = of("trades/swamp_special");
/*    */   public static final TagKey<Enchantment> TAIGA_SPECIAL_TRADE = of("trades/taiga_special");
/*    */   
/*    */   private static TagKey<Enchantment> of(String id) {
/* 46 */     return TagKey.of(RegistryKeys.ENCHANTMENT, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\EnchantmentTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */