/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ 
/*     */ public interface ChunkFilter
/*     */ {
/*     */   public static final ChunkFilter IGNORE_ALL = new ChunkFilter() {
/*     */       public boolean isWithinDistance(int x, int z, boolean includeEdge) {
/*  11 */         return false;
/*     */       }
/*     */ 
/*     */       
/*     */       public void forEach(Consumer<ChunkPos> consumer) {}
/*     */     };
/*     */ 
/*     */   
/*     */   static ChunkFilter cylindrical(ChunkPos center, int viewDistance) {
/*  20 */     return new Cylindrical(center, viewDistance);
/*     */   }
/*     */   
/*     */   static void forEachChangedChunk(ChunkFilter oldFilter, ChunkFilter newFilter, Consumer<ChunkPos> newlyIncluded, Consumer<ChunkPos> justRemoved) {
/*  24 */     if (oldFilter.equals(newFilter))
/*  25 */       return;  if (oldFilter instanceof Cylindrical) { Cylindrical cylindrical = (Cylindrical)oldFilter; if (newFilter instanceof Cylindrical) { Cylindrical cylindrical2 = (Cylindrical)newFilter; if (cylindrical.overlaps(cylindrical2)) {
/*     */ 
/*     */           
/*  28 */           int i = Math.min(cylindrical.getLeft(), cylindrical2.getLeft());
/*  29 */           int j = Math.min(cylindrical.getBottom(), cylindrical2.getBottom());
/*  30 */           int k = Math.max(cylindrical.getRight(), cylindrical2.getRight());
/*  31 */           int l = Math.max(cylindrical.getTop(), cylindrical2.getTop());
/*     */           
/*  33 */           for (int m = i; m <= k; m++) {
/*  34 */             for (int n = j; n <= l; n++) {
/*  35 */               boolean bl = cylindrical.isWithinDistance(m, n);
/*  36 */               boolean bl2 = cylindrical2.isWithinDistance(m, n);
/*  37 */               if (bl != bl2)
/*  38 */                 if (bl2) {
/*  39 */                   newlyIncluded.accept(new ChunkPos(m, n));
/*     */                 } else {
/*  41 */                   justRemoved.accept(new ChunkPos(m, n));
/*     */                 }  
/*     */             } 
/*     */           }  return;
/*     */         }  }
/*     */        }
/*  47 */      oldFilter.forEach(justRemoved);
/*  48 */     newFilter.forEach(newlyIncluded);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean isWithinDistance(ChunkPos pos) {
/*  54 */     return isWithinDistance(pos.x, pos.z);
/*     */   }
/*     */   
/*     */   default boolean isWithinDistance(int x, int z) {
/*  58 */     return isWithinDistance(x, z, true);
/*     */   }
/*     */   
/*     */   boolean isWithinDistance(int paramInt1, int paramInt2, boolean paramBoolean);
/*     */   
/*     */   void forEach(Consumer<ChunkPos> paramConsumer);
/*     */   
/*     */   default boolean isWithinDistanceExcludingEdge(int x, int z) {
/*  66 */     return isWithinDistance(x, z, false);
/*     */   }
/*     */   
/*     */   static boolean isWithinDistanceExcludingEdge(int centerX, int centerZ, int viewDistance, int x, int z) {
/*  70 */     return isWithinDistance(centerX, centerZ, viewDistance, x, z, false);
/*     */   }
/*     */   
/*     */   static boolean isWithinDistance(int centerX, int centerZ, int viewDistance, int x, int z, boolean includeEdge) {
/*  74 */     int i = includeEdge ? 2 : 1;
/*  75 */     long l = Math.max(0, Math.abs(x - centerX) - i);
/*  76 */     long m = Math.max(0, Math.abs(z - centerZ) - i);
/*  77 */     long n = l * l + m * m;
/*  78 */     int j = viewDistance * viewDistance;
/*  79 */     return (n < j);
/*     */   }
/*     */   public static final class Cylindrical extends Record implements ChunkFilter {
/*     */     private final ChunkPos center;
/*     */     
/*  84 */     int getLeft() { return this.center.x - this.viewDistance - 1; } private final int viewDistance; public Cylindrical(ChunkPos chunkPos, int i) {
/*     */       this.center = chunkPos;
/*     */       this.viewDistance = i;
/*     */     } int getBottom() {
/*  88 */       return this.center.z - this.viewDistance - 1;
/*     */     }
/*     */     
/*     */     int getRight() {
/*  92 */       return this.center.x + this.viewDistance + 1;
/*     */     }
/*     */     
/*     */     int getTop() {
/*  96 */       return this.center.z + this.viewDistance + 1;
/*     */     }
/*     */     
/*     */     @VisibleForTesting
/*     */     protected boolean overlaps(Cylindrical o) {
/* 101 */       return (getLeft() <= o.getRight() && getRight() >= o.getLeft() && getBottom() <= o.getTop() && getTop() >= o.getBottom());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isWithinDistance(int x, int z, boolean includeEdge) {
/* 106 */       return ChunkFilter.isWithinDistance(this.center.x, this.center.z, this.viewDistance, x, z, includeEdge);
/*     */     }
/*     */ 
/*     */     
/*     */     public void forEach(Consumer<ChunkPos> consumer) {
/* 111 */       for (int i = getLeft(); i <= getRight(); i++) {
/* 112 */         for (int j = getBottom(); j <= getTop(); j++) {
/* 113 */           if (isWithinDistance(i, j))
/* 114 */             consumer.accept(new ChunkPos(i, j)); 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/network/ChunkFilter$Cylindrical;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/network/ChunkFilter$Cylindrical;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/network/ChunkFilter$Cylindrical;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/network/ChunkFilter$Cylindrical;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/network/ChunkFilter$Cylindrical;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/network/ChunkFilter$Cylindrical;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public ChunkPos center() {
/*     */       return this.center;
/*     */     }
/*     */     
/*     */     public int viewDistance() {
/*     */       return this.viewDistance;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ChunkFilter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */