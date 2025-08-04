/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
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
/*     */ public enum InsertionPosition
/*     */ {
/*     */   TOP, BOTTOM;
/*     */   
/*     */   public <T> int insert(List<T> items, T item, Function<T, ResourcePackPosition> profileGetter, boolean listInverted) {
/* 161 */     InsertionPosition insertionPosition = listInverted ? inverse() : this;
/* 162 */     if (insertionPosition == BOTTOM) {
/*     */       int j;
/* 164 */       for (j = 0; j < items.size(); ) {
/* 165 */         ResourcePackPosition resourcePackPosition = profileGetter.apply(items.get(j));
/* 166 */         if (resourcePackPosition.fixedPosition() && resourcePackPosition.defaultPosition() == this) {
/*     */           j++;
/*     */         }
/*     */       } 
/*     */       
/* 171 */       items.add(j, item);
/* 172 */       return j;
/*     */     } 
/*     */     int i;
/* 175 */     for (i = items.size() - 1; i >= 0; ) {
/* 176 */       ResourcePackPosition resourcePackPosition = profileGetter.apply(items.get(i));
/* 177 */       if (resourcePackPosition.fixedPosition() && resourcePackPosition.defaultPosition() == this) {
/*     */         i--;
/*     */       }
/*     */     } 
/*     */     
/* 182 */     items.add(i + 1, item);
/* 183 */     return i + 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public InsertionPosition inverse() {
/* 188 */     return (this == TOP) ? BOTTOM : TOP;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackProfile$InsertionPosition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */