/*     */ package net.minecraft.world;
/*     */ 
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface HeightLimitView
/*     */ {
/*     */   int getHeight();
/*     */   
/*     */   int getBottomY();
/*     */   
/*     */   default int getTopYInclusive() {
/*  39 */     return getBottomY() + getHeight() - 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default int countVerticalSections() {
/*  50 */     return getTopSectionCoord() - getBottomSectionCoord() + 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default int getBottomSectionCoord() {
/*  64 */     return ChunkSectionPos.getSectionCoord(getBottomY());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default int getTopSectionCoord() {
/*  78 */     return ChunkSectionPos.getSectionCoord(getTopYInclusive());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean isInHeightLimit(int y) {
/*  85 */     return (y >= getBottomY() && y <= getTopYInclusive());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean isOutOfHeightLimit(BlockPos pos) {
/*  97 */     return isOutOfHeightLimit(pos.getY());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean isOutOfHeightLimit(int y) {
/* 111 */     return (y < getBottomY() || y > getTopYInclusive());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default int getSectionIndex(int y) {
/* 120 */     return sectionCoordToIndex(ChunkSectionPos.getSectionCoord(y));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default int sectionCoordToIndex(int coord) {
/* 132 */     return coord - getBottomSectionCoord();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default int sectionIndexToCoord(int index) {
/* 144 */     return index + getBottomSectionCoord();
/*     */   }
/*     */   
/*     */   static HeightLimitView create(int bottomY, int height) {
/* 148 */     return new HeightLimitView(height, bottomY)
/*     */       {
/*     */         public int getHeight() {
/* 151 */           return this.field_35180;
/*     */         }
/*     */ 
/*     */         
/*     */         public int getBottomY() {
/* 156 */           return this.field_35181;
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\HeightLimitView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */