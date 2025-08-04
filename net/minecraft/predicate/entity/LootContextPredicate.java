/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class LootContextPredicate {
/*    */   public static final Codec<LootContextPredicate> CODEC;
/*    */   private final List<LootCondition> conditions;
/*    */   private final Predicate<LootContext> combinedCondition;
/*    */   
/*    */   static {
/* 19 */     CODEC = LootCondition.CODEC.listOf().xmap(LootContextPredicate::new, lootContextPredicate -> lootContextPredicate.conditions);
/*    */   }
/*    */ 
/*    */   
/*    */   LootContextPredicate(List<LootCondition> conditions) {
/* 24 */     this.conditions = conditions;
/* 25 */     this.combinedCondition = Util.allOf(conditions);
/*    */   }
/*    */   
/*    */   public static LootContextPredicate create(LootCondition... conditions) {
/* 29 */     return new LootContextPredicate(List.of(conditions));
/*    */   }
/*    */   
/*    */   public boolean test(LootContext context) {
/* 33 */     return this.combinedCondition.test(context);
/*    */   }
/*    */   
/*    */   public void validateConditions(LootTableReporter reporter) {
/* 37 */     for (int i = 0; i < this.conditions.size(); i++) {
/* 38 */       LootCondition lootCondition = this.conditions.get(i);
/* 39 */       lootCondition.validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.ListElementContext(i)));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\LootContextPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */