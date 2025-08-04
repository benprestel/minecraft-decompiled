/*    */ package net.minecraft.enchantment.provider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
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
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public final class ByCostEnchantmentProvider extends Record implements EnchantmentProvider {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.ENCHANTMENT).fieldOf("enchantments").forGetter(ByCostEnchantmentProvider::enchantments), (App)IntProvider.VALUE_CODEC.fieldOf("cost").forGetter(ByCostEnchantmentProvider::cost)).apply((Applicative)instance, ByCostEnchantmentProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final RegistryEntryList<Enchantment> enchantments;
/*    */   private final IntProvider cost;
/*    */   public static final MapCodec<ByCostEnchantmentProvider> CODEC;
/*    */   
/*    */   public void provideEnchantments(ItemStack stack, ItemEnchantmentsComponent.Builder componentBuilder, Random random, LocalDifficulty localDifficulty) {
/* 28 */     List<EnchantmentLevelEntry> list = EnchantmentHelper.generateEnchantments(random, stack, this.cost.get(random), this.enchantments.stream()); for (EnchantmentLevelEntry enchantmentLevelEntry : list) {
/* 29 */       componentBuilder.add(enchantmentLevelEntry.enchantment(), enchantmentLevelEntry.level());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<ByCostEnchantmentProvider> getCodec() {
/* 35 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ByCostEnchantmentProvider(RegistryEntryList<Enchantment> registryEntryList, IntProvider intProvider) {
/*    */     this.enchantments = registryEntryList;
/*    */     this.cost = intProvider;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/provider/ByCostEnchantmentProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/provider/ByCostEnchantmentProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/provider/ByCostEnchantmentProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/provider/ByCostEnchantmentProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/provider/ByCostEnchantmentProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/provider/ByCostEnchantmentProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<Enchantment> enchantments() {
/*    */     return this.enchantments;
/*    */   }
/*    */   
/*    */   public IntProvider cost() {
/*    */     return this.cost;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\provider\ByCostEnchantmentProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */