/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LightningEntity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class LightningStrikeCriterion extends AbstractCriterion<LightningStrikeCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 20 */     return Conditions.CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, LightningEntity lightning, List<Entity> bystanders) {
/* 25 */     List<LootContext> list = (List<LootContext>)bystanders.stream().map(bystander -> EntityPredicate.createAdvancementEntityLootContext(serverPlayerEntity, bystander)).collect(Collectors.toList());
/*    */     
/* 27 */     LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, (Entity)lightning);
/* 28 */     trigger(player, conditions -> conditions.test(lootContext, list));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<LootContextPredicate> lightning;
/*    */     
/*    */     static {
/* 34 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("lightning").forGetter(Conditions::lightning), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("bystander").forGetter(Conditions::bystander)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<LootContextPredicate> bystander;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(Optional<EntityPredicate> lightning, Optional<EntityPredicate> bystander) {
/* 43 */       return Criteria.LIGHTNING_STRIKE.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicate(lightning), EntityPredicate.contextPredicateFromEntityPredicate(bystander)));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public boolean test(LootContext lightning, List<LootContext> bystanders) {
/* 52 */       if (this.lightning.isPresent() && !((LootContextPredicate)this.lightning.get()).test(lightning))
/* 53 */         return false; 
/* 54 */       Objects.requireNonNull(this.bystander.get()); return !(this.bystander.isPresent() && bystanders.stream().noneMatch((LootContextPredicate)this.bystander.get()::test));
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 59 */       super.validate(validator);
/* 60 */       validator.validateEntityPredicate(this.lightning, "lightning");
/* 61 */       validator.validateEntityPredicate(this.bystander, "bystander");
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<LootContextPredicate> lightning, Optional<LootContextPredicate> bystander) {
/*    */       this.player = playerPredicate;
/*    */       this.lightning = lightning;
/*    */       this.bystander = bystander;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/LightningStrikeCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/LightningStrikeCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/LightningStrikeCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/LightningStrikeCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/LightningStrikeCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/LightningStrikeCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> lightning() {
/*    */       return this.lightning;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> bystander() {
/*    */       return this.bystander;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\LightningStrikeCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */