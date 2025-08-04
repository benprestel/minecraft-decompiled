/*     */ package net.minecraft.block.pattern;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.google.common.cache.LoadingCache;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Result
/*     */ {
/*     */   private final BlockPos frontTopLeft;
/*     */   private final Direction forwards;
/*     */   private final Direction up;
/*     */   private final LoadingCache<BlockPos, CachedBlockPosition> cache;
/*     */   private final int width;
/*     */   private final int height;
/*     */   private final int depth;
/*     */   
/*     */   public Result(BlockPos frontTopLeft, Direction forwards, Direction up, LoadingCache<BlockPos, CachedBlockPosition> cache, int width, int height, int depth) {
/* 140 */     this.frontTopLeft = frontTopLeft;
/* 141 */     this.forwards = forwards;
/* 142 */     this.up = up;
/* 143 */     this.cache = cache;
/* 144 */     this.width = width;
/* 145 */     this.height = height;
/* 146 */     this.depth = depth;
/*     */   }
/*     */   
/*     */   public BlockPos getFrontTopLeft() {
/* 150 */     return this.frontTopLeft;
/*     */   }
/*     */   
/*     */   public Direction getForwards() {
/* 154 */     return this.forwards;
/*     */   }
/*     */   
/*     */   public Direction getUp() {
/* 158 */     return this.up;
/*     */   }
/*     */   
/*     */   public int getWidth() {
/* 162 */     return this.width;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 166 */     return this.height;
/*     */   }
/*     */   
/*     */   public int getDepth() {
/* 170 */     return this.depth;
/*     */   }
/*     */   
/*     */   public CachedBlockPosition translate(int offsetLeft, int offsetDown, int offsetForwards) {
/* 174 */     return (CachedBlockPosition)this.cache.getUnchecked(BlockPattern.translate(this.frontTopLeft, getForwards(), getUp(), offsetLeft, offsetDown, offsetForwards));
/*     */   }
/*     */   
/*     */   public String toString() {
/* 178 */     return MoreObjects.toStringHelper(this).add("up", this.up).add("forwards", this.forwards).add("frontTopLeft", this.frontTopLeft).toString();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\pattern\BlockPattern$Result.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */