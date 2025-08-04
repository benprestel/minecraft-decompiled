/*    */ package net.minecraft.predicate;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Builder
/*    */ {
/*    */   private NumberRange.IntRange light = NumberRange.IntRange.ANY;
/*    */   
/*    */   public static Builder create() {
/* 22 */     return new Builder();
/*    */   }
/*    */   
/*    */   public Builder light(NumberRange.IntRange light) {
/* 26 */     this.light = light;
/* 27 */     return this;
/*    */   }
/*    */   
/*    */   public LightPredicate build() {
/* 31 */     return new LightPredicate(this.light);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\LightPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */