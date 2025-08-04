/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class ReferenceLootFunction extends ConditionalLootFunction {
/* 20 */   private static final Logger LOGGER = LogUtils.getLogger(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)RegistryKey.createCodec(RegistryKeys.ITEM_MODIFIER).fieldOf("name").forGetter(())).apply((Applicative)instance, ReferenceLootFunction::new)); }
/*    */ 
/*    */   
/*    */   public static final MapCodec<ReferenceLootFunction> CODEC;
/*    */   private final RegistryKey<LootFunction> name;
/*    */   
/*    */   private ReferenceLootFunction(List<LootCondition> conditions, RegistryKey<LootFunction> name) {
/* 27 */     super(conditions);
/* 28 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<ReferenceLootFunction> getType() {
/* 33 */     return LootFunctionTypes.REFERENCE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 38 */     if (!reporter.canUseReferences()) {
/* 39 */       reporter.report((ErrorReporter.Error)new LootTableReporter.ReferenceNotAllowedError(this.name)); return;
/* 40 */     }  if (reporter.isInStack(this.name)) {
/* 41 */       reporter.report((ErrorReporter.Error)new LootTableReporter.RecursionError(this.name)); return;
/*    */     } 
/* 43 */     super.validate(reporter);
/* 44 */     reporter.getDataLookup().getOptionalEntry(this.name).ifPresentOrElse(reference -> ((LootFunction)reference.value()).validate(lootTableReporter.makeChild((ErrorReporter.Context)new ErrorReporter.ReferenceLootTableContext(this.name), this.name)), () -> lootTableReporter.report((ErrorReporter.Error)new LootTableReporter.MissingElementError(this.name)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected ItemStack process(ItemStack stack, LootContext context) {
/* 55 */     LootFunction lootFunction = context.getLookup().getOptionalEntry(this.name).map(RegistryEntry::value).orElse(null);
/* 56 */     if (lootFunction == null) {
/* 57 */       LOGGER.warn("Unknown function: {}", this.name.getValue());
/* 58 */       return stack;
/*    */     } 
/* 60 */     LootContext.Entry<?> entry = LootContext.itemModifier(lootFunction);
/* 61 */     if (context.markActive(entry))
/*    */ 
/*    */       
/*    */       try { 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 69 */         return lootFunction.apply(stack, context); }
/*    */       finally { context.markInactive(entry); }
/* 71 */         LOGGER.warn("Detected infinite loop in loot tables");
/* 72 */     return stack;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(RegistryKey<LootFunction> name) {
/* 78 */     return builder(conditions -> new ReferenceLootFunction(conditions, registryKey));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ReferenceLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */