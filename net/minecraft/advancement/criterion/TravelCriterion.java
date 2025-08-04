/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.predicate.entity.DistancePredicate;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LocationPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class TravelCriterion extends AbstractCriterion<TravelCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 18 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, Vec3d startPos) {
/* 22 */     Vec3d vec3d = player.getPos();
/* 23 */     trigger(player, conditions -> conditions.matches(serverPlayerEntity.getWorld(), vec3d, vec3d2));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<LocationPredicate> startPosition;
/*    */     
/*    */     static {
/* 29 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)LocationPredicate.CODEC.optionalFieldOf("start_position").forGetter(Conditions::startPosition), (App)DistancePredicate.CODEC.optionalFieldOf("distance").forGetter(Conditions::distance)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     private final Optional<DistancePredicate> distance;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> fallFromHeight(EntityPredicate.Builder entity, DistancePredicate distance, LocationPredicate.Builder startPos) {
/* 40 */       return Criteria.FALL_FROM_HEIGHT.create(new Conditions(Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(entity)), Optional.of(startPos.build()), Optional.of(distance)));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> rideEntityInLava(EntityPredicate.Builder entity, DistancePredicate distance) {
/* 49 */       return Criteria.RIDE_ENTITY_IN_LAVA.create(new Conditions(Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(entity)), Optional.empty(), Optional.of(distance)));
/*    */     }
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> netherTravel(DistancePredicate distance) {
/* 54 */       return Criteria.NETHER_TRAVEL.create(new Conditions(Optional.empty(), Optional.empty(), Optional.of(distance)));
/*    */     }
/*    */     
/*    */     public boolean matches(ServerWorld world, Vec3d pos, Vec3d endPos) {
/* 58 */       if (this.startPosition.isPresent() && !((LocationPredicate)this.startPosition.get()).test(world, pos.x, pos.y, pos.z))
/* 59 */         return false; 
/* 60 */       return !(this.distance.isPresent() && !((DistancePredicate)this.distance.get()).test(pos.x, pos.y, pos.z, endPos.x, endPos.y, endPos.z));
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<LocationPredicate> startPos, Optional<DistancePredicate> distance) {
/*    */       this.player = playerPredicate;
/*    */       this.startPosition = startPos;
/*    */       this.distance = distance;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/TravelCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/TravelCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/TravelCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/TravelCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/TravelCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/TravelCriterion$Conditions;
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
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\TravelCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */