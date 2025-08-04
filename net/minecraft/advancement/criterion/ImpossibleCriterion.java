/*    */ package net.minecraft.advancement.criterion;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.advancement.PlayerAdvancementTracker;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ImpossibleCriterion
/*    */   implements Criterion<ImpossibleCriterion.Conditions>
/*    */ {
/*    */   public void beginTrackingCondition(PlayerAdvancementTracker manager, Criterion.ConditionsContainer<Conditions> conditions) {}
/*    */   
/*    */   public void endTrackingCondition(PlayerAdvancementTracker manager, Criterion.ConditionsContainer<Conditions> conditions) {}
/*    */   
/*    */   public void endTracking(PlayerAdvancementTracker tracker) {}
/*    */   
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 22 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public static final class Conditions extends Record implements CriterionConditions {
/*    */     public static final Codec<Conditions> CODEC = Codec.unit(new Conditions());
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {}
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/ImpossibleCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ImpossibleCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/ImpossibleCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ImpossibleCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/ImpossibleCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/ImpossibleCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\ImpossibleCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */