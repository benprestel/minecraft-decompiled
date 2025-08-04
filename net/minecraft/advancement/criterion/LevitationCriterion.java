/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.entity.DistancePredicate;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class LevitationCriterion extends AbstractCriterion<LevitationCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 17 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, Vec3d startPos, int duration) {
/* 21 */     trigger(player, conditions -> conditions.matches(serverPlayerEntity, vec3d, i));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<DistancePredicate> distance;
/*    */     
/*    */     static {
/* 27 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)DistancePredicate.CODEC.optionalFieldOf("distance").forGetter(Conditions::distance), (App)NumberRange.IntRange.CODEC.optionalFieldOf("duration", NumberRange.IntRange.ANY).forGetter(Conditions::duration)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final NumberRange.IntRange duration;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(DistancePredicate distance) {
/* 36 */       return Criteria.LEVITATION.create(new Conditions(Optional.empty(), Optional.of(distance), NumberRange.IntRange.ANY));
/*    */     }
/*    */     
/*    */     public boolean matches(ServerPlayerEntity player, Vec3d distance, int duration) {
/* 40 */       if (this.distance.isPresent() && !((DistancePredicate)this.distance.get()).test(distance.x, distance.y, distance.z, player.getX(), player.getY(), player.getZ()))
/*    */       {
/* 42 */         return false; } 
/* 43 */       return !!this.duration.test(duration);
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<DistancePredicate> distance, NumberRange.IntRange duration) {
/*    */       this.player = playerPredicate;
/*    */       this.distance = distance;
/*    */       this.duration = duration;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/LevitationCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/LevitationCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/LevitationCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/LevitationCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/LevitationCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/LevitationCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<DistancePredicate> distance() {
/*    */       return this.distance;
/*    */     }
/*    */     
/*    */     public NumberRange.IntRange duration() {
/*    */       return this.duration;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\LevitationCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */