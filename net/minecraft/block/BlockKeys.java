/*    */ package net.minecraft.block;
/*    */ 
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class BlockKeys {
/*    */   public static final RegistryKey<Block> PUMPKIN = of("pumpkin");
/*    */   public static final RegistryKey<Block> PUMPKIN_STEM = of("pumpkin_stem");
/*    */   public static final RegistryKey<Block> ATTACHED_PUMPKIN_STEM = of("attached_pumpkin_stem");
/*    */   public static final RegistryKey<Block> MELON = of("melon");
/*    */   public static final RegistryKey<Block> MELON_STEM = of("melon_stem");
/*    */   public static final RegistryKey<Block> ATTACHED_MELON_STEM = of("attached_melon_stem");
/*    */   
/*    */   private static RegistryKey<Block> of(String id) {
/* 16 */     return RegistryKey.of(RegistryKeys.BLOCK, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BlockKeys.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */