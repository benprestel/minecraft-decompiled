/*     */ package net.minecraft.component;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.enchantment.effect.AttributeEnchantmentEffect;
/*     */ import net.minecraft.enchantment.effect.DamageImmunityEnchantmentEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentEffectEntry;
/*     */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentLocationBasedEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentValueEffect;
/*     */ import net.minecraft.enchantment.effect.TargetedEnchantmentEffect;
/*     */ import net.minecraft.item.CrossbowItem;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.Unit;
/*     */ 
/*     */ public interface EnchantmentEffectComponentTypes {
/*  22 */   public static final Codec<ComponentType<?>> COMPONENT_TYPE_CODEC = Codec.lazyInitialized(() -> Registries.ENCHANTMENT_EFFECT_COMPONENT_TYPE.getCodec()); public static final Codec<ComponentMap> COMPONENT_MAP_CODEC = ComponentMap.createCodec(COMPONENT_TYPE_CODEC); public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> DAMAGE_PROTECTION; public static final ComponentType<List<EnchantmentEffectEntry<DamageImmunityEnchantmentEffect>>> DAMAGE_IMMUNITY; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> DAMAGE; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> SMASH_DAMAGE_PER_FALLEN_BLOCK; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> KNOCKBACK; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> ARMOR_EFFECTIVENESS; public static final ComponentType<List<TargetedEnchantmentEffect<EnchantmentEntityEffect>>> POST_ATTACK; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentEntityEffect>>> HIT_BLOCK; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> ITEM_DAMAGE; public static final ComponentType<List<AttributeEnchantmentEffect>> ATTRIBUTES; public static final ComponentType<List<TargetedEnchantmentEffect<EnchantmentValueEffect>>> EQUIPMENT_DROPS; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentLocationBasedEffect>>> LOCATION_CHANGED; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentEntityEffect>>> TICK; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> AMMO_USE; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> PROJECTILE_PIERCING;
/*     */   
/*     */   static {
/*  25 */     DAMAGE_PROTECTION = register("damage_protection", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_DAMAGE).listOf()));
/*     */ 
/*     */ 
/*     */     
/*  29 */     DAMAGE_IMMUNITY = register("damage_immunity", builder -> builder.codec(EnchantmentEffectEntry.createCodec(DamageImmunityEnchantmentEffect.CODEC, LootContextTypes.ENCHANTED_DAMAGE).listOf()));
/*     */ 
/*     */     
/*  32 */     DAMAGE = register("damage", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_DAMAGE).listOf()));
/*     */ 
/*     */ 
/*     */     
/*  36 */     SMASH_DAMAGE_PER_FALLEN_BLOCK = register("smash_damage_per_fallen_block", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_DAMAGE).listOf()));
/*     */ 
/*     */     
/*  39 */     KNOCKBACK = register("knockback", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_DAMAGE).listOf()));
/*     */ 
/*     */     
/*  42 */     ARMOR_EFFECTIVENESS = register("armor_effectiveness", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_DAMAGE).listOf()));
/*     */ 
/*     */ 
/*     */     
/*  46 */     POST_ATTACK = register("post_attack", builder -> builder.codec(TargetedEnchantmentEffect.createPostAttackCodec(EnchantmentEntityEffect.CODEC, LootContextTypes.ENCHANTED_DAMAGE).listOf()));
/*     */ 
/*     */     
/*  49 */     HIT_BLOCK = register("hit_block", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentEntityEffect.CODEC, LootContextTypes.HIT_BLOCK).listOf()));
/*     */ 
/*     */     
/*  52 */     ITEM_DAMAGE = register("item_damage", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ITEM).listOf()));
/*     */ 
/*     */     
/*  55 */     ATTRIBUTES = register("attributes", builder -> builder.codec(AttributeEnchantmentEffect.CODEC.codec().listOf()));
/*     */ 
/*     */ 
/*     */     
/*  59 */     EQUIPMENT_DROPS = register("equipment_drops", builder -> builder.codec(TargetedEnchantmentEffect.createEquipmentDropsCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_DAMAGE).listOf()));
/*     */ 
/*     */ 
/*     */     
/*  63 */     LOCATION_CHANGED = register("location_changed", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentLocationBasedEffect.CODEC, LootContextTypes.ENCHANTED_LOCATION).listOf()));
/*     */ 
/*     */     
/*  66 */     TICK = register("tick", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentEntityEffect.CODEC, LootContextTypes.ENCHANTED_ENTITY).listOf()));
/*     */ 
/*     */     
/*  69 */     AMMO_USE = register("ammo_use", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ITEM).listOf()));
/*     */ 
/*     */     
/*  72 */     PROJECTILE_PIERCING = register("projectile_piercing", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ITEM).listOf()));
/*     */ 
/*     */     
/*  75 */     PROJECTILE_SPAWNED = register("projectile_spawned", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentEntityEffect.CODEC, LootContextTypes.ENCHANTED_ENTITY).listOf()));
/*     */ 
/*     */     
/*  78 */     PROJECTILE_SPREAD = register("projectile_spread", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ENTITY).listOf()));
/*     */ 
/*     */     
/*  81 */     PROJECTILE_COUNT = register("projectile_count", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ENTITY).listOf()));
/*     */ 
/*     */ 
/*     */     
/*  85 */     TRIDENT_RETURN_ACCELERATION = register("trident_return_acceleration", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ENTITY).listOf()));
/*     */ 
/*     */ 
/*     */     
/*  89 */     FISHING_TIME_REDUCTION = register("fishing_time_reduction", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ENTITY).listOf()));
/*     */ 
/*     */     
/*  92 */     FISHING_LUCK_BONUS = register("fishing_luck_bonus", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ENTITY).listOf()));
/*     */ 
/*     */     
/*  95 */     BLOCK_EXPERIENCE = register("block_experience", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ITEM).listOf()));
/*     */ 
/*     */     
/*  98 */     MOB_EXPERIENCE = register("mob_experience", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ENTITY).listOf()));
/*     */ 
/*     */     
/* 101 */     REPAIR_WITH_XP = register("repair_with_xp", builder -> builder.codec(EnchantmentEffectEntry.createCodec(EnchantmentValueEffect.CODEC, LootContextTypes.ENCHANTED_ITEM).listOf()));
/*     */     
/* 103 */     CROSSBOW_CHARGE_TIME = register("crossbow_charge_time", builder -> builder.codec(EnchantmentValueEffect.CODEC));
/*     */     
/* 105 */     CROSSBOW_CHARGING_SOUNDS = register("crossbow_charging_sounds", builder -> builder.codec(CrossbowItem.LoadingSounds.CODEC.listOf()));
/*     */     
/* 107 */     TRIDENT_SOUND = register("trident_sound", builder -> builder.codec(SoundEvent.ENTRY_CODEC.listOf()));
/* 108 */     PREVENT_EQUIPMENT_DROP = register("prevent_equipment_drop", builder -> builder.codec(Unit.CODEC));
/* 109 */     PREVENT_ARMOR_CHANGE = register("prevent_armor_change", builder -> builder.codec(Unit.CODEC));
/*     */     
/* 111 */     TRIDENT_SPIN_ATTACK_STRENGTH = register("trident_spin_attack_strength", builder -> builder.codec(EnchantmentValueEffect.CODEC));
/*     */   }
/*     */   public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentEntityEffect>>> PROJECTILE_SPAWNED; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> PROJECTILE_SPREAD; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> PROJECTILE_COUNT; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> TRIDENT_RETURN_ACCELERATION; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> FISHING_TIME_REDUCTION; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> FISHING_LUCK_BONUS; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> BLOCK_EXPERIENCE; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> MOB_EXPERIENCE; public static final ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> REPAIR_WITH_XP; public static final ComponentType<EnchantmentValueEffect> CROSSBOW_CHARGE_TIME; public static final ComponentType<List<CrossbowItem.LoadingSounds>> CROSSBOW_CHARGING_SOUNDS; public static final ComponentType<List<RegistryEntry<SoundEvent>>> TRIDENT_SOUND; public static final ComponentType<Unit> PREVENT_EQUIPMENT_DROP; public static final ComponentType<Unit> PREVENT_ARMOR_CHANGE; public static final ComponentType<EnchantmentValueEffect> TRIDENT_SPIN_ATTACK_STRENGTH;
/*     */   static ComponentType<?> getDefault(Registry<ComponentType<?>> registry) {
/* 115 */     return DAMAGE_PROTECTION;
/*     */   }
/*     */   
/*     */   private static <T> ComponentType<T> register(String id, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
/* 119 */     return (ComponentType<T>)Registry.register(Registries.ENCHANTMENT_EFFECT_COMPONENT_TYPE, id, ((ComponentType.Builder)builderOperator.apply(ComponentType.builder())).build());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\EnchantmentEffectComponentTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */