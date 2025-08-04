/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.loot.context.LootContextTypes;
/*    */ import net.minecraft.loot.context.LootWorldContext;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class DefaultBlockUseCriterion extends AbstractCriterion<DefaultBlockUseCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 21 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, BlockPos pos) {
/* 25 */     ServerWorld serverWorld = player.getWorld();
/* 26 */     BlockState blockState = serverWorld.getBlockState(pos);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 31 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(serverWorld)).add(LootContextParameters.ORIGIN, pos.toCenterPos()).add(LootContextParameters.THIS_ENTITY, player).add(LootContextParameters.BLOCK_STATE, blockState).build(LootContextTypes.BLOCK_USE);
/* 32 */     LootContext lootContext = (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/* 33 */     trigger(player, conditions -> conditions.test(lootContext));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     
/*    */     static {
/* 38 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)LootContextPredicate.CODEC.optionalFieldOf("location").forGetter(Conditions::location)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<LootContextPredicate> location;
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public boolean test(LootContext location) {
/* 46 */       return (this.location.isEmpty() || ((LootContextPredicate)this.location.get()).test(location));
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 51 */       super.validate(validator);
/* 52 */       this.location.ifPresent(location -> lootContextPredicateValidator.validate(location, LootContextTypes.BLOCK_USE, "location"));
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> optional, Optional<LootContextPredicate> optional2) {
/*    */       this.player = optional;
/*    */       this.location = optional2;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/DefaultBlockUseCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/DefaultBlockUseCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/DefaultBlockUseCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/DefaultBlockUseCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/DefaultBlockUseCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/DefaultBlockUseCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> location() {
/*    */       return this.location;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\DefaultBlockUseCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */