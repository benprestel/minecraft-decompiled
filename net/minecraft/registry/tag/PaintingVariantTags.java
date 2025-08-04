/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.entity.decoration.painting.PaintingVariant;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PaintingVariantTags
/*    */ {
/*    */   public static final TagKey<PaintingVariant> PLACEABLE = of("placeable");
/*    */   
/*    */   private static TagKey<PaintingVariant> of(String id) {
/* 14 */     return TagKey.of(RegistryKeys.PAINTING_VARIANT, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\PaintingVariantTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */