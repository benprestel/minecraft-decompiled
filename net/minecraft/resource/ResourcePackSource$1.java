/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.text.Text;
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
/*    */ class null
/*    */   implements ResourcePackSource
/*    */ {
/*    */   null(UnaryOperator unaryOperator, boolean bl) {}
/*    */   
/*    */   public Text decorate(Text packDisplayName) {
/* 23 */     return this.field_40049.apply(packDisplayName);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canBeEnabledLater() {
/* 28 */     return this.field_40050;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackSource$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */