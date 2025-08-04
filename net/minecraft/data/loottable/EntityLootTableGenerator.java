/*     */ package net.minecraft.data.loottable;
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.stream.Collectors;
/*     */ import net.fabricmc.fabric.api.datagen.v1.loot.FabricEntityLootTableGenerator;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.passive.FrogVariant;
/*     */ import net.minecraft.loot.LootPool;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.condition.AnyOfLootCondition;
/*     */ import net.minecraft.loot.condition.DamageSourcePropertiesLootCondition;
/*     */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.entry.AlternativeEntry;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.entry.LootTableEntry;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.component.ComponentMapPredicate;
/*     */ import net.minecraft.predicate.component.ComponentPredicate;
/*     */ import net.minecraft.predicate.component.ComponentPredicateTypes;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*     */ import net.minecraft.predicate.entity.EntityEquipmentPredicate;
/*     */ import net.minecraft.predicate.entity.EntityFlagsPredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.EntitySubPredicate;
/*     */ import net.minecraft.predicate.entity.SheepPredicate;
/*     */ import net.minecraft.predicate.item.EnchantmentPredicate;
/*     */ import net.minecraft.predicate.item.EnchantmentsPredicate;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.EnchantmentTags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.util.DyeColor;
/*     */ 
/*     */ public abstract class EntityLootTableGenerator implements LootTableGenerator, FabricEntityLootTableGenerator {
/*     */   protected final RegistryWrapper.WrapperLookup registries;
/*     */   
/*     */   protected final AnyOfLootCondition.Builder createSmeltLootCondition() {
/*  56 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*  57 */     return AnyOfLootCondition.builder(new LootCondition.Builder[] {
/*  58 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, 
/*  59 */             EntityPredicate.Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(Boolean.valueOf(true)))), 
/*     */           
/*  61 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.DIRECT_ATTACKER, 
/*     */             
/*  63 */             EntityPredicate.Builder.create()
/*  64 */             .equipment(EntityEquipmentPredicate.Builder.create()
/*     */               
/*  66 */               .mainhand(ItemPredicate.Builder.create()
/*     */ 
/*     */                 
/*  69 */                 .components(ComponentsPredicate.Builder.create().partial(ComponentPredicateTypes.ENCHANTMENTS, (ComponentPredicate)EnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate((RegistryEntryList)impl.getOrThrow(EnchantmentTags.SMELTS_LOOT), NumberRange.IntRange.ANY)))).build())))) });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final FeatureSet requiredFeatures;
/*     */ 
/*     */   
/*     */   private final FeatureSet featureSet;
/*     */ 
/*     */ 
/*     */   
/*     */   protected EntityLootTableGenerator(FeatureSet requiredFeatures, RegistryWrapper.WrapperLookup registries) {
/*  83 */     this(requiredFeatures, requiredFeatures, registries);
/*     */   }
/*     */ 
/*     */   
/*  87 */   private final Map<EntityType<?>, Map<RegistryKey<LootTable>, LootTable.Builder>> lootTables = Maps.newHashMap(); protected EntityLootTableGenerator(FeatureSet requiredFeatures, FeatureSet featureSet, RegistryWrapper.WrapperLookup registries) { this.requiredFeatures = requiredFeatures;
/*  88 */     this.featureSet = featureSet;
/*  89 */     this.registries = registries; }
/*     */ 
/*     */   
/*     */   public static LootPool.Builder createForSheep(Map<DyeColor, RegistryKey<LootTable>> colorLootTables) {
/*  93 */     AlternativeEntry.Builder builder = AlternativeEntry.builder(new LootPoolEntry.Builder[0]);
/*     */     
/*  95 */     for (Map.Entry<DyeColor, RegistryKey<LootTable>> entry : colorLootTables.entrySet()) {
/*  96 */       builder = builder.alternatively(
/*  97 */           LootTableEntry.builder(entry.getValue())
/*  98 */           .conditionally(
/*  99 */             EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, 
/*     */               
/* 101 */               EntityPredicate.Builder.create()
/* 102 */               .components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.SHEEP_COLOR, entry.getKey())).build())
/* 103 */               .typeSpecific((EntitySubPredicate)SheepPredicate.unsheared()))));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     return LootPool.builder().with((LootPoolEntry.Builder)builder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/* 116 */     generate();
/* 117 */     Set<RegistryKey<LootTable>> set = new HashSet<>();
/* 118 */     Registries.ENTITY_TYPE.streamEntries().forEach(entityType -> {
/*     */           EntityType<?> entityType2 = (EntityType)entityType.value();
/*     */ 
/*     */ 
/*     */           
/*     */           if (!entityType2.isEnabled(this.requiredFeatures)) {
/*     */             return;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           Optional<RegistryKey<LootTable>> optional = entityType2.getLootTableKey();
/*     */ 
/*     */ 
/*     */           
/*     */           if (optional.isPresent()) {
/*     */             Map<RegistryKey<LootTable>, LootTable.Builder> map = this.lootTables.remove(entityType2);
/*     */ 
/*     */             
/*     */             if (entityType2.isEnabled(this.featureSet) && (map == null || !map.containsKey(optional.get()))) {
/*     */               throw new IllegalStateException(String.format(Locale.ROOT, "Missing loottable '%s' for '%s'", new Object[] { optional.get(), entityType.registryKey().getValue() }));
/*     */             }
/*     */ 
/*     */             
/*     */             if (map != null) {
/*     */               map.forEach(());
/*     */             }
/*     */           } else {
/*     */             Map<RegistryKey<LootTable>, LootTable.Builder> map = this.lootTables.remove(entityType2);
/*     */ 
/*     */             
/*     */             if (map != null) {
/*     */               throw new IllegalStateException(String.format(Locale.ROOT, "Weird loottables '%s' for '%s', not a LivingEntity so should not have loot", new Object[] { map.keySet().stream().map(()).collect(Collectors.joining(",")), entityType.registryKey().getValue() }));
/*     */             }
/*     */           } 
/*     */         });
/*     */ 
/*     */     
/* 156 */     if (!this.lootTables.isEmpty()) {
/* 157 */       throw new IllegalStateException("Created loot tables for entities not supported by datapack: " + String.valueOf(this.lootTables.keySet()));
/*     */     }
/*     */   }
/*     */   
/*     */   protected LootCondition.Builder killedByFrog(RegistryEntryLookup<EntityType<?>> entityTypeLookup) {
/* 162 */     return DamageSourcePropertiesLootCondition.builder(
/* 163 */         DamageSourcePredicate.Builder.create().sourceEntity(EntityPredicate.Builder.create().type(entityTypeLookup, EntityType.FROG)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected LootCondition.Builder killedByFrog(RegistryEntryLookup<EntityType<?>> entityTypeLookup, RegistryEntryLookup<FrogVariant> frogVariantLookup, RegistryKey<FrogVariant> frogVariant) {
/* 170 */     return DamageSourcePropertiesLootCondition.builder(
/*     */         
/* 172 */         DamageSourcePredicate.Builder.create().sourceEntity(
/* 173 */           EntityPredicate.Builder.create()
/* 174 */           .type(entityTypeLookup, EntityType.FROG)
/*     */           
/* 176 */           .components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.FROG_VARIANT, frogVariantLookup.getOrThrow(frogVariant))).build())));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void register(EntityType<?> entityType, LootTable.Builder lootTable) {
/* 185 */     register(entityType, (RegistryKey<LootTable>)entityType.getLootTableKey().orElseThrow(() -> new IllegalStateException("Entity " + String.valueOf(entityType) + " has no loot table")), lootTable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void register(EntityType<?> entityType, RegistryKey<LootTable> tableKey, LootTable.Builder lootTable) {
/* 191 */     ((Map<RegistryKey<LootTable>, LootTable.Builder>)this.lootTables.computeIfAbsent(entityType, type -> new HashMap<>())).put(tableKey, lootTable);
/*     */   }
/*     */   
/*     */   public abstract void generate();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\EntityLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */