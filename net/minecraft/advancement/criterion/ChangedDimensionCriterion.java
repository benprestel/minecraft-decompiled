/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class ChangedDimensionCriterion extends AbstractCriterion<ChangedDimensionCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 17 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, RegistryKey<World> from, RegistryKey<World> to) {
/* 21 */     trigger(player, conditions -> conditions.matches(registryKey, registryKey2));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<RegistryKey<World>> from;
/*    */     
/*    */     static {
/* 27 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)RegistryKey.createCodec(RegistryKeys.WORLD).optionalFieldOf("from").forGetter(Conditions::from), (App)RegistryKey.createCodec(RegistryKeys.WORLD).optionalFieldOf("to").forGetter(Conditions::to)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<RegistryKey<World>> to;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create() {
/* 36 */       return Criteria.CHANGED_DIMENSION.create(new Conditions(Optional.empty(), Optional.empty(), Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(RegistryKey<World> from, RegistryKey<World> to) {
/* 40 */       return Criteria.CHANGED_DIMENSION.create(new Conditions(Optional.empty(), Optional.of(from), Optional.of(to)));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> to(RegistryKey<World> to) {
/* 44 */       return Criteria.CHANGED_DIMENSION.create(new Conditions(Optional.empty(), Optional.empty(), Optional.of(to)));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> from(RegistryKey<World> from) {
/* 48 */       return Criteria.CHANGED_DIMENSION.create(new Conditions(Optional.empty(), Optional.of(from), Optional.empty()));
/*    */     }
/*    */     
/*    */     public boolean matches(RegistryKey<World> from, RegistryKey<World> to) {
/* 52 */       return (this.from.isPresent() && this.from.get() != from) ? false : (!(this.to.isPresent() && this.to.get() != to));
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<RegistryKey<World>> optional, Optional<RegistryKey<World>> optional2) {
/*    */       this.player = playerPredicate;
/*    */       this.from = optional;
/*    */       this.to = optional2;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/ChangedDimensionCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ChangedDimensionCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/ChangedDimensionCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ChangedDimensionCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/ChangedDimensionCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/ChangedDimensionCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<RegistryKey<World>> from() {
/*    */       return this.from;
/*    */     }
/*    */     
/*    */     public Optional<RegistryKey<World>> to() {
/*    */       return this.to;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\ChangedDimensionCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */