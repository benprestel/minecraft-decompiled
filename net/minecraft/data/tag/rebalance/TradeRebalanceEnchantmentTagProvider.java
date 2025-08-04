/*    */ package net.minecraft.data.tag.rebalance;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.enchantment.Enchantments;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.EnchantmentTags;
/*    */ 
/*    */ public class TradeRebalanceEnchantmentTagProvider extends SimpleTagProvider<Enchantment> {
/*    */   public TradeRebalanceEnchantmentTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 14 */     super(output, RegistryKeys.ENCHANTMENT, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 19 */     builder(EnchantmentTags.DESERT_COMMON_TRADE).add((Object[])new RegistryKey[] { Enchantments.FIRE_PROTECTION, Enchantments.THORNS, Enchantments.INFINITY });
/* 20 */     builder(EnchantmentTags.JUNGLE_COMMON_TRADE).add((Object[])new RegistryKey[] { Enchantments.FEATHER_FALLING, Enchantments.PROJECTILE_PROTECTION, Enchantments.POWER });
/* 21 */     builder(EnchantmentTags.PLAINS_COMMON_TRADE).add((Object[])new RegistryKey[] { Enchantments.PUNCH, Enchantments.SMITE, Enchantments.BANE_OF_ARTHROPODS });
/* 22 */     builder(EnchantmentTags.SAVANNA_COMMON_TRADE).add((Object[])new RegistryKey[] { Enchantments.KNOCKBACK, Enchantments.BINDING_CURSE, Enchantments.SWEEPING_EDGE });
/* 23 */     builder(EnchantmentTags.SNOW_COMMON_TRADE).add((Object[])new RegistryKey[] { Enchantments.AQUA_AFFINITY, Enchantments.LOOTING, Enchantments.FROST_WALKER });
/* 24 */     builder(EnchantmentTags.SWAMP_COMMON_TRADE).add((Object[])new RegistryKey[] { Enchantments.DEPTH_STRIDER, Enchantments.RESPIRATION, Enchantments.VANISHING_CURSE });
/* 25 */     builder(EnchantmentTags.TAIGA_COMMON_TRADE).add((Object[])new RegistryKey[] { Enchantments.BLAST_PROTECTION, Enchantments.FIRE_ASPECT, Enchantments.FLAME });
/* 26 */     builder(EnchantmentTags.DESERT_SPECIAL_TRADE).add(Enchantments.EFFICIENCY);
/* 27 */     builder(EnchantmentTags.JUNGLE_SPECIAL_TRADE).add(Enchantments.UNBREAKING);
/* 28 */     builder(EnchantmentTags.PLAINS_SPECIAL_TRADE).add(Enchantments.PROTECTION);
/* 29 */     builder(EnchantmentTags.SAVANNA_SPECIAL_TRADE).add(Enchantments.SHARPNESS);
/* 30 */     builder(EnchantmentTags.SNOW_SPECIAL_TRADE).add(Enchantments.SILK_TOUCH);
/* 31 */     builder(EnchantmentTags.SWAMP_SPECIAL_TRADE).add(Enchantments.MENDING);
/* 32 */     builder(EnchantmentTags.TAIGA_SPECIAL_TRADE).add(Enchantments.FORTUNE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\rebalance\TradeRebalanceEnchantmentTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */