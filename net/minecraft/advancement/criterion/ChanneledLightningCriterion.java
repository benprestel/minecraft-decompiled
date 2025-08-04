/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class ChanneledLightningCriterion extends AbstractCriterion<ChanneledLightningCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 20 */     return Conditions.CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, Collection<? extends Entity> victims) {
/* 25 */     List<LootContext> list = (List<LootContext>)victims.stream().map(entity -> EntityPredicate.createAdvancementEntityLootContext(serverPlayerEntity, entity)).collect(Collectors.toList());
/*    */     
/* 27 */     trigger(player, conditions -> conditions.matches(list));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     
/*    */     static {
/* 32 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.listOf().optionalFieldOf("victims", List.of()).forGetter(Conditions::victims)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final List<LootContextPredicate> victims;
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(EntityPredicate.Builder... victims) {
/* 40 */       return Criteria.CHANNELED_LIGHTNING.create(new Conditions(Optional.empty(), EntityPredicate.contextPredicateFromEntityPredicates(victims)));
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean matches(Collection<? extends LootContext> victims) {
/* 45 */       for (LootContextPredicate lootContextPredicate : this.victims) {
/* 46 */         boolean bl = false;
/*    */         
/* 48 */         for (LootContext lootContext : victims) {
/* 49 */           if (lootContextPredicate.test(lootContext)) {
/* 50 */             bl = true;
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/* 55 */         if (!bl) {
/* 56 */           return false;
/*    */         }
/*    */       } 
/*    */       
/* 60 */       return true;
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 65 */       super.validate(validator);
/* 66 */       validator.validateEntityPredicates(this.victims, "victims");
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, List<LootContextPredicate> victims) {
/*    */       this.player = playerPredicate;
/*    */       this.victims = victims;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/ChanneledLightningCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ChanneledLightningCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/ChanneledLightningCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ChanneledLightningCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/ChanneledLightningCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/ChanneledLightningCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public List<LootContextPredicate> victims() {
/*    */       return this.victims;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\ChanneledLightningCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */