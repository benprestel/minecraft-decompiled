/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ 
/*    */ public final class InvertedLootCondition extends Record implements LootCondition {
/*    */   private final LootCondition term;
/*    */   
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootCondition.CODEC.fieldOf("term").forGetter(InvertedLootCondition::term)).apply((Applicative)instance, InvertedLootCondition::new));
/*    */   }
/*    */   public static final MapCodec<InvertedLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 17 */     return LootConditionTypes.INVERTED;
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 21 */     return !this.term.test(lootContext);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 26 */     return this.term.getAllowedParameters();
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 31 */     super.validate(reporter);
/* 32 */     this.term.validate(reporter);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(LootCondition.Builder term) {
/* 36 */     InvertedLootCondition invertedLootCondition = new InvertedLootCondition(term.build());
/* 37 */     return () -> invertedLootCondition;
/*    */   }
/*    */   
/*    */   public InvertedLootCondition(LootCondition term) {
/*    */     this.term = term;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/InvertedLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/InvertedLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/InvertedLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/InvertedLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/InvertedLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/InvertedLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LootCondition term() {
/*    */     return this.term;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\InvertedLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */