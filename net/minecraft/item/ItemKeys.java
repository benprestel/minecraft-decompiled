/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class ItemKeys {
/*    */   public static final RegistryKey<Item> PUMPKIN_SEEDS = of("pumpkin_seeds");
/*    */   public static final RegistryKey<Item> MELON_SEEDS = of("melon_seeds");
/*    */   
/*    */   private static RegistryKey<Item> of(String id) {
/* 12 */     return RegistryKey.of(RegistryKeys.ITEM, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemKeys.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */