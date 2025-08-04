/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.context.LootContextTypes;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.util.context.ContextType;
/*    */ 
/*    */ public class LootContextPredicateValidator {
/*    */   private final ErrorReporter errorReporter;
/*    */   private final RegistryEntryLookup.RegistryLookup conditionsLookup;
/*    */   
/*    */   public LootContextPredicateValidator(ErrorReporter errorReporter, RegistryEntryLookup.RegistryLookup conditionsLookup) {
/* 16 */     this.errorReporter = errorReporter;
/* 17 */     this.conditionsLookup = conditionsLookup;
/*    */   }
/*    */   
/*    */   public void validateEntityPredicate(Optional<LootContextPredicate> predicate, String path) {
/* 21 */     predicate.ifPresent(p -> validateEntityPredicate(p, string));
/*    */   }
/*    */   
/*    */   public void validateEntityPredicates(List<LootContextPredicate> predicates, String path) {
/* 25 */     validate(predicates, LootContextTypes.ADVANCEMENT_ENTITY, path);
/*    */   }
/*    */   
/*    */   public void validateEntityPredicate(LootContextPredicate predicate, String path) {
/* 29 */     validate(predicate, LootContextTypes.ADVANCEMENT_ENTITY, path);
/*    */   }
/*    */   
/*    */   public void validate(LootContextPredicate predicate, ContextType type, String path) {
/* 33 */     predicate.validateConditions(new LootTableReporter(this.errorReporter.makeChild((ErrorReporter.Context)new ErrorReporter.MapElementContext(path)), type, this.conditionsLookup));
/*    */   }
/*    */   
/*    */   public void validate(List<LootContextPredicate> predicates, ContextType type, String path) {
/* 37 */     for (int i = 0; i < predicates.size(); i++) {
/* 38 */       LootContextPredicate lootContextPredicate = predicates.get(i);
/* 39 */       lootContextPredicate.validateConditions(new LootTableReporter(this.errorReporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext(path, i)), type, this.conditionsLookup));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\LootContextPredicateValidator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */