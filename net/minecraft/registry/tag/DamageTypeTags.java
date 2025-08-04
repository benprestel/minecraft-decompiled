/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.entity.damage.DamageType;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface DamageTypeTags {
/*    */   public static final TagKey<DamageType> DAMAGES_HELMET = of("damages_helmet");
/*    */   public static final TagKey<DamageType> BYPASSES_ARMOR = of("bypasses_armor");
/*    */   public static final TagKey<DamageType> BYPASSES_SHIELD = of("bypasses_shield");
/*    */   public static final TagKey<DamageType> BYPASSES_INVULNERABILITY = of("bypasses_invulnerability");
/*    */   public static final TagKey<DamageType> BYPASSES_COOLDOWN = of("bypasses_cooldown");
/*    */   public static final TagKey<DamageType> BYPASSES_EFFECTS = of("bypasses_effects");
/*    */   public static final TagKey<DamageType> BYPASSES_RESISTANCE = of("bypasses_resistance");
/*    */   public static final TagKey<DamageType> BYPASSES_ENCHANTMENTS = of("bypasses_enchantments");
/*    */   public static final TagKey<DamageType> IS_FIRE = of("is_fire");
/*    */   public static final TagKey<DamageType> IS_PROJECTILE = of("is_projectile");
/*    */   public static final TagKey<DamageType> WITCH_RESISTANT_TO = of("witch_resistant_to");
/*    */   public static final TagKey<DamageType> IS_EXPLOSION = of("is_explosion");
/*    */   public static final TagKey<DamageType> IS_FALL = of("is_fall");
/*    */   public static final TagKey<DamageType> IS_DROWNING = of("is_drowning");
/*    */   public static final TagKey<DamageType> IS_FREEZING = of("is_freezing");
/*    */   public static final TagKey<DamageType> IS_LIGHTNING = of("is_lightning");
/*    */   public static final TagKey<DamageType> NO_ANGER = of("no_anger");
/*    */   public static final TagKey<DamageType> NO_IMPACT = of("no_impact");
/*    */   public static final TagKey<DamageType> ALWAYS_MOST_SIGNIFICANT_FALL = of("always_most_significant_fall");
/*    */   public static final TagKey<DamageType> WITHER_IMMUNE_TO = of("wither_immune_to");
/*    */   public static final TagKey<DamageType> IGNITES_ARMOR_STANDS = of("ignites_armor_stands");
/*    */   public static final TagKey<DamageType> BURNS_ARMOR_STANDS = of("burns_armor_stands");
/*    */   public static final TagKey<DamageType> AVOIDS_GUARDIAN_THORNS = of("avoids_guardian_thorns");
/*    */   public static final TagKey<DamageType> ALWAYS_TRIGGERS_SILVERFISH = of("always_triggers_silverfish");
/*    */   public static final TagKey<DamageType> ALWAYS_HURTS_ENDER_DRAGONS = of("always_hurts_ender_dragons");
/*    */   public static final TagKey<DamageType> NO_KNOCKBACK = of("no_knockback");
/*    */   public static final TagKey<DamageType> ALWAYS_KILLS_ARMOR_STANDS = of("always_kills_armor_stands");
/*    */   public static final TagKey<DamageType> CAN_BREAK_ARMOR_STAND = of("can_break_armor_stand");
/*    */   public static final TagKey<DamageType> BYPASSES_WOLF_ARMOR = of("bypasses_wolf_armor");
/*    */   public static final TagKey<DamageType> IS_PLAYER_ATTACK = of("is_player_attack");
/*    */   public static final TagKey<DamageType> BURN_FROM_STEPPING = of("burn_from_stepping");
/*    */   public static final TagKey<DamageType> PANIC_CAUSES = of("panic_causes");
/*    */   public static final TagKey<DamageType> PANIC_ENVIRONMENTAL_CAUSES = of("panic_environmental_causes");
/*    */   public static final TagKey<DamageType> MACE_SMASH = of("mace_smash");
/*    */   
/*    */   private static TagKey<DamageType> of(String id) {
/* 44 */     return TagKey.of(RegistryKeys.DAMAGE_TYPE, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\DamageTypeTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */