/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import java.util.Locale;
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ public class BoundedRegionArray<T> {
/*    */   private final int minX;
/*    */   private final int minZ;
/*    */   private final int maxX;
/*    */   private final int maxZ;
/*    */   private final Object[] array;
/*    */   
/*    */   public static <T> BoundedRegionArray<T> create(int centerX, int centerZ, int radius, Getter<T> getter) {
/* 14 */     int i = centerX - radius;
/* 15 */     int j = centerZ - radius;
/* 16 */     int k = 2 * radius + 1;
/* 17 */     return new BoundedRegionArray<>(i, j, k, k, getter);
/*    */   }
/*    */   
/*    */   private BoundedRegionArray(int minX, int minZ, int maxX, int maxZ, Getter<T> getter) {
/* 21 */     this.minX = minX;
/* 22 */     this.minZ = minZ;
/* 23 */     this.maxX = maxX;
/* 24 */     this.maxZ = maxZ;
/* 25 */     this.array = new Object[this.maxX * this.maxZ];
/*    */     
/* 27 */     for (int i = minX; i < minX + maxX; i++) {
/* 28 */       for (int j = minZ; j < minZ + maxZ; j++) {
/* 29 */         this.array[toIndex(i, j)] = getter.get(i, j);
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public void forEach(Consumer<T> callback) {
/* 35 */     for (Object object : this.array) {
/* 36 */       callback.accept((T)object);
/*    */     }
/*    */   }
/*    */   
/*    */   public T get(int x, int z) {
/* 41 */     if (!isWithinBounds(x, z)) {
/* 42 */       throw new IllegalArgumentException("Requested out of range value (" + x + "," + z + ") from " + String.valueOf(this));
/*    */     }
/* 44 */     return (T)this.array[toIndex(x, z)];
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isWithinBounds(int x, int z) {
/* 49 */     int i = x - this.minX;
/* 50 */     int j = z - this.minZ;
/* 51 */     return (i >= 0 && i < this.maxX && j >= 0 && j < this.maxZ);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 55 */     return String.format(Locale.ROOT, "StaticCache2D[%d, %d, %d, %d]", new Object[] { Integer.valueOf(this.minX), Integer.valueOf(this.minZ), Integer.valueOf(this.minX + this.maxX), Integer.valueOf(this.minZ + this.maxZ) });
/*    */   }
/*    */   
/*    */   private int toIndex(int x, int z) {
/* 59 */     int i = x - this.minX;
/* 60 */     int j = z - this.minZ;
/* 61 */     return i * this.maxZ + j;
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Getter<T> {
/*    */     T get(int param1Int1, int param1Int2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\BoundedRegionArray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */