/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.entity.EntityEffectPredicate;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EffectsChangedCriterion extends AbstractCriterion<EffectsChangedCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 20 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, @Nullable Entity source) {
/* 24 */     LootContext lootContext = (source != null) ? EntityPredicate.createAdvancementEntityLootContext(player, source) : null;
/* 25 */     trigger(player, conditions -> conditions.matches(serverPlayerEntity, lootContext));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<EntityEffectPredicate> effects;
/*    */     
/*    */     static {
/* 31 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)EntityEffectPredicate.CODEC.optionalFieldOf("effects").forGetter(Conditions::effects), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("source").forGetter(Conditions::source)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<LootContextPredicate> source;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(EntityEffectPredicate.Builder effects) {
/* 40 */       return Criteria.EFFECTS_CHANGED.create(new Conditions(Optional.empty(), effects.build(), Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(EntityPredicate.Builder source) {
/* 44 */       return Criteria.EFFECTS_CHANGED.create(new Conditions(Optional.empty(), Optional.empty(), Optional.of(EntityPredicate.asLootContextPredicate(source.build()))));
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean matches(ServerPlayerEntity player, @Nullable LootContext context) {
/* 49 */       if (this.effects.isPresent() && !((EntityEffectPredicate)this.effects.get()).test((LivingEntity)player))
/* 50 */         return false; 
/* 51 */       return !(this.source.isPresent() && (context == null || !((LootContextPredicate)this.source.get()).test(context)));
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 56 */       super.validate(validator);
/* 57 */       validator.validateEntityPredicate(this.source, "source");
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<EntityEffectPredicate> effects, Optional<LootContextPredicate> source) {
/*    */       this.player = playerPredicate;
/*    */       this.effects = effects;
/*    */       this.source = source;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/EffectsChangedCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/EffectsChangedCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/EffectsChangedCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/EffectsChangedCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/EffectsChangedCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/EffectsChangedCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<EntityEffectPredicate> effects() {
/*    */       return this.effects;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> source() {
/*    */       return this.source;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\EffectsChangedCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */