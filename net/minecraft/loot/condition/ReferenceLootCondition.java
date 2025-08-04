/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public final class ReferenceLootCondition extends Record implements LootCondition {
/*    */   private final RegistryKey<LootCondition> id;
/* 17 */   private static final Logger LOGGER = LogUtils.getLogger(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.PREDICATE).fieldOf("name").forGetter(ReferenceLootCondition::id)).apply((Applicative)instance, ReferenceLootCondition::new)); }
/*    */ 
/*    */   
/*    */   public static final MapCodec<ReferenceLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 23 */     return LootConditionTypes.REFERENCE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 28 */     if (!reporter.canUseReferences()) {
/* 29 */       reporter.report((ErrorReporter.Error)new LootTableReporter.ReferenceNotAllowedError(this.id)); return;
/* 30 */     }  if (reporter.isInStack(this.id)) {
/* 31 */       reporter.report((ErrorReporter.Error)new LootTableReporter.RecursionError(this.id)); return;
/*    */     } 
/* 33 */     super.validate(reporter);
/* 34 */     reporter.getDataLookup().getOptionalEntry(this.id).ifPresentOrElse(entry -> ((LootCondition)entry.value()).validate(lootTableReporter.makeChild((ErrorReporter.Context)new ErrorReporter.ReferenceLootTableContext(this.id), this.id)), () -> lootTableReporter.report((ErrorReporter.Error)new LootTableReporter.MissingElementError(this.id)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 44 */     LootCondition lootCondition = lootContext.getLookup().getOptionalEntry(this.id).map(RegistryEntry.Reference::value).orElse(null);
/* 45 */     if (lootCondition == null) {
/* 46 */       LOGGER.warn("Tried using unknown condition table called {}", this.id.getValue());
/* 47 */       return false;
/*    */     } 
/* 49 */     LootContext.Entry<?> entry = LootContext.predicate(lootCondition);
/* 50 */     if (lootContext.markActive(entry))
/*    */ 
/*    */       
/*    */       try { 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 58 */         return lootCondition.test(lootContext); }
/*    */       finally { lootContext.markInactive(entry); }
/* 60 */         LOGGER.warn("Detected infinite loop in loot tables");
/* 61 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static LootCondition.Builder builder(RegistryKey<LootCondition> key) {
/* 67 */     return () -> new ReferenceLootCondition(registryKey);
/*    */   }
/*    */   
/*    */   public ReferenceLootCondition(RegistryKey<LootCondition> registryKey) {
/*    */     this.id = registryKey;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/ReferenceLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/ReferenceLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/ReferenceLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/ReferenceLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/ReferenceLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/ReferenceLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryKey<LootCondition> id() {
/*    */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\ReferenceLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */