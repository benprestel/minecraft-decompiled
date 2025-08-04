/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.gen.FlatLevelGeneratorPreset;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FlatLevelGeneratorPresetTags
/*    */ {
/*    */   public static final TagKey<FlatLevelGeneratorPreset> VISIBLE = of("visible");
/*    */   
/*    */   private static TagKey<FlatLevelGeneratorPreset> of(String id) {
/* 14 */     return TagKey.of(RegistryKeys.FLAT_LEVEL_GENERATOR_PRESET, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\FlatLevelGeneratorPresetTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */