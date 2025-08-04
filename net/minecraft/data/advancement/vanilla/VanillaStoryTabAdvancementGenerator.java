/*     */ package net.minecraft.data.advancement.vanilla;
/*     */ 
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.AdvancementFrame;
/*     */ import net.minecraft.advancement.AdvancementRequirements;
/*     */ import net.minecraft.advancement.criterion.ChangedDimensionCriterion;
/*     */ import net.minecraft.advancement.criterion.CuredZombieVillagerCriterion;
/*     */ import net.minecraft.advancement.criterion.EnchantedItemCriterion;
/*     */ import net.minecraft.advancement.criterion.EntityHurtPlayerCriterion;
/*     */ import net.minecraft.advancement.criterion.InventoryChangedCriterion;
/*     */ import net.minecraft.advancement.criterion.TickCriterion;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.data.advancement.AdvancementTabGenerator;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.predicate.DamagePredicate;
/*     */ import net.minecraft.predicate.TagPredicate;
/*     */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*     */ import net.minecraft.predicate.entity.LocationPredicate;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.gen.structure.StructureKeys;
/*     */ 
/*     */ public class VanillaStoryTabAdvancementGenerator implements AdvancementTabGenerator {
/*     */   public void accept(RegistryWrapper.WrapperLookup registries, Consumer<AdvancementEntry> exporter) {
/*  36 */     RegistryWrapper.Impl impl = registries.getOrThrow(RegistryKeys.ITEM);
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
/*  49 */     AdvancementEntry advancementEntry = Advancement.Builder.create().display((ItemConvertible)Blocks.GRASS_BLOCK, (Text)Text.translatable("advancements.story.root.title"), (Text)Text.translatable("advancements.story.root.description"), Identifier.ofVanilla("gui/advancements/backgrounds/stone"), AdvancementFrame.TASK, false, false, false).criterion("crafting_table", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Blocks.CRAFTING_TABLE })).build(exporter, "story/root");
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
/*  63 */     AdvancementEntry advancementEntry2 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.WOODEN_PICKAXE, (Text)Text.translatable("advancements.story.mine_stone.title"), (Text)Text.translatable("advancements.story.mine_stone.description"), null, AdvancementFrame.TASK, true, true, false).criterion("get_stone", InventoryChangedCriterion.Conditions.items(new ItemPredicate.Builder[] { ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl, ItemTags.STONE_TOOL_MATERIALS) })).build(exporter, "story/mine_stone");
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
/*  77 */     AdvancementEntry advancementEntry3 = Advancement.Builder.create().parent(advancementEntry2).display((ItemConvertible)Items.STONE_PICKAXE, (Text)Text.translatable("advancements.story.upgrade_tools.title"), (Text)Text.translatable("advancements.story.upgrade_tools.description"), null, AdvancementFrame.TASK, true, true, false).criterion("stone_pickaxe", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.STONE_PICKAXE })).build(exporter, "story/upgrade_tools");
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
/*  91 */     AdvancementEntry advancementEntry4 = Advancement.Builder.create().parent(advancementEntry3).display((ItemConvertible)Items.IRON_INGOT, (Text)Text.translatable("advancements.story.smelt_iron.title"), (Text)Text.translatable("advancements.story.smelt_iron.description"), null, AdvancementFrame.TASK, true, true, false).criterion("iron", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.IRON_INGOT })).build(exporter, "story/smelt_iron");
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
/* 105 */     AdvancementEntry advancementEntry5 = Advancement.Builder.create().parent(advancementEntry4).display((ItemConvertible)Items.IRON_PICKAXE, (Text)Text.translatable("advancements.story.iron_tools.title"), (Text)Text.translatable("advancements.story.iron_tools.description"), null, AdvancementFrame.TASK, true, true, false).criterion("iron_pickaxe", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.IRON_PICKAXE })).build(exporter, "story/iron_tools");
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
/* 119 */     AdvancementEntry advancementEntry6 = Advancement.Builder.create().parent(advancementEntry5).display((ItemConvertible)Items.DIAMOND, (Text)Text.translatable("advancements.story.mine_diamond.title"), (Text)Text.translatable("advancements.story.mine_diamond.description"), null, AdvancementFrame.TASK, true, true, false).criterion("diamond", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.DIAMOND })).build(exporter, "story/mine_diamond");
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
/* 133 */     AdvancementEntry advancementEntry7 = Advancement.Builder.create().parent(advancementEntry4).display((ItemConvertible)Items.LAVA_BUCKET, (Text)Text.translatable("advancements.story.lava_bucket.title"), (Text)Text.translatable("advancements.story.lava_bucket.description"), null, AdvancementFrame.TASK, true, true, false).criterion("lava_bucket", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.LAVA_BUCKET })).build(exporter, "story/lava_bucket");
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
/* 151 */     AdvancementEntry advancementEntry8 = Advancement.Builder.create().parent(advancementEntry4).display((ItemConvertible)Items.IRON_CHESTPLATE, (Text)Text.translatable("advancements.story.obtain_armor.title"), (Text)Text.translatable("advancements.story.obtain_armor.description"), null, AdvancementFrame.TASK, true, true, false).criteriaMerger(AdvancementRequirements.CriterionMerger.OR).criterion("iron_helmet", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.IRON_HELMET })).criterion("iron_chestplate", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.IRON_CHESTPLATE })).criterion("iron_leggings", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.IRON_LEGGINGS })).criterion("iron_boots", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.IRON_BOOTS })).build(exporter, "story/obtain_armor");
/* 152 */     Advancement.Builder.create()
/* 153 */       .parent(advancementEntry6)
/*     */ 
/*     */       
/* 156 */       .display((ItemConvertible)Items.ENCHANTED_BOOK, (Text)Text.translatable("advancements.story.enchant_item.title"), (Text)Text.translatable("advancements.story.enchant_item.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 164 */       .criterion("enchanted_item", EnchantedItemCriterion.Conditions.any())
/* 165 */       .build(exporter, "story/enchant_item");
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
/* 179 */     AdvancementEntry advancementEntry9 = Advancement.Builder.create().parent(advancementEntry7).display((ItemConvertible)Blocks.OBSIDIAN, (Text)Text.translatable("advancements.story.form_obsidian.title"), (Text)Text.translatable("advancements.story.form_obsidian.description"), null, AdvancementFrame.TASK, true, true, false).criterion("obsidian", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Blocks.OBSIDIAN })).build(exporter, "story/form_obsidian");
/* 180 */     Advancement.Builder.create()
/* 181 */       .parent(advancementEntry8)
/*     */ 
/*     */       
/* 184 */       .display((ItemConvertible)Items.SHIELD, (Text)Text.translatable("advancements.story.deflect_arrow.title"), (Text)Text.translatable("advancements.story.deflect_arrow.description"), null, AdvancementFrame.TASK, true, true, false)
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
/* 195 */       .criterion("deflected_projectile", EntityHurtPlayerCriterion.Conditions.create(DamagePredicate.Builder.create().type(DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.IS_PROJECTILE))).blocked(Boolean.valueOf(true))))
/*     */ 
/*     */       
/* 198 */       .build(exporter, "story/deflect_arrow");
/* 199 */     Advancement.Builder.create()
/* 200 */       .parent(advancementEntry6)
/*     */ 
/*     */       
/* 203 */       .display((ItemConvertible)Items.DIAMOND_CHESTPLATE, (Text)Text.translatable("advancements.story.shiny_gear.title"), (Text)Text.translatable("advancements.story.shiny_gear.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 211 */       .criteriaMerger(AdvancementRequirements.CriterionMerger.OR)
/* 212 */       .criterion("diamond_helmet", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.DIAMOND_HELMET
/* 213 */           })).criterion("diamond_chestplate", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.DIAMOND_CHESTPLATE
/* 214 */           })).criterion("diamond_leggings", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.DIAMOND_LEGGINGS
/* 215 */           })).criterion("diamond_boots", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.DIAMOND_BOOTS
/* 216 */           })).build(exporter, "story/shiny_gear");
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
/* 230 */     AdvancementEntry advancementEntry10 = Advancement.Builder.create().parent(advancementEntry9).display((ItemConvertible)Items.FLINT_AND_STEEL, (Text)Text.translatable("advancements.story.enter_the_nether.title"), (Text)Text.translatable("advancements.story.enter_the_nether.description"), null, AdvancementFrame.TASK, true, true, false).criterion("entered_nether", ChangedDimensionCriterion.Conditions.to(World.NETHER)).build(exporter, "story/enter_the_nether");
/* 231 */     Advancement.Builder.create()
/* 232 */       .parent(advancementEntry10)
/*     */ 
/*     */       
/* 235 */       .display((ItemConvertible)Items.GOLDEN_APPLE, (Text)Text.translatable("advancements.story.cure_zombie_villager.title"), (Text)Text.translatable("advancements.story.cure_zombie_villager.description"), null, AdvancementFrame.GOAL, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 243 */       .criterion("cured_zombie", CuredZombieVillagerCriterion.Conditions.any())
/* 244 */       .build(exporter, "story/cure_zombie_villager");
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
/* 263 */     AdvancementEntry advancementEntry11 = Advancement.Builder.create().parent(advancementEntry10).display((ItemConvertible)Items.ENDER_EYE, (Text)Text.translatable("advancements.story.follow_ender_eye.title"), (Text)Text.translatable("advancements.story.follow_ender_eye.description"), null, AdvancementFrame.TASK, true, true, false).criterion("in_stronghold", TickCriterion.Conditions.createLocation(LocationPredicate.Builder.createStructure((RegistryEntry)registries.getOrThrow(RegistryKeys.STRUCTURE).getOrThrow(StructureKeys.STRONGHOLD)))).build(exporter, "story/follow_ender_eye");
/* 264 */     Advancement.Builder.create()
/* 265 */       .parent(advancementEntry11)
/*     */ 
/*     */       
/* 268 */       .display((ItemConvertible)Blocks.END_STONE, (Text)Text.translatable("advancements.story.enter_the_end.title"), (Text)Text.translatable("advancements.story.enter_the_end.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 276 */       .criterion("entered_end", ChangedDimensionCriterion.Conditions.to(World.END))
/* 277 */       .build(exporter, "story/enter_the_end");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\advancement\vanilla\VanillaStoryTabAdvancementGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */