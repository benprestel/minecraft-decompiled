/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.DamagePredicate;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class PlayerHurtEntityCriterion extends AbstractCriterion<PlayerHurtEntityCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 19 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, Entity entity, DamageSource damage, float dealt, float taken, boolean blocked) {
/* 23 */     LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, entity);
/* 24 */     trigger(player, conditions -> conditions.matches(serverPlayerEntity, lootContext, damageSource, f, g, bl));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<DamagePredicate> damage;
/*    */     
/*    */     static {
/* 30 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)DamagePredicate.CODEC.optionalFieldOf("damage").forGetter(Conditions::damage), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("entity").forGetter(Conditions::entity)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<LootContextPredicate> entity;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create() {
/* 39 */       return Criteria.PLAYER_HURT_ENTITY.create(new Conditions(Optional.empty(), Optional.empty(), Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createDamage(Optional<DamagePredicate> damage) {
/* 43 */       return Criteria.PLAYER_HURT_ENTITY.create(new Conditions(Optional.empty(), damage, Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(DamagePredicate.Builder damage) {
/* 47 */       return Criteria.PLAYER_HURT_ENTITY.create(new Conditions(Optional.empty(), Optional.of(damage.build()), Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createEntity(Optional<EntityPredicate> entity) {
/* 51 */       return Criteria.PLAYER_HURT_ENTITY.create(new Conditions(Optional.empty(), Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(entity)));
/*    */     }
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(Optional<DamagePredicate> damage, Optional<EntityPredicate> entity) {
/* 56 */       return Criteria.PLAYER_HURT_ENTITY.create(new Conditions(Optional.empty(), damage, EntityPredicate.contextPredicateFromEntityPredicate(entity)));
/*    */     }
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(DamagePredicate.Builder damage, Optional<EntityPredicate> entity) {
/* 61 */       return Criteria.PLAYER_HURT_ENTITY.create(new Conditions(Optional.empty(), Optional.of(damage.build()), EntityPredicate.contextPredicateFromEntityPredicate(entity)));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public boolean matches(ServerPlayerEntity player, LootContext entity, DamageSource damageSource, float dealt, float taken, boolean blocked) {
/* 68 */       if (this.damage.isPresent() && !((DamagePredicate)this.damage.get()).test(player, damageSource, dealt, taken, blocked))
/* 69 */         return false; 
/* 70 */       return !(this.entity.isPresent() && !((LootContextPredicate)this.entity.get()).test(entity));
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 75 */       super.validate(validator);
/* 76 */       validator.validateEntityPredicate(this.entity, "entity");
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<DamagePredicate> damage, Optional<LootContextPredicate> entity) {
/*    */       this.player = playerPredicate;
/*    */       this.damage = damage;
/*    */       this.entity = entity;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/PlayerHurtEntityCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/PlayerHurtEntityCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/PlayerHurtEntityCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/PlayerHurtEntityCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/PlayerHurtEntityCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/PlayerHurtEntityCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<DamagePredicate> damage() {
/*    */       return this.damage;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> entity() {
/*    */       return this.entity;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\PlayerHurtEntityCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */