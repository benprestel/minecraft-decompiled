/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Cylindrical
/*     */   extends Record
/*     */   implements ChunkFilter
/*     */ {
/*     */   private final ChunkPos center;
/*     */   private final int viewDistance;
/*     */   
/*     */   public Cylindrical(ChunkPos chunkPos, int i) {
/*     */     this.center = chunkPos;
/*     */     this.viewDistance = i;
/*     */   }
/*     */   
/*     */   int getLeft() {
/*  84 */     return this.center.x - this.viewDistance - 1;
/*     */   }
/*     */   
/*     */   int getBottom() {
/*  88 */     return this.center.z - this.viewDistance - 1;
/*     */   }
/*     */   
/*     */   int getRight() {
/*  92 */     return this.center.x + this.viewDistance + 1;
/*     */   }
/*     */   
/*     */   int getTop() {
/*  96 */     return this.center.z + this.viewDistance + 1;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   protected boolean overlaps(Cylindrical o) {
/* 101 */     return (getLeft() <= o.getRight() && getRight() >= o.getLeft() && getBottom() <= o.getTop() && getTop() >= o.getBottom());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isWithinDistance(int x, int z, boolean includeEdge) {
/* 106 */     return ChunkFilter.isWithinDistance(this.center.x, this.center.z, this.viewDistance, x, z, includeEdge);
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEach(Consumer<ChunkPos> consumer) {
/* 111 */     for (int i = getLeft(); i <= getRight(); i++) {
/* 112 */       for (int j = getBottom(); j <= getTop(); j++) {
/* 113 */         if (isWithinDistance(i, j))
/* 114 */           consumer.accept(new ChunkPos(i, j)); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/network/ChunkFilter$Cylindrical;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/server/network/ChunkFilter$Cylindrical;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/network/ChunkFilter$Cylindrical;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/server/network/ChunkFilter$Cylindrical;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/network/ChunkFilter$Cylindrical;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/server/network/ChunkFilter$Cylindrical;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public ChunkPos center() {
/*     */     return this.center;
/*     */   }
/*     */   
/*     */   public int viewDistance() {
/*     */     return this.viewDistance;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ChunkFilter$Cylindrical.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */