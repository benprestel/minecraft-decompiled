/*     */ package net.minecraft.data.advancement.vanilla;
/*     */ 
/*     */ import com.google.common.collect.BiMap;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.AdvancementFrame;
/*     */ import net.minecraft.advancement.AdvancementRequirements;
/*     */ import net.minecraft.advancement.AdvancementRewards;
/*     */ import net.minecraft.advancement.criterion.BeeNestDestroyedCriterion;
/*     */ import net.minecraft.advancement.criterion.BredAnimalsCriterion;
/*     */ import net.minecraft.advancement.criterion.ConsumeItemCriterion;
/*     */ import net.minecraft.advancement.criterion.EffectsChangedCriterion;
/*     */ import net.minecraft.advancement.criterion.FilledBucketCriterion;
/*     */ import net.minecraft.advancement.criterion.FishingRodHookedCriterion;
/*     */ import net.minecraft.advancement.criterion.InventoryChangedCriterion;
/*     */ import net.minecraft.advancement.criterion.ItemCriterion;
/*     */ import net.minecraft.advancement.criterion.PlayerInteractedWithEntityCriterion;
/*     */ import net.minecraft.advancement.criterion.StartedRidingCriterion;
/*     */ import net.minecraft.advancement.criterion.TameAnimalCriterion;
/*     */ import net.minecraft.advancement.criterion.ThrownItemPickedUpByEntityCriterion;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.data.advancement.AdvancementTabGenerator;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.Enchantments;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.passive.CatVariant;
/*     */ import net.minecraft.entity.passive.FrogVariant;
/*     */ import net.minecraft.entity.passive.WolfVariant;
/*     */ import net.minecraft.item.HoneycombItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.predicate.BlockPredicate;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.component.ComponentMapPredicate;
/*     */ import net.minecraft.predicate.component.ComponentPredicate;
/*     */ import net.minecraft.predicate.component.ComponentPredicateTypes;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.predicate.entity.EntityEquipmentPredicate;
/*     */ import net.minecraft.predicate.entity.EntityFlagsPredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.LocationPredicate;
/*     */ import net.minecraft.predicate.item.EnchantmentPredicate;
/*     */ import net.minecraft.predicate.item.EnchantmentsPredicate;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VanillaHusbandryTabAdvancementGenerator
/*     */   implements AdvancementTabGenerator
/*     */ {
/* 134 */   public static final List<EntityType<?>> BREEDABLE_ANIMALS = List.of((EntityType<?>[])new EntityType[] { EntityType.HORSE, EntityType.DONKEY, EntityType.MULE, EntityType.SHEEP, EntityType.COW, EntityType.MOOSHROOM, EntityType.PIG, EntityType.CHICKEN, EntityType.WOLF, EntityType.OCELOT, EntityType.RABBIT, EntityType.LLAMA, EntityType.CAT, EntityType.PANDA, EntityType.FOX, EntityType.BEE, EntityType.HOGLIN, EntityType.STRIDER, EntityType.GOAT, EntityType.AXOLOTL, EntityType.CAMEL, EntityType.ARMADILLO }); public static final List<EntityType<?>> EGG_LAYING_ANIMALS = List.of(EntityType.TURTLE, EntityType.FROG, EntityType.SNIFFER); private static final Item[] FISH_ITEMS = new Item[] { Items.COD, Items.TROPICAL_FISH, Items.PUFFERFISH, Items.SALMON }; private static final Item[] FISH_BUCKET_ITEMS = new Item[] { Items.COD_BUCKET, Items.TROPICAL_FISH_BUCKET, Items.PUFFERFISH_BUCKET, Items.SALMON_BUCKET }; private static final Item[] FOOD_ITEMS = new Item[] { Items.APPLE, Items.MUSHROOM_STEW, Items.BREAD, Items.PORKCHOP, Items.COOKED_PORKCHOP, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE, Items.COD, Items.SALMON, Items.TROPICAL_FISH, Items.PUFFERFISH, Items.COOKED_COD, Items.COOKED_SALMON, Items.COOKIE, Items.MELON_SLICE, Items.BEEF, Items.COOKED_BEEF, Items.CHICKEN, Items.COOKED_CHICKEN, Items.ROTTEN_FLESH, Items.SPIDER_EYE, Items.CARROT, Items.POTATO, Items.BAKED_POTATO, Items.POISONOUS_POTATO, Items.GOLDEN_CARROT, Items.PUMPKIN_PIE, Items.RABBIT, Items.COOKED_RABBIT, Items.RABBIT_STEW, Items.MUTTON, Items.COOKED_MUTTON, Items.CHORUS_FRUIT, Items.BEETROOT, Items.BEETROOT_SOUP, Items.DRIED_KELP, Items.SUSPICIOUS_STEW, Items.SWEET_BERRIES, Items.HONEY_BOTTLE, Items.GLOW_BERRIES }; public static final Item[] AXE_ITEMS = new Item[] { Items.WOODEN_AXE, Items.GOLDEN_AXE, Items.STONE_AXE, Items.IRON_AXE, Items.DIAMOND_AXE, Items.NETHERITE_AXE }; static { REGISTRY_ENTRY_COMPARATOR = Comparator.comparing(entry -> entry.registryKey().getValue()); }
/*     */   
/*     */   private static final Comparator<RegistryEntry.Reference<?>> REGISTRY_ENTRY_COMPARATOR;
/*     */   public void accept(RegistryWrapper.WrapperLookup registries, Consumer<AdvancementEntry> exporter) {
/* 138 */     RegistryWrapper.Impl impl1 = registries.getOrThrow(RegistryKeys.ENTITY_TYPE);
/* 139 */     RegistryWrapper.Impl impl2 = registries.getOrThrow(RegistryKeys.ITEM);
/* 140 */     RegistryWrapper.Impl impl3 = registries.getOrThrow(RegistryKeys.BLOCK);
/* 141 */     RegistryWrapper.Impl impl4 = registries.getOrThrow(RegistryKeys.FROG_VARIANT);
/* 142 */     RegistryWrapper.Impl impl5 = registries.getOrThrow(RegistryKeys.CAT_VARIANT);
/* 143 */     RegistryWrapper.Impl impl6 = registries.getOrThrow(RegistryKeys.WOLF_VARIANT);
/* 144 */     RegistryWrapper.Impl<Enchantment> impl = registries.getOrThrow(RegistryKeys.ENCHANTMENT);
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
/* 157 */     AdvancementEntry advancementEntry = Advancement.Builder.create().display((ItemConvertible)Blocks.HAY_BLOCK, (Text)Text.translatable("advancements.husbandry.root.title"), (Text)Text.translatable("advancements.husbandry.root.description"), Identifier.ofVanilla("gui/advancements/backgrounds/husbandry"), AdvancementFrame.TASK, false, false, false).criterion("consumed_item", ConsumeItemCriterion.Conditions.any()).build(exporter, "husbandry/root");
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
/* 178 */     AdvancementEntry advancementEntry2 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.WHEAT, (Text)Text.translatable("advancements.husbandry.plant_seed.title"), (Text)Text.translatable("advancements.husbandry.plant_seed.description"), null, AdvancementFrame.TASK, true, true, false).criteriaMerger(AdvancementRequirements.CriterionMerger.OR).criterion("wheat", ItemCriterion.Conditions.createPlacedBlock(Blocks.WHEAT)).criterion("pumpkin_stem", ItemCriterion.Conditions.createPlacedBlock(Blocks.PUMPKIN_STEM)).criterion("melon_stem", ItemCriterion.Conditions.createPlacedBlock(Blocks.MELON_STEM)).criterion("beetroots", ItemCriterion.Conditions.createPlacedBlock(Blocks.BEETROOTS)).criterion("nether_wart", ItemCriterion.Conditions.createPlacedBlock(Blocks.NETHER_WART)).criterion("torchflower", ItemCriterion.Conditions.createPlacedBlock(Blocks.TORCHFLOWER_CROP)).criterion("pitcher_pod", ItemCriterion.Conditions.createPlacedBlock(Blocks.PITCHER_CROP)).build(exporter, "husbandry/plant_seed");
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
/* 193 */     AdvancementEntry advancementEntry3 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.WHEAT, (Text)Text.translatable("advancements.husbandry.breed_an_animal.title"), (Text)Text.translatable("advancements.husbandry.breed_an_animal.description"), null, AdvancementFrame.TASK, true, true, false).criteriaMerger(AdvancementRequirements.CriterionMerger.OR).criterion("bred", BredAnimalsCriterion.Conditions.any()).build(exporter, "husbandry/breed_an_animal");
/* 194 */     createBreedAllAnimalsAdvancement(advancementEntry3, exporter, (RegistryEntryLookup<EntityType<?>>)impl1, BREEDABLE_ANIMALS.stream(), EGG_LAYING_ANIMALS.stream());
/* 195 */     requireFoodItemsEaten(Advancement.Builder.create(), (RegistryEntryLookup<Item>)impl2)
/* 196 */       .parent(advancementEntry2)
/*     */ 
/*     */       
/* 199 */       .display((ItemConvertible)Items.APPLE, (Text)Text.translatable("advancements.husbandry.balanced_diet.title"), (Text)Text.translatable("advancements.husbandry.balanced_diet.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 207 */       .rewards(AdvancementRewards.Builder.experience(100))
/* 208 */       .build(exporter, "husbandry/balanced_diet");
/* 209 */     Advancement.Builder.create()
/* 210 */       .parent(advancementEntry2)
/*     */ 
/*     */       
/* 213 */       .display((ItemConvertible)Items.NETHERITE_HOE, (Text)Text.translatable("advancements.husbandry.netherite_hoe.title"), (Text)Text.translatable("advancements.husbandry.netherite_hoe.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 221 */       .rewards(AdvancementRewards.Builder.experience(100))
/* 222 */       .criterion("netherite_hoe", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.NETHERITE_HOE
/* 223 */           })).build(exporter, "husbandry/obtain_netherite_hoe");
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
/* 237 */     AdvancementEntry advancementEntry4 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.LEAD, (Text)Text.translatable("advancements.husbandry.tame_an_animal.title"), (Text)Text.translatable("advancements.husbandry.tame_an_animal.description"), null, AdvancementFrame.TASK, true, true, false).criterion("tamed_animal", TameAnimalCriterion.Conditions.any()).build(exporter, "husbandry/tame_an_animal");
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
/* 251 */     AdvancementEntry advancementEntry5 = requireListedFishCaught(Advancement.Builder.create(), (RegistryEntryLookup<Item>)impl2).parent(advancementEntry).criteriaMerger(AdvancementRequirements.CriterionMerger.OR).display((ItemConvertible)Items.FISHING_ROD, (Text)Text.translatable("advancements.husbandry.fishy_business.title"), (Text)Text.translatable("advancements.husbandry.fishy_business.description"), null, AdvancementFrame.TASK, true, true, false).build(exporter, "husbandry/fishy_business");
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
/* 265 */     AdvancementEntry advancementEntry6 = requireListedFishBucketsFilled(Advancement.Builder.create(), (RegistryEntryLookup<Item>)impl2).parent(advancementEntry5).criteriaMerger(AdvancementRequirements.CriterionMerger.OR).display((ItemConvertible)Items.PUFFERFISH_BUCKET, (Text)Text.translatable("advancements.husbandry.tactical_fishing.title"), (Text)Text.translatable("advancements.husbandry.tactical_fishing.description"), null, AdvancementFrame.TASK, true, true, false).build(exporter, "husbandry/tactical_fishing");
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
/* 283 */     AdvancementEntry advancementEntry7 = Advancement.Builder.create().parent(advancementEntry6).criteriaMerger(AdvancementRequirements.CriterionMerger.OR).criterion(Registries.ITEM.getId(Items.AXOLOTL_BUCKET).getPath(), FilledBucketCriterion.Conditions.create(ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.AXOLOTL_BUCKET }))).display((ItemConvertible)Items.AXOLOTL_BUCKET, (Text)Text.translatable("advancements.husbandry.axolotl_in_a_bucket.title"), (Text)Text.translatable("advancements.husbandry.axolotl_in_a_bucket.description"), null, AdvancementFrame.TASK, true, true, false).build(exporter, "husbandry/axolotl_in_a_bucket");
/* 284 */     Advancement.Builder.create()
/* 285 */       .parent(advancementEntry7)
/* 286 */       .criterion("kill_axolotl_target", EffectsChangedCriterion.Conditions.create(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.AXOLOTL)))
/*     */ 
/*     */       
/* 289 */       .display((ItemConvertible)Items.TROPICAL_FISH_BUCKET, (Text)Text.translatable("advancements.husbandry.kill_axolotl_target.title"), (Text)Text.translatable("advancements.husbandry.kill_axolotl_target.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 297 */       .build(exporter, "husbandry/kill_axolotl_target");
/* 298 */     requireAllCatsTamed(Advancement.Builder.create(), (RegistryWrapper<CatVariant>)impl5)
/* 299 */       .parent(advancementEntry4)
/*     */ 
/*     */       
/* 302 */       .display((ItemConvertible)Items.COD, (Text)Text.translatable("advancements.husbandry.complete_catalogue.title"), (Text)Text.translatable("advancements.husbandry.complete_catalogue.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 310 */       .rewards(AdvancementRewards.Builder.experience(50))
/* 311 */       .build(exporter, "husbandry/complete_catalogue");
/* 312 */     requireAllWolvesTamed(Advancement.Builder.create(), (RegistryWrapper<WolfVariant>)impl6)
/* 313 */       .parent(advancementEntry4)
/*     */ 
/*     */       
/* 316 */       .display((ItemConvertible)Items.BONE, (Text)Text.translatable("advancements.husbandry.whole_pack.title"), (Text)Text.translatable("advancements.husbandry.whole_pack.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 324 */       .rewards(AdvancementRewards.Builder.experience(50))
/* 325 */       .build(exporter, "husbandry/whole_pack");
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
/* 345 */     AdvancementEntry advancementEntry8 = Advancement.Builder.create().parent(advancementEntry).criterion("safely_harvest_honey", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().tag((RegistryEntryLookup)impl3, BlockTags.BEEHIVES)).smokey(true), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.GLASS_BOTTLE }))).display((ItemConvertible)Items.HONEY_BOTTLE, (Text)Text.translatable("advancements.husbandry.safely_harvest_honey.title"), (Text)Text.translatable("advancements.husbandry.safely_harvest_honey.description"), null, AdvancementFrame.TASK, true, true, false).build(exporter, "husbandry/safely_harvest_honey");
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
/* 366 */     AdvancementEntry advancementEntry9 = Advancement.Builder.create().parent(advancementEntry8).display((ItemConvertible)Items.HONEYCOMB, (Text)Text.translatable("advancements.husbandry.wax_on.title"), (Text)Text.translatable("advancements.husbandry.wax_on.description"), null, AdvancementFrame.TASK, true, true, false).criterion("wax_on", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, ((BiMap)HoneycombItem.UNWAXED_TO_WAXED_BLOCKS.get()).keySet())), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.HONEYCOMB }))).build(exporter, "husbandry/wax_on");
/* 367 */     Advancement.Builder.create()
/* 368 */       .parent(advancementEntry9)
/*     */ 
/*     */       
/* 371 */       .display((ItemConvertible)Items.STONE_AXE, (Text)Text.translatable("advancements.husbandry.wax_off.title"), (Text)Text.translatable("advancements.husbandry.wax_off.description"), null, AdvancementFrame.TASK, true, true, false)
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
/* 382 */       .criterion("wax_off", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, ((BiMap)HoneycombItem.WAXED_TO_UNWAXED_BLOCKS.get()).keySet())), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, (ItemConvertible[])AXE_ITEMS)))
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 387 */       .build(exporter, "husbandry/wax_off");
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
/* 404 */     AdvancementEntry advancementEntry10 = Advancement.Builder.create().parent(advancementEntry).criterion(Registries.ITEM.getId(Items.TADPOLE_BUCKET).getPath(), FilledBucketCriterion.Conditions.create(ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.TADPOLE_BUCKET }))).display((ItemConvertible)Items.TADPOLE_BUCKET, (Text)Text.translatable("advancements.husbandry.tadpole_in_a_bucket.title"), (Text)Text.translatable("advancements.husbandry.tadpole_in_a_bucket.description"), null, AdvancementFrame.TASK, true, true, false).build(exporter, "husbandry/tadpole_in_a_bucket");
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
/* 417 */     AdvancementEntry advancementEntry11 = requireAllFrogsOnLeads((RegistryEntryLookup<EntityType<?>>)impl1, (RegistryEntryLookup<Item>)impl2, (RegistryWrapper<FrogVariant>)impl4, Advancement.Builder.create()).parent(advancementEntry10).display((ItemConvertible)Items.LEAD, (Text)Text.translatable("advancements.husbandry.leash_all_frog_variants.title"), (Text)Text.translatable("advancements.husbandry.leash_all_frog_variants.description"), null, AdvancementFrame.TASK, true, true, false).build(exporter, "husbandry/leash_all_frog_variants");
/* 418 */     Advancement.Builder.create()
/* 419 */       .parent(advancementEntry11)
/*     */ 
/*     */       
/* 422 */       .display((ItemConvertible)Items.VERDANT_FROGLIGHT, (Text)Text.translatable("advancements.husbandry.froglights.title"), (Text)Text.translatable("advancements.husbandry.froglights.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 430 */       .criterion("froglights", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.OCHRE_FROGLIGHT, (ItemConvertible)Items.PEARLESCENT_FROGLIGHT, (ItemConvertible)Items.VERDANT_FROGLIGHT
/* 431 */           })).build(exporter, "husbandry/froglights");
/* 432 */     Advancement.Builder.create()
/* 433 */       .parent(advancementEntry)
/* 434 */       .criterion("silk_touch_nest", 
/*     */         
/* 436 */         BeeNestDestroyedCriterion.Conditions.create(Blocks.BEE_NEST, 
/*     */           
/* 438 */           ItemPredicate.Builder.create()
/* 439 */           .components(ComponentsPredicate.Builder.create()
/*     */ 
/*     */ 
/*     */             
/* 443 */             .partial(ComponentPredicateTypes.ENCHANTMENTS, (ComponentPredicate)EnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate((RegistryEntry)impl.getOrThrow(Enchantments.SILK_TOUCH), NumberRange.IntRange.atLeast(1))))).build()), 
/*     */ 
/*     */ 
/*     */           
/* 447 */           NumberRange.IntRange.exactly(3)))
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 452 */       .display((ItemConvertible)Blocks.BEE_NEST, (Text)Text.translatable("advancements.husbandry.silk_touch_nest.title"), (Text)Text.translatable("advancements.husbandry.silk_touch_nest.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 460 */       .build(exporter, "husbandry/silk_touch_nest");
/* 461 */     Advancement.Builder.create()
/* 462 */       .parent(advancementEntry)
/*     */ 
/*     */       
/* 465 */       .display((ItemConvertible)Items.OAK_BOAT, (Text)Text.translatable("advancements.husbandry.ride_a_boat_with_a_goat.title"), (Text)Text.translatable("advancements.husbandry.ride_a_boat_with_a_goat.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 473 */       .criterion("ride_a_boat_with_a_goat", 
/*     */         
/* 475 */         StartedRidingCriterion.Conditions.create(
/*     */           
/* 477 */           EntityPredicate.Builder.create().vehicle(
/* 478 */             EntityPredicate.Builder.create()
/* 479 */             .type((RegistryEntryLookup)impl1, EntityTypeTags.BOAT)
/* 480 */             .passenger(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.GOAT)))))
/*     */ 
/*     */ 
/*     */       
/* 484 */       .build(exporter, "husbandry/ride_a_boat_with_a_goat");
/* 485 */     Advancement.Builder.create()
/* 486 */       .parent(advancementEntry)
/*     */ 
/*     */       
/* 489 */       .display((ItemConvertible)Items.GLOW_INK_SAC, (Text)Text.translatable("advancements.husbandry.make_a_sign_glow.title"), (Text)Text.translatable("advancements.husbandry.make_a_sign_glow.description"), null, AdvancementFrame.TASK, true, true, false)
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
/* 500 */       .criterion("make_a_sign_glow", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().tag((RegistryEntryLookup)impl3, BlockTags.ALL_SIGNS)), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.GLOW_INK_SAC
/*     */ 
/*     */ 
/*     */             
/* 504 */             }))).build(exporter, "husbandry/make_a_sign_glow");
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
/* 525 */     AdvancementEntry advancementEntry12 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.COOKIE, (Text)Text.translatable("advancements.husbandry.allay_deliver_item_to_player.title"), (Text)Text.translatable("advancements.husbandry.allay_deliver_item_to_player.description"), null, AdvancementFrame.TASK, true, true, true).criterion("allay_deliver_item_to_player", ThrownItemPickedUpByEntityCriterion.Conditions.createThrownItemPickedUpByPlayer(Optional.empty(), Optional.empty(), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.ALLAY))))).build(exporter, "husbandry/allay_deliver_item_to_player");
/* 526 */     Advancement.Builder.create()
/* 527 */       .parent(advancementEntry12)
/*     */ 
/*     */       
/* 530 */       .display((ItemConvertible)Items.NOTE_BLOCK, (Text)Text.translatable("advancements.husbandry.allay_deliver_cake_to_note_block.title"), (Text)Text.translatable("advancements.husbandry.allay_deliver_cake_to_note_block.description"), null, AdvancementFrame.TASK, true, true, true)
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
/* 541 */       .criterion("allay_deliver_cake_to_note_block", ItemCriterion.Conditions.createAllayDropItemOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, new Block[] { Blocks.NOTE_BLOCK })), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.CAKE
/*     */ 
/*     */ 
/*     */             
/* 545 */             }))).build(exporter, "husbandry/allay_deliver_cake_to_note_block");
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
/* 559 */     AdvancementEntry advancementEntry13 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.SNIFFER_EGG, (Text)Text.translatable("advancements.husbandry.obtain_sniffer_egg.title"), (Text)Text.translatable("advancements.husbandry.obtain_sniffer_egg.description"), null, AdvancementFrame.TASK, true, true, true).criterion("obtain_sniffer_egg", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.SNIFFER_EGG })).build(exporter, "husbandry/obtain_sniffer_egg");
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
/* 583 */     AdvancementEntry advancementEntry14 = Advancement.Builder.create().parent(advancementEntry13).display((ItemConvertible)Items.TORCHFLOWER_SEEDS, (Text)Text.translatable("advancements.husbandry.feed_snifflet.title"), (Text)Text.translatable("advancements.husbandry.feed_snifflet.description"), null, AdvancementFrame.TASK, true, true, true).criterion("feed_snifflet", PlayerInteractedWithEntityCriterion.Conditions.create(ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.SNIFFER_FOOD), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.SNIFFER).flags(EntityFlagsPredicate.Builder.create().isBaby(Boolean.valueOf(true))))))).build(exporter, "husbandry/feed_snifflet");
/* 584 */     Advancement.Builder.create()
/* 585 */       .parent(advancementEntry14)
/*     */ 
/*     */       
/* 588 */       .display((ItemConvertible)Items.PITCHER_POD, (Text)Text.translatable("advancements.husbandry.plant_any_sniffer_seed.title"), (Text)Text.translatable("advancements.husbandry.plant_any_sniffer_seed.description"), null, AdvancementFrame.TASK, true, true, true)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 596 */       .criteriaMerger(AdvancementRequirements.CriterionMerger.OR)
/* 597 */       .criterion("torchflower", ItemCriterion.Conditions.createPlacedBlock(Blocks.TORCHFLOWER_CROP))
/* 598 */       .criterion("pitcher_pod", ItemCriterion.Conditions.createPlacedBlock(Blocks.PITCHER_CROP))
/* 599 */       .build(exporter, "husbandry/plant_any_sniffer_seed");
/* 600 */     Advancement.Builder.create()
/* 601 */       .parent(advancementEntry4)
/*     */ 
/*     */       
/* 604 */       .display((ItemConvertible)Items.SHEARS, (Text)Text.translatable("advancements.husbandry.remove_wolf_armor.title"), (Text)Text.translatable("advancements.husbandry.remove_wolf_armor.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 614 */       .criterion("remove_wolf_armor", PlayerInteractedWithEntityCriterion.Conditions.createPlayerShearedEquipment(
/* 615 */           ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.WOLF_ARMOR
/* 616 */             }), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.WOLF)))))
/*     */ 
/*     */       
/* 619 */       .build(exporter, "husbandry/remove_wolf_armor");
/* 620 */     Advancement.Builder.create()
/* 621 */       .parent(advancementEntry4)
/*     */ 
/*     */       
/* 624 */       .display((ItemConvertible)Items.WOLF_ARMOR, (Text)Text.translatable("advancements.husbandry.repair_wolf_armor.title"), (Text)Text.translatable("advancements.husbandry.repair_wolf_armor.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 634 */       .criterion("repair_wolf_armor", PlayerInteractedWithEntityCriterion.Conditions.create(
/* 635 */           ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.ARMADILLO_SCUTE
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 640 */             }), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.WOLF).equipment(
/*     */                 
/* 642 */                 EntityEquipmentPredicate.Builder.create().body(
/* 643 */                   ItemPredicate.Builder.create()
/* 644 */                   .items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.WOLF_ARMOR
/* 645 */                     }).components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.DAMAGE, Integer.valueOf(0))).build())))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 652 */       .build(exporter, "husbandry/repair_wolf_armor");
/* 653 */     Advancement.Builder.create()
/* 654 */       .parent(advancementEntry)
/*     */ 
/*     */       
/* 657 */       .display((ItemConvertible)Items.DRIED_GHAST, (Text)Text.translatable("advancements.husbandry.place_dried_ghast_in_water.title"), (Text)Text.translatable("advancements.husbandry.place_dried_ghast_in_water.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 665 */       .criterion("place_dried_ghast_in_water", ItemCriterion.Conditions.createPlacedWithState(Blocks.DRIED_GHAST, (Property)Properties.WATERLOGGED, true))
/* 666 */       .build(exporter, "husbandry/place_dried_ghast_in_water");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AdvancementEntry createBreedAllAnimalsAdvancement(AdvancementEntry parent, Consumer<AdvancementEntry> exporter, RegistryEntryLookup<EntityType<?>> entityTypeLookup, Stream<EntityType<?>> breedableAnimals, Stream<EntityType<?>> eggLayingAnimals) {
/* 676 */     return requireListedAnimalsBred(Advancement.Builder.create(), breedableAnimals, entityTypeLookup, eggLayingAnimals)
/* 677 */       .parent(parent)
/*     */ 
/*     */       
/* 680 */       .display((ItemConvertible)Items.GOLDEN_CARROT, (Text)Text.translatable("advancements.husbandry.breed_all_animals.title"), (Text)Text.translatable("advancements.husbandry.breed_all_animals.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 688 */       .rewards(AdvancementRewards.Builder.experience(100))
/* 689 */       .build(exporter, "husbandry/bred_all_animals");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Advancement.Builder requireAllFrogsOnLeads(RegistryEntryLookup<EntityType<?>> entityTypeLookup, RegistryEntryLookup<Item> itemLookup, RegistryWrapper<FrogVariant> frogVariantRegistry, Advancement.Builder builder) {
/* 698 */     streamSorted(frogVariantRegistry).forEach(entry -> builder.criterion(entry.registryKey().getValue().toString(), PlayerInteractedWithEntityCriterion.Conditions.create(ItemPredicate.Builder.create().items(registryEntryLookup, new ItemConvertible[] { (ItemConvertible)Items.LEAD }), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().type(registryEntryLookup2, EntityType.FROG).components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.FROG_VARIANT, entry)).build()))))));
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
/* 714 */     return builder;
/*     */   }
/*     */   
/*     */   private static <T> Stream<RegistryEntry.Reference<T>> streamSorted(RegistryWrapper<T> registry) {
/* 718 */     return (Stream)registry.streamEntries().sorted(REGISTRY_ENTRY_COMPARATOR);
/*     */   }
/*     */   
/*     */   private static Advancement.Builder requireFoodItemsEaten(Advancement.Builder builder, RegistryEntryLookup<Item> itemLookup) {
/* 722 */     for (Item item : FOOD_ITEMS) {
/* 723 */       builder.criterion(Registries.ITEM.getId(item).getPath(), ConsumeItemCriterion.Conditions.item(itemLookup, (ItemConvertible)item));
/*     */     }
/*     */     
/* 726 */     return builder;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Advancement.Builder requireListedAnimalsBred(Advancement.Builder builder, Stream<EntityType<?>> breedableAnimals, RegistryEntryLookup<EntityType<?>> entityTypeLookup, Stream<EntityType<?>> eggLayingAnimals) {
/* 735 */     breedableAnimals.forEach(entityType -> builder.criterion(EntityType.getId(entityType).toString(), BredAnimalsCriterion.Conditions.create(EntityPredicate.Builder.create().type(registryEntryLookup, entityType))));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 740 */     eggLayingAnimals.forEach(entityType -> builder.criterion(EntityType.getId(entityType).toString(), BredAnimalsCriterion.Conditions.create(Optional.of(EntityPredicate.Builder.create().type(registryEntryLookup, entityType).build()), Optional.of(EntityPredicate.Builder.create().type(registryEntryLookup, entityType).build()), Optional.empty())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 750 */     return builder;
/*     */   }
/*     */   
/*     */   private static Advancement.Builder requireListedFishBucketsFilled(Advancement.Builder builder, RegistryEntryLookup<Item> itemLookup) {
/* 754 */     for (Item item : FISH_BUCKET_ITEMS) {
/* 755 */       builder.criterion(Registries.ITEM.getId(item).getPath(), FilledBucketCriterion.Conditions.create(ItemPredicate.Builder.create().items(itemLookup, new ItemConvertible[] { (ItemConvertible)item })));
/*     */     } 
/*     */     
/* 758 */     return builder;
/*     */   }
/*     */   
/*     */   private static Advancement.Builder requireListedFishCaught(Advancement.Builder builder, RegistryEntryLookup<Item> itemLookup) {
/* 762 */     for (Item item : FISH_ITEMS) {
/* 763 */       builder.criterion(Registries.ITEM.getId(item).getPath(), FishingRodHookedCriterion.Conditions.create(Optional.empty(), Optional.empty(), Optional.of(ItemPredicate.Builder.create().items(itemLookup, new ItemConvertible[] { (ItemConvertible)item }).build())));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 769 */     return builder;
/*     */   }
/*     */   
/*     */   private static Advancement.Builder requireAllCatsTamed(Advancement.Builder builder, RegistryWrapper<CatVariant> catVariantRegistry) {
/* 773 */     streamSorted(catVariantRegistry).forEach(entry -> builder.criterion(entry.registryKey().getValue().toString(), TameAnimalCriterion.Conditions.create(EntityPredicate.Builder.create().components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.CAT_VARIANT, entry)).build()))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 783 */     return builder;
/*     */   }
/*     */   
/*     */   private static Advancement.Builder requireAllWolvesTamed(Advancement.Builder builder, RegistryWrapper<WolfVariant> wolfVariantRegistry) {
/* 787 */     streamSorted(wolfVariantRegistry).forEach(entry -> builder.criterion(entry.registryKey().getValue().toString(), TameAnimalCriterion.Conditions.create(EntityPredicate.Builder.create().components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.WOLF_VARIANT, entry)).build()))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 797 */     return builder;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\advancement\vanilla\VanillaHusbandryTabAdvancementGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */