/*    */ package net.minecraft.enchantment.provider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public final class SingleEnchantmentProvider extends Record implements EnchantmentProvider {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Enchantment.ENTRY_CODEC.fieldOf("enchantment").forGetter(SingleEnchantmentProvider::enchantment), (App)IntProvider.VALUE_CODEC.fieldOf("level").forGetter(SingleEnchantmentProvider::level)).apply((Applicative)instance, SingleEnchantmentProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final RegistryEntry<Enchantment> enchantment;
/*    */   private final IntProvider level;
/*    */   public static final MapCodec<SingleEnchantmentProvider> CODEC;
/*    */   
/*    */   public void provideEnchantments(ItemStack stack, ItemEnchantmentsComponent.Builder componentBuilder, Random random, LocalDifficulty localDifficulty) {
/* 25 */     componentBuilder.add(this.enchantment, MathHelper.clamp(this.level.get(random), ((Enchantment)this.enchantment.value()).getMinLevel(), ((Enchantment)this.enchantment.value()).getMaxLevel()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<SingleEnchantmentProvider> getCodec() {
/* 32 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SingleEnchantmentProvider(RegistryEntry<Enchantment> registryEntry, IntProvider intProvider) {
/*    */     this.enchantment = registryEntry;
/*    */     this.level = intProvider;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/provider/SingleEnchantmentProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/provider/SingleEnchantmentProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/provider/SingleEnchantmentProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/provider/SingleEnchantmentProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/provider/SingleEnchantmentProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/provider/SingleEnchantmentProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Enchantment> enchantment() {
/*    */     return this.enchantment;
/*    */   }
/*    */   
/*    */   public IntProvider level() {
/*    */     return this.level;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\provider\SingleEnchantmentProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */