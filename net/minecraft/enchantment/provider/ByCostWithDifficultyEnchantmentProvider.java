/*    */ package net.minecraft.enchantment.provider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.enchantment.EnchantmentLevelEntry;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.LocalDifficulty;
/*    */ 
/*    */ public final class ByCostWithDifficultyEnchantmentProvider extends Record implements EnchantmentProvider {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.ENCHANTMENT).fieldOf("enchantments").forGetter(ByCostWithDifficultyEnchantmentProvider::enchantments), (App)Codecs.rangedInt(1, 10000).fieldOf("min_cost").forGetter(ByCostWithDifficultyEnchantmentProvider::minCost), (App)Codecs.rangedInt(0, 10000).fieldOf("max_cost_span").forGetter(ByCostWithDifficultyEnchantmentProvider::maxCostSpan)).apply((Applicative)instance, ByCostWithDifficultyEnchantmentProvider::new));
/*    */   }
/*    */   
/*    */   private final RegistryEntryList<Enchantment> enchantments;
/*    */   private final int minCost;
/*    */   private final int maxCostSpan;
/*    */   public static final int MAX_COST = 10000;
/*    */   public static final MapCodec<ByCostWithDifficultyEnchantmentProvider> CODEC;
/*    */   
/*    */   public void provideEnchantments(ItemStack stack, ItemEnchantmentsComponent.Builder componentBuilder, Random random, LocalDifficulty localDifficulty) {
/* 31 */     float f = localDifficulty.getClampedLocalDifficulty();
/* 32 */     int i = MathHelper.nextBetween(random, this.minCost, this.minCost + (int)(f * this.maxCostSpan));
/*    */     
/* 34 */     List<EnchantmentLevelEntry> list = EnchantmentHelper.generateEnchantments(random, stack, i, this.enchantments.stream()); for (EnchantmentLevelEntry enchantmentLevelEntry : list) {
/* 35 */       componentBuilder.add(enchantmentLevelEntry.enchantment(), enchantmentLevelEntry.level());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<ByCostWithDifficultyEnchantmentProvider> getCodec() {
/* 41 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ByCostWithDifficultyEnchantmentProvider(RegistryEntryList<Enchantment> registryEntryList, int i, int j) {
/*    */     this.enchantments = registryEntryList;
/*    */     this.minCost = i;
/*    */     this.maxCostSpan = j;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/provider/ByCostWithDifficultyEnchantmentProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/provider/ByCostWithDifficultyEnchantmentProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/provider/ByCostWithDifficultyEnchantmentProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/provider/ByCostWithDifficultyEnchantmentProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/provider/ByCostWithDifficultyEnchantmentProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/provider/ByCostWithDifficultyEnchantmentProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<Enchantment> enchantments() {
/*    */     return this.enchantments;
/*    */   }
/*    */   
/*    */   public int minCost() {
/*    */     return this.minCost;
/*    */   }
/*    */   
/*    */   public int maxCostSpan() {
/*    */     return this.maxCostSpan;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\provider\ByCostWithDifficultyEnchantmentProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */