/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public class SetLootTableLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)LootTable.TABLE_KEY.fieldOf("name").forGetter(()), (App)Codec.LONG.optionalFieldOf("seed", Long.valueOf(0L)).forGetter(()), (App)Registries.BLOCK_ENTITY_TYPE.getEntryCodec().fieldOf("type").forGetter(()))).apply((Applicative)instance, SetLootTableLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetLootTableLootFunction> CODEC;
/*    */ 
/*    */   
/*    */   private final RegistryKey<LootTable> lootTable;
/*    */ 
/*    */   
/*    */   private final long seed;
/*    */   
/*    */   private final RegistryEntry<BlockEntityType<?>> type;
/*    */ 
/*    */   
/*    */   private SetLootTableLootFunction(List<LootCondition> conditions, RegistryKey<LootTable> lootTable, long seed, RegistryEntry<BlockEntityType<?>> blockEntityType) {
/* 38 */     super(conditions);
/* 39 */     this.lootTable = lootTable;
/* 40 */     this.seed = seed;
/* 41 */     this.type = blockEntityType;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetLootTableLootFunction> getType() {
/* 46 */     return LootFunctionTypes.SET_LOOT_TABLE;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 51 */     if (stack.isEmpty()) {
/* 52 */       return stack;
/*    */     }
/* 54 */     stack.set(DataComponentTypes.CONTAINER_LOOT, new ContainerLootComponent(this.lootTable, this.seed));
/* 55 */     return stack;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 61 */     super.validate(reporter);
/* 62 */     if (!reporter.canUseReferences()) {
/* 63 */       reporter.report((ErrorReporter.Error)new LootTableReporter.ReferenceNotAllowedError(this.lootTable)); return;
/*    */     } 
/* 65 */     if (reporter.getDataLookup().getOptionalEntry(this.lootTable).isEmpty()) {
/* 66 */       reporter.report((ErrorReporter.Error)new LootTableReporter.MissingElementError(this.lootTable));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(BlockEntityType<?> type, RegistryKey<LootTable> lootTable) {
/* 72 */     return builder(conditions -> new SetLootTableLootFunction(conditions, registryKey, 0L, (RegistryEntry<BlockEntityType<?>>)blockEntityType.getRegistryEntry()));
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(BlockEntityType<?> type, RegistryKey<LootTable> lootTable, long seed) {
/* 76 */     return builder(conditions -> new SetLootTableLootFunction(conditions, registryKey, l, (RegistryEntry<BlockEntityType<?>>)blockEntityType.getRegistryEntry()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetLootTableLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */