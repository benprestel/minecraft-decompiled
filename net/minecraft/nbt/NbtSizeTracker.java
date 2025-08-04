/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NbtSizeTracker
/*    */ {
/*    */   private static final int DEFAULT_MAX_DEPTH = 512;
/*    */   private final long maxBytes;
/*    */   private long allocatedBytes;
/*    */   private final int maxDepth;
/*    */   private int depth;
/*    */   
/*    */   public NbtSizeTracker(long maxBytes, int maxDepth) {
/* 18 */     this.maxBytes = maxBytes;
/* 19 */     this.maxDepth = maxDepth;
/*    */   }
/*    */   
/*    */   public static NbtSizeTracker of(long maxBytes) {
/* 23 */     return new NbtSizeTracker(maxBytes, 512);
/*    */   }
/*    */   
/*    */   public static NbtSizeTracker ofUnlimitedBytes() {
/* 27 */     return new NbtSizeTracker(Long.MAX_VALUE, 512);
/*    */   }
/*    */   
/*    */   public void add(long multiplier, long bytes) {
/* 31 */     add(multiplier * bytes);
/*    */   }
/*    */   
/*    */   public void add(long bytes) {
/* 35 */     if (bytes < 0L)
/* 36 */       throw new IllegalArgumentException("Tried to account NBT tag with negative size: " + bytes); 
/* 37 */     if (this.allocatedBytes + bytes > this.maxBytes)
/*    */     {
/* 39 */       throw new NbtSizeValidationException("Tried to read NBT tag that was too big; tried to allocate: " + this.allocatedBytes + " + " + bytes + " bytes where max allowed: " + this.maxBytes);
/*    */     }
/*    */     
/* 42 */     this.allocatedBytes += bytes;
/*    */   }
/*    */ 
/*    */   
/*    */   public void pushStack() {
/* 47 */     if (this.depth >= this.maxDepth) {
/* 48 */       throw new NbtSizeValidationException("Tried to read NBT tag with too high complexity, depth > " + this.maxDepth);
/*    */     }
/* 50 */     this.depth++;
/*    */   }
/*    */ 
/*    */   
/*    */   public void popStack() {
/* 55 */     if (this.depth <= 0) {
/* 56 */       throw new NbtSizeValidationException("NBT-Accounter tried to pop stack-depth at top-level");
/*    */     }
/* 58 */     this.depth--;
/*    */   }
/*    */ 
/*    */   
/*    */   @VisibleForTesting
/*    */   public long getAllocatedBytes() {
/* 64 */     return this.allocatedBytes;
/*    */   }
/*    */   
/*    */   @VisibleForTesting
/*    */   public int getDepth() {
/* 69 */     return this.depth;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtSizeTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */