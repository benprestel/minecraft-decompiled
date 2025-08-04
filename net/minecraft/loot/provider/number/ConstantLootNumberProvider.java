/*    */ package net.minecraft.loot.provider.number;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public final class ConstantLootNumberProvider extends Record implements LootNumberProvider {
/*    */   private final float value;
/* 10 */   public static final Codec<ConstantLootNumberProvider> INLINE_CODEC = Codec.FLOAT.xmap(ConstantLootNumberProvider::new, ConstantLootNumberProvider::value); public static final MapCodec<ConstantLootNumberProvider> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("value").forGetter(ConstantLootNumberProvider::value)).apply((Applicative)instance, ConstantLootNumberProvider::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public LootNumberProviderType getType() {
/* 16 */     return LootNumberProviderTypes.CONSTANT;
/*    */   }
/*    */ 
/*    */   
/*    */   public float nextFloat(LootContext context) {
/* 21 */     return this.value;
/*    */   }
/*    */   
/*    */   public static ConstantLootNumberProvider create(float value) {
/* 25 */     return new ConstantLootNumberProvider(value);
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 29 */     if (this == o) {
/* 30 */       return true;
/*    */     }
/* 32 */     return (o == null || getClass() != o.getClass()) ? false : ((Float.compare(((ConstantLootNumberProvider)o).value, this.value) == 0));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 37 */     return (this.value != 0.0F) ? Float.floatToIntBits(this.value) : 0;
/*    */   }
/*    */   
/*    */   public ConstantLootNumberProvider(float value) {
/*    */     this.value = value;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/number/ConstantLootNumberProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/ConstantLootNumberProvider;
/*    */   }
/*    */   
/*    */   public float value() {
/*    */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\number\ConstantLootNumberProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */