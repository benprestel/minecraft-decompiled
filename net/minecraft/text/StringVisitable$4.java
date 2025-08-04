/*     */ package net.minecraft.text;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements StringVisitable
/*     */ {
/*     */   null(List list) {}
/*     */   
/*     */   public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/* 111 */     for (StringVisitable stringVisitable : this.field_25314) {
/* 112 */       Optional<T> optional = stringVisitable.visit(visitor);
/* 113 */       if (optional.isPresent()) {
/* 114 */         return optional;
/*     */       }
/*     */     } 
/*     */     
/* 118 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> styledVisitor, Style style) {
/* 123 */     for (StringVisitable stringVisitable : this.field_25314) {
/* 124 */       Optional<T> optional = stringVisitable.visit(styledVisitor, style);
/* 125 */       if (optional.isPresent()) {
/* 126 */         return optional;
/*     */       }
/*     */     } 
/*     */     
/* 130 */     return Optional.empty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\StringVisitable$4.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */