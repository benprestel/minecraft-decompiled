/*    */ package net.minecraft.advancement;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.advancement.criterion.Criteria;
/*    */ import net.minecraft.advancement.criterion.Criterion;
/*    */ import net.minecraft.advancement.criterion.CriterionConditions;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class AdvancementCriterion<T extends CriterionConditions>
/*    */   extends Record
/*    */ {
/*    */   private final Criterion<T> trigger;
/*    */   private final T conditions;
/*    */   
/*    */   private static <T extends CriterionConditions> Codec<AdvancementCriterion<T>> getCodec(Criterion<T> criterion) {
/* 17 */     return criterion.getConditionsCodec().xmap(conditions -> new AdvancementCriterion<>(criterion, conditions), AdvancementCriterion::conditions);
/*    */   }
/*    */   
/*    */   private static final MapCodec<AdvancementCriterion<?>> MAP_CODEC = Codecs.parameters("trigger", "conditions", Criteria.CODEC, AdvancementCriterion::trigger, AdvancementCriterion::getCodec);
/*    */   public static final Codec<AdvancementCriterion<?>> CODEC = MAP_CODEC.codec();
/*    */   
/*    */   public AdvancementCriterion(Criterion<T> criterion, T criterionConditions) {
/*    */     this.trigger = criterion;
/*    */     this.conditions = criterionConditions;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/AdvancementCriterion;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/advancement/AdvancementCriterion;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/advancement/AdvancementCriterion<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/AdvancementCriterion;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/advancement/AdvancementCriterion;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/advancement/AdvancementCriterion<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/AdvancementCriterion;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/advancement/AdvancementCriterion;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/advancement/AdvancementCriterion<TT;>;
/*    */   }
/*    */   
/*    */   public Criterion<T> trigger() {
/*    */     return this.trigger;
/*    */   }
/*    */   
/*    */   public T conditions() {
/*    */     return this.conditions;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */