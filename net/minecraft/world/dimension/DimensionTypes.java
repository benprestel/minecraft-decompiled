/*    */ package net.minecraft.world.dimension;
/*    */ 
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class DimensionTypes {
/*    */   public static final RegistryKey<DimensionType> OVERWORLD = of("overworld");
/*    */   public static final RegistryKey<DimensionType> THE_NETHER = of("the_nether");
/*    */   public static final RegistryKey<DimensionType> THE_END = of("the_end");
/*    */   public static final RegistryKey<DimensionType> OVERWORLD_CAVES = of("overworld_caves");
/*    */   public static final Identifier OVERWORLD_ID = Identifier.ofVanilla("overworld");
/*    */   public static final Identifier THE_NETHER_ID = Identifier.ofVanilla("the_nether");
/*    */   public static final Identifier THE_END_ID = Identifier.ofVanilla("the_end");
/*    */   
/*    */   private static RegistryKey<DimensionType> of(String id) {
/* 17 */     return RegistryKey.of(RegistryKeys.DIMENSION_TYPE, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\dimension\DimensionTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */