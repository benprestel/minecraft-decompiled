/*      */ package net.minecraft.enchantment;
/*      */ 
/*      */ import java.util.List;
/*      */ import java.util.Optional;
/*      */ import java.util.function.Function;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*      */ import net.minecraft.component.type.AttributeModifierSlot;
/*      */ import net.minecraft.enchantment.effect.AllOfEnchantmentEffects;
/*      */ import net.minecraft.enchantment.effect.AttributeEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.DamageImmunityEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.EnchantmentEffectTarget;
/*      */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*      */ import net.minecraft.enchantment.effect.EnchantmentLocationBasedEffect;
/*      */ import net.minecraft.enchantment.effect.entity.ApplyMobEffectEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.entity.ChangeItemDamageEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.entity.DamageEntityEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.entity.ExplodeEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.entity.IgniteEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.entity.PlaySoundEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.entity.ReplaceDiskEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.entity.SpawnParticlesEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.entity.SummonEntityEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.value.AddEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.value.MultiplyEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.value.RemoveBinomialEnchantmentEffect;
/*      */ import net.minecraft.enchantment.effect.value.SetEnchantmentEffect;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.damage.DamageType;
/*      */ import net.minecraft.entity.damage.DamageTypes;
/*      */ import net.minecraft.entity.effect.StatusEffects;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.fluid.Fluids;
/*      */ import net.minecraft.item.CrossbowItem;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.loot.condition.AllOfLootCondition;
/*      */ import net.minecraft.loot.condition.AnyOfLootCondition;
/*      */ import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
/*      */ import net.minecraft.loot.condition.DamageSourcePropertiesLootCondition;
/*      */ import net.minecraft.loot.condition.EnchantmentActiveCheckLootCondition;
/*      */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*      */ import net.minecraft.loot.condition.InvertedLootCondition;
/*      */ import net.minecraft.loot.condition.LocationCheckLootCondition;
/*      */ import net.minecraft.loot.condition.LootCondition;
/*      */ import net.minecraft.loot.condition.MatchToolLootCondition;
/*      */ import net.minecraft.loot.condition.RandomChanceLootCondition;
/*      */ import net.minecraft.loot.condition.WeatherCheckLootCondition;
/*      */ import net.minecraft.loot.context.LootContext;
/*      */ import net.minecraft.loot.provider.number.EnchantmentLevelLootNumberProvider;
/*      */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.predicate.BlockPredicate;
/*      */ import net.minecraft.predicate.NumberRange;
/*      */ import net.minecraft.predicate.TagPredicate;
/*      */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*      */ import net.minecraft.predicate.entity.EntityFlagsPredicate;
/*      */ import net.minecraft.predicate.entity.EntityPredicate;
/*      */ import net.minecraft.predicate.entity.EntityTypePredicate;
/*      */ import net.minecraft.predicate.entity.LocationPredicate;
/*      */ import net.minecraft.predicate.entity.MovementPredicate;
/*      */ import net.minecraft.predicate.item.ItemPredicate;
/*      */ import net.minecraft.registry.Registerable;
/*      */ import net.minecraft.registry.RegistryEntryLookup;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.entry.RegistryEntryList;
/*      */ import net.minecraft.registry.tag.BlockTags;
/*      */ import net.minecraft.registry.tag.DamageTypeTags;
/*      */ import net.minecraft.registry.tag.EnchantmentTags;
/*      */ import net.minecraft.registry.tag.EntityTypeTags;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.floatprovider.ConstantFloatProvider;
/*      */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*      */ import net.minecraft.util.math.floatprovider.UniformFloatProvider;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*      */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Enchantments
/*      */ {
/*      */   public static final RegistryKey<Enchantment> PROTECTION = of("protection");
/*      */   public static final RegistryKey<Enchantment> FIRE_PROTECTION = of("fire_protection");
/*      */   public static final RegistryKey<Enchantment> FEATHER_FALLING = of("feather_falling");
/*      */   public static final RegistryKey<Enchantment> BLAST_PROTECTION = of("blast_protection");
/*      */   public static final RegistryKey<Enchantment> PROJECTILE_PROTECTION = of("projectile_protection");
/*      */   public static final RegistryKey<Enchantment> RESPIRATION = of("respiration");
/*      */   public static final RegistryKey<Enchantment> AQUA_AFFINITY = of("aqua_affinity");
/*      */   public static final RegistryKey<Enchantment> THORNS = of("thorns");
/*      */   public static final RegistryKey<Enchantment> DEPTH_STRIDER = of("depth_strider");
/*      */   public static final RegistryKey<Enchantment> FROST_WALKER = of("frost_walker");
/*      */   public static final RegistryKey<Enchantment> BINDING_CURSE = of("binding_curse");
/*      */   public static final RegistryKey<Enchantment> SOUL_SPEED = of("soul_speed");
/*      */   public static final RegistryKey<Enchantment> SWIFT_SNEAK = of("swift_sneak");
/*      */   public static final RegistryKey<Enchantment> SHARPNESS = of("sharpness");
/*      */   public static final RegistryKey<Enchantment> SMITE = of("smite");
/*      */   public static final RegistryKey<Enchantment> BANE_OF_ARTHROPODS = of("bane_of_arthropods");
/*      */   public static final RegistryKey<Enchantment> KNOCKBACK = of("knockback");
/*      */   public static final RegistryKey<Enchantment> FIRE_ASPECT = of("fire_aspect");
/*      */   public static final RegistryKey<Enchantment> LOOTING = of("looting");
/*      */   public static final RegistryKey<Enchantment> SWEEPING_EDGE = of("sweeping_edge");
/*      */   public static final RegistryKey<Enchantment> EFFICIENCY = of("efficiency");
/*      */   
/*      */   public static void bootstrap(Registerable<Enchantment> registry) {
/*  126 */     RegistryEntryLookup<DamageType> registryEntryLookup = registry.getRegistryLookup(RegistryKeys.DAMAGE_TYPE);
/*  127 */     RegistryEntryLookup<Enchantment> registryEntryLookup2 = registry.getRegistryLookup(RegistryKeys.ENCHANTMENT);
/*  128 */     RegistryEntryLookup<Item> registryEntryLookup3 = registry.getRegistryLookup(RegistryKeys.ITEM);
/*  129 */     RegistryEntryLookup<Block> registryEntryLookup4 = registry.getRegistryLookup(RegistryKeys.BLOCK);
/*  130 */     RegistryEntryLookup<EntityType<?>> registryEntryLookup5 = registry.getRegistryLookup(RegistryKeys.ENTITY_TYPE);
/*  131 */     register(registry, PROTECTION, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  136 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.ARMOR_ENCHANTABLE), 10, 4, Enchantment.leveledCost(1, 11), Enchantment.leveledCost(12, 11), 1, new AttributeModifierSlot[] { AttributeModifierSlot.ARMOR
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  145 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.ARMOR_EXCLUSIVE_SET))
/*  146 */         .addEffect(EnchantmentEffectComponentTypes.DAMAGE_PROTECTION, new AddEnchantmentEffect(
/*      */             
/*  148 */             EnchantmentLevelBasedValue.linear(1.0F)), 
/*  149 */           DamageSourcePropertiesLootCondition.builder(DamageSourcePredicate.Builder.create().tag(TagPredicate.unexpected(DamageTypeTags.BYPASSES_INVULNERABILITY)))));
/*      */ 
/*      */     
/*  152 */     register(registry, FIRE_PROTECTION, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  157 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.ARMOR_ENCHANTABLE), 5, 4, Enchantment.leveledCost(10, 8), Enchantment.leveledCost(18, 8), 2, new AttributeModifierSlot[] { AttributeModifierSlot.ARMOR
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  166 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.ARMOR_EXCLUSIVE_SET))
/*  167 */         .<AddEnchantmentEffect>addEffect(EnchantmentEffectComponentTypes.DAMAGE_PROTECTION, new AddEnchantmentEffect(
/*      */             
/*  169 */             EnchantmentLevelBasedValue.linear(2.0F)), 
/*  170 */           (LootCondition.Builder)AllOfLootCondition.builder(new LootCondition.Builder[] {
/*  171 */               DamageSourcePropertiesLootCondition.builder(
/*  172 */                 DamageSourcePredicate.Builder.create()
/*  173 */                 .tag(TagPredicate.expected(DamageTypeTags.IS_FIRE))
/*  174 */                 .tag(TagPredicate.unexpected(DamageTypeTags.BYPASSES_INVULNERABILITY)))
/*      */ 
/*      */ 
/*      */             
/*  178 */             })).addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, new AttributeEnchantmentEffect(
/*      */ 
/*      */             
/*  181 */             Identifier.ofVanilla("enchantment.fire_protection"), EntityAttributes.BURNING_TIME, EnchantmentLevelBasedValue.linear(-0.15F), EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  188 */     register(registry, FEATHER_FALLING, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  193 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.FOOT_ARMOR_ENCHANTABLE), 5, 4, Enchantment.leveledCost(5, 6), Enchantment.leveledCost(11, 6), 2, new AttributeModifierSlot[] { AttributeModifierSlot.ARMOR
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  202 */             })).addEffect(EnchantmentEffectComponentTypes.DAMAGE_PROTECTION, new AddEnchantmentEffect(
/*      */             
/*  204 */             EnchantmentLevelBasedValue.linear(3.0F)), 
/*  205 */           DamageSourcePropertiesLootCondition.builder(
/*  206 */             DamageSourcePredicate.Builder.create()
/*  207 */             .tag(TagPredicate.expected(DamageTypeTags.IS_FALL))
/*  208 */             .tag(TagPredicate.unexpected(DamageTypeTags.BYPASSES_INVULNERABILITY)))));
/*      */ 
/*      */ 
/*      */     
/*  212 */     register(registry, BLAST_PROTECTION, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  217 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.ARMOR_ENCHANTABLE), 2, 4, Enchantment.leveledCost(5, 8), Enchantment.leveledCost(13, 8), 4, new AttributeModifierSlot[] { AttributeModifierSlot.ARMOR
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  226 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.ARMOR_EXCLUSIVE_SET))
/*  227 */         .<AddEnchantmentEffect>addEffect(EnchantmentEffectComponentTypes.DAMAGE_PROTECTION, new AddEnchantmentEffect(
/*      */             
/*  229 */             EnchantmentLevelBasedValue.linear(2.0F)), 
/*  230 */           DamageSourcePropertiesLootCondition.builder(
/*  231 */             DamageSourcePredicate.Builder.create()
/*  232 */             .tag(TagPredicate.expected(DamageTypeTags.IS_EXPLOSION))
/*  233 */             .tag(TagPredicate.unexpected(DamageTypeTags.BYPASSES_INVULNERABILITY))))
/*      */ 
/*      */         
/*  236 */         .addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, new AttributeEnchantmentEffect(
/*      */ 
/*      */             
/*  239 */             Identifier.ofVanilla("enchantment.blast_protection"), EntityAttributes.EXPLOSION_KNOCKBACK_RESISTANCE, EnchantmentLevelBasedValue.linear(0.15F), EntityAttributeModifier.Operation.ADD_VALUE)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  246 */     register(registry, PROJECTILE_PROTECTION, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  251 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.ARMOR_ENCHANTABLE), 5, 4, Enchantment.leveledCost(3, 6), Enchantment.leveledCost(9, 6), 2, new AttributeModifierSlot[] { AttributeModifierSlot.ARMOR
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  260 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.ARMOR_EXCLUSIVE_SET))
/*  261 */         .addEffect(EnchantmentEffectComponentTypes.DAMAGE_PROTECTION, new AddEnchantmentEffect(
/*      */             
/*  263 */             EnchantmentLevelBasedValue.linear(2.0F)), 
/*  264 */           DamageSourcePropertiesLootCondition.builder(
/*  265 */             DamageSourcePredicate.Builder.create()
/*  266 */             .tag(TagPredicate.expected(DamageTypeTags.IS_PROJECTILE))
/*  267 */             .tag(TagPredicate.unexpected(DamageTypeTags.BYPASSES_INVULNERABILITY)))));
/*      */ 
/*      */ 
/*      */     
/*  271 */     register(registry, RESPIRATION, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  276 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.HEAD_ARMOR_ENCHANTABLE), 2, 3, Enchantment.leveledCost(10, 10), Enchantment.leveledCost(40, 10), 4, new AttributeModifierSlot[] { AttributeModifierSlot.HEAD
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  285 */             })).addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, new AttributeEnchantmentEffect(
/*      */ 
/*      */             
/*  288 */             Identifier.ofVanilla("enchantment.respiration"), EntityAttributes.OXYGEN_BONUS, EnchantmentLevelBasedValue.linear(1.0F), EntityAttributeModifier.Operation.ADD_VALUE)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  295 */     register(registry, AQUA_AFFINITY, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  300 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.HEAD_ARMOR_ENCHANTABLE), 2, 1, Enchantment.constantCost(1), Enchantment.constantCost(41), 4, new AttributeModifierSlot[] { AttributeModifierSlot.HEAD
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  309 */             })).addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, new AttributeEnchantmentEffect(
/*      */ 
/*      */             
/*  312 */             Identifier.ofVanilla("enchantment.aqua_affinity"), EntityAttributes.SUBMERGED_MINING_SPEED, EnchantmentLevelBasedValue.linear(4.0F), EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  319 */     register(registry, THORNS, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  324 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.ARMOR_ENCHANTABLE), (RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.CHEST_ARMOR_ENCHANTABLE), 1, 3, Enchantment.leveledCost(10, 20), Enchantment.leveledCost(60, 20), 8, new AttributeModifierSlot[] { AttributeModifierSlot.ANY
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  334 */             })).addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.VICTIM, EnchantmentEffectTarget.ATTACKER, 
/*      */ 
/*      */ 
/*      */           
/*  338 */           AllOfEnchantmentEffects.allOf(new EnchantmentEntityEffect[] {
/*      */               
/*  340 */               (EnchantmentEntityEffect)new DamageEntityEnchantmentEffect(EnchantmentLevelBasedValue.constant(1.0F), EnchantmentLevelBasedValue.constant(5.0F), (RegistryEntry)registryEntryLookup.getOrThrow(DamageTypes.THORNS)), (EnchantmentEntityEffect)new ChangeItemDamageEnchantmentEffect(
/*      */                 
/*  342 */                 EnchantmentLevelBasedValue.constant(2.0F))
/*      */             
/*  344 */             }), RandomChanceLootCondition.builder((LootNumberProvider)EnchantmentLevelLootNumberProvider.create(EnchantmentLevelBasedValue.linear(0.15F)))));
/*      */ 
/*      */     
/*  347 */     register(registry, DEPTH_STRIDER, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  352 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.FOOT_ARMOR_ENCHANTABLE), 2, 3, Enchantment.leveledCost(10, 10), Enchantment.leveledCost(25, 10), 4, new AttributeModifierSlot[] { AttributeModifierSlot.FEET
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  361 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.BOOTS_EXCLUSIVE_SET))
/*  362 */         .addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, new AttributeEnchantmentEffect(
/*      */ 
/*      */             
/*  365 */             Identifier.ofVanilla("enchantment.depth_strider"), EntityAttributes.WATER_MOVEMENT_EFFICIENCY, EnchantmentLevelBasedValue.linear(0.33333334F), EntityAttributeModifier.Operation.ADD_VALUE)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  372 */     register(registry, FROST_WALKER, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  377 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.FOOT_ARMOR_ENCHANTABLE), 2, 2, Enchantment.leveledCost(10, 10), Enchantment.leveledCost(25, 10), 4, new AttributeModifierSlot[] { AttributeModifierSlot.FEET
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  386 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.BOOTS_EXCLUSIVE_SET))
/*  387 */         .<DamageImmunityEnchantmentEffect>addEffect(EnchantmentEffectComponentTypes.DAMAGE_IMMUNITY, DamageImmunityEnchantmentEffect.INSTANCE, 
/*      */ 
/*      */           
/*  390 */           DamageSourcePropertiesLootCondition.builder(
/*  391 */             DamageSourcePredicate.Builder.create()
/*  392 */             .tag(TagPredicate.expected(DamageTypeTags.BURN_FROM_STEPPING))
/*  393 */             .tag(TagPredicate.unexpected(DamageTypeTags.BYPASSES_INVULNERABILITY))))
/*      */ 
/*      */         
/*  396 */         .addEffect(EnchantmentEffectComponentTypes.LOCATION_CHANGED, new ReplaceDiskEnchantmentEffect(new EnchantmentLevelBasedValue.Clamped(
/*      */ 
/*      */               
/*  399 */               EnchantmentLevelBasedValue.linear(3.0F, 1.0F), 0.0F, 16.0F), 
/*  400 */             EnchantmentLevelBasedValue.constant(1.0F), new Vec3i(0, -1, 0), 
/*      */             
/*  402 */             Optional.of(
/*  403 */               BlockPredicate.allOf(new BlockPredicate[] {
/*  404 */                   BlockPredicate.matchingBlockTag(new Vec3i(0, 1, 0), BlockTags.AIR), 
/*  405 */                   BlockPredicate.matchingBlocks(new Block[] { Blocks.WATER
/*  406 */                     }), BlockPredicate.matchingFluids(new Fluid[] { (Fluid)Fluids.WATER
/*  407 */                     }), BlockPredicate.unobstructed()
/*      */ 
/*      */                 
/*  410 */                 })), (BlockStateProvider)BlockStateProvider.of(Blocks.FROSTED_ICE), 
/*  411 */             Optional.of(GameEvent.BLOCK_PLACE)), 
/*      */           
/*  413 */           (LootCondition.Builder)AllOfLootCondition.builder(new LootCondition.Builder[] {
/*      */               
/*  415 */               EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().flags(EntityFlagsPredicate.Builder.create().onGround(Boolean.valueOf(true)))), 
/*      */               
/*  417 */               InvertedLootCondition.builder(
/*  418 */                 EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().vehicle(EntityPredicate.Builder.create())))
/*      */             })));
/*      */ 
/*      */ 
/*      */     
/*  423 */     register(registry, BINDING_CURSE, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  428 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.EQUIPPABLE_ENCHANTABLE), 1, 1, Enchantment.constantCost(25), Enchantment.constantCost(50), 8, new AttributeModifierSlot[] { AttributeModifierSlot.ARMOR
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  437 */             })).addEffect(EnchantmentEffectComponentTypes.PREVENT_ARMOR_CHANGE));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  444 */     EntityPredicate.Builder builder = EntityPredicate.Builder.create().periodicTick(5).flags(EntityFlagsPredicate.Builder.create().flying(Boolean.valueOf(false)).onGround(Boolean.valueOf(true))).movement(MovementPredicate.horizontalSpeed(NumberRange.DoubleRange.atLeast(9.999999747378752E-6D))).movementAffectedBy(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().tag(registryEntryLookup4, BlockTags.SOUL_SPEED_BLOCKS)));
/*      */     
/*  446 */     AllOfLootCondition.Builder builder2 = AllOfLootCondition.builder(new LootCondition.Builder[] {
/*  447 */           InvertedLootCondition.builder(
/*  448 */             EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().vehicle(EntityPredicate.Builder.create()))), 
/*      */           
/*  450 */           (LootCondition.Builder)AnyOfLootCondition.builder(new LootCondition.Builder[] {
/*  451 */               (LootCondition.Builder)AllOfLootCondition.builder(new LootCondition.Builder[] {
/*  452 */                   EnchantmentActiveCheckLootCondition.requireActive(), 
/*      */                   
/*  454 */                   EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().flags(EntityFlagsPredicate.Builder.create().flying(Boolean.valueOf(false)))), 
/*      */                   
/*  456 */                   (LootCondition.Builder)AnyOfLootCondition.builder(new LootCondition.Builder[] {
/*      */ 
/*      */                       
/*  459 */                       EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().movementAffectedBy(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().tag(registryEntryLookup4, BlockTags.SOUL_SPEED_BLOCKS)))), 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                       
/*  466 */                       EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().flags(EntityFlagsPredicate.Builder.create().onGround(Boolean.valueOf(false))).build())
/*      */                     
/*      */                     })
/*      */                 
/*  470 */                 }), (LootCondition.Builder)AllOfLootCondition.builder(new LootCondition.Builder[] {
/*  471 */                   EnchantmentActiveCheckLootCondition.requireInactive(), 
/*  472 */                   EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create()
/*      */ 
/*      */ 
/*      */                     
/*  476 */                     .movementAffectedBy(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().tag(registryEntryLookup4, BlockTags.SOUL_SPEED_BLOCKS)))
/*      */ 
/*      */                     
/*  479 */                     .flags(EntityFlagsPredicate.Builder.create().flying(Boolean.valueOf(false))))
/*      */                 })
/*      */             })
/*      */         });
/*      */     
/*  484 */     register(registry, SOUL_SPEED, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  489 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.FOOT_ARMOR_ENCHANTABLE), 1, 3, Enchantment.leveledCost(10, 10), Enchantment.leveledCost(25, 10), 8, new AttributeModifierSlot[] { AttributeModifierSlot.FEET
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  498 */             })).<AllOfEnchantmentEffects.LocationBasedEffects>addEffect(EnchantmentEffectComponentTypes.LOCATION_CHANGED, 
/*      */           
/*  500 */           AllOfEnchantmentEffects.allOf(new EnchantmentLocationBasedEffect[] {
/*      */               
/*  502 */               (EnchantmentLocationBasedEffect)new AttributeEnchantmentEffect(Identifier.ofVanilla("enchantment.soul_speed"), EntityAttributes.MOVEMENT_SPEED, EnchantmentLevelBasedValue.linear(0.0405F, 0.0105F), EntityAttributeModifier.Operation.ADD_VALUE), (EnchantmentLocationBasedEffect)new AttributeEnchantmentEffect(
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  508 */                 Identifier.ofVanilla("enchantment.soul_speed"), EntityAttributes.MOVEMENT_EFFICIENCY, EnchantmentLevelBasedValue.constant(1.0F), EntityAttributeModifier.Operation.ADD_VALUE)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  516 */             }), (LootCondition.Builder)builder2).<ChangeItemDamageEnchantmentEffect>addEffect(EnchantmentEffectComponentTypes.LOCATION_CHANGED, new ChangeItemDamageEnchantmentEffect(
/*      */             
/*  518 */             EnchantmentLevelBasedValue.constant(1.0F)), 
/*  519 */           (LootCondition.Builder)AllOfLootCondition.builder(new LootCondition.Builder[] {
/*  520 */               RandomChanceLootCondition.builder((LootNumberProvider)EnchantmentLevelLootNumberProvider.create(EnchantmentLevelBasedValue.constant(0.04F))), 
/*  521 */               EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create()
/*      */ 
/*      */                 
/*  524 */                 .flags(EntityFlagsPredicate.Builder.create().onGround(Boolean.valueOf(true)))
/*      */                 
/*  526 */                 .movementAffectedBy(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().tag(registryEntryLookup4, BlockTags.SOUL_SPEED_BLOCKS))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  532 */             })).<SpawnParticlesEnchantmentEffect>addEffect(EnchantmentEffectComponentTypes.TICK, new SpawnParticlesEnchantmentEffect((ParticleEffect)ParticleTypes.SOUL, 
/*      */ 
/*      */ 
/*      */             
/*  536 */             SpawnParticlesEnchantmentEffect.withinBoundingBox(), SpawnParticlesEnchantmentEffect.entityPosition(0.1F), SpawnParticlesEnchantmentEffect.scaledVelocity(-0.2F), SpawnParticlesEnchantmentEffect.fixedVelocity((FloatProvider)ConstantFloatProvider.create(0.1F)), (FloatProvider)ConstantFloatProvider.create(1.0F)), 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  542 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, builder))
/*      */         
/*  544 */         .addEffect(EnchantmentEffectComponentTypes.TICK, new PlaySoundEnchantmentEffect((RegistryEntry)SoundEvents.PARTICLE_SOUL_ESCAPE, 
/*      */             
/*  546 */             (FloatProvider)ConstantFloatProvider.create(0.6F), (FloatProvider)UniformFloatProvider.create(0.6F, 1.0F)), 
/*  547 */           (LootCondition.Builder)AllOfLootCondition.builder(new LootCondition.Builder[] { RandomChanceLootCondition.builder(0.35F), EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, builder) })));
/*      */ 
/*      */     
/*  550 */     register(registry, SWIFT_SNEAK, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  555 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.LEG_ARMOR_ENCHANTABLE), 1, 3, Enchantment.leveledCost(25, 25), Enchantment.leveledCost(75, 25), 8, new AttributeModifierSlot[] { AttributeModifierSlot.LEGS
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  564 */             })).addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, new AttributeEnchantmentEffect(
/*      */ 
/*      */             
/*  567 */             Identifier.ofVanilla("enchantment.swift_sneak"), EntityAttributes.SNEAKING_SPEED, EnchantmentLevelBasedValue.linear(0.15F), EntityAttributeModifier.Operation.ADD_VALUE)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  574 */     register(registry, SHARPNESS, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  579 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.SHARP_WEAPON_ENCHANTABLE), (RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.SWORD_ENCHANTABLE), 10, 5, Enchantment.leveledCost(1, 11), Enchantment.leveledCost(21, 11), 1, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  589 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE_SET))
/*  590 */         .addEffect(EnchantmentEffectComponentTypes.DAMAGE, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(1.0F, 0.5F))));
/*      */     
/*  592 */     register(registry, SMITE, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  597 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.WEAPON_ENCHANTABLE), (RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.SWORD_ENCHANTABLE), 5, 5, Enchantment.leveledCost(5, 8), Enchantment.leveledCost(25, 8), 2, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  607 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE_SET))
/*  608 */         .addEffect(EnchantmentEffectComponentTypes.DAMAGE, new AddEnchantmentEffect(
/*      */             
/*  610 */             EnchantmentLevelBasedValue.linear(2.5F)), 
/*      */           
/*  612 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().type(EntityTypePredicate.create(registryEntryLookup5, EntityTypeTags.SENSITIVE_TO_SMITE)))));
/*      */ 
/*      */ 
/*      */     
/*  616 */     register(registry, BANE_OF_ARTHROPODS, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  621 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.WEAPON_ENCHANTABLE), (RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.SWORD_ENCHANTABLE), 5, 5, Enchantment.leveledCost(5, 8), Enchantment.leveledCost(25, 8), 2, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  631 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE_SET))
/*  632 */         .<AddEnchantmentEffect>addEffect(EnchantmentEffectComponentTypes.DAMAGE, new AddEnchantmentEffect(
/*      */             
/*  634 */             EnchantmentLevelBasedValue.linear(2.5F)), 
/*  635 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, 
/*      */             
/*  637 */             EntityPredicate.Builder.create().type(EntityTypePredicate.create(registryEntryLookup5, EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS))))
/*      */ 
/*      */         
/*  640 */         .addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new ApplyMobEffectEnchantmentEffect(
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  645 */             (RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { StatusEffects.SLOWNESS }, ), EnchantmentLevelBasedValue.constant(1.5F), EnchantmentLevelBasedValue.linear(1.5F, 0.5F), EnchantmentLevelBasedValue.constant(3.0F), EnchantmentLevelBasedValue.constant(3.0F)), 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  651 */           (LootCondition.Builder)EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, 
/*      */             
/*  653 */             EntityPredicate.Builder.create().type(EntityTypePredicate.create(registryEntryLookup5, EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS)))
/*      */           
/*  655 */           .and(DamageSourcePropertiesLootCondition.builder(DamageSourcePredicate.Builder.create().isDirect(true)))));
/*      */ 
/*      */     
/*  658 */     register(registry, KNOCKBACK, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  663 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.SWORD_ENCHANTABLE), 5, 2, Enchantment.leveledCost(5, 20), Enchantment.leveledCost(55, 20), 2, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  672 */             })).addEffect(EnchantmentEffectComponentTypes.KNOCKBACK, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(1.0F))));
/*      */     
/*  674 */     register(registry, FIRE_ASPECT, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  679 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.FIRE_ASPECT_ENCHANTABLE), (RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.SWORD_ENCHANTABLE), 2, 2, Enchantment.leveledCost(10, 20), Enchantment.leveledCost(60, 20), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  689 */             })).addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new IgniteEnchantmentEffect(
/*      */ 
/*      */ 
/*      */             
/*  693 */             EnchantmentLevelBasedValue.linear(4.0F)), 
/*  694 */           DamageSourcePropertiesLootCondition.builder(DamageSourcePredicate.Builder.create().isDirect(true))));
/*      */ 
/*      */     
/*  697 */     register(registry, LOOTING, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  702 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.SWORD_ENCHANTABLE), 2, 3, Enchantment.leveledCost(15, 9), Enchantment.leveledCost(65, 9), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  711 */             })).addEffect(EnchantmentEffectComponentTypes.EQUIPMENT_DROPS, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, new AddEnchantmentEffect(
/*      */ 
/*      */ 
/*      */             
/*  715 */             EnchantmentLevelBasedValue.linear(0.01F)), 
/*      */           
/*  717 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.create().type(EntityTypePredicate.create(registryEntryLookup5, EntityType.PLAYER)))));
/*      */ 
/*      */ 
/*      */     
/*  721 */     register(registry, SWEEPING_EDGE, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  726 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.SWORD_ENCHANTABLE), 2, 3, Enchantment.leveledCost(5, 9), Enchantment.leveledCost(20, 9), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  735 */             })).addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, new AttributeEnchantmentEffect(
/*      */ 
/*      */             
/*  738 */             Identifier.ofVanilla("enchantment.sweeping_edge"), EntityAttributes.SWEEPING_DAMAGE_RATIO, new EnchantmentLevelBasedValue.Fraction(EnchantmentLevelBasedValue.linear(1.0F), EnchantmentLevelBasedValue.linear(2.0F, 1.0F)), EntityAttributeModifier.Operation.ADD_VALUE)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  745 */     register(registry, EFFICIENCY, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  750 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.MINING_ENCHANTABLE), 10, 5, Enchantment.leveledCost(1, 10), Enchantment.leveledCost(51, 10), 1, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  759 */             })).addEffect(EnchantmentEffectComponentTypes.ATTRIBUTES, new AttributeEnchantmentEffect(
/*      */ 
/*      */             
/*  762 */             Identifier.ofVanilla("enchantment.efficiency"), EntityAttributes.MINING_EFFICIENCY, new EnchantmentLevelBasedValue.LevelsSquared(1.0F), EntityAttributeModifier.Operation.ADD_VALUE)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  769 */     register(registry, SILK_TOUCH, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  774 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.MINING_LOOT_ENCHANTABLE), 1, 1, Enchantment.constantCost(15), Enchantment.constantCost(65), 8, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  783 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.MINING_EXCLUSIVE_SET))
/*  784 */         .addEffect(EnchantmentEffectComponentTypes.BLOCK_EXPERIENCE, new SetEnchantmentEffect(EnchantmentLevelBasedValue.constant(0.0F))));
/*      */     
/*  786 */     register(registry, UNBREAKING, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  791 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.DURABILITY_ENCHANTABLE), 5, 3, Enchantment.leveledCost(5, 8), Enchantment.leveledCost(55, 8), 2, new AttributeModifierSlot[] { AttributeModifierSlot.ANY
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  800 */             })).<RemoveBinomialEnchantmentEffect>addEffect(EnchantmentEffectComponentTypes.ITEM_DAMAGE, new RemoveBinomialEnchantmentEffect(new EnchantmentLevelBasedValue.Fraction(
/*      */ 
/*      */               
/*  803 */               EnchantmentLevelBasedValue.linear(2.0F), EnchantmentLevelBasedValue.linear(10.0F, 5.0F))), 
/*      */           
/*  805 */           MatchToolLootCondition.builder(ItemPredicate.Builder.create().tag(registryEntryLookup3, ItemTags.ARMOR_ENCHANTABLE)))
/*      */         
/*  807 */         .addEffect(EnchantmentEffectComponentTypes.ITEM_DAMAGE, new RemoveBinomialEnchantmentEffect(new EnchantmentLevelBasedValue.Fraction(
/*      */ 
/*      */               
/*  810 */               EnchantmentLevelBasedValue.linear(1.0F), EnchantmentLevelBasedValue.linear(2.0F, 1.0F))), 
/*      */           
/*  812 */           InvertedLootCondition.builder(MatchToolLootCondition.builder(ItemPredicate.Builder.create().tag(registryEntryLookup3, ItemTags.ARMOR_ENCHANTABLE)))));
/*      */ 
/*      */     
/*  815 */     register(registry, FORTUNE, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  820 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.MINING_LOOT_ENCHANTABLE), 2, 3, Enchantment.leveledCost(15, 9), Enchantment.leveledCost(65, 9), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  829 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.MINING_EXCLUSIVE_SET)));
/*      */     
/*  831 */     register(registry, POWER, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  836 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.BOW_ENCHANTABLE), 10, 5, Enchantment.leveledCost(1, 10), Enchantment.leveledCost(16, 10), 1, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  845 */             })).addEffect(EnchantmentEffectComponentTypes.DAMAGE, new AddEnchantmentEffect(
/*      */             
/*  847 */             EnchantmentLevelBasedValue.linear(1.0F, 0.5F)), 
/*      */           
/*  849 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.DIRECT_ATTACKER, EntityPredicate.Builder.create().type(registryEntryLookup5, EntityTypeTags.ARROWS).build())));
/*      */ 
/*      */ 
/*      */     
/*  853 */     register(registry, PUNCH, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  858 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.BOW_ENCHANTABLE), 2, 2, Enchantment.leveledCost(12, 20), Enchantment.leveledCost(37, 20), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  867 */             })).addEffect(EnchantmentEffectComponentTypes.KNOCKBACK, new AddEnchantmentEffect(
/*      */             
/*  869 */             EnchantmentLevelBasedValue.linear(1.0F)), 
/*      */           
/*  871 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.DIRECT_ATTACKER, EntityPredicate.Builder.create().type(registryEntryLookup5, EntityTypeTags.ARROWS).build())));
/*      */ 
/*      */ 
/*      */     
/*  875 */     register(registry, FLAME, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  880 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.BOW_ENCHANTABLE), 2, 1, Enchantment.constantCost(20), Enchantment.constantCost(50), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  889 */             })).addEffect(EnchantmentEffectComponentTypes.PROJECTILE_SPAWNED, new IgniteEnchantmentEffect(EnchantmentLevelBasedValue.constant(100.0F))));
/*      */     
/*  891 */     register(registry, INFINITY, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  896 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.BOW_ENCHANTABLE), 1, 1, Enchantment.constantCost(20), Enchantment.constantCost(50), 8, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  905 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.BOW_EXCLUSIVE_SET))
/*  906 */         .addEffect(EnchantmentEffectComponentTypes.AMMO_USE, new SetEnchantmentEffect(
/*      */             
/*  908 */             EnchantmentLevelBasedValue.constant(0.0F)), 
/*  909 */           MatchToolLootCondition.builder(ItemPredicate.Builder.create().items(registryEntryLookup3, new ItemConvertible[] { (ItemConvertible)Items.ARROW }))));
/*      */ 
/*      */     
/*  912 */     register(registry, LUCK_OF_THE_SEA, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  917 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.FISHING_ENCHANTABLE), 2, 3, Enchantment.leveledCost(15, 9), Enchantment.leveledCost(65, 9), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  926 */             })).addEffect(EnchantmentEffectComponentTypes.FISHING_LUCK_BONUS, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(1.0F))));
/*      */     
/*  928 */     register(registry, LURE, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  933 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.FISHING_ENCHANTABLE), 2, 3, Enchantment.leveledCost(15, 9), Enchantment.leveledCost(65, 9), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  942 */             })).addEffect(EnchantmentEffectComponentTypes.FISHING_TIME_REDUCTION, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(5.0F))));
/*      */     
/*  944 */     register(registry, LOYALTY, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  949 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.TRIDENT_ENCHANTABLE), 5, 3, Enchantment.leveledCost(12, 7), Enchantment.constantCost(50), 2, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  958 */             })).addEffect(EnchantmentEffectComponentTypes.TRIDENT_RETURN_ACCELERATION, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(1.0F))));
/*      */     
/*  960 */     register(registry, IMPALING, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  965 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.TRIDENT_ENCHANTABLE), 2, 5, Enchantment.leveledCost(1, 8), Enchantment.leveledCost(21, 8), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  974 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE_SET))
/*  975 */         .addEffect(EnchantmentEffectComponentTypes.DAMAGE, new AddEnchantmentEffect(
/*      */             
/*  977 */             EnchantmentLevelBasedValue.linear(2.5F)), 
/*      */ 
/*      */           
/*  980 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().type(EntityTypePredicate.create(registryEntryLookup5, EntityTypeTags.SENSITIVE_TO_IMPALING)).build())));
/*      */ 
/*      */ 
/*      */     
/*  984 */     register(registry, RIPTIDE, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  989 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.TRIDENT_ENCHANTABLE), 2, 3, Enchantment.leveledCost(17, 7), Enchantment.constantCost(50), 4, new AttributeModifierSlot[] { AttributeModifierSlot.HAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  998 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.RIPTIDE_EXCLUSIVE_SET))
/*  999 */         .<AddEnchantmentEffect>addNonListEffect(EnchantmentEffectComponentTypes.TRIDENT_SPIN_ATTACK_STRENGTH, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(1.5F, 0.75F)))
/* 1000 */         .addNonListEffect(EnchantmentEffectComponentTypes.TRIDENT_SOUND, 
/*      */           
/* 1002 */           List.of(SoundEvents.ITEM_TRIDENT_RIPTIDE_1, SoundEvents.ITEM_TRIDENT_RIPTIDE_2, SoundEvents.ITEM_TRIDENT_RIPTIDE_3)));
/*      */ 
/*      */     
/* 1005 */     register(registry, CHANNELING, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1010 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.TRIDENT_ENCHANTABLE), 1, 1, Enchantment.constantCost(25), Enchantment.constantCost(50), 8, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1019 */             })).<AllOfEnchantmentEffects.EntityEffects>addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.VICTIM, 
/*      */ 
/*      */ 
/*      */           
/* 1023 */           AllOfEnchantmentEffects.allOf(new EnchantmentEntityEffect[] {
/* 1024 */               (EnchantmentEntityEffect)new SummonEntityEnchantmentEffect((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)EntityType.LIGHTNING_BOLT.getRegistryEntry() }, ), false), (EnchantmentEntityEffect)new PlaySoundEnchantmentEffect(SoundEvents.ITEM_TRIDENT_THUNDER, 
/* 1025 */                 (FloatProvider)ConstantFloatProvider.create(5.0F), (FloatProvider)ConstantFloatProvider.create(1.0F))
/*      */             
/* 1027 */             }), (LootCondition.Builder)AllOfLootCondition.builder(new LootCondition.Builder[] {
/* 1028 */               (LootCondition.Builder)WeatherCheckLootCondition.create().thundering(true), 
/*      */               
/* 1030 */               EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().location(LocationPredicate.Builder.create().canSeeSky(true))), 
/*      */ 
/*      */               
/* 1033 */               EntityPropertiesLootCondition.builder(LootContext.EntityTarget.DIRECT_ATTACKER, EntityPredicate.Builder.create().type(registryEntryLookup5, EntityType.TRIDENT))
/*      */ 
/*      */ 
/*      */             
/* 1037 */             })).addEffect(EnchantmentEffectComponentTypes.HIT_BLOCK, 
/*      */           
/* 1039 */           AllOfEnchantmentEffects.allOf(new EnchantmentEntityEffect[] {
/* 1040 */               (EnchantmentEntityEffect)new SummonEntityEnchantmentEffect((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)EntityType.LIGHTNING_BOLT.getRegistryEntry() }, ), false), (EnchantmentEntityEffect)new PlaySoundEnchantmentEffect(SoundEvents.ITEM_TRIDENT_THUNDER, 
/* 1041 */                 (FloatProvider)ConstantFloatProvider.create(5.0F), (FloatProvider)ConstantFloatProvider.create(1.0F))
/*      */             
/* 1043 */             }), (LootCondition.Builder)AllOfLootCondition.builder(new LootCondition.Builder[] {
/* 1044 */               (LootCondition.Builder)WeatherCheckLootCondition.create().thundering(true), 
/* 1045 */               EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().type(registryEntryLookup5, EntityType.TRIDENT)), 
/* 1046 */               LocationCheckLootCondition.builder(LocationPredicate.Builder.create().canSeeSky(true)), 
/* 1047 */               (LootCondition.Builder)BlockStatePropertyLootCondition.builder(Blocks.LIGHTNING_ROD)
/*      */             })));
/*      */ 
/*      */     
/* 1051 */     register(registry, MULTISHOT, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1056 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.CROSSBOW_ENCHANTABLE), 2, 1, Enchantment.constantCost(20), Enchantment.constantCost(50), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1065 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.CROSSBOW_EXCLUSIVE_SET))
/* 1066 */         .<AddEnchantmentEffect>addEffect(EnchantmentEffectComponentTypes.PROJECTILE_COUNT, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(2.0F)))
/* 1067 */         .addEffect(EnchantmentEffectComponentTypes.PROJECTILE_SPREAD, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(10.0F))));
/*      */     
/* 1069 */     register(registry, QUICK_CHARGE, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1074 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.CROSSBOW_ENCHANTABLE), 5, 3, Enchantment.leveledCost(12, 20), Enchantment.constantCost(50), 2, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND, AttributeModifierSlot.OFFHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1084 */             })).<AddEnchantmentEffect>addNonListEffect(EnchantmentEffectComponentTypes.CROSSBOW_CHARGE_TIME, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(-0.25F)))
/* 1085 */         .addNonListEffect(EnchantmentEffectComponentTypes.CROSSBOW_CHARGING_SOUNDS, 
/*      */           
/* 1087 */           List.of(new CrossbowItem.LoadingSounds(
/*      */               
/* 1089 */               Optional.of(SoundEvents.ITEM_CROSSBOW_QUICK_CHARGE_1), Optional.empty(), Optional.of(SoundEvents.ITEM_CROSSBOW_LOADING_END)), new CrossbowItem.LoadingSounds(
/*      */ 
/*      */               
/* 1092 */               Optional.of(SoundEvents.ITEM_CROSSBOW_QUICK_CHARGE_2), Optional.empty(), Optional.of(SoundEvents.ITEM_CROSSBOW_LOADING_END)), new CrossbowItem.LoadingSounds(
/*      */ 
/*      */               
/* 1095 */               Optional.of(SoundEvents.ITEM_CROSSBOW_QUICK_CHARGE_3), Optional.empty(), Optional.of(SoundEvents.ITEM_CROSSBOW_LOADING_END)))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1100 */     register(registry, PIERCING, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1105 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.CROSSBOW_ENCHANTABLE), 10, 4, Enchantment.leveledCost(1, 10), Enchantment.constantCost(50), 1, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1114 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.CROSSBOW_EXCLUSIVE_SET))
/* 1115 */         .addEffect(EnchantmentEffectComponentTypes.PROJECTILE_PIERCING, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(1.0F))));
/*      */     
/* 1117 */     register(registry, DENSITY, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1122 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.MACE_ENCHANTABLE), 5, 5, Enchantment.leveledCost(5, 8), Enchantment.leveledCost(25, 8), 2, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1131 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE_SET))
/* 1132 */         .addEffect(EnchantmentEffectComponentTypes.SMASH_DAMAGE_PER_FALLEN_BLOCK, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(0.5F))));
/*      */     
/* 1134 */     register(registry, BREACH, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1139 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.MACE_ENCHANTABLE), 2, 4, Enchantment.leveledCost(15, 9), Enchantment.leveledCost(65, 9), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1148 */             })).exclusiveSet((RegistryEntryList<Enchantment>)registryEntryLookup2.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE_SET))
/* 1149 */         .addEffect(EnchantmentEffectComponentTypes.ARMOR_EFFECTIVENESS, new AddEnchantmentEffect(EnchantmentLevelBasedValue.linear(-0.15F))));
/*      */     
/* 1151 */     register(registry, WIND_BURST, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1156 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.MACE_ENCHANTABLE), 2, 3, Enchantment.leveledCost(15, 9), Enchantment.leveledCost(65, 9), 4, new AttributeModifierSlot[] { AttributeModifierSlot.MAINHAND
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1165 */             })).addEffect(EnchantmentEffectComponentTypes.POST_ATTACK, EnchantmentEffectTarget.ATTACKER, EnchantmentEffectTarget.ATTACKER, new ExplodeEnchantmentEffect(false, 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1171 */             Optional.empty(), 
/* 1172 */             Optional.of(EnchantmentLevelBasedValue.lookup(List.of(Float.valueOf(1.2F), Float.valueOf(1.75F), Float.valueOf(2.2F)), EnchantmentLevelBasedValue.linear(1.5F, 0.35F))), registryEntryLookup4
/* 1173 */             .getOptional(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS).map(Function.identity()), Vec3d.ZERO, 
/*      */             
/* 1175 */             EnchantmentLevelBasedValue.constant(3.5F), false, World.ExplosionSourceType.TRIGGER, (ParticleEffect)ParticleTypes.GUST_EMITTER_SMALL, (ParticleEffect)ParticleTypes.GUST_EMITTER_LARGE, (RegistryEntry)SoundEvents.ENTITY_WIND_CHARGE_WIND_BURST), 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1182 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.DIRECT_ATTACKER, 
/*      */             
/* 1184 */             EntityPredicate.Builder.create()
/* 1185 */             .flags(EntityFlagsPredicate.Builder.create().flying(Boolean.valueOf(false)))
/* 1186 */             .movement(MovementPredicate.fallDistance(NumberRange.DoubleRange.atLeast(1.5D))))));
/*      */ 
/*      */ 
/*      */     
/* 1190 */     register(registry, MENDING, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1195 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.DURABILITY_ENCHANTABLE), 2, 1, Enchantment.leveledCost(25, 25), Enchantment.leveledCost(75, 25), 4, new AttributeModifierSlot[] { AttributeModifierSlot.ANY
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1204 */             })).addEffect(EnchantmentEffectComponentTypes.REPAIR_WITH_XP, new MultiplyEnchantmentEffect(EnchantmentLevelBasedValue.constant(2.0F))));
/*      */     
/* 1206 */     register(registry, VANISHING_CURSE, 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1211 */         Enchantment.builder(Enchantment.definition((RegistryEntryList<Item>)registryEntryLookup3.getOrThrow(ItemTags.VANISHING_ENCHANTABLE), 1, 1, Enchantment.constantCost(25), Enchantment.constantCost(50), 8, new AttributeModifierSlot[] { AttributeModifierSlot.ANY
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1220 */             })).addEffect(EnchantmentEffectComponentTypes.PREVENT_EQUIPMENT_DROP));
/*      */   }
/*      */   public static final RegistryKey<Enchantment> SILK_TOUCH = of("silk_touch"); public static final RegistryKey<Enchantment> UNBREAKING = of("unbreaking"); public static final RegistryKey<Enchantment> FORTUNE = of("fortune"); public static final RegistryKey<Enchantment> POWER = of("power"); public static final RegistryKey<Enchantment> PUNCH = of("punch"); public static final RegistryKey<Enchantment> FLAME = of("flame"); public static final RegistryKey<Enchantment> INFINITY = of("infinity"); public static final RegistryKey<Enchantment> LUCK_OF_THE_SEA = of("luck_of_the_sea"); public static final RegistryKey<Enchantment> LURE = of("lure"); public static final RegistryKey<Enchantment> LOYALTY = of("loyalty"); public static final RegistryKey<Enchantment> IMPALING = of("impaling"); public static final RegistryKey<Enchantment> RIPTIDE = of("riptide"); public static final RegistryKey<Enchantment> CHANNELING = of("channeling"); public static final RegistryKey<Enchantment> MULTISHOT = of("multishot"); public static final RegistryKey<Enchantment> QUICK_CHARGE = of("quick_charge"); public static final RegistryKey<Enchantment> PIERCING = of("piercing"); public static final RegistryKey<Enchantment> DENSITY = of("density"); public static final RegistryKey<Enchantment> BREACH = of("breach"); public static final RegistryKey<Enchantment> WIND_BURST = of("wind_burst"); public static final RegistryKey<Enchantment> MENDING = of("mending"); public static final RegistryKey<Enchantment> VANISHING_CURSE = of("vanishing_curse");
/*      */   
/*      */   private static void register(Registerable<Enchantment> registry, RegistryKey<Enchantment> key, Enchantment.Builder builder) {
/* 1225 */     registry.register(key, builder.build(key.getValue()));
/*      */   }
/*      */   
/*      */   private static RegistryKey<Enchantment> of(String id) {
/* 1229 */     return RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.ofVanilla(id));
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\Enchantments.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */