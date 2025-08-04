/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public enum StatusEffectCategory
/*    */ {
/*    */   BENEFICIAL(Formatting.BLUE),
/*    */   HARMFUL(Formatting.RED),
/*    */   NEUTRAL(Formatting.BLUE);
/*    */   private final Formatting formatting;
/*    */   
/*    */   StatusEffectCategory(Formatting format) {
/* 13 */     this.formatting = format;
/*    */   }
/*    */   
/*    */   public Formatting getFormatting() {
/* 17 */     return this.formatting;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\StatusEffectCategory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */