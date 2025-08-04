/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface EntityTypeTags {
/*    */   public static final TagKey<EntityType<?>> SKELETONS = of("skeletons");
/*    */   public static final TagKey<EntityType<?>> ZOMBIES = of("zombies");
/*    */   public static final TagKey<EntityType<?>> RAIDERS = of("raiders");
/*    */   public static final TagKey<EntityType<?>> UNDEAD = of("undead");
/*    */   public static final TagKey<EntityType<?>> BEEHIVE_INHABITORS = of("beehive_inhabitors");
/*    */   public static final TagKey<EntityType<?>> ARROWS = of("arrows");
/*    */   public static final TagKey<EntityType<?>> IMPACT_PROJECTILES = of("impact_projectiles");
/*    */   public static final TagKey<EntityType<?>> POWDER_SNOW_WALKABLE_MOBS = of("powder_snow_walkable_mobs");
/*    */   public static final TagKey<EntityType<?>> AXOLOTL_ALWAYS_HOSTILES = of("axolotl_always_hostiles");
/*    */   public static final TagKey<EntityType<?>> AXOLOTL_HUNT_TARGETS = of("axolotl_hunt_targets");
/*    */   public static final TagKey<EntityType<?>> FREEZE_IMMUNE_ENTITY_TYPES = of("freeze_immune_entity_types");
/*    */   public static final TagKey<EntityType<?>> FREEZE_HURTS_EXTRA_TYPES = of("freeze_hurts_extra_types");
/*    */   public static final TagKey<EntityType<?>> CAN_BREATHE_UNDER_WATER = of("can_breathe_under_water");
/*    */   public static final TagKey<EntityType<?>> FROG_FOOD = of("frog_food");
/*    */   public static final TagKey<EntityType<?>> FALL_DAMAGE_IMMUNE = of("fall_damage_immune");
/*    */   public static final TagKey<EntityType<?>> DISMOUNTS_UNDERWATER = of("dismounts_underwater");
/*    */   public static final TagKey<EntityType<?>> NON_CONTROLLING_RIDER = of("non_controlling_rider");
/*    */   public static final TagKey<EntityType<?>> DEFLECTS_PROJECTILES = of("deflects_projectiles");
/*    */   public static final TagKey<EntityType<?>> CAN_TURN_IN_BOATS = of("can_turn_in_boats");
/*    */   public static final TagKey<EntityType<?>> ILLAGER = of("illager");
/*    */   public static final TagKey<EntityType<?>> AQUATIC = of("aquatic");
/*    */   public static final TagKey<EntityType<?>> ARTHROPOD = of("arthropod");
/*    */   public static final TagKey<EntityType<?>> IGNORES_POISON_AND_REGEN = of("ignores_poison_and_regen");
/*    */   public static final TagKey<EntityType<?>> INVERTED_HEALING_AND_HARM = of("inverted_healing_and_harm");
/*    */   public static final TagKey<EntityType<?>> WITHER_FRIENDS = of("wither_friends");
/*    */   public static final TagKey<EntityType<?>> ILLAGER_FRIENDS = of("illager_friends");
/*    */   public static final TagKey<EntityType<?>> NOT_SCARY_FOR_PUFFERFISH = of("not_scary_for_pufferfish");
/*    */   public static final TagKey<EntityType<?>> SENSITIVE_TO_IMPALING = of("sensitive_to_impaling");
/*    */   public static final TagKey<EntityType<?>> SENSITIVE_TO_BANE_OF_ARTHROPODS = of("sensitive_to_bane_of_arthropods");
/*    */   public static final TagKey<EntityType<?>> SENSITIVE_TO_SMITE = of("sensitive_to_smite");
/*    */   public static final TagKey<EntityType<?>> NO_ANGER_FROM_WIND_CHARGE = of("no_anger_from_wind_charge");
/*    */   public static final TagKey<EntityType<?>> IMMUNE_TO_OOZING = of("immune_to_oozing");
/*    */   public static final TagKey<EntityType<?>> IMMUNE_TO_INFESTED = of("immune_to_infested");
/*    */   public static final TagKey<EntityType<?>> REDIRECTABLE_PROJECTILE = of("redirectable_projectile");
/*    */   public static final TagKey<EntityType<?>> BOAT = of("boat");
/*    */   public static final TagKey<EntityType<?>> CAN_EQUIP_SADDLE = of("can_equip_saddle");
/*    */   public static final TagKey<EntityType<?>> CAN_EQUIP_HARNESS = of("can_equip_harness");
/*    */   public static final TagKey<EntityType<?>> CAN_WEAR_HORSE_ARMOR = of("can_wear_horse_armor");
/*    */   public static final TagKey<EntityType<?>> FOLLOWABLE_FRIENDLY_MOBS = of("followable_friendly_mobs");
/*    */   
/*    */   private static TagKey<EntityType<?>> of(String id) {
/* 49 */     return TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\EntityTypeTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */