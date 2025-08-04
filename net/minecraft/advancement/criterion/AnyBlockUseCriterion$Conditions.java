/*    */ package net.minecraft.advancement.criterion;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextTypes;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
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
/*    */   private final Optional<LootContextPredicate> location;
/*    */   public static final Codec<Conditions> CODEC;
/*    */   
/*    */   static {
/* 40 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)LootContextPredicate.CODEC.optionalFieldOf("location").forGetter(Conditions::location)).apply((Applicative)instance, Conditions::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(LootContext location) {
/* 48 */     return (this.location.isEmpty() || ((LootContextPredicate)this.location.get()).test(location));
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate(LootContextPredicateValidator validator) {
/* 53 */     super.validate(validator);
/* 54 */     this.location.ifPresent(location -> lootContextPredicateValidator.validate(location, LootContextTypes.ADVANCEMENT_LOCATION, "location"));
/*    */   }
/*    */   
/*    */   public Conditions(Optional<LootContextPredicate> optional, Optional<LootContextPredicate> optional2) {
/*    */     this.player = optional;
/*    */     this.location = optional2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/AnyBlockUseCriterion$Conditions;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/advancement/criterion/AnyBlockUseCriterion$Conditions;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/AnyBlockUseCriterion$Conditions;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/advancement/criterion/AnyBlockUseCriterion$Conditions;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/AnyBlockUseCriterion$Conditions;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/advancement/criterion/AnyBlockUseCriterion$Conditions;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<LootContextPredicate> player() {
/*    */     return this.player;
/*    */   }
/*    */   
/*    */   public Optional<LootContextPredicate> location() {
/*    */     return this.location;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\AnyBlockUseCriterion$Conditions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */