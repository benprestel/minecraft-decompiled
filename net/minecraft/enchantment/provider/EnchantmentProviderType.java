/*    */ package net.minecraft.enchantment.provider;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface EnchantmentProviderType {
/*    */   static MapCodec<? extends EnchantmentProvider> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentProvider>> registry) {
/*  8 */     Registry.register(registry, "by_cost", ByCostEnchantmentProvider.CODEC);
/*  9 */     Registry.register(registry, "by_cost_with_difficulty", ByCostWithDifficultyEnchantmentProvider.CODEC);
/* 10 */     return (MapCodec<? extends EnchantmentProvider>)Registry.register(registry, "single", SingleEnchantmentProvider.CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\provider\EnchantmentProviderType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */