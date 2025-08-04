/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class Pile
/*     */ {
/*     */   double x;
/*     */   double z;
/*     */   
/*     */   double getDistance(Pile other) {
/* 274 */     double d = this.x - other.x;
/* 275 */     double e = this.z - other.z;
/* 276 */     return Math.sqrt(d * d + e * e);
/*     */   }
/*     */   
/*     */   void normalize() {
/* 280 */     double d = absolute();
/* 281 */     this.x /= d;
/* 282 */     this.z /= d;
/*     */   }
/*     */   
/*     */   double absolute() {
/* 286 */     return Math.sqrt(this.x * this.x + this.z * this.z);
/*     */   }
/*     */   
/*     */   public void subtract(Pile other) {
/* 290 */     this.x -= other.x;
/* 291 */     this.z -= other.z;
/*     */   }
/*     */   
/*     */   public boolean clamp(double minX, double minZ, double maxX, double maxZ) {
/* 295 */     boolean bl = false;
/* 296 */     if (this.x < minX) {
/* 297 */       this.x = minX;
/* 298 */       bl = true;
/* 299 */     } else if (this.x > maxX) {
/* 300 */       this.x = maxX;
/* 301 */       bl = true;
/*     */     } 
/*     */     
/* 304 */     if (this.z < minZ) {
/* 305 */       this.z = minZ;
/* 306 */       bl = true;
/* 307 */     } else if (this.z > maxZ) {
/* 308 */       this.z = maxZ;
/* 309 */       bl = true;
/*     */     } 
/*     */     
/* 312 */     return bl;
/*     */   }
/*     */   
/*     */   public int getY(BlockView blockView, int maxY) {
/* 316 */     BlockPos.Mutable mutable = new BlockPos.Mutable(this.x, (maxY + 1), this.z);
/* 317 */     boolean bl = blockView.getBlockState((BlockPos)mutable).isAir();
/* 318 */     mutable.move(Direction.DOWN);
/* 319 */     boolean bl2 = blockView.getBlockState((BlockPos)mutable).isAir();
/*     */     
/* 321 */     while (mutable.getY() > blockView.getBottomY()) {
/* 322 */       mutable.move(Direction.DOWN);
/* 323 */       boolean bl3 = blockView.getBlockState((BlockPos)mutable).isAir();
/* 324 */       if (!bl3 && bl2 && bl) {
/* 325 */         return mutable.getY() + 1;
/*     */       }
/*     */       
/* 328 */       bl = bl2;
/* 329 */       bl2 = bl3;
/*     */     } 
/*     */     
/* 332 */     return maxY + 1;
/*     */   }
/*     */   
/*     */   public boolean isSafe(BlockView world, int maxY) {
/* 336 */     BlockPos blockPos = BlockPos.ofFloored(this.x, (getY(world, maxY) - 1), this.z);
/* 337 */     BlockState blockState = world.getBlockState(blockPos);
/* 338 */     return (blockPos.getY() < maxY && !blockState.isLiquid() && !blockState.isIn(BlockTags.FIRE));
/*     */   }
/*     */   
/*     */   public void setPileLocation(Random random, double minX, double minZ, double maxX, double maxZ) {
/* 342 */     this.x = MathHelper.nextDouble(random, minX, maxX);
/* 343 */     this.z = MathHelper.nextDouble(random, minZ, maxZ);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SpreadPlayersCommand$Pile.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */