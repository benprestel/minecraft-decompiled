/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.predicate.StatePredicate;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class SlideDownBlockCriterion extends AbstractCriterion<SlideDownBlockCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 20 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, BlockState state) {
/* 24 */     trigger(player, conditions -> conditions.test(blockState));
/*    */   }
/*    */   
/*    */   public static final class Conditions
/*    */     extends Record implements AbstractCriterion.Conditions {
/*    */     private final Optional<LootContextPredicate> player;
/*    */     private final Optional<RegistryEntry<Block>> block;
/*    */     private final Optional<StatePredicate> state;
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     static {
/* 35 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)Registries.BLOCK.getEntryCodec().optionalFieldOf("block").forGetter(Conditions::block), (App)StatePredicate.CODEC.optionalFieldOf("state").forGetter(Conditions::state)).apply((Applicative)instance, Conditions::new)).validate(Conditions::validate);
/*    */     }
/*    */ 
/*    */     
/*    */     private static DataResult<Conditions> validate(Conditions conditions) {
/* 40 */       return conditions.block.<DataResult<Conditions>>flatMap(block -> conditions.state.flatMap(()).map(()))
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 46 */         .orElseGet(() -> DataResult.success(conditions));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(Block block) {
/* 50 */       return Criteria.SLIDE_DOWN_BLOCK.create(new Conditions(Optional.empty(), (Optional)Optional.of(block.getRegistryEntry()), Optional.empty()));
/*    */     }
/*    */     
/*    */     public boolean test(BlockState state) {
/* 54 */       if (this.block.isPresent() && !state.isOf(this.block.get()))
/* 55 */         return false; 
/* 56 */       return !(this.state.isPresent() && !((StatePredicate)this.state.get()).test(state));
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<RegistryEntry<Block>> optional, Optional<StatePredicate> state) {
/*    */       this.player = playerPredicate;
/*    */       this.block = optional;
/*    */       this.state = state;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/SlideDownBlockCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/SlideDownBlockCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/SlideDownBlockCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/SlideDownBlockCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/SlideDownBlockCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/SlideDownBlockCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<RegistryEntry<Block>> block() {
/*    */       return this.block;
/*    */     }
/*    */     
/*    */     public Optional<StatePredicate> state() {
/*    */       return this.state;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\SlideDownBlockCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */