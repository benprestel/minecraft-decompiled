/*    */ package net.minecraft.advancement.criterion;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Conditions
/*    */   extends Record
/*    */   implements AbstractCriterion.Conditions
/*    */ {
/*    */   private final Optional<LootContextPredicate> player;
/*    */   private final NumberRange.DoubleRange distance;
/*    */   public static final Codec<Conditions> CODEC;
/*    */   
/*    */   static {
/* 27 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("distance", NumberRange.DoubleRange.ANY).forGetter(Conditions::distance)).apply((Applicative)instance, Conditions::new));
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange distance() {
/*    */     return this.distance;
/*    */   }
/*    */   
/*    */   public boolean matches(double distance) {
/* 35 */     return this.distance.testSqrt(distance);
/*    */   }
/*    */   
/*    */   public Optional<LootContextPredicate> player() {
/*    */     return this.player;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/UsedEnderEyeCriterion$Conditions;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/advancement/criterion/UsedEnderEyeCriterion$Conditions;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/UsedEnderEyeCriterion$Conditions;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/advancement/criterion/UsedEnderEyeCriterion$Conditions;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/UsedEnderEyeCriterion$Conditions;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/advancement/criterion/UsedEnderEyeCriterion$Conditions;
/*    */   }
/*    */   
/*    */   public Conditions(Optional<LootContextPredicate> playerPredicate, NumberRange.DoubleRange distance) {
/*    */     this.player = playerPredicate;
/*    */     this.distance = distance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\UsedEnderEyeCriterion$Conditions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */