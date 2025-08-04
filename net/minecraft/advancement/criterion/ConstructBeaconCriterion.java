/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class ConstructBeaconCriterion extends AbstractCriterion<ConstructBeaconCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 15 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, int level) {
/* 19 */     trigger(player, conditions -> conditions.matches(i));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     
/*    */     static {
/* 24 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)NumberRange.IntRange.CODEC.optionalFieldOf("level", NumberRange.IntRange.ANY).forGetter(Conditions::level)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final NumberRange.IntRange level;
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create() {
/* 32 */       return Criteria.CONSTRUCT_BEACON.create(new Conditions(Optional.empty(), NumberRange.IntRange.ANY));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> level(NumberRange.IntRange level) {
/* 36 */       return Criteria.CONSTRUCT_BEACON.create(new Conditions(Optional.empty(), level));
/*    */     }
/*    */     
/*    */     public boolean matches(int level) {
/* 40 */       return this.level.test(level);
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, NumberRange.IntRange level) {
/*    */       this.player = playerPredicate;
/*    */       this.level = level;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/ConstructBeaconCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ConstructBeaconCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/ConstructBeaconCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ConstructBeaconCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/ConstructBeaconCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/ConstructBeaconCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public NumberRange.IntRange level() {
/*    */       return this.level;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\ConstructBeaconCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */