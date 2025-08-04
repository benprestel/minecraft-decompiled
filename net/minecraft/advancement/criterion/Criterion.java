/*    */ package net.minecraft.advancement.criterion;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.advancement.AdvancementEntry;
/*    */ import net.minecraft.advancement.PlayerAdvancementTracker;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Criterion<T extends CriterionConditions>
/*    */ {
/*    */   void beginTrackingCondition(PlayerAdvancementTracker paramPlayerAdvancementTracker, ConditionsContainer<T> paramConditionsContainer);
/*    */   
/*    */   void endTrackingCondition(PlayerAdvancementTracker paramPlayerAdvancementTracker, ConditionsContainer<T> paramConditionsContainer);
/*    */   
/*    */   default AdvancementCriterion<T> create(T conditions) {
/* 18 */     return new AdvancementCriterion(this, (CriterionConditions)conditions);
/*    */   }
/*    */   void endTracking(PlayerAdvancementTracker paramPlayerAdvancementTracker);
/*    */   Codec<T> getConditionsCodec();
/*    */   public static final class ConditionsContainer<T extends CriterionConditions> extends Record { public void grant(PlayerAdvancementTracker tracker) {
/* 23 */       tracker.grantCriterion(this.advancement, this.id);
/*    */     }
/*    */     
/*    */     private final T conditions;
/*    */     private final AdvancementEntry advancement;
/*    */     private final String id;
/*    */     
/*    */     public ConditionsContainer(T conditions, AdvancementEntry advancementEntry, String id) {
/*    */       this.conditions = conditions;
/*    */       this.advancement = advancementEntry;
/*    */       this.id = id;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer<TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer<TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object o) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer;
/*    */       //   0	8	1	o	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/Criterion$ConditionsContainer<TT;>;
/*    */     }
/*    */     
/*    */     public T conditions() {
/*    */       return this.conditions;
/*    */     }
/*    */     
/*    */     public AdvancementEntry advancement() {
/*    */       return this.advancement;
/*    */     }
/*    */     
/*    */     public String id() {
/*    */       return this.id;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\Criterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */