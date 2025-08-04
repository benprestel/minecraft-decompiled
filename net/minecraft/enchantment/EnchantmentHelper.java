/*     */ package net.minecraft.enchantment;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.component.type.EnchantableComponent;
/*     */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*     */ import net.minecraft.enchantment.effect.AttributeEnchantmentEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentEffectTarget;
/*     */ import net.minecraft.enchantment.effect.EnchantmentValueEffect;
/*     */ import net.minecraft.enchantment.effect.TargetedEnchantmentEffect;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProvider;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.collection.Weighting;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ import org.apache.commons.lang3.mutable.MutableFloat;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EnchantmentHelper {
/*     */   public static int getLevel(RegistryEntry<Enchantment> enchantment, ItemStack stack) {
/*  57 */     ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)stack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
/*  58 */     return itemEnchantmentsComponent.getLevel(enchantment);
/*     */   }
/*     */   
/*     */   public static ItemEnchantmentsComponent apply(ItemStack stack, java.util.function.Consumer<ItemEnchantmentsComponent.Builder> applier) {
/*  62 */     ComponentType<ItemEnchantmentsComponent> componentType = getEnchantmentsComponentType(stack);
/*  63 */     ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)stack.get(componentType);
/*  64 */     if (itemEnchantmentsComponent == null) {
/*  65 */       return ItemEnchantmentsComponent.DEFAULT;
/*     */     }
/*  67 */     ItemEnchantmentsComponent.Builder builder = new ItemEnchantmentsComponent.Builder(itemEnchantmentsComponent);
/*  68 */     applier.accept(builder);
/*  69 */     ItemEnchantmentsComponent itemEnchantmentsComponent2 = builder.build();
/*  70 */     stack.set(componentType, itemEnchantmentsComponent2);
/*  71 */     return itemEnchantmentsComponent2;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canHaveEnchantments(ItemStack stack) {
/*  76 */     return stack.contains(getEnchantmentsComponentType(stack));
/*     */   }
/*     */   
/*     */   public static void set(ItemStack stack, ItemEnchantmentsComponent enchantments) {
/*  80 */     stack.set(getEnchantmentsComponentType(stack), enchantments);
/*     */   }
/*     */   
/*     */   public static ItemEnchantmentsComponent getEnchantments(ItemStack stack) {
/*  84 */     return (ItemEnchantmentsComponent)stack.getOrDefault(getEnchantmentsComponentType(stack), ItemEnchantmentsComponent.DEFAULT);
/*     */   }
/*     */   
/*     */   private static ComponentType<ItemEnchantmentsComponent> getEnchantmentsComponentType(ItemStack stack) {
/*  88 */     return stack.isOf(Items.ENCHANTED_BOOK) ? DataComponentTypes.STORED_ENCHANTMENTS : DataComponentTypes.ENCHANTMENTS;
/*     */   }
/*     */   
/*     */   public static boolean hasEnchantments(ItemStack stack) {
/*  92 */     return (!((ItemEnchantmentsComponent)stack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)).isEmpty() || 
/*  93 */       !((ItemEnchantmentsComponent)stack.getOrDefault(DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)).isEmpty());
/*     */   }
/*     */   
/*     */   public static int getItemDamage(ServerWorld world, ItemStack stack, int baseItemDamage) {
/*  97 */     MutableFloat mutableFloat = new MutableFloat(baseItemDamage);
/*  98 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyItemDamage(serverWorld, level, itemStack, mutableFloat));
/*  99 */     return mutableFloat.intValue();
/*     */   }
/*     */   
/*     */   public static int getAmmoUse(ServerWorld world, ItemStack rangedWeaponStack, ItemStack projectileStack, int baseAmmoUse) {
/* 103 */     MutableFloat mutableFloat = new MutableFloat(baseAmmoUse);
/* 104 */     forEachEnchantment(rangedWeaponStack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyAmmoUse(serverWorld, level, itemStack, mutableFloat));
/* 105 */     return mutableFloat.intValue();
/*     */   }
/*     */   
/*     */   public static int getBlockExperience(ServerWorld world, ItemStack stack, int baseBlockExperience) {
/* 109 */     MutableFloat mutableFloat = new MutableFloat(baseBlockExperience);
/* 110 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyBlockExperience(serverWorld, level, itemStack, mutableFloat));
/* 111 */     return mutableFloat.intValue();
/*     */   }
/*     */   
/*     */   public static int getMobExperience(ServerWorld world, @Nullable Entity attacker, Entity mob, int baseMobExperience) {
/* 115 */     if (attacker instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)attacker;
/* 116 */       MutableFloat mutableFloat = new MutableFloat(baseMobExperience);
/* 117 */       forEachEnchantment(livingEntity, (enchantment, level, context) -> ((Enchantment)enchantment.value()).modifyMobExperience(serverWorld, level, context.stack(), entity, mutableFloat));
/* 118 */       return mutableFloat.intValue(); }
/*     */     
/* 120 */     return baseMobExperience;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ItemStack getEnchantedBookWith(EnchantmentLevelEntry entry) {
/* 125 */     ItemStack itemStack = new ItemStack((ItemConvertible)Items.ENCHANTED_BOOK);
/* 126 */     itemStack.addEnchantment(entry.enchantment(), entry.level());
/* 127 */     return itemStack;
/*     */   }
/*     */   
/*     */   private static void forEachEnchantment(ItemStack stack, Consumer consumer) {
/* 131 */     ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)stack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
/*     */     
/* 133 */     for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)itemEnchantmentsComponent.getEnchantmentEntries()) {
/* 134 */       consumer.accept((RegistryEntry<Enchantment>)entry.getKey(), entry.getIntValue());
/*     */     }
/*     */   }
/*     */   
/*     */   private static void forEachEnchantment(ItemStack stack, EquipmentSlot slot, LivingEntity entity, ContextAwareConsumer contextAwareConsumer) {
/* 139 */     if (stack.isEmpty())
/* 140 */       return;  ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)stack.get(DataComponentTypes.ENCHANTMENTS);
/* 141 */     if (itemEnchantmentsComponent == null || itemEnchantmentsComponent.isEmpty())
/* 142 */       return;  EnchantmentEffectContext enchantmentEffectContext = new EnchantmentEffectContext(stack, slot, entity);
/*     */     
/* 144 */     for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)itemEnchantmentsComponent.getEnchantmentEntries()) {
/* 145 */       RegistryEntry<Enchantment> registryEntry = (RegistryEntry<Enchantment>)entry.getKey();
/* 146 */       if (((Enchantment)registryEntry.value()).slotMatches(slot)) {
/* 147 */         contextAwareConsumer.accept(registryEntry, entry.getIntValue(), enchantmentEffectContext);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void forEachEnchantment(LivingEntity entity, ContextAwareConsumer contextAwareConsumer) {
/* 155 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 156 */       forEachEnchantment(entity.getEquippedStack(equipmentSlot), equipmentSlot, entity, contextAwareConsumer);
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean isInvulnerableTo(ServerWorld world, LivingEntity user, DamageSource damageSource) {
/* 161 */     MutableBoolean mutableBoolean = new MutableBoolean();
/*     */ 
/*     */     
/* 164 */     forEachEnchantment(user, (enchantment, level, context) -> mutableBoolean.setValue((mutableBoolean.isTrue() || ((Enchantment)enchantment.value()).hasDamageImmunityTo(serverWorld, level, (Entity)livingEntity, damageSource))));
/*     */ 
/*     */ 
/*     */     
/* 168 */     return mutableBoolean.isTrue();
/*     */   }
/*     */   
/*     */   public static float getProtectionAmount(ServerWorld world, LivingEntity user, DamageSource damageSource) {
/* 172 */     MutableFloat mutableFloat = new MutableFloat(0.0F);
/*     */     
/* 174 */     forEachEnchantment(user, (enchantment, level, context) -> ((Enchantment)enchantment.value()).modifyDamageProtection(serverWorld, level, context.stack(), (Entity)livingEntity, damageSource, mutableFloat));
/*     */     
/* 176 */     return mutableFloat.floatValue();
/*     */   }
/*     */   
/*     */   public static float getDamage(ServerWorld world, ItemStack stack, Entity target, DamageSource damageSource, float baseDamage) {
/* 180 */     MutableFloat mutableFloat = new MutableFloat(baseDamage);
/* 181 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyDamage(serverWorld, level, itemStack, entity, damageSource, mutableFloat));
/* 182 */     return mutableFloat.floatValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getSmashDamagePerFallenBlock(ServerWorld world, ItemStack stack, Entity target, DamageSource damageSource, float baseSmashDamagePerFallenBlock) {
/* 188 */     MutableFloat mutableFloat = new MutableFloat(baseSmashDamagePerFallenBlock);
/*     */     
/* 190 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifySmashDamagePerFallenBlock(serverWorld, level, itemStack, entity, damageSource, mutableFloat));
/*     */     
/* 192 */     return mutableFloat.floatValue();
/*     */   }
/*     */   
/*     */   public static float getArmorEffectiveness(ServerWorld world, ItemStack stack, Entity user, DamageSource damageSource, float baseArmorEffectiveness) {
/* 196 */     MutableFloat mutableFloat = new MutableFloat(baseArmorEffectiveness);
/* 197 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyArmorEffectiveness(serverWorld, level, itemStack, entity, damageSource, mutableFloat));
/* 198 */     return mutableFloat.floatValue();
/*     */   }
/*     */   
/*     */   public static float modifyKnockback(ServerWorld world, ItemStack stack, Entity target, DamageSource damageSource, float baseKnockback) {
/* 202 */     MutableFloat mutableFloat = new MutableFloat(baseKnockback);
/* 203 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyKnockback(serverWorld, level, itemStack, entity, damageSource, mutableFloat));
/* 204 */     return mutableFloat.floatValue();
/*     */   }
/*     */   
/*     */   public static void onTargetDamaged(ServerWorld world, Entity target, DamageSource damageSource) {
/* 208 */     Entity entity = damageSource.getAttacker(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 209 */       onTargetDamaged(world, target, damageSource, livingEntity.getWeaponStack()); }
/*     */     else
/* 211 */     { onTargetDamaged(world, target, damageSource, null); }
/*     */   
/*     */   }
/*     */   
/*     */   public static void onTargetDamaged(ServerWorld world, Entity target, DamageSource damageSource, @Nullable ItemStack weapon) {
/* 216 */     onTargetDamaged(world, target, damageSource, weapon, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void onTargetDamaged(ServerWorld world, Entity target, DamageSource damageSource, @Nullable ItemStack weapon, @Nullable java.util.function.Consumer<Item> breakCallback) {
/* 222 */     if (target instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)target;
/*     */ 
/*     */       
/* 225 */       forEachEnchantment(livingEntity, (enchantment, level, context) -> ((Enchantment)enchantment.value()).onTargetDamaged(serverWorld, level, context, EnchantmentEffectTarget.VICTIM, entity, damageSource)); }
/*     */ 
/*     */ 
/*     */     
/* 229 */     if (weapon != null) {
/* 230 */       Entity entity = damageSource.getAttacker(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 235 */         forEachEnchantment(weapon, EquipmentSlot.MAINHAND, livingEntity, (enchantment, level, context) -> ((Enchantment)enchantment.value()).onTargetDamaged(serverWorld, level, context, EnchantmentEffectTarget.ATTACKER, entity, damageSource)); }
/*     */       
/* 237 */       else if (breakCallback != null)
/* 238 */       { EnchantmentEffectContext enchantmentEffectContext = new EnchantmentEffectContext(weapon, null, null, breakCallback);
/*     */ 
/*     */         
/* 241 */         forEachEnchantment(weapon, (enchantment, level) -> ((Enchantment)enchantment.value()).onTargetDamaged(serverWorld, level, enchantmentEffectContext, EnchantmentEffectTarget.ATTACKER, entity, damageSource)); }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void applyLocationBasedEffects(ServerWorld world, LivingEntity user) {
/* 249 */     forEachEnchantment(user, (enchantment, level, context) -> ((Enchantment)enchantment.value()).applyLocationBasedEffects(serverWorld, level, context, livingEntity));
/*     */   }
/*     */   
/*     */   public static void applyLocationBasedEffects(ServerWorld world, ItemStack stack, LivingEntity user, EquipmentSlot slot) {
/* 253 */     forEachEnchantment(stack, slot, user, (enchantment, level, context) -> ((Enchantment)enchantment.value()).applyLocationBasedEffects(serverWorld, level, context, livingEntity));
/*     */   }
/*     */   
/*     */   public static void removeLocationBasedEffects(LivingEntity user) {
/* 257 */     forEachEnchantment(user, (enchantment, level, context) -> ((Enchantment)enchantment.value()).removeLocationBasedEffects(level, context, livingEntity));
/*     */   }
/*     */   
/*     */   public static void removeLocationBasedEffects(ItemStack stack, LivingEntity user, EquipmentSlot slot) {
/* 261 */     forEachEnchantment(stack, slot, user, (enchantment, level, context) -> ((Enchantment)enchantment.value()).removeLocationBasedEffects(level, context, livingEntity));
/*     */   }
/*     */   
/*     */   public static void onTick(ServerWorld world, LivingEntity user) {
/* 265 */     forEachEnchantment(user, (enchantment, level, context) -> ((Enchantment)enchantment.value()).onTick(serverWorld, level, context, (Entity)livingEntity));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEquipmentLevel(RegistryEntry<Enchantment> enchantment, LivingEntity entity) {
/* 275 */     Iterable<ItemStack> iterable = ((Enchantment)enchantment.value()).getEquipment(entity).values();
/* 276 */     int i = 0;
/*     */     
/* 278 */     for (ItemStack itemStack : iterable) {
/* 279 */       int j = getLevel(enchantment, itemStack);
/* 280 */       if (j > i) {
/* 281 */         i = j;
/*     */       }
/*     */     } 
/*     */     
/* 285 */     return i;
/*     */   }
/*     */   
/*     */   public static int getProjectileCount(ServerWorld world, ItemStack stack, Entity user, int baseProjectileCount) {
/* 289 */     MutableFloat mutableFloat = new MutableFloat(baseProjectileCount);
/* 290 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyProjectileCount(serverWorld, level, itemStack, entity, mutableFloat));
/* 291 */     return Math.max(0, mutableFloat.intValue());
/*     */   }
/*     */   
/*     */   public static float getProjectileSpread(ServerWorld world, ItemStack stack, Entity user, float baseProjectileSpread) {
/* 295 */     MutableFloat mutableFloat = new MutableFloat(baseProjectileSpread);
/* 296 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyProjectileSpread(serverWorld, level, itemStack, entity, mutableFloat));
/* 297 */     return Math.max(0.0F, mutableFloat.floatValue());
/*     */   }
/*     */   
/*     */   public static int getProjectilePiercing(ServerWorld world, ItemStack weaponStack, ItemStack projectileStack) {
/* 301 */     MutableFloat mutableFloat = new MutableFloat(0.0F);
/* 302 */     forEachEnchantment(weaponStack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyProjectilePiercing(serverWorld, level, itemStack, mutableFloat));
/* 303 */     return Math.max(0, mutableFloat.intValue());
/*     */   }
/*     */   
/*     */   public static void onProjectileSpawned(ServerWorld world, ItemStack weaponStack, ProjectileEntity projectile, java.util.function.Consumer<Item> onBreak) {
/* 307 */     Entity entity = projectile.getOwner(); LivingEntity livingEntity = (LivingEntity)entity, livingEntity2 = (entity instanceof LivingEntity) ? livingEntity : null;
/* 308 */     EnchantmentEffectContext enchantmentEffectContext = new EnchantmentEffectContext(weaponStack, null, livingEntity2, onBreak);
/* 309 */     forEachEnchantment(weaponStack, (enchantment, level) -> ((Enchantment)enchantment.value()).onProjectileSpawned(serverWorld, level, enchantmentEffectContext, (Entity)projectileEntity));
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
/*     */   public static void onHitBlock(ServerWorld world, ItemStack stack, @Nullable LivingEntity user, Entity enchantedEntity, @Nullable EquipmentSlot slot, Vec3d pos, BlockState state, java.util.function.Consumer<Item> onBreak) {
/* 322 */     EnchantmentEffectContext enchantmentEffectContext = new EnchantmentEffectContext(stack, slot, user, onBreak);
/* 323 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).onHitBlock(serverWorld, level, enchantmentEffectContext, entity, vec3d, blockState));
/*     */   }
/*     */   
/*     */   public static int getRepairWithExperience(ServerWorld world, ItemStack stack, int baseRepairWithExperience) {
/* 327 */     MutableFloat mutableFloat = new MutableFloat(baseRepairWithExperience);
/* 328 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyRepairWithExperience(serverWorld, level, itemStack, mutableFloat));
/* 329 */     return Math.max(0, mutableFloat.intValue());
/*     */   }
/*     */   
/*     */   public static float getEquipmentDropChance(ServerWorld world, LivingEntity attacker, DamageSource damageSource, float baseEquipmentDropChance) {
/* 333 */     MutableFloat mutableFloat = new MutableFloat(baseEquipmentDropChance);
/* 334 */     Random random = attacker.getRandom();
/* 335 */     forEachEnchantment(attacker, (enchantment, level, context) -> {
/*     */           LootContext lootContext = Enchantment.createEnchantedDamageLootContext(serverWorld, level, (Entity)livingEntity, damageSource);
/*     */ 
/*     */           
/*     */           ((Enchantment)enchantment.value()).getEffect(EnchantmentEffectComponentTypes.EQUIPMENT_DROPS).forEach(());
/*     */         });
/*     */ 
/*     */     
/* 343 */     Entity entity = damageSource.getAttacker(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 344 */       forEachEnchantment(livingEntity, (enchantment, level, context) -> {
/*     */             LootContext lootContext = Enchantment.createEnchantedDamageLootContext(serverWorld, level, (Entity)livingEntity, damageSource);
/*     */ 
/*     */ 
/*     */             
/*     */             ((Enchantment)enchantment.value()).getEffect(EnchantmentEffectComponentTypes.EQUIPMENT_DROPS).forEach(());
/*     */           }); }
/*     */ 
/*     */ 
/*     */     
/* 354 */     return mutableFloat.floatValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void applyAttributeModifiers(ItemStack stack, AttributeModifierSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeModifierConsumer) {
/* 360 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).getEffect(EnchantmentEffectComponentTypes.ATTRIBUTES).forEach(()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void applyAttributeModifiers(ItemStack stack, EquipmentSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeModifierConsumer) {
/* 370 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).getEffect(EnchantmentEffectComponentTypes.ATTRIBUTES).forEach(()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getFishingLuckBonus(ServerWorld world, ItemStack stack, Entity user) {
/* 378 */     MutableFloat mutableFloat = new MutableFloat(0.0F);
/* 379 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyFishingLuckBonus(serverWorld, level, itemStack, entity, mutableFloat));
/* 380 */     return Math.max(0, mutableFloat.intValue());
/*     */   }
/*     */   
/*     */   public static float getFishingTimeReduction(ServerWorld world, ItemStack stack, Entity user) {
/* 384 */     MutableFloat mutableFloat = new MutableFloat(0.0F);
/* 385 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyFishingTimeReduction(serverWorld, level, itemStack, entity, mutableFloat));
/* 386 */     return Math.max(0.0F, mutableFloat.floatValue());
/*     */   }
/*     */   
/*     */   public static int getTridentReturnAcceleration(ServerWorld world, ItemStack stack, Entity user) {
/* 390 */     MutableFloat mutableFloat = new MutableFloat(0.0F);
/* 391 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyTridentReturnAcceleration(serverWorld, level, itemStack, entity, mutableFloat));
/* 392 */     return Math.max(0, mutableFloat.intValue());
/*     */   }
/*     */   
/*     */   public static float getCrossbowChargeTime(ItemStack stack, LivingEntity user, float baseCrossbowChargeTime) {
/* 396 */     MutableFloat mutableFloat = new MutableFloat(baseCrossbowChargeTime);
/* 397 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyCrossbowChargeTime(livingEntity.getRandom(), level, mutableFloat));
/* 398 */     return Math.max(0.0F, mutableFloat.floatValue());
/*     */   }
/*     */   
/*     */   public static float getTridentSpinAttackStrength(ItemStack stack, LivingEntity user) {
/* 402 */     MutableFloat mutableFloat = new MutableFloat(0.0F);
/* 403 */     forEachEnchantment(stack, (enchantment, level) -> ((Enchantment)enchantment.value()).modifyTridentSpinAttackStrength(livingEntity.getRandom(), level, mutableFloat));
/* 404 */     return mutableFloat.floatValue();
/*     */   }
/*     */   
/*     */   public static boolean hasAnyEnchantmentsIn(ItemStack stack, TagKey<Enchantment> tag) {
/* 408 */     ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)stack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
/*     */     
/* 410 */     for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)itemEnchantmentsComponent.getEnchantmentEntries()) {
/* 411 */       RegistryEntry<Enchantment> registryEntry = (RegistryEntry<Enchantment>)entry.getKey();
/* 412 */       if (registryEntry.isIn(tag)) {
/* 413 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 417 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean hasAnyEnchantmentsWith(ItemStack stack, ComponentType<?> componentType) {
/* 421 */     MutableBoolean mutableBoolean = new MutableBoolean(false);
/* 422 */     forEachEnchantment(stack, (enchantment, level) -> {
/*     */           if (((Enchantment)enchantment.value()).effects().contains(componentType)) {
/*     */             mutableBoolean.setTrue();
/*     */           }
/*     */         });
/* 427 */     return mutableBoolean.booleanValue();
/*     */   }
/*     */   
/*     */   public static <T> Optional<T> getEffect(ItemStack stack, ComponentType<List<T>> componentType) {
/* 431 */     Pair<List<T>, Integer> pair = getHighestLevelEffect(stack, componentType);
/* 432 */     if (pair != null) {
/* 433 */       List<T> list = (List<T>)pair.getFirst();
/* 434 */       int i = ((Integer)pair.getSecond()).intValue();
/* 435 */       return Optional.of(list.get(Math.min(i, list.size()) - 1));
/*     */     } 
/* 437 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static <T> Pair<T, Integer> getHighestLevelEffect(ItemStack stack, ComponentType<T> componentType) {
/* 443 */     MutableObject<Pair<T, Integer>> mutableObject = new MutableObject();
/* 444 */     forEachEnchantment(stack, (enchantment, level) -> {
/*     */           if (mutableObject.getValue() == null || ((Integer)((Pair)mutableObject.getValue()).getSecond()).intValue() < level) {
/*     */             T object = (T)((Enchantment)enchantment.value()).effects().get(componentType);
/*     */             if (object != null) {
/*     */               mutableObject.setValue(Pair.of(object, Integer.valueOf(level)));
/*     */             }
/*     */           } 
/*     */         });
/* 452 */     return (Pair<T, Integer>)mutableObject.getValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<EnchantmentEffectContext> chooseEquipmentWith(ComponentType<?> componentType, LivingEntity entity, Predicate<ItemStack> stackPredicate) {
/* 463 */     List<EnchantmentEffectContext> list = new ArrayList<>();
/*     */     
/* 465 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 466 */       ItemStack itemStack = entity.getEquippedStack(equipmentSlot);
/* 467 */       if (!stackPredicate.test(itemStack))
/* 468 */         continue;  ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)itemStack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
/*     */       
/* 470 */       for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)itemEnchantmentsComponent.getEnchantmentEntries()) {
/* 471 */         RegistryEntry<Enchantment> registryEntry = (RegistryEntry<Enchantment>)entry.getKey();
/* 472 */         if (((Enchantment)registryEntry.value()).effects().contains(componentType) && ((Enchantment)registryEntry.value()).slotMatches(equipmentSlot)) {
/* 473 */           list.add(new EnchantmentEffectContext(itemStack, equipmentSlot, entity));
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 479 */     return Util.getRandomOrEmpty(list, entity.getRandom());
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
/*     */   public static int calculateRequiredExperienceLevel(Random random, int slotIndex, int bookshelfCount, ItemStack stack) {
/* 492 */     EnchantableComponent enchantableComponent = (EnchantableComponent)stack.get(DataComponentTypes.ENCHANTABLE);
/* 493 */     if (enchantableComponent == null) {
/* 494 */       return 0;
/*     */     }
/* 496 */     if (bookshelfCount > 15) {
/* 497 */       bookshelfCount = 15;
/*     */     }
/*     */     
/* 500 */     int i = random.nextInt(8) + 1 + (bookshelfCount >> 1) + random.nextInt(bookshelfCount + 1);
/* 501 */     if (slotIndex == 0) {
/* 502 */       return Math.max(i / 3, 1);
/*     */     }
/* 504 */     return (slotIndex == 1) ? (i * 2 / 3 + 1) : Math.max(i, bookshelfCount * 2);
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
/*     */   public static ItemStack enchant(Random random, ItemStack stack, int level, DynamicRegistryManager dynamicRegistryManager, Optional<? extends RegistryEntryList<Enchantment>> enchantments) {
/* 517 */     return enchant(random, stack, level, enchantments.<Stream<RegistryEntry<Enchantment>>>map(RegistryEntryList::stream).orElseGet(() -> dynamicRegistryManager.getOrThrow(RegistryKeys.ENCHANTMENT).streamEntries().map(())));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ItemStack enchant(Random random, ItemStack stack, int level, Stream<RegistryEntry<Enchantment>> possibleEnchantments) {
/* 525 */     List<EnchantmentLevelEntry> list = generateEnchantments(random, stack, level, possibleEnchantments);
/* 526 */     if (stack.isOf(Items.BOOK)) {
/* 527 */       stack = new ItemStack((ItemConvertible)Items.ENCHANTED_BOOK);
/*     */     }
/*     */     
/* 530 */     for (EnchantmentLevelEntry enchantmentLevelEntry : list) {
/* 531 */       stack.addEnchantment(enchantmentLevelEntry.enchantment(), enchantmentLevelEntry.level());
/*     */     }
/*     */     
/* 534 */     return stack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<EnchantmentLevelEntry> generateEnchantments(Random random, ItemStack stack, int level, Stream<RegistryEntry<Enchantment>> possibleEnchantments) {
/* 543 */     List<EnchantmentLevelEntry> list = Lists.newArrayList();
/* 544 */     EnchantableComponent enchantableComponent = (EnchantableComponent)stack.get(DataComponentTypes.ENCHANTABLE);
/* 545 */     if (enchantableComponent == null) {
/* 546 */       return list;
/*     */     }
/* 548 */     level += 1 + random.nextInt(enchantableComponent.value() / 4 + 1) + random.nextInt(enchantableComponent.value() / 4 + 1);
/* 549 */     float f = (random.nextFloat() + random.nextFloat() - 1.0F) * 0.15F;
/* 550 */     level = MathHelper.clamp(Math.round(level + level * f), 1, 2147483647);
/* 551 */     List<EnchantmentLevelEntry> list2 = getPossibleEntries(level, stack, possibleEnchantments);
/* 552 */     if (!list2.isEmpty()) {
/* 553 */       Objects.requireNonNull(list); Weighting.getRandom(random, list2, EnchantmentLevelEntry::getWeight).ifPresent(list::add);
/*     */       
/* 555 */       while (random.nextInt(50) <= level) {
/* 556 */         if (!list.isEmpty()) {
/* 557 */           removeConflicts(list2, (EnchantmentLevelEntry)Util.getLast(list));
/*     */         }
/*     */         
/* 560 */         if (list2.isEmpty()) {
/*     */           break;
/*     */         }
/*     */         
/* 564 */         Objects.requireNonNull(list); Weighting.getRandom(random, list2, EnchantmentLevelEntry::getWeight).ifPresent(list::add);
/* 565 */         level /= 2;
/*     */       } 
/*     */     } 
/*     */     
/* 569 */     return list;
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
/*     */   public static void removeConflicts(List<EnchantmentLevelEntry> possibleEntries, EnchantmentLevelEntry pickedEntry) {
/* 581 */     possibleEntries.removeIf(entry -> !Enchantment.canBeCombined(enchantmentLevelEntry.enchantment(), entry.enchantment()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isCompatible(Collection<RegistryEntry<Enchantment>> existing, RegistryEntry<Enchantment> candidate) {
/* 589 */     for (RegistryEntry<Enchantment> registryEntry : existing) {
/* 590 */       if (!Enchantment.canBeCombined(registryEntry, candidate)) {
/* 591 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 595 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<EnchantmentLevelEntry> getPossibleEntries(int level, ItemStack stack, Stream<RegistryEntry<Enchantment>> possibleEnchantments) {
/* 603 */     List<EnchantmentLevelEntry> list = Lists.newArrayList();
/* 604 */     boolean bl = stack.isOf(Items.BOOK);
/* 605 */     possibleEnchantments.filter(enchantment -> (((Enchantment)enchantment.value()).isPrimaryItem(itemStack) || bl)).forEach(enchantmentx -> {
/*     */           Enchantment enchantment = (Enchantment)enchantmentx.value();
/*     */           
/*     */           for (int j = enchantment.getMaxLevel(); j >= enchantment.getMinLevel(); j--) {
/*     */             if (i >= enchantment.getMinPower(j) && i <= enchantment.getMaxPower(j)) {
/*     */               list.add(new EnchantmentLevelEntry(enchantmentx, j));
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         });
/* 615 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void applyEnchantmentProvider(ItemStack stack, DynamicRegistryManager registryManager, RegistryKey<EnchantmentProvider> providerKey, LocalDifficulty localDifficulty, Random random) {
/* 621 */     EnchantmentProvider enchantmentProvider = (EnchantmentProvider)registryManager.getOrThrow(RegistryKeys.ENCHANTMENT_PROVIDER).get(providerKey);
/* 622 */     if (enchantmentProvider != null)
/* 623 */       apply(stack, componentBuilder -> enchantmentProvider.provideEnchantments(itemStack, componentBuilder, random, localDifficulty)); 
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Consumer {
/*     */     void accept(RegistryEntry<Enchantment> param1RegistryEntry, int param1Int);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface ContextAwareConsumer {
/*     */     void accept(RegistryEntry<Enchantment> param1RegistryEntry, int param1Int, EnchantmentEffectContext param1EnchantmentEffectContext);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\EnchantmentHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */