/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.passive.AnimalEntity;
/*    */ import net.minecraft.entity.passive.PassiveEntity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class BredAnimalsCriterion extends AbstractCriterion<BredAnimalsCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 19 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, AnimalEntity parent, AnimalEntity partner, @Nullable PassiveEntity child) {
/* 23 */     LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, (Entity)parent);
/* 24 */     LootContext lootContext2 = EntityPredicate.createAdvancementEntityLootContext(player, (Entity)partner);
/* 25 */     LootContext lootContext3 = (child != null) ? EntityPredicate.createAdvancementEntityLootContext(player, (Entity)child) : null;
/* 26 */     trigger(player, conditions -> conditions.matches(lootContext, lootContext2, lootContext3));
/*    */   }
/*    */   
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<LootContextPredicate> parent;
/*    */     
/*    */     static {
/* 33 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("parent").forGetter(Conditions::parent), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("partner").forGetter(Conditions::partner), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("child").forGetter(Conditions::child)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<LootContextPredicate> partner;
/*    */     
/*    */     private final Optional<LootContextPredicate> child;
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> any() {
/* 43 */       return Criteria.BRED_ANIMALS.create(new Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(EntityPredicate.Builder child) {
/* 47 */       return Criteria.BRED_ANIMALS.create(new Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(child))));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(Optional<EntityPredicate> parent, Optional<EntityPredicate> partner, Optional<EntityPredicate> child) {
/* 58 */       return Criteria.BRED_ANIMALS.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(parent), EntityPredicate.contextPredicateFromEntityPredicate(partner), EntityPredicate.contextPredicateFromEntityPredicate(child)));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public boolean matches(LootContext parentContext, LootContext partnerContext, @Nullable LootContext childContext) {
/* 70 */       if (this.child.isPresent() && (childContext == null || !((LootContextPredicate)this.child.get()).test(childContext)))
/*    */       {
/*    */         
/* 73 */         return false; } 
/*    */       return ((parentMatches(this.parent, parentContext) && parentMatches(this.partner, partnerContext)) || (parentMatches(this.parent, partnerContext) && parentMatches(this.partner, parentContext)));
/*    */     }
/*    */     private static boolean parentMatches(Optional<LootContextPredicate> parent, LootContext parentContext) {
/* 77 */       return (parent.isEmpty() || ((LootContextPredicate)parent.get()).test(parentContext));
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 82 */       super.validate(validator);
/* 83 */       validator.validateEntityPredicate(this.parent, "parent");
/* 84 */       validator.validateEntityPredicate(this.partner, "partner");
/* 85 */       validator.validateEntityPredicate(this.child, "child");
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<LootContextPredicate> parentPredicate, Optional<LootContextPredicate> partnerPredicate, Optional<LootContextPredicate> childPredicate) {
/*    */       this.player = playerPredicate;
/*    */       this.parent = parentPredicate;
/*    */       this.partner = partnerPredicate;
/*    */       this.child = childPredicate;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/BredAnimalsCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/BredAnimalsCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/BredAnimalsCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/BredAnimalsCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/BredAnimalsCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/BredAnimalsCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> parent() {
/*    */       return this.parent;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> partner() {
/*    */       return this.partner;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> child() {
/*    */       return this.child;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\BredAnimalsCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */