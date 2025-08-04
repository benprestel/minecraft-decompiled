/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.operator.BoundedIntUnaryOperator;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ public final class ValueCheckLootCondition extends Record implements LootCondition {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootNumberProviderTypes.CODEC.fieldOf("value").forGetter(ValueCheckLootCondition::value), (App)BoundedIntUnaryOperator.CODEC.fieldOf("range").forGetter(ValueCheckLootCondition::range)).apply((Applicative)instance, ValueCheckLootCondition::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final LootNumberProvider value;
/*    */   private final BoundedIntUnaryOperator range;
/*    */   public static final MapCodec<ValueCheckLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 24 */     return LootConditionTypes.VALUE_CHECK;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 29 */     return (Set<ContextParameter<?>>)Sets.union(this.value.getAllowedParameters(), this.range.getRequiredParameters());
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 33 */     return this.range.test(lootContext, this.value.nextInt(lootContext));
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(LootNumberProvider value, BoundedIntUnaryOperator range) {
/* 37 */     return () -> new ValueCheckLootCondition(lootNumberProvider, boundedIntUnaryOperator);
/*    */   }
/*    */   
/*    */   public ValueCheckLootCondition(LootNumberProvider value, BoundedIntUnaryOperator range) {
/*    */     this.value = value;
/*    */     this.range = range;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/ValueCheckLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/ValueCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/ValueCheckLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/ValueCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/ValueCheckLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/ValueCheckLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LootNumberProvider value() {
/*    */     return this.value;
/*    */   }
/*    */   
/*    */   public BoundedIntUnaryOperator range() {
/*    */     return this.range;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\ValueCheckLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */