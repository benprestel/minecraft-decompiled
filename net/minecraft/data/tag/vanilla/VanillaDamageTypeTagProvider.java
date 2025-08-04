/*     */ package net.minecraft.data.tag.vanilla;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.tag.SimpleTagProvider;
/*     */ import net.minecraft.entity.damage.DamageType;
/*     */ import net.minecraft.entity.damage.DamageTypes;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ 
/*     */ public class VanillaDamageTypeTagProvider extends SimpleTagProvider<DamageType> {
/*     */   public VanillaDamageTypeTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/*  14 */     super(output, RegistryKeys.DAMAGE_TYPE, registriesFuture);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/*  19 */     builder(DamageTypeTags.DAMAGES_HELMET).add((Object[])new RegistryKey[] { DamageTypes.FALLING_ANVIL, DamageTypes.FALLING_BLOCK, DamageTypes.FALLING_STALACTITE });
/*  20 */     builder(DamageTypeTags.BYPASSES_ARMOR).add((Object[])new RegistryKey[] { DamageTypes.ON_FIRE, DamageTypes.IN_WALL, DamageTypes.CRAMMING, DamageTypes.DROWN, DamageTypes.FLY_INTO_WALL, DamageTypes.GENERIC, DamageTypes.WITHER, DamageTypes.DRAGON_BREATH, DamageTypes.STARVE, DamageTypes.FALL, DamageTypes.ENDER_PEARL, DamageTypes.FREEZE, DamageTypes.STALAGMITE, DamageTypes.MAGIC, DamageTypes.INDIRECT_MAGIC, DamageTypes.OUT_OF_WORLD, DamageTypes.GENERIC_KILL, DamageTypes.SONIC_BOOM, DamageTypes.OUTSIDE_BORDER });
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  42 */     builder(DamageTypeTags.BYPASSES_SHIELD).addTag(DamageTypeTags.BYPASSES_ARMOR).add((Object[])new RegistryKey[] { DamageTypes.CACTUS, DamageTypes.CAMPFIRE, DamageTypes.DRY_OUT, DamageTypes.FALLING_ANVIL, DamageTypes.FALLING_STALACTITE, DamageTypes.HOT_FLOOR, DamageTypes.IN_FIRE, DamageTypes.LAVA, DamageTypes.LIGHTNING_BOLT, DamageTypes.SWEET_BERRY_BUSH });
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
/*  56 */     builder(DamageTypeTags.BYPASSES_INVULNERABILITY).add((Object[])new RegistryKey[] { DamageTypes.OUT_OF_WORLD, DamageTypes.GENERIC_KILL });
/*  57 */     builder(DamageTypeTags.BYPASSES_EFFECTS).add(DamageTypes.STARVE);
/*  58 */     builder(DamageTypeTags.BYPASSES_RESISTANCE).add((Object[])new RegistryKey[] { DamageTypes.OUT_OF_WORLD, DamageTypes.GENERIC_KILL });
/*  59 */     builder(DamageTypeTags.BYPASSES_ENCHANTMENTS).add(DamageTypes.SONIC_BOOM);
/*  60 */     builder(DamageTypeTags.IS_FIRE).add((Object[])new RegistryKey[] { DamageTypes.IN_FIRE, DamageTypes.CAMPFIRE, DamageTypes.ON_FIRE, DamageTypes.LAVA, DamageTypes.HOT_FLOOR, DamageTypes.UNATTRIBUTED_FIREBALL, DamageTypes.FIREBALL });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  70 */     builder(DamageTypeTags.IS_PROJECTILE).add((Object[])new RegistryKey[] { DamageTypes.ARROW, DamageTypes.TRIDENT, DamageTypes.MOB_PROJECTILE, DamageTypes.UNATTRIBUTED_FIREBALL, DamageTypes.FIREBALL, DamageTypes.WITHER_SKULL, DamageTypes.THROWN, DamageTypes.WIND_CHARGE });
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
/*  81 */     builder(DamageTypeTags.WITCH_RESISTANT_TO).add((Object[])new RegistryKey[] { DamageTypes.MAGIC, DamageTypes.INDIRECT_MAGIC, DamageTypes.SONIC_BOOM, DamageTypes.THORNS });
/*  82 */     builder(DamageTypeTags.IS_EXPLOSION).add((Object[])new RegistryKey[] { DamageTypes.FIREWORKS, DamageTypes.EXPLOSION, DamageTypes.PLAYER_EXPLOSION, DamageTypes.BAD_RESPAWN_POINT });
/*  83 */     builder(DamageTypeTags.IS_FALL).add((Object[])new RegistryKey[] { DamageTypes.FALL, DamageTypes.ENDER_PEARL, DamageTypes.STALAGMITE });
/*  84 */     builder(DamageTypeTags.IS_DROWNING).add(DamageTypes.DROWN);
/*  85 */     builder(DamageTypeTags.IS_FREEZING).add(DamageTypes.FREEZE);
/*  86 */     builder(DamageTypeTags.IS_LIGHTNING).add(DamageTypes.LIGHTNING_BOLT);
/*  87 */     builder(DamageTypeTags.NO_ANGER).add(DamageTypes.MOB_ATTACK_NO_AGGRO);
/*  88 */     builder(DamageTypeTags.NO_IMPACT).add(DamageTypes.DROWN);
/*  89 */     builder(DamageTypeTags.ALWAYS_MOST_SIGNIFICANT_FALL).add(DamageTypes.OUT_OF_WORLD);
/*  90 */     builder(DamageTypeTags.WITHER_IMMUNE_TO).add(DamageTypes.DROWN);
/*  91 */     builder(DamageTypeTags.IGNITES_ARMOR_STANDS).add((Object[])new RegistryKey[] { DamageTypes.IN_FIRE, DamageTypes.CAMPFIRE });
/*  92 */     builder(DamageTypeTags.BURNS_ARMOR_STANDS).add(DamageTypes.ON_FIRE);
/*  93 */     builder(DamageTypeTags.AVOIDS_GUARDIAN_THORNS).add((Object[])new RegistryKey[] { DamageTypes.MAGIC, DamageTypes.THORNS }).addTag(DamageTypeTags.IS_EXPLOSION);
/*  94 */     builder(DamageTypeTags.ALWAYS_TRIGGERS_SILVERFISH).add(DamageTypes.MAGIC);
/*  95 */     builder(DamageTypeTags.ALWAYS_HURTS_ENDER_DRAGONS).addTag(DamageTypeTags.IS_EXPLOSION);
/*  96 */     builder(DamageTypeTags.NO_KNOCKBACK).add((Object[])new RegistryKey[] { DamageTypes.EXPLOSION, DamageTypes.PLAYER_EXPLOSION, DamageTypes.BAD_RESPAWN_POINT, DamageTypes.IN_FIRE, DamageTypes.LIGHTNING_BOLT, DamageTypes.ON_FIRE, DamageTypes.LAVA, DamageTypes.HOT_FLOOR, DamageTypes.IN_WALL, DamageTypes.CRAMMING, DamageTypes.DROWN, DamageTypes.STARVE, DamageTypes.CACTUS, DamageTypes.FALL, DamageTypes.ENDER_PEARL, DamageTypes.FLY_INTO_WALL, DamageTypes.OUT_OF_WORLD, DamageTypes.GENERIC, DamageTypes.MAGIC, DamageTypes.WITHER, DamageTypes.DRAGON_BREATH, DamageTypes.DRY_OUT, DamageTypes.SWEET_BERRY_BUSH, DamageTypes.FREEZE, DamageTypes.STALAGMITE, DamageTypes.OUTSIDE_BORDER, DamageTypes.GENERIC_KILL, DamageTypes.CAMPFIRE });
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
/* 127 */     builder(DamageTypeTags.ALWAYS_KILLS_ARMOR_STANDS).add((Object[])new RegistryKey[] { DamageTypes.ARROW, DamageTypes.TRIDENT, DamageTypes.FIREBALL, DamageTypes.WITHER_SKULL, DamageTypes.WIND_CHARGE });
/*     */     
/* 129 */     builder(DamageTypeTags.CAN_BREAK_ARMOR_STAND).add(DamageTypes.PLAYER_EXPLOSION).addTag(DamageTypeTags.IS_PLAYER_ATTACK);
/* 130 */     builder(DamageTypeTags.BYPASSES_WOLF_ARMOR).addTag(DamageTypeTags.BYPASSES_INVULNERABILITY).add((Object[])new RegistryKey[] { DamageTypes.CRAMMING, DamageTypes.DROWN, DamageTypes.DRY_OUT, DamageTypes.FREEZE, DamageTypes.IN_WALL, DamageTypes.INDIRECT_MAGIC, DamageTypes.MAGIC, DamageTypes.OUTSIDE_BORDER, DamageTypes.STARVE, DamageTypes.THORNS, DamageTypes.WITHER });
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
/* 145 */     builder(DamageTypeTags.IS_PLAYER_ATTACK).add((Object[])new RegistryKey[] { DamageTypes.PLAYER_ATTACK, DamageTypes.MACE_SMASH });
/* 146 */     builder(DamageTypeTags.BURN_FROM_STEPPING).add((Object[])new RegistryKey[] { DamageTypes.CAMPFIRE, DamageTypes.HOT_FLOOR });
/* 147 */     builder(DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES).add((Object[])new RegistryKey[] { DamageTypes.CACTUS, DamageTypes.FREEZE, DamageTypes.HOT_FLOOR, DamageTypes.IN_FIRE, DamageTypes.LAVA, DamageTypes.LIGHTNING_BOLT, DamageTypes.ON_FIRE });
/*     */     
/* 149 */     builder(DamageTypeTags.PANIC_CAUSES).addTag(DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES).add((Object[])new RegistryKey[] { DamageTypes.ARROW, DamageTypes.DRAGON_BREATH, DamageTypes.EXPLOSION, DamageTypes.FIREBALL, DamageTypes.FIREWORKS, DamageTypes.INDIRECT_MAGIC, DamageTypes.MAGIC, DamageTypes.MOB_ATTACK, DamageTypes.MOB_PROJECTILE, DamageTypes.PLAYER_EXPLOSION, DamageTypes.SONIC_BOOM, DamageTypes.STING, DamageTypes.THROWN, DamageTypes.TRIDENT, DamageTypes.UNATTRIBUTED_FIREBALL, DamageTypes.WIND_CHARGE, DamageTypes.WITHER, DamageTypes.WITHER_SKULL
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 171 */         }).addTag(DamageTypeTags.IS_PLAYER_ATTACK);
/* 172 */     builder(DamageTypeTags.MACE_SMASH).add(DamageTypes.MACE_SMASH);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaDamageTypeTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */