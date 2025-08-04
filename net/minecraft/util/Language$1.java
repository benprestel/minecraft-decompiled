/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.text.CharacterVisitor;
/*    */ import net.minecraft.text.OrderedText;
/*    */ import net.minecraft.text.StringVisitable;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.TextVisitFactory;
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
/*    */   extends Language
/*    */ {
/*    */   null(Map map) {}
/*    */   
/*    */   public String get(String key, String fallback) {
/* 43 */     return (String)this.field_25308.getOrDefault(key, fallback);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasTranslation(String key) {
/* 48 */     return this.field_25308.containsKey(key);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isRightToLeft() {
/* 53 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public OrderedText reorder(StringVisitable text) {
/* 58 */     return visitor -> stringVisitable.visit((), Style.EMPTY).isPresent();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Language$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */