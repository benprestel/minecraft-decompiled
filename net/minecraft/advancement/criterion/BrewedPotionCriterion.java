/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.potion.Potion;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class BrewedPotionCriterion extends AbstractCriterion<BrewedPotionCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 16 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, RegistryEntry<Potion> potion) {
/* 20 */     trigger(player, conditions -> conditions.matches(registryEntry));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     
/*    */     static {
/* 25 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)Potion.CODEC.optionalFieldOf("potion").forGetter(Conditions::potion)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<RegistryEntry<Potion>> potion;
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> any() {
/* 33 */       return Criteria.BREWED_POTION.create(new Conditions(Optional.empty(), Optional.empty()));
/*    */     }
/*    */     
/*    */     public boolean matches(RegistryEntry<Potion> potion) {
/* 37 */       return !(this.potion.isPresent() && !((RegistryEntry)this.potion.get()).equals(potion));
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<RegistryEntry<Potion>> optional) {
/*    */       this.player = playerPredicate;
/*    */       this.potion = optional;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/BrewedPotionCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/BrewedPotionCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/BrewedPotionCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/BrewedPotionCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/BrewedPotionCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/BrewedPotionCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<RegistryEntry<Potion>> potion() {
/*    */       return this.potion;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\BrewedPotionCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */