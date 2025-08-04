/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.enchantment.provider.TradeRebalanceEnchantmentProviders;
/*    */ 
/*    */ public class TradeRebalanceBuiltinRegistries
/*    */ {
/*    */   private static final RegistryBuilder REGISTRY_BUILDER = (new RegistryBuilder()).addRegistry(RegistryKeys.ENCHANTMENT_PROVIDER, TradeRebalanceEnchantmentProviders::bootstrap);
/*    */   
/*    */   public static CompletableFuture<RegistryBuilder.FullPatchesRegistriesPair> validate(CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 11 */     return ExperimentalRegistriesValidator.validate(registriesFuture, REGISTRY_BUILDER);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\TradeRebalanceBuiltinRegistries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */