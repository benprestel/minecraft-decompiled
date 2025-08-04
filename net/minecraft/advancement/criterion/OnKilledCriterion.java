/*     */ package net.minecraft.advancement.criterion;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.advancement.AdvancementCriterion;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.LootContextPredicate;
/*     */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ 
/*     */ public class OnKilledCriterion extends AbstractCriterion<OnKilledCriterion.Conditions> {
/*     */   public Codec<Conditions> getConditionsCodec() {
/*  19 */     return Conditions.CODEC;
/*     */   }
/*     */   
/*     */   public void trigger(ServerPlayerEntity player, Entity entity, DamageSource killingDamage) {
/*  23 */     LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, entity);
/*  24 */     trigger(player, conditions -> conditions.test(serverPlayerEntity, lootContext, damageSource));
/*     */   }
/*     */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*     */     private final Optional<LootContextPredicate> entity;
/*     */     
/*     */     static {
/*  30 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("entity").forGetter(Conditions::entity), (App)DamageSourcePredicate.CODEC.optionalFieldOf("killing_blow").forGetter(Conditions::killingBlow)).apply((Applicative)instance, Conditions::new));
/*     */     }
/*     */ 
/*     */     
/*     */     private final Optional<DamageSourcePredicate> killingBlow;
/*     */     
/*     */     public static final Codec<Conditions> CODEC;
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createPlayerKilledEntity(Optional<EntityPredicate> entity) {
/*  39 */       return Criteria.PLAYER_KILLED_ENTITY.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(entity), Optional.empty()));
/*     */     }
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createPlayerKilledEntity(EntityPredicate.Builder killedEntityPredicateBuilder) {
/*  44 */       return Criteria.PLAYER_KILLED_ENTITY.create(new Conditions(Optional.empty(), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(killedEntityPredicateBuilder)), Optional.empty()));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createPlayerKilledEntity() {
/*  53 */       return Criteria.PLAYER_KILLED_ENTITY.create(new Conditions(Optional.empty(), Optional.empty(), Optional.empty()));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createPlayerKilledEntity(Optional<EntityPredicate> entity, Optional<DamageSourcePredicate> killingBlow) {
/*  59 */       return Criteria.PLAYER_KILLED_ENTITY.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(entity), killingBlow));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createPlayerKilledEntity(EntityPredicate.Builder killedEntityPredicateBuilder, Optional<DamageSourcePredicate> killingBlow) {
/*  66 */       return Criteria.PLAYER_KILLED_ENTITY.create(new Conditions(Optional.empty(), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(killedEntityPredicateBuilder)), killingBlow));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createPlayerKilledEntity(Optional<EntityPredicate> entity, DamageSourcePredicate.Builder damageSourcePredicateBuilder) {
/*  77 */       return Criteria.PLAYER_KILLED_ENTITY.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(entity), Optional.of(damageSourcePredicateBuilder.build())));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createPlayerKilledEntity(EntityPredicate.Builder killedEntityPredicateBuilder, DamageSourcePredicate.Builder killingBlowBuilder) {
/*  88 */       return Criteria.PLAYER_KILLED_ENTITY.create(new Conditions(Optional.empty(), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(killedEntityPredicateBuilder)), Optional.of(killingBlowBuilder.build())));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createKillMobNearSculkCatalyst() {
/*  97 */       return Criteria.KILL_MOB_NEAR_SCULK_CATALYST.create(new Conditions(Optional.empty(), Optional.empty(), Optional.empty()));
/*     */     }
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createEntityKilledPlayer(Optional<EntityPredicate> entity) {
/* 101 */       return Criteria.ENTITY_KILLED_PLAYER.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(entity), Optional.empty()));
/*     */     }
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createEntityKilledPlayer(EntityPredicate.Builder killerEntityPredicateBuilder) {
/* 106 */       return Criteria.ENTITY_KILLED_PLAYER.create(new Conditions(Optional.empty(), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(killerEntityPredicateBuilder)), Optional.empty()));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createEntityKilledPlayer() {
/* 115 */       return Criteria.ENTITY_KILLED_PLAYER.create(new Conditions(Optional.empty(), Optional.empty(), Optional.empty()));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createEntityKilledPlayer(Optional<EntityPredicate> entity, Optional<DamageSourcePredicate> killingBlow) {
/* 121 */       return Criteria.ENTITY_KILLED_PLAYER.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(entity), killingBlow));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createEntityKilledPlayer(EntityPredicate.Builder killerEntityPredicateBuilder, Optional<DamageSourcePredicate> killingBlow) {
/* 128 */       return Criteria.ENTITY_KILLED_PLAYER.create(new Conditions(Optional.empty(), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(killerEntityPredicateBuilder)), killingBlow));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createEntityKilledPlayer(Optional<EntityPredicate> entity, DamageSourcePredicate.Builder damageSourcePredicateBuilder) {
/* 139 */       return Criteria.ENTITY_KILLED_PLAYER.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(entity), Optional.of(damageSourcePredicateBuilder.build())));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createEntityKilledPlayer(EntityPredicate.Builder killerEntityPredicateBuilder, DamageSourcePredicate.Builder damageSourcePredicateBuilder) {
/* 150 */       return Criteria.ENTITY_KILLED_PLAYER.create(new Conditions(Optional.empty(), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(killerEntityPredicateBuilder)), Optional.of(damageSourcePredicateBuilder.build())));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean test(ServerPlayerEntity player, LootContext entity, DamageSource killingBlow) {
/* 161 */       if (this.killingBlow.isPresent() && !((DamageSourcePredicate)this.killingBlow.get()).test(player, killingBlow))
/* 162 */         return false; 
/* 163 */       return (this.entity.isEmpty() || ((LootContextPredicate)this.entity.get()).test(entity));
/*     */     }
/*     */ 
/*     */     
/*     */     public void validate(LootContextPredicateValidator validator) {
/* 168 */       super.validate(validator);
/* 169 */       validator.validateEntityPredicate(this.entity, "entity");
/*     */     }
/*     */     
/*     */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<LootContextPredicate> entity, Optional<DamageSourcePredicate> killingBlow) {
/*     */       this.player = playerPredicate;
/*     */       this.entity = entity;
/*     */       this.killingBlow = killingBlow;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/OnKilledCriterion$Conditions;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/OnKilledCriterion$Conditions;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/OnKilledCriterion$Conditions;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/OnKilledCriterion$Conditions;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/OnKilledCriterion$Conditions;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/OnKilledCriterion$Conditions;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Optional<LootContextPredicate> player() {
/*     */       return this.player;
/*     */     }
/*     */     
/*     */     public Optional<LootContextPredicate> entity() {
/*     */       return this.entity;
/*     */     }
/*     */     
/*     */     public Optional<DamageSourcePredicate> killingBlow() {
/*     */       return this.killingBlow;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\OnKilledCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */