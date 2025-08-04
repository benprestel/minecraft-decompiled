/*     */ package net.minecraft.data.advancement.vanilla;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.AdvancementFrame;
/*     */ import net.minecraft.advancement.AdvancementRewards;
/*     */ import net.minecraft.advancement.criterion.ChangedDimensionCriterion;
/*     */ import net.minecraft.advancement.criterion.EnterBlockCriterion;
/*     */ import net.minecraft.advancement.criterion.InventoryChangedCriterion;
/*     */ import net.minecraft.advancement.criterion.LevitationCriterion;
/*     */ import net.minecraft.advancement.criterion.OnKilledCriterion;
/*     */ import net.minecraft.advancement.criterion.SummonedEntityCriterion;
/*     */ import net.minecraft.advancement.criterion.TickCriterion;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.data.advancement.AdvancementTabGenerator;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.entity.DistancePredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.LocationPredicate;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.gen.structure.StructureKeys;
/*     */ 
/*     */ public class VanillaEndTabAdvancementGenerator implements AdvancementTabGenerator {
/*     */   public void accept(RegistryWrapper.WrapperLookup registries, Consumer<AdvancementEntry> exporter) {
/*  34 */     RegistryWrapper.Impl impl = registries.getOrThrow(RegistryKeys.ENTITY_TYPE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     AdvancementEntry advancementEntry = Advancement.Builder.create().display((ItemConvertible)Blocks.END_STONE, (Text)Text.translatable("advancements.end.root.title"), (Text)Text.translatable("advancements.end.root.description"), Identifier.ofVanilla("gui/advancements/backgrounds/end"), AdvancementFrame.TASK, false, false, false).criterion("entered_end", ChangedDimensionCriterion.Conditions.to(World.END)).build(exporter, "end/root");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  63 */     AdvancementEntry advancementEntry2 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Blocks.DRAGON_HEAD, (Text)Text.translatable("advancements.end.kill_dragon.title"), (Text)Text.translatable("advancements.end.kill_dragon.description"), null, AdvancementFrame.TASK, true, true, false).criterion("killed_dragon", OnKilledCriterion.Conditions.createPlayerKilledEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl, EntityType.ENDER_DRAGON))).build(exporter, "end/kill_dragon");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  77 */     AdvancementEntry advancementEntry3 = Advancement.Builder.create().parent(advancementEntry2).display((ItemConvertible)Items.ENDER_PEARL, (Text)Text.translatable("advancements.end.enter_end_gateway.title"), (Text)Text.translatable("advancements.end.enter_end_gateway.description"), null, AdvancementFrame.TASK, true, true, false).criterion("entered_end_gateway", EnterBlockCriterion.Conditions.block(Blocks.END_GATEWAY)).build(exporter, "end/enter_end_gateway");
/*  78 */     Advancement.Builder.create()
/*  79 */       .parent(advancementEntry2)
/*     */ 
/*     */       
/*  82 */       .display((ItemConvertible)Items.END_CRYSTAL, (Text)Text.translatable("advancements.end.respawn_dragon.title"), (Text)Text.translatable("advancements.end.respawn_dragon.description"), null, AdvancementFrame.GOAL, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  90 */       .criterion("summoned_dragon", SummonedEntityCriterion.Conditions.create(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl, EntityType.ENDER_DRAGON)))
/*  91 */       .build(exporter, "end/respawn_dragon");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     AdvancementEntry advancementEntry4 = Advancement.Builder.create().parent(advancementEntry3).display((ItemConvertible)Blocks.PURPUR_BLOCK, (Text)Text.translatable("advancements.end.find_end_city.title"), (Text)Text.translatable("advancements.end.find_end_city.description"), null, AdvancementFrame.TASK, true, true, false).criterion("in_city", TickCriterion.Conditions.createLocation(LocationPredicate.Builder.createStructure((RegistryEntry)registries.getOrThrow(RegistryKeys.STRUCTURE).getOrThrow(StructureKeys.END_CITY)))).build(exporter, "end/find_end_city");
/* 111 */     Advancement.Builder.create()
/* 112 */       .parent(advancementEntry2)
/*     */ 
/*     */       
/* 115 */       .display((ItemConvertible)Items.DRAGON_BREATH, (Text)Text.translatable("advancements.end.dragon_breath.title"), (Text)Text.translatable("advancements.end.dragon_breath.description"), null, AdvancementFrame.GOAL, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 123 */       .criterion("dragon_breath", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.DRAGON_BREATH
/* 124 */           })).build(exporter, "end/dragon_breath");
/* 125 */     Advancement.Builder.create()
/* 126 */       .parent(advancementEntry4)
/*     */ 
/*     */       
/* 129 */       .display((ItemConvertible)Items.SHULKER_SHELL, (Text)Text.translatable("advancements.end.levitate.title"), (Text)Text.translatable("advancements.end.levitate.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 137 */       .rewards(AdvancementRewards.Builder.experience(50))
/* 138 */       .criterion("levitated", LevitationCriterion.Conditions.create(DistancePredicate.y(NumberRange.DoubleRange.atLeast(50.0D))))
/* 139 */       .build(exporter, "end/levitate");
/* 140 */     Advancement.Builder.create()
/* 141 */       .parent(advancementEntry4)
/*     */ 
/*     */       
/* 144 */       .display((ItemConvertible)Items.ELYTRA, (Text)Text.translatable("advancements.end.elytra.title"), (Text)Text.translatable("advancements.end.elytra.description"), null, AdvancementFrame.GOAL, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 152 */       .criterion("elytra", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.ELYTRA
/* 153 */           })).build(exporter, "end/elytra");
/* 154 */     Advancement.Builder.create()
/* 155 */       .parent(advancementEntry2)
/*     */ 
/*     */       
/* 158 */       .display((ItemConvertible)Blocks.DRAGON_EGG, (Text)Text.translatable("advancements.end.dragon_egg.title"), (Text)Text.translatable("advancements.end.dragon_egg.description"), null, AdvancementFrame.GOAL, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 166 */       .criterion("dragon_egg", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Blocks.DRAGON_EGG
/* 167 */           })).build(exporter, "end/dragon_egg");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\advancement\vanilla\VanillaEndTabAdvancementGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */