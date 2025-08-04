/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*    */ 
/*    */ public final class RandomChanceLootCondition extends Record implements LootCondition {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootNumberProviderTypes.CODEC.fieldOf("chance").forGetter(RandomChanceLootCondition::chance)).apply((Applicative)instance, RandomChanceLootCondition::new));
/*    */   }
/*    */   private final LootNumberProvider chance;
/*    */   public static final MapCodec<RandomChanceLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 18 */     return LootConditionTypes.RANDOM_CHANCE;
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 22 */     float f = this.chance.nextFloat(lootContext);
/* 23 */     return (lootContext.getRandom().nextFloat() < f);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(float chance) {
/* 27 */     return () -> new RandomChanceLootCondition((LootNumberProvider)ConstantLootNumberProvider.create(f));
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(LootNumberProvider chance) {
/* 31 */     return () -> new RandomChanceLootCondition(lootNumberProvider);
/*    */   }
/*    */   
/*    */   public RandomChanceLootCondition(LootNumberProvider lootNumberProvider) {
/*    */     this.chance = lootNumberProvider;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/RandomChanceLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/RandomChanceLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/RandomChanceLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/RandomChanceLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/RandomChanceLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/RandomChanceLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LootNumberProvider chance() {
/*    */     return this.chance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\RandomChanceLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */