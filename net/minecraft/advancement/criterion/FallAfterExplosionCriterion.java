/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.entity.DistancePredicate;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LocationPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class FallAfterExplosionCriterion extends AbstractCriterion<FallAfterExplosionCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 22 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, Vec3d startPosition, @Nullable Entity cause) {
/* 26 */     Vec3d vec3d = player.getPos();
/* 27 */     LootContext lootContext = (cause != null) ? EntityPredicate.createAdvancementEntityLootContext(player, cause) : null;
/* 28 */     trigger(player, conditions -> conditions.matches(serverPlayerEntity.getWorld(), vec3d, vec3d2, lootContext));
/*    */   }
/*    */   
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<LocationPredicate> startPosition;
/*    */     
/*    */     static {
/* 35 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)LocationPredicate.CODEC.optionalFieldOf("start_position").forGetter(Conditions::startPosition), (App)DistancePredicate.CODEC.optionalFieldOf("distance").forGetter(Conditions::distance), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("cause").forGetter(Conditions::cause)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<DistancePredicate> distance;
/*    */     
/*    */     private final Optional<LootContextPredicate> cause;
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(DistancePredicate distance, EntityPredicate.Builder cause) {
/* 45 */       return Criteria.FALL_AFTER_EXPLOSION.create(new Conditions(Optional.empty(), Optional.empty(), Optional.of(distance), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(cause))));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 55 */       super.validate(validator);
/* 56 */       validator.validateEntityPredicate(cause(), "cause");
/*    */     }
/*    */     
/*    */     public boolean matches(ServerWorld world, Vec3d startPosition, Vec3d endPosition, @Nullable LootContext cause) {
/* 60 */       if (this.startPosition.isPresent() && !((LocationPredicate)this.startPosition.get()).test(world, startPosition.x, startPosition.y, startPosition.z)) {
/* 61 */         return false;
/*    */       }
/* 63 */       if (this.distance.isPresent() && !((DistancePredicate)this.distance.get()).test(startPosition.x, startPosition.y, startPosition.z, endPosition.x, endPosition.y, endPosition.z))
/*    */       {
/* 65 */         return false; } 
/* 66 */       return !(this.cause.isPresent() && (cause == null || !((LootContextPredicate)this.cause.get()).test(cause)));
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> optional, Optional<LocationPredicate> optional2, Optional<DistancePredicate> optional3, Optional<LootContextPredicate> optional4) {
/*    */       this.player = optional;
/*    */       this.startPosition = optional2;
/*    */       this.distance = optional3;
/*    */       this.cause = optional4;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/FallAfterExplosionCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/FallAfterExplosionCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/FallAfterExplosionCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/FallAfterExplosionCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/FallAfterExplosionCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/FallAfterExplosionCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<LocationPredicate> startPosition() {
/*    */       return this.startPosition;
/*    */     }
/*    */     
/*    */     public Optional<DistancePredicate> distance() {
/*    */       return this.distance;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> cause() {
/*    */       return this.cause;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\FallAfterExplosionCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */