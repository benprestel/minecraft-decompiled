/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.screen.PropertyDelegate;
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
/*     */   implements PropertyDelegate
/*     */ {
/*     */   null(AbstractFurnaceBlockEntity abstractFurnaceBlockEntity) {}
/*     */   
/*     */   public int get(int index) {
/*  71 */     switch (index) {
/*     */       case 0:
/*  73 */         return this.field_17375.litTimeRemaining;
/*     */       case 1:
/*  75 */         return this.field_17375.litTotalTime;
/*     */       case 2:
/*  77 */         return this.field_17375.cookingTimeSpent;
/*     */       case 3:
/*  79 */         return this.field_17375.cookingTotalTime;
/*     */     } 
/*  81 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(int index, int value) {
/*  87 */     switch (index) {
/*     */       case 0:
/*  89 */         this.field_17375.litTimeRemaining = value;
/*     */         break;
/*     */       case 1:
/*  92 */         this.field_17375.litTotalTime = value;
/*     */         break;
/*     */       case 2:
/*  95 */         this.field_17375.cookingTimeSpent = value;
/*     */         break;
/*     */       case 3:
/*  98 */         this.field_17375.cookingTotalTime = value;
/*     */         break;
/*     */     } 
/*     */   }
/*     */   
/*     */   public int size() {
/* 104 */     return 4;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\AbstractFurnaceBlockEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */