/*    */ package net.minecraft.loot.entry;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.function.LootFunction;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public class LootTableEntry extends LeafEntry {
/* 22 */   public static final ErrorReporter.Context INLINE_CONTEXT = new ErrorReporter.Context()
/*    */     {
/*    */ 
/*    */ 
/*    */       
/*    */       public String getName()
/*    */       {
/* 29 */         return "->{inline}";
/*    */       }
/*    */     };
/*    */   public static final MapCodec<LootTableEntry> CODEC; private final Either<RegistryKey<LootTable>, LootTable> value;
/*    */   
/*    */   private LootTableEntry(Either<RegistryKey<LootTable>, LootTable> value, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) {
/* 35 */     super(weight, quality, conditions, functions);
/* 36 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntryType getType() {
/* 41 */     return LootPoolEntryTypes.LOOT_TABLE;
/*    */   } static {
/*    */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.either(LootTable.TABLE_KEY, LootTable.CODEC).fieldOf("value").forGetter(())).and(addLeafFields(instance)).apply((Applicative)instance, LootTableEntry::new));
/*    */   }
/*    */   public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) {
/* 46 */     ((LootTable)this.value.map(key -> (LootTable)lootContext.getLookup().getOptionalEntry(key).map(RegistryEntry::value).orElse(LootTable.EMPTY), table -> table))
/*    */       
/* 48 */       .generateUnprocessedLoot(context, lootConsumer);
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 53 */     Optional<RegistryKey<LootTable>> optional = this.value.left();
/* 54 */     if (optional.isPresent()) {
/* 55 */       RegistryKey<LootTable> registryKey = optional.get();
/* 56 */       if (!reporter.canUseReferences()) {
/* 57 */         reporter.report((ErrorReporter.Error)new LootTableReporter.ReferenceNotAllowedError(registryKey));
/*    */         
/*    */         return;
/*    */       } 
/* 61 */       if (reporter.isInStack(registryKey)) {
/* 62 */         reporter.report((ErrorReporter.Error)new LootTableReporter.RecursionError(registryKey));
/*    */         
/*    */         return;
/*    */       } 
/*    */     } 
/* 67 */     super.validate(reporter);
/* 68 */     this.value
/* 69 */       .ifLeft(key -> lootTableReporter.getDataLookup().getOptionalEntry(key).ifPresentOrElse((), ()))
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 77 */       .ifRight(table -> table.validate(lootTableReporter.makeChild(INLINE_CONTEXT)));
/*    */   }
/*    */   
/*    */   public static LeafEntry.Builder<?> builder(RegistryKey<LootTable> key) {
/* 81 */     return builder((weight, quality, conditions, functions) -> new LootTableEntry(Either.left(registryKey), weight, quality, conditions, functions));
/*    */   }
/*    */   
/*    */   public static LeafEntry.Builder<?> builder(LootTable table) {
/* 85 */     return builder((weight, quality, conditions, functions) -> new LootTableEntry(Either.right(lootTable), weight, quality, conditions, functions));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\LootTableEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */