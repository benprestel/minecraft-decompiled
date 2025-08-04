/*    */ package net.minecraft.loot.provider.number;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ 
/*    */ public final class EnchantmentLevelLootNumberProvider extends Record implements LootNumberProvider {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EnchantmentLevelBasedValue.CODEC.fieldOf("amount").forGetter(EnchantmentLevelLootNumberProvider::amount)).apply((Applicative)instance, EnchantmentLevelLootNumberProvider::new));
/*    */   }
/*    */   private final EnchantmentLevelBasedValue amount;
/*    */   public static final MapCodec<EnchantmentLevelLootNumberProvider> CODEC;
/*    */   
/*    */   public float nextFloat(LootContext context) {
/* 17 */     int i = ((Integer)context.getOrThrow(LootContextParameters.ENCHANTMENT_LEVEL)).intValue();
/* 18 */     return this.amount.getValue(i);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootNumberProviderType getType() {
/* 23 */     return LootNumberProviderTypes.ENCHANTMENT_LEVEL;
/*    */   }
/*    */   
/*    */   public static EnchantmentLevelLootNumberProvider create(EnchantmentLevelBasedValue amount) {
/* 27 */     return new EnchantmentLevelLootNumberProvider(amount);
/*    */   }
/*    */   
/*    */   public EnchantmentLevelLootNumberProvider(EnchantmentLevelBasedValue enchantmentLevelBasedValue) {
/*    */     this.amount = enchantmentLevelBasedValue;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/number/EnchantmentLevelLootNumberProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/EnchantmentLevelLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/number/EnchantmentLevelLootNumberProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/EnchantmentLevelLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/number/EnchantmentLevelLootNumberProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/provider/number/EnchantmentLevelLootNumberProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue amount() {
/*    */     return this.amount;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\number\EnchantmentLevelLootNumberProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */