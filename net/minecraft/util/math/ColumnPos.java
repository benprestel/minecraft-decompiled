/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ public final class ColumnPos extends Record {
/*    */   private final int x;
/*    */   private final int z;
/*    */   
/*    */   public ChunkPos toChunkPos() {
/*  8 */     return new ChunkPos(ChunkSectionPos.getSectionCoord(this.x), ChunkSectionPos.getSectionCoord(this.z)); } private static final long field_29757 = 32L; private static final long field_29758 = 4294967295L; public ColumnPos(int i, int j) {
/*    */     this.x = i;
/*    */     this.z = j;
/*    */   } public long pack() {
/* 12 */     return pack(this.x, this.z);
/*    */   }
/*    */   
/*    */   public static long pack(int x, int z) {
/* 16 */     return x & 0xFFFFFFFFL | (z & 0xFFFFFFFFL) << 32L;
/*    */   }
/*    */   
/*    */   public static int getX(long packed) {
/* 20 */     return (int)(packed & 0xFFFFFFFFL);
/*    */   }
/*    */   
/*    */   public static int getZ(long packed) {
/* 24 */     return (int)(packed >>> 32L & 0xFFFFFFFFL);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 28 */     return "[" + this.x + ", " + this.z + "]";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 32 */     return ChunkPos.hashCode(this.x, this.z);
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/ColumnPos;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/math/ColumnPos;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int x() {
/*    */     return this.x;
/*    */   }
/*    */   
/*    */   public int z() {
/*    */     return this.z;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\ColumnPos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */