/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class LootConditionTypes
/*    */ {
/*    */   public static final LootConditionType INVERTED = register("inverted", (MapCodec)InvertedLootCondition.CODEC);
/*    */   public static final LootConditionType ANY_OF = register("any_of", (MapCodec)AnyOfLootCondition.CODEC);
/*    */   public static final LootConditionType ALL_OF = register("all_of", (MapCodec)AllOfLootCondition.CODEC);
/*    */   public static final LootConditionType RANDOM_CHANCE = register("random_chance", (MapCodec)RandomChanceLootCondition.CODEC);
/*    */   public static final LootConditionType RANDOM_CHANCE_WITH_ENCHANTED_BONUS = register("random_chance_with_enchanted_bonus", (MapCodec)RandomChanceWithEnchantedBonusLootCondition.CODEC);
/*    */   public static final LootConditionType ENTITY_PROPERTIES = register("entity_properties", (MapCodec)EntityPropertiesLootCondition.CODEC);
/*    */   public static final LootConditionType KILLED_BY_PLAYER = register("killed_by_player", (MapCodec)KilledByPlayerLootCondition.CODEC);
/*    */   public static final LootConditionType ENTITY_SCORES = register("entity_scores", (MapCodec)EntityScoresLootCondition.CODEC);
/*    */   public static final LootConditionType BLOCK_STATE_PROPERTY = register("block_state_property", (MapCodec)BlockStatePropertyLootCondition.CODEC);
/*    */   public static final LootConditionType MATCH_TOOL = register("match_tool", (MapCodec)MatchToolLootCondition.CODEC);
/*    */   public static final LootConditionType TABLE_BONUS = register("table_bonus", (MapCodec)TableBonusLootCondition.CODEC);
/*    */   public static final LootConditionType SURVIVES_EXPLOSION = register("survives_explosion", (MapCodec)SurvivesExplosionLootCondition.CODEC);
/*    */   public static final LootConditionType DAMAGE_SOURCE_PROPERTIES = register("damage_source_properties", (MapCodec)DamageSourcePropertiesLootCondition.CODEC);
/*    */   public static final LootConditionType LOCATION_CHECK = register("location_check", (MapCodec)LocationCheckLootCondition.CODEC);
/*    */   public static final LootConditionType WEATHER_CHECK = register("weather_check", (MapCodec)WeatherCheckLootCondition.CODEC);
/*    */   public static final LootConditionType REFERENCE = register("reference", (MapCodec)ReferenceLootCondition.CODEC);
/*    */   public static final LootConditionType TIME_CHECK = register("time_check", (MapCodec)TimeCheckLootCondition.CODEC);
/*    */   public static final LootConditionType VALUE_CHECK = register("value_check", (MapCodec)ValueCheckLootCondition.CODEC);
/*    */   public static final LootConditionType ENCHANTMENT_ACTIVE_CHECK = register("enchantment_active_check", (MapCodec)EnchantmentActiveCheckLootCondition.CODEC);
/*    */   
/*    */   private static LootConditionType register(String id, MapCodec<? extends LootCondition> codec) {
/* 32 */     return (LootConditionType)Registry.register(Registries.LOOT_CONDITION_TYPE, Identifier.ofVanilla(id), new LootConditionType(codec));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\LootConditionTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */