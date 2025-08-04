/*    */ package net.minecraft.loot.provider.number;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public final class UniformLootNumberProvider extends Record implements LootNumberProvider {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootNumberProviderTypes.CODEC.fieldOf("min").forGetter(UniformLootNumberProvider::min), (App)LootNumberProviderTypes.CODEC.fieldOf("max").forGetter(UniformLootNumberProvider::max)).apply((Applicative)instance, UniformLootNumberProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final LootNumberProvider min;
/*    */   private final LootNumberProvider max;
/*    */   public static final MapCodec<UniformLootNumberProvider> CODEC;
/*    */   
/*    */   public LootNumberProviderType getType() {
/* 22 */     return LootNumberProviderTypes.UNIFORM;
/*    */   }
/*    */   
/*    */   public static UniformLootNumberProvider create(float min, float max) {
/* 26 */     return new UniformLootNumberProvider(ConstantLootNumberProvider.create(min), ConstantLootNumberProvider.create(max));
/*    */   }
/*    */ 
/*    */   
/*    */   public int nextInt(LootContext context) {
/* 31 */     return MathHelper.nextInt(context.getRandom(), this.min.nextInt(context), this.max.nextInt(context));
/*    */   }
/*    */ 
/*    */   
/*    */   public float nextFloat(LootContext context) {
/* 36 */     return MathHelper.nextFloat(context.getRandom(), this.min.nextFloat(context), this.max.nextFloat(context));
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 41 */     return (Set<ContextParameter<?>>)Sets.union(this.min.getAllowedParameters(), this.max.getAllowedParameters());
/*    */   }
/*    */   
/*    */   public UniformLootNumberProvider(LootNumberProvider min, LootNumberProvider max) {
/*    */     this.min = min;
/*    */     this.max = max;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/number/UniformLootNumberProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/UniformLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/number/UniformLootNumberProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/UniformLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/number/UniformLootNumberProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/provider/number/UniformLootNumberProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LootNumberProvider min() {
/*    */     return this.min;
/*    */   }
/*    */   
/*    */   public LootNumberProvider max() {
/*    */     return this.max;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\number\UniformLootNumberProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */