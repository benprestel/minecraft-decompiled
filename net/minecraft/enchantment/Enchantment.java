/*     */ package net.minecraft.enchantment;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.datafixers.util.Function8;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArraySet;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.enchantment.effect.AttributeEnchantmentEffect;
/*     */ import net.minecraft.enchantment.effect.DamageImmunityEnchantmentEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentEffectEntry;
/*     */ import net.minecraft.enchantment.effect.EnchantmentEffectTarget;
/*     */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentLocationBasedEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentValueEffect;
/*     */ import net.minecraft.enchantment.effect.TargetedEnchantmentEffect;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.apache.commons.lang3.mutable.MutableFloat;
/*     */ 
/*     */ public final class Enchantment extends Record {
/*     */   private final Text description;
/*     */   private final Definition definition;
/*     */   private final RegistryEntryList<Enchantment> exclusiveSet;
/*     */   private final ComponentMap effects;
/*     */   public static final int MAX_LEVEL = 255;
/*     */   public static final Codec<Enchantment> CODEC;
/*  67 */   public static final Codec<RegistryEntry<Enchantment>> ENTRY_CODEC = (Codec<RegistryEntry<Enchantment>>)RegistryFixedCodec.of(RegistryKeys.ENCHANTMENT); public static final PacketCodec<RegistryByteBuf, RegistryEntry<Enchantment>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.ENCHANTMENT); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("description").forGetter(Enchantment::description), (App)Definition.CODEC.forGetter(Enchantment::definition), (App)RegistryCodecs.entryList(RegistryKeys.ENCHANTMENT).optionalFieldOf("exclusive_set", RegistryEntryList.of(new RegistryEntry[0])).forGetter(Enchantment::exclusiveSet), (App)EnchantmentEffectComponentTypes.COMPONENT_MAP_CODEC.optionalFieldOf("effects", ComponentMap.EMPTY).forGetter(Enchantment::effects)).apply((Applicative)instance, Enchantment::new)); }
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
/*     */   public static Cost constantCost(int base) {
/*  79 */     return new Cost(base, 0);
/*     */   }
/*     */   
/*     */   public static Cost leveledCost(int base, int perLevel) {
/*  83 */     return new Cost(base, perLevel);
/*     */   }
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
/*     */   public static Definition definition(RegistryEntryList<Item> supportedItems, RegistryEntryList<Item> primaryItems, int weight, int maxLevel, Cost minCost, Cost maxCost, int anvilCost, AttributeModifierSlot... slots) {
/*  96 */     return new Definition(supportedItems, Optional.of(primaryItems), weight, maxLevel, minCost, maxCost, anvilCost, List.of(slots));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Definition definition(RegistryEntryList<Item> supportedItems, int weight, int maxLevel, Cost minCost, Cost maxCost, int anvilCost, AttributeModifierSlot... slots) {
/* 108 */     return new Definition(supportedItems, Optional.empty(), weight, maxLevel, minCost, maxCost, anvilCost, List.of(slots));
/*     */   }
/*     */   
/*     */   public Map<EquipmentSlot, ItemStack> getEquipment(LivingEntity entity) {
/* 112 */     Map<EquipmentSlot, ItemStack> map = Maps.newEnumMap(EquipmentSlot.class);
/*     */     
/* 114 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 115 */       if (slotMatches(equipmentSlot)) {
/* 116 */         ItemStack itemStack = entity.getEquippedStack(equipmentSlot);
/* 117 */         if (!itemStack.isEmpty()) {
/* 118 */           map.put(equipmentSlot, itemStack);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 123 */     return map;
/*     */   }
/*     */   
/*     */   public RegistryEntryList<Item> getApplicableItems() {
/* 127 */     return this.definition.supportedItems();
/*     */   }
/*     */   
/*     */   public boolean slotMatches(EquipmentSlot slot) {
/* 131 */     return this.definition.slots().stream().anyMatch(slotx -> slotx.matches(equipmentSlot));
/*     */   }
/*     */   
/*     */   public boolean isPrimaryItem(ItemStack stack) {
/* 135 */     return (isSupportedItem(stack) && (this.definition.primaryItems.isEmpty() || stack.isIn(this.definition.primaryItems.get())));
/*     */   }
/*     */   
/*     */   public boolean isSupportedItem(ItemStack stack) {
/* 139 */     return stack.isIn(this.definition.supportedItems);
/*     */   }
/*     */   
/*     */   public int getWeight() {
/* 143 */     return this.definition.weight();
/*     */   }
/*     */   
/*     */   public int getAnvilCost() {
/* 147 */     return this.definition.anvilCost();
/*     */   }
/*     */   
/*     */   public int getMinLevel() {
/* 151 */     return 1;
/*     */   }
/*     */   
/*     */   public int getMaxLevel() {
/* 155 */     return this.definition.maxLevel();
/*     */   }
/*     */   
/*     */   public int getMinPower(int level) {
/* 159 */     return this.definition.minCost().forLevel(level);
/*     */   }
/*     */   
/*     */   public int getMaxPower(int level) {
/* 163 */     return this.definition.maxCost().forLevel(level);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 167 */     return "Enchantment " + this.description.getString();
/*     */   }
/*     */   
/*     */   public static boolean canBeCombined(RegistryEntry<Enchantment> first, RegistryEntry<Enchantment> second) {
/* 171 */     return (!first.equals(second) && !((Enchantment)first.value()).exclusiveSet.contains(second) && !((Enchantment)second.value()).exclusiveSet.contains(first));
/*     */   }
/*     */   
/*     */   public static Text getName(RegistryEntry<Enchantment> enchantment, int level) {
/* 175 */     MutableText mutableText = ((Enchantment)enchantment.value()).description.copy();
/* 176 */     if (enchantment.isIn(EnchantmentTags.CURSE)) {
/* 177 */       Texts.setStyleIfAbsent(mutableText, Style.EMPTY.withColor(Formatting.RED));
/*     */     } else {
/* 179 */       Texts.setStyleIfAbsent(mutableText, Style.EMPTY.withColor(Formatting.GRAY));
/*     */     } 
/*     */     
/* 182 */     if (level != 1 || ((Enchantment)enchantment.value()).getMaxLevel() != 1) {
/* 183 */       mutableText.append(ScreenTexts.SPACE).append((Text)Text.translatable("enchantment.level." + level));
/*     */     }
/*     */     
/* 186 */     return (Text)mutableText;
/*     */   }
/*     */   
/*     */   public boolean isAcceptableItem(ItemStack stack) {
/* 190 */     return this.definition.supportedItems().contains(stack.getRegistryEntry());
/*     */   }
/*     */   
/*     */   public <T> List<T> getEffect(ComponentType<List<T>> type) {
/* 194 */     return (List<T>)this.effects.getOrDefault(type, List.of());
/*     */   }
/*     */   
/*     */   public boolean hasDamageImmunityTo(ServerWorld world, int level, Entity user, DamageSource damageSource) {
/* 198 */     LootContext lootContext = createEnchantedDamageLootContext(world, level, user, damageSource);
/*     */     
/* 200 */     for (EnchantmentEffectEntry<DamageImmunityEnchantmentEffect> enchantmentEffectEntry : getEffect(EnchantmentEffectComponentTypes.DAMAGE_IMMUNITY)) {
/* 201 */       if (enchantmentEffectEntry.test(lootContext)) {
/* 202 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 206 */     return false;
/*     */   }
/*     */   
/*     */   public void modifyDamageProtection(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat damageProtection) {
/* 210 */     LootContext lootContext = createEnchantedDamageLootContext(world, level, user, damageSource);
/*     */     
/* 212 */     for (EnchantmentEffectEntry<EnchantmentValueEffect> enchantmentEffectEntry : getEffect(EnchantmentEffectComponentTypes.DAMAGE_PROTECTION)) {
/* 213 */       if (enchantmentEffectEntry.test(lootContext)) {
/* 214 */         damageProtection.setValue(((EnchantmentValueEffect)enchantmentEffectEntry.effect()).apply(level, user.getRandom(), damageProtection.floatValue()));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void modifyItemDamage(ServerWorld world, int level, ItemStack stack, MutableFloat itemDamage) {
/* 220 */     modifyValue(EnchantmentEffectComponentTypes.ITEM_DAMAGE, world, level, stack, itemDamage);
/*     */   }
/*     */   
/*     */   public void modifyAmmoUse(ServerWorld world, int level, ItemStack projectileStack, MutableFloat ammoUse) {
/* 224 */     modifyValue(EnchantmentEffectComponentTypes.AMMO_USE, world, level, projectileStack, ammoUse);
/*     */   }
/*     */   
/*     */   public void modifyProjectilePiercing(ServerWorld world, int level, ItemStack stack, MutableFloat projectilePiercing) {
/* 228 */     modifyValue(EnchantmentEffectComponentTypes.PROJECTILE_PIERCING, world, level, stack, projectilePiercing);
/*     */   }
/*     */   
/*     */   public void modifyBlockExperience(ServerWorld world, int level, ItemStack stack, MutableFloat blockExperience) {
/* 232 */     modifyValue(EnchantmentEffectComponentTypes.BLOCK_EXPERIENCE, world, level, stack, blockExperience);
/*     */   }
/*     */   
/*     */   public void modifyMobExperience(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat mobExperience) {
/* 236 */     modifyValue(EnchantmentEffectComponentTypes.MOB_EXPERIENCE, world, level, stack, user, mobExperience);
/*     */   }
/*     */   
/*     */   public void modifyRepairWithExperience(ServerWorld world, int level, ItemStack stack, MutableFloat repairWithExperience) {
/* 240 */     modifyValue(EnchantmentEffectComponentTypes.REPAIR_WITH_XP, world, level, stack, repairWithExperience);
/*     */   }
/*     */   
/*     */   public void modifyTridentReturnAcceleration(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat tridentReturnAcceleration) {
/* 244 */     modifyValue(EnchantmentEffectComponentTypes.TRIDENT_RETURN_ACCELERATION, world, level, stack, user, tridentReturnAcceleration);
/*     */   }
/*     */   
/*     */   public void modifyTridentSpinAttackStrength(Random random, int level, MutableFloat tridentSpinAttackStrength) {
/* 248 */     modifyValue(EnchantmentEffectComponentTypes.TRIDENT_SPIN_ATTACK_STRENGTH, random, level, tridentSpinAttackStrength);
/*     */   }
/*     */   
/*     */   public void modifyFishingTimeReduction(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat fishingTimeReduction) {
/* 252 */     modifyValue(EnchantmentEffectComponentTypes.FISHING_TIME_REDUCTION, world, level, stack, user, fishingTimeReduction);
/*     */   }
/*     */   
/*     */   public void modifyFishingLuckBonus(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat fishingLuckBonus) {
/* 256 */     modifyValue(EnchantmentEffectComponentTypes.FISHING_LUCK_BONUS, world, level, stack, user, fishingLuckBonus);
/*     */   }
/*     */   
/*     */   public void modifyDamage(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat damage) {
/* 260 */     modifyValue(EnchantmentEffectComponentTypes.DAMAGE, world, level, stack, user, damageSource, damage);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void modifySmashDamagePerFallenBlock(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat smashDamagePerFallenBlock) {
/* 266 */     modifyValue(EnchantmentEffectComponentTypes.SMASH_DAMAGE_PER_FALLEN_BLOCK, world, level, stack, user, damageSource, smashDamagePerFallenBlock);
/*     */   }
/*     */   
/*     */   public void modifyKnockback(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat knockback) {
/* 270 */     modifyValue(EnchantmentEffectComponentTypes.KNOCKBACK, world, level, stack, user, damageSource, knockback);
/*     */   }
/*     */   
/*     */   public void modifyArmorEffectiveness(ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat armorEffectiveness) {
/* 274 */     modifyValue(EnchantmentEffectComponentTypes.ARMOR_EFFECTIVENESS, world, level, stack, user, damageSource, armorEffectiveness);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onTargetDamaged(ServerWorld world, int level, EnchantmentEffectContext context, EnchantmentEffectTarget target, Entity user, DamageSource damageSource) {
/* 280 */     for (TargetedEnchantmentEffect<EnchantmentEntityEffect> targetedEnchantmentEffect : getEffect(EnchantmentEffectComponentTypes.POST_ATTACK)) {
/* 281 */       if (target == targetedEnchantmentEffect.enchanted()) {
/* 282 */         applyTargetedEffect(targetedEnchantmentEffect, world, level, context, user, damageSource);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void applyTargetedEffect(TargetedEnchantmentEffect<EnchantmentEntityEffect> effect, ServerWorld world, int level, EnchantmentEffectContext context, Entity user, DamageSource damageSource) {
/* 295 */     if (effect.test(createEnchantedDamageLootContext(world, level, user, damageSource))) {
/* 296 */       switch (null.field_7133[effect.affected().ordinal()]) { default: throw new MatchException(null, null);
/*     */         case 1: 
/*     */         case 2: 
/* 299 */         case 3: break; }  Entity entity = user;
/*     */       
/* 301 */       if (entity != null) {
/* 302 */         ((EnchantmentEntityEffect)effect.effect()).apply(world, level, context, entity, entity.getPos());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void modifyProjectileCount(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat projectileCount) {
/* 308 */     modifyValue(EnchantmentEffectComponentTypes.PROJECTILE_COUNT, world, level, stack, user, projectileCount);
/*     */   }
/*     */   
/*     */   public void modifyProjectileSpread(ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat projectileSpread) {
/* 312 */     modifyValue(EnchantmentEffectComponentTypes.PROJECTILE_SPREAD, world, level, stack, user, projectileSpread);
/*     */   }
/*     */   
/*     */   public void modifyCrossbowChargeTime(Random random, int level, MutableFloat crossbowChargeTime) {
/* 316 */     modifyValue(EnchantmentEffectComponentTypes.CROSSBOW_CHARGE_TIME, random, level, crossbowChargeTime);
/*     */   }
/*     */   
/*     */   public void modifyValue(ComponentType<EnchantmentValueEffect> type, Random random, int level, MutableFloat value) {
/* 320 */     EnchantmentValueEffect enchantmentValueEffect = (EnchantmentValueEffect)this.effects.get(type);
/* 321 */     if (enchantmentValueEffect != null) {
/* 322 */       value.setValue(enchantmentValueEffect.apply(level, random, value.floatValue()));
/*     */     }
/*     */   }
/*     */   
/*     */   public void onTick(ServerWorld world, int level, EnchantmentEffectContext context, Entity user) {
/* 327 */     applyEffects(
/* 328 */         getEffect(EnchantmentEffectComponentTypes.TICK), 
/* 329 */         createEnchantedEntityLootContext(world, level, user, user.getPos()), effect -> effect.apply(serverWorld, i, enchantmentEffectContext, entity, entity.getPos()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onProjectileSpawned(ServerWorld world, int level, EnchantmentEffectContext context, Entity user) {
/* 335 */     applyEffects(
/* 336 */         getEffect(EnchantmentEffectComponentTypes.PROJECTILE_SPAWNED), 
/* 337 */         createEnchantedEntityLootContext(world, level, user, user.getPos()), effect -> effect.apply(serverWorld, i, enchantmentEffectContext, entity, entity.getPos()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHitBlock(ServerWorld world, int level, EnchantmentEffectContext context, Entity enchantedEntity, Vec3d pos, BlockState state) {
/* 343 */     applyEffects(
/* 344 */         getEffect(EnchantmentEffectComponentTypes.HIT_BLOCK), 
/* 345 */         createHitBlockLootContext(world, level, enchantedEntity, pos, state), effect -> effect.apply(serverWorld, i, enchantmentEffectContext, entity, vec3d));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void modifyValue(ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> type, ServerWorld world, int level, ItemStack stack, MutableFloat value) {
/* 353 */     applyEffects(
/* 354 */         getEffect(type), 
/* 355 */         createEnchantedItemLootContext(world, level, stack), effect -> mutableFloat.setValue(effect.apply(i, serverWorld.getRandom(), mutableFloat.getValue().floatValue())));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void modifyValue(ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> type, ServerWorld world, int level, ItemStack stack, Entity user, MutableFloat value) {
/* 363 */     applyEffects(
/* 364 */         getEffect(type), 
/* 365 */         createEnchantedEntityLootContext(world, level, user, user.getPos()), effect -> mutableFloat.setValue(effect.apply(i, entity.getRandom(), mutableFloat.floatValue())));
/*     */   }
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
/*     */   private void modifyValue(ComponentType<List<EnchantmentEffectEntry<EnchantmentValueEffect>>> type, ServerWorld world, int level, ItemStack stack, Entity user, DamageSource damageSource, MutableFloat value) {
/* 379 */     applyEffects(
/* 380 */         getEffect(type), 
/* 381 */         createEnchantedDamageLootContext(world, level, user, damageSource), effect -> mutableFloat.setValue(effect.apply(i, entity.getRandom(), mutableFloat.floatValue())));
/*     */   }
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
/*     */   public static LootContext createEnchantedDamageLootContext(ServerWorld world, int level, Entity entity, DamageSource damageSource) {
/* 394 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.THIS_ENTITY, entity).add(LootContextParameters.ENCHANTMENT_LEVEL, Integer.valueOf(level)).add(LootContextParameters.ORIGIN, entity.getPos()).add(LootContextParameters.DAMAGE_SOURCE, damageSource).addOptional(LootContextParameters.ATTACKING_ENTITY, damageSource.getAttacker()).addOptional(LootContextParameters.DIRECT_ATTACKING_ENTITY, damageSource.getSource()).build(LootContextTypes.ENCHANTED_DAMAGE);
/* 395 */     return (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static LootContext createEnchantedItemLootContext(ServerWorld world, int level, ItemStack stack) {
/* 402 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.TOOL, stack).add(LootContextParameters.ENCHANTMENT_LEVEL, Integer.valueOf(level)).build(LootContextTypes.ENCHANTED_ITEM);
/* 403 */     return (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static LootContext createEnchantedLocationLootContext(ServerWorld world, int level, Entity entity, boolean enchantmentActive) {
/* 412 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.THIS_ENTITY, entity).add(LootContextParameters.ENCHANTMENT_LEVEL, Integer.valueOf(level)).add(LootContextParameters.ORIGIN, entity.getPos()).add(LootContextParameters.ENCHANTMENT_ACTIVE, Boolean.valueOf(enchantmentActive)).build(LootContextTypes.ENCHANTED_LOCATION);
/* 413 */     return (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static LootContext createEnchantedEntityLootContext(ServerWorld world, int level, Entity entity, Vec3d pos) {
/* 421 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.THIS_ENTITY, entity).add(LootContextParameters.ENCHANTMENT_LEVEL, Integer.valueOf(level)).add(LootContextParameters.ORIGIN, pos).build(LootContextTypes.ENCHANTED_ENTITY);
/* 422 */     return (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static LootContext createHitBlockLootContext(ServerWorld world, int level, Entity entity, Vec3d pos, BlockState state) {
/* 431 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.THIS_ENTITY, entity).add(LootContextParameters.ENCHANTMENT_LEVEL, Integer.valueOf(level)).add(LootContextParameters.ORIGIN, pos).add(LootContextParameters.BLOCK_STATE, state).build(LootContextTypes.HIT_BLOCK);
/* 432 */     return (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/*     */   }
/*     */   
/*     */   private static <T> void applyEffects(List<EnchantmentEffectEntry<T>> entries, LootContext lootContext, Consumer<T> effectConsumer) {
/* 436 */     for (EnchantmentEffectEntry<T> enchantmentEffectEntry : entries) {
/* 437 */       if (enchantmentEffectEntry.test(lootContext))
/* 438 */         effectConsumer.accept((T)enchantmentEffectEntry.effect()); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void applyLocationBasedEffects(ServerWorld world, int level, EnchantmentEffectContext context, LivingEntity user) {
/*     */     ObjectArraySet<EnchantmentLocationBasedEffect> objectArraySet;
/* 444 */     EquipmentSlot equipmentSlot = context.slot();
/* 445 */     if (equipmentSlot == null)
/* 446 */       return;  Map<Enchantment, Set<EnchantmentLocationBasedEffect>> map = user.getLocationBasedEnchantmentEffects(equipmentSlot);
/* 447 */     if (!slotMatches(equipmentSlot)) {
/* 448 */       Set<EnchantmentLocationBasedEffect> set1 = map.remove(this);
/* 449 */       if (set1 != null)
/* 450 */         set1.forEach(effect -> effect.remove(enchantmentEffectContext, (Entity)livingEntity, livingEntity.getPos(), i)); 
/*     */       return;
/*     */     } 
/* 453 */     Set<EnchantmentLocationBasedEffect> set = map.get(this);
/*     */     
/* 455 */     for (EnchantmentEffectEntry<EnchantmentLocationBasedEffect> enchantmentEffectEntry : getEffect(EnchantmentEffectComponentTypes.LOCATION_CHANGED)) {
/* 456 */       EnchantmentLocationBasedEffect enchantmentLocationBasedEffect = (EnchantmentLocationBasedEffect)enchantmentEffectEntry.effect();
/* 457 */       boolean bl = (set != null && set.contains(enchantmentLocationBasedEffect));
/* 458 */       if (enchantmentEffectEntry.test(createEnchantedLocationLootContext(world, level, (Entity)user, bl))) {
/* 459 */         if (!bl) {
/* 460 */           if (set == null) {
/* 461 */             objectArraySet = new ObjectArraySet();
/* 462 */             map.put(this, objectArraySet);
/*     */           } 
/*     */           
/* 465 */           objectArraySet.add(enchantmentLocationBasedEffect);
/*     */         } 
/*     */         
/* 468 */         enchantmentLocationBasedEffect.apply(world, level, context, (Entity)user, user.getPos(), !bl); continue;
/* 469 */       }  if (objectArraySet != null && objectArraySet.remove(enchantmentLocationBasedEffect)) {
/* 470 */         enchantmentLocationBasedEffect.remove(context, (Entity)user, user.getPos(), level);
/*     */       }
/*     */     } 
/*     */     
/* 474 */     if (objectArraySet != null && objectArraySet.isEmpty()) {
/* 475 */       map.remove(this);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeLocationBasedEffects(int level, EnchantmentEffectContext context, LivingEntity user) {
/* 482 */     EquipmentSlot equipmentSlot = context.slot();
/* 483 */     if (equipmentSlot == null)
/* 484 */       return;  Set<EnchantmentLocationBasedEffect> set = (Set<EnchantmentLocationBasedEffect>)user.getLocationBasedEnchantmentEffects(equipmentSlot).remove(this);
/* 485 */     if (set == null)
/* 486 */       return;  for (EnchantmentLocationBasedEffect enchantmentLocationBasedEffect : set) {
/* 487 */       enchantmentLocationBasedEffect.remove(context, (Entity)user, user.getPos(), level);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     private final Enchantment.Definition definition;
/*     */     
/*     */     private RegistryEntryList<Enchantment> exclusiveSet;
/*     */     
/*     */     private final Map<ComponentType<?>, List<?>> effectLists;
/*     */     
/*     */     private final ComponentMap.Builder effectMap;
/*     */ 
/*     */     
/*     */     public Builder(Enchantment.Definition properties) {
/* 504 */       this.exclusiveSet = (RegistryEntryList<Enchantment>)RegistryEntryList.of(new RegistryEntry[0]); this.effectLists = new HashMap<>(); this.effectMap = ComponentMap.builder(); this.definition = properties;
/*     */     }
/*     */     
/*     */     public Builder exclusiveSet(RegistryEntryList<Enchantment> exclusiveSet) {
/* 508 */       this.exclusiveSet = exclusiveSet;
/* 509 */       return this;
/*     */     }
/*     */     
/*     */     public <E> Builder addEffect(ComponentType<List<EnchantmentEffectEntry<E>>> effectType, E effect, LootCondition.Builder requirements) {
/* 513 */       getEffectsList((ComponentType)effectType).add(new EnchantmentEffectEntry(effect, Optional.of(requirements.build())));
/* 514 */       return this;
/*     */     }
/*     */     
/*     */     public <E> Builder addEffect(ComponentType<List<EnchantmentEffectEntry<E>>> effectType, E effect) {
/* 518 */       getEffectsList((ComponentType)effectType).add(new EnchantmentEffectEntry(effect, Optional.empty()));
/* 519 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <E> Builder addEffect(ComponentType<List<TargetedEnchantmentEffect<E>>> type, EnchantmentEffectTarget enchanted, EnchantmentEffectTarget affected, E effect, LootCondition.Builder requirements) {
/* 529 */       getEffectsList((ComponentType)type).add(new TargetedEnchantmentEffect(enchanted, affected, effect, Optional.of(requirements.build())));
/* 530 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public <E> Builder addEffect(ComponentType<List<TargetedEnchantmentEffect<E>>> type, EnchantmentEffectTarget enchanted, EnchantmentEffectTarget affected, E effect) {
/* 536 */       getEffectsList((ComponentType)type).add(new TargetedEnchantmentEffect(enchanted, affected, effect, Optional.empty()));
/* 537 */       return this;
/*     */     }
/*     */     
/*     */     public Builder addEffect(ComponentType<List<AttributeEnchantmentEffect>> type, AttributeEnchantmentEffect effect) {
/* 541 */       getEffectsList(type).add(effect);
/* 542 */       return this;
/*     */     }
/*     */     
/*     */     public <E> Builder addNonListEffect(ComponentType<E> type, E effect) {
/* 546 */       this.effectMap.add(type, effect);
/* 547 */       return this;
/*     */     }
/*     */     
/*     */     public Builder addEffect(ComponentType<Unit> type) {
/* 551 */       this.effectMap.add(type, Unit.INSTANCE);
/* 552 */       return this;
/*     */     }
/*     */     
/*     */     private <E> List<E> getEffectsList(ComponentType<List<E>> type) {
/* 556 */       return (List<E>)this.effectLists.computeIfAbsent(type, type -> {
/*     */             ArrayList<E> arrayList = new ArrayList<>();
/*     */             this.effectMap.add(componentType, arrayList);
/*     */             return arrayList;
/*     */           });
/*     */     }
/*     */     
/*     */     public Enchantment build(Identifier id) {
/* 564 */       return new Enchantment((Text)Text.translatable(Util.createTranslationKey("enchantment", id)), this.definition, this.exclusiveSet, this.effectMap.build());
/*     */     } }
/*     */   public static final class Cost extends Record { private final int base;
/*     */     private final int perLevelAboveFirst;
/*     */     public static final Codec<Cost> CODEC;
/*     */     
/* 570 */     static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("base").forGetter(Cost::base), (App)Codec.INT.fieldOf("per_level_above_first").forGetter(Cost::perLevelAboveFirst)).apply((Applicative)instance, Cost::new)); } public int perLevelAboveFirst() { return this.perLevelAboveFirst; }
/*     */     public int base() { return this.base; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/Enchantment$Cost;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/Enchantment$Cost;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/Enchantment$Cost;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/Enchantment$Cost; }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/Enchantment$Cost;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/Enchantment$Cost;
/*     */     }
/* 577 */     public int forLevel(int level) { return this.base + this.perLevelAboveFirst * (level - 1); }
/*     */     public Cost(int i, int j) { this.base = i; this.perLevelAboveFirst = j; } }
/*     */   
/*     */   public static final class Definition extends Record
/*     */   {
/*     */     final RegistryEntryList<Item> supportedItems;
/*     */     final Optional<RegistryEntryList<Item>> primaryItems;
/*     */     private final int weight;
/*     */     private final int maxLevel; private final Enchantment.Cost minCost; private final Enchantment.Cost maxCost; private final int anvilCost; private final List<AttributeModifierSlot> slots; public static final MapCodec<Definition> CODEC; public Definition(RegistryEntryList<Item> registryEntryList, Optional<RegistryEntryList<Item>> optional, int i, int j, Enchantment.Cost cost, Enchantment.Cost cost2, int k, List<AttributeModifierSlot> list) { this.supportedItems = registryEntryList;
/*     */       this.primaryItems = optional;
/*     */       this.weight = i;
/*     */       this.maxLevel = j;
/*     */       this.minCost = cost;
/*     */       this.maxCost = cost2;
/*     */       this.anvilCost = k;
/*     */       this.slots = list; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/Enchantment$Definition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/Enchantment$Definition; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/Enchantment$Definition;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/Enchantment$Definition; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/Enchantment$Definition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/Enchantment$Definition;
/* 592 */       //   0	8	1	object	Ljava/lang/Object; } public RegistryEntryList<Item> supportedItems() { return this.supportedItems; } public Optional<RegistryEntryList<Item>> primaryItems() { return this.primaryItems; } public int weight() { return this.weight; } static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.ITEM).fieldOf("supported_items").forGetter(Definition::supportedItems), (App)RegistryCodecs.entryList(RegistryKeys.ITEM).optionalFieldOf("primary_items").forGetter(Definition::primaryItems), (App)Codecs.rangedInt(1, 1024).fieldOf("weight").forGetter(Definition::weight), (App)Codecs.rangedInt(1, 255).fieldOf("max_level").forGetter(Definition::maxLevel), (App)Enchantment.Cost.CODEC.fieldOf("min_cost").forGetter(Definition::minCost), (App)Enchantment.Cost.CODEC.fieldOf("max_cost").forGetter(Definition::maxCost), (App)Codecs.NON_NEGATIVE_INT.fieldOf("anvil_cost").forGetter(Definition::anvilCost), (App)AttributeModifierSlot.CODEC.listOf().fieldOf("slots").forGetter(Definition::slots)).apply((Applicative)instance, Definition::new)); } public int maxLevel() { return this.maxLevel; } public Enchantment.Cost minCost() {
/*     */       return this.minCost;
/*     */     } public Enchantment.Cost maxCost() {
/*     */       return this.maxCost;
/*     */     } public int anvilCost() {
/*     */       return this.anvilCost;
/*     */     } public List<AttributeModifierSlot> slots() {
/*     */       return this.slots;
/*     */     }
/*     */   } public static Builder builder(Definition definition) {
/* 602 */     return new Builder(definition);
/*     */   }
/*     */   
/*     */   public Enchantment(Text text, Definition definition, RegistryEntryList<Enchantment> registryEntryList, ComponentMap componentMap) {
/*     */     this.description = text;
/*     */     this.definition = definition;
/*     */     this.exclusiveSet = registryEntryList;
/*     */     this.effects = componentMap;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/Enchantment;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/enchantment/Enchantment;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/Enchantment;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/enchantment/Enchantment;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Text description() {
/*     */     return this.description;
/*     */   }
/*     */   
/*     */   public Definition definition() {
/*     */     return this.definition;
/*     */   }
/*     */   
/*     */   public RegistryEntryList<Enchantment> exclusiveSet() {
/*     */     return this.exclusiveSet;
/*     */   }
/*     */   
/*     */   public ComponentMap effects() {
/*     */     return this.effects;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\Enchantment.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */