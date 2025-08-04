/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.operator.BoundedIntUnaryOperator;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public final class TimeCheckLootCondition extends Record implements LootCondition {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.LONG.optionalFieldOf("period").forGetter(TimeCheckLootCondition::period), (App)BoundedIntUnaryOperator.CODEC.fieldOf("value").forGetter(TimeCheckLootCondition::value)).apply((Applicative)instance, TimeCheckLootCondition::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Optional<Long> period;
/*    */   private final BoundedIntUnaryOperator value;
/*    */   public static final MapCodec<TimeCheckLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 24 */     return LootConditionTypes.TIME_CHECK;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 29 */     return this.value.getRequiredParameters();
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 33 */     ServerWorld serverWorld = lootContext.getWorld();
/* 34 */     long l = serverWorld.getTimeOfDay();
/* 35 */     if (this.period.isPresent()) {
/* 36 */       l %= ((Long)this.period.get()).longValue();
/*    */     }
/*    */     
/* 39 */     return this.value.test(lootContext, (int)l);
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     implements LootCondition.Builder
/*    */   {
/*    */     private Optional<Long> period;
/*    */     
/*    */     private final BoundedIntUnaryOperator value;
/*    */     
/*    */     public Builder(BoundedIntUnaryOperator value) {
/* 51 */       this.period = Optional.empty(); this.value = value;
/*    */     }
/*    */     
/*    */     public Builder period(long period) {
/* 55 */       this.period = Optional.of(Long.valueOf(period));
/* 56 */       return this;
/*    */     }
/*    */     
/*    */     public TimeCheckLootCondition build() {
/* 60 */       return new TimeCheckLootCondition(this.period, this.value); } } public static Builder create(BoundedIntUnaryOperator value) { return new Builder(value); }
/*    */ 
/*    */   
/*    */   public TimeCheckLootCondition(Optional<Long> optional, BoundedIntUnaryOperator value) {
/*    */     this.period = optional;
/*    */     this.value = value;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/TimeCheckLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/TimeCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/TimeCheckLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/TimeCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/TimeCheckLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/TimeCheckLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<Long> period() {
/*    */     return this.period;
/*    */   }
/*    */   
/*    */   public BoundedIntUnaryOperator value() {
/*    */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\TimeCheckLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */