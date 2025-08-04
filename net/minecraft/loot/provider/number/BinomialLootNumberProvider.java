/*    */ package net.minecraft.loot.provider.number;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public final class BinomialLootNumberProvider extends Record implements LootNumberProvider {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootNumberProviderTypes.CODEC.fieldOf("n").forGetter(BinomialLootNumberProvider::n), (App)LootNumberProviderTypes.CODEC.fieldOf("p").forGetter(BinomialLootNumberProvider::p)).apply((Applicative)instance, BinomialLootNumberProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final LootNumberProvider n;
/*    */   private final LootNumberProvider p;
/*    */   public static final MapCodec<BinomialLootNumberProvider> CODEC;
/*    */   
/*    */   public LootNumberProviderType getType() {
/* 22 */     return LootNumberProviderTypes.BINOMIAL;
/*    */   }
/*    */ 
/*    */   
/*    */   public int nextInt(LootContext context) {
/* 27 */     int i = this.n.nextInt(context);
/* 28 */     float f = this.p.nextFloat(context);
/* 29 */     Random random = context.getRandom();
/* 30 */     int j = 0;
/*    */     
/* 32 */     for (int k = 0; k < i; k++) {
/* 33 */       if (random.nextFloat() < f) {
/* 34 */         j++;
/*    */       }
/*    */     } 
/*    */     
/* 38 */     return j;
/*    */   }
/*    */ 
/*    */   
/*    */   public float nextFloat(LootContext context) {
/* 43 */     return nextInt(context);
/*    */   }
/*    */   
/*    */   public static BinomialLootNumberProvider create(int n, float p) {
/* 47 */     return new BinomialLootNumberProvider(ConstantLootNumberProvider.create(n), ConstantLootNumberProvider.create(p));
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 52 */     return (Set<ContextParameter<?>>)Sets.union(this.n.getAllowedParameters(), this.p.getAllowedParameters());
/*    */   }
/*    */   
/*    */   public BinomialLootNumberProvider(LootNumberProvider n, LootNumberProvider p) {
/*    */     this.n = n;
/*    */     this.p = p;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/number/BinomialLootNumberProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/BinomialLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/number/BinomialLootNumberProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/BinomialLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/number/BinomialLootNumberProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/provider/number/BinomialLootNumberProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LootNumberProvider n() {
/*    */     return this.n;
/*    */   }
/*    */   
/*    */   public LootNumberProvider p() {
/*    */     return this.p;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\number\BinomialLootNumberProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */