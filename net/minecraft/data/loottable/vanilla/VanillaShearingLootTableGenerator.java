/*    */ package net.minecraft.data.loottable.vanilla;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.data.loottable.LootTableData;
/*    */ import net.minecraft.entity.passive.MooshroomEntity;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.loot.LootPool;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.loot.LootTables;
/*    */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.entry.ItemEntry;
/*    */ import net.minecraft.loot.entry.LootPoolEntry;
/*    */ import net.minecraft.loot.entry.LootTableEntry;
/*    */ import net.minecraft.loot.function.LootFunction;
/*    */ import net.minecraft.loot.function.SetCountLootFunction;
/*    */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*    */ import net.minecraft.predicate.component.ComponentMapPredicate;
/*    */ import net.minecraft.predicate.component.ComponentsPredicate;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.util.DyeColor;
/*    */ 
/*    */ public final class VanillaShearingLootTableGenerator extends Record implements LootTableGenerator {
/*    */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/* 30 */     lootTableBiConsumer.accept(LootTables.BOGGED_SHEARING, LootTable.builder()
/*    */ 
/*    */         
/* 33 */         .pool(LootPool.builder()
/*    */           
/* 35 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))
/* 36 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BROWN_MUSHROOM).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 37 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RED_MUSHROOM).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))));
/*    */ 
/*    */     
/* 40 */     LootTableData.WOOL_FROM_DYE_COLOR.forEach((color, wool) -> biConsumer.accept((RegistryKey)LootTables.SHEEP_SHEARING_FROM_DYE_COLOR.get(color), LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F)).with((LootPoolEntry.Builder)ItemEntry.builder(wool)))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 47 */     lootTableBiConsumer.accept(LootTables.SHEEP_SHEARING, LootTable.builder()
/* 48 */         .pool(EntityLootTableGenerator.createForSheep(LootTables.SHEEP_SHEARING_FROM_DYE_COLOR)));
/*    */     
/* 50 */     lootTableBiConsumer.accept(LootTables.MOOSHROOM_SHEARING, LootTable.builder()
/*    */ 
/*    */         
/* 53 */         .pool(LootPool.builder()
/*    */ 
/*    */           
/* 56 */           .with((LootPoolEntry.Builder)AlternativeEntry.builder(new LootPoolEntry.Builder[] {
/* 57 */                 LootTableEntry.builder(LootTables.MOOSHROOM_RED_SHEARING)
/*    */ 
/*    */ 
/*    */                 
/* 61 */                 .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.MOOSHROOM_VARIANT, MooshroomEntity.Variant.RED)).build()))), 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */                 
/* 67 */                 LootTableEntry.builder(LootTables.MOOSHROOM_BROWN_SHEARING)
/*    */ 
/*    */ 
/*    */                 
/* 71 */                 .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.MOOSHROOM_VARIANT, MooshroomEntity.Variant.BROWN)).build())))
/*    */               }))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 81 */     lootTableBiConsumer.accept(LootTables.MOOSHROOM_RED_SHEARING, LootTable.builder()
/*    */         
/* 83 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(5.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RED_MUSHROOM))));
/*    */     
/* 85 */     lootTableBiConsumer.accept(LootTables.MOOSHROOM_BROWN_SHEARING, LootTable.builder()
/*    */         
/* 87 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(5.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BROWN_MUSHROOM))));
/*    */     
/* 89 */     lootTableBiConsumer.accept(LootTables.SNOW_GOLEM_SHEARING, LootTable.builder()
/*    */         
/* 91 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARVED_PUMPKIN))));
/*    */   }
/*    */   
/*    */   private final RegistryWrapper.WrapperLookup registries;
/*    */   
/*    */   public VanillaShearingLootTableGenerator(RegistryWrapper.WrapperLookup wrapperLookup) {
/*    */     this.registries = wrapperLookup;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/vanilla/VanillaShearingLootTableGenerator;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaShearingLootTableGenerator;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/vanilla/VanillaShearingLootTableGenerator;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaShearingLootTableGenerator;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/vanilla/VanillaShearingLootTableGenerator;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaShearingLootTableGenerator;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryWrapper.WrapperLookup registries() {
/*    */     return this.registries;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaShearingLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */