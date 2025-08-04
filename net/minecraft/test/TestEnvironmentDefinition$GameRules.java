/*     */ package net.minecraft.test;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class GameRules
/*     */   extends Record
/*     */   implements TestEnvironmentDefinition
/*     */ {
/*     */   private final List<RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule>> boolRules;
/*     */   private final List<RuleValue<Integer, net.minecraft.world.GameRules.IntRule>> intRules;
/*     */   public static final MapCodec<GameRules> CODEC;
/*     */   
/*     */   static {
/* 113 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RuleValue.<S, net.minecraft.world.GameRules.BooleanRule>createCodec(net.minecraft.world.GameRules.BooleanRule.class, (Codec<S>)Codec.BOOL).listOf().fieldOf("bool_rules").forGetter(GameRules::boolRules), (App)RuleValue.<S, net.minecraft.world.GameRules.IntRule>createCodec(net.minecraft.world.GameRules.IntRule.class, (Codec<S>)Codec.INT).listOf().fieldOf("int_rules").forGetter(GameRules::intRules)).apply((Applicative)instance, GameRules::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setup(ServerWorld world) {
/* 128 */     net.minecraft.world.GameRules gameRules = world.getGameRules();
/* 129 */     MinecraftServer minecraftServer = world.getServer();
/*     */     
/* 131 */     for (RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule> ruleValue : this.boolRules) {
/* 132 */       ((net.minecraft.world.GameRules.BooleanRule)gameRules.get(ruleValue.key())).set(((Boolean)ruleValue.value()).booleanValue(), minecraftServer);
/*     */     }
/*     */     
/* 135 */     for (RuleValue<Integer, net.minecraft.world.GameRules.IntRule> ruleValue : this.intRules) {
/* 136 */       ((net.minecraft.world.GameRules.IntRule)gameRules.get(ruleValue.key())).set(((Integer)ruleValue.value()).intValue(), minecraftServer);
/*     */     }
/*     */   }
/*     */   
/*     */   public void teardown(ServerWorld world)
/*     */   {
/* 142 */     net.minecraft.world.GameRules gameRules = world.getGameRules();
/* 143 */     MinecraftServer minecraftServer = world.getServer();
/*     */     
/* 145 */     for (RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule> ruleValue : this.boolRules) {
/* 146 */       ((net.minecraft.world.GameRules.BooleanRule)gameRules.get(ruleValue.key())).setValue((net.minecraft.world.GameRules.BooleanRule)net.minecraft.world.GameRules.getRuleType(ruleValue.key()).createRule(), minecraftServer);
/*     */     }
/*     */     
/* 149 */     for (RuleValue<Integer, net.minecraft.world.GameRules.IntRule> ruleValue : this.intRules)
/* 150 */       ((net.minecraft.world.GameRules.IntRule)gameRules.get(ruleValue.key())).setValue((net.minecraft.world.GameRules.IntRule)net.minecraft.world.GameRules.getRuleType(ruleValue.key()).createRule(), minecraftServer);  }
/*     */   public GameRules(List<RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule>> list, List<RuleValue<Integer, net.minecraft.world.GameRules.IntRule>> list2) {
/*     */     this.boolRules = list;
/*     */     this.intRules = list2;
/*     */   } public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;
/* 156 */   } public MapCodec<GameRules> getCodec() { return CODEC; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules; } public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   } public List<RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule>> boolRules() {
/*     */     return this.boolRules;
/*     */   } public static <S, T extends net.minecraft.world.GameRules.Rule<T>> RuleValue<S, T> ruleValue(net.minecraft.world.GameRules.Key<T> key, S value) {
/* 162 */     return new RuleValue<>(key, value);
/*     */   }
/*     */   
/*     */   public List<RuleValue<Integer, net.minecraft.world.GameRules.IntRule>> intRules() {
/*     */     return this.intRules;
/*     */   }
/*     */   
/*     */   public static final class RuleValue<S, T extends net.minecraft.world.GameRules.Rule<T>> extends Record { public static <S, T extends net.minecraft.world.GameRules.Rule<T>> Codec<RuleValue<S, T>> createCodec(Class<T> ruleClass, Codec<S> valueCodec) {
/* 170 */       return RecordCodecBuilder.create(instance -> instance.group((App)net.minecraft.world.GameRules.createKeyCodec(class_).fieldOf("rule").forGetter(RuleValue::key), (App)codec.fieldOf("value").forGetter(RuleValue::value)).apply((Applicative)instance, RuleValue::new));
/*     */     }
/*     */     
/*     */     private final net.minecraft.world.GameRules.Key<T> key;
/*     */     private final S value;
/*     */     
/*     */     public RuleValue(net.minecraft.world.GameRules.Key<T> key, S object) {
/*     */       this.key = key;
/*     */       this.value = object;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>;
/*     */     }
/*     */     
/*     */     public net.minecraft.world.GameRules.Key<T> key() {
/*     */       return this.key;
/*     */     }
/*     */     
/*     */     public S value() {
/*     */       return this.value;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestEnvironmentDefinition$GameRules.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */