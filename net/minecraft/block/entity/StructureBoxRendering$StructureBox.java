/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ 
/*    */ public final class StructureBox
/*    */   extends Record
/*    */ {
/*    */   private final BlockPos localPos;
/*    */   private final Vec3i size;
/*    */   
/*    */   public StructureBox(BlockPos blockPos, Vec3i vec3i) {
/*    */     this.localPos = blockPos;
/*    */     this.size = vec3i;
/*    */   }
/*    */   
/*    */   public static StructureBox create(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/* 19 */     int i = Math.min(minX, maxX);
/* 20 */     int j = Math.min(minY, maxY);
/* 21 */     int k = Math.min(minZ, maxZ);
/* 22 */     return new StructureBox(new BlockPos(i, j, k), new Vec3i(Math.max(minX, maxX) - i, Math.max(minY, maxY) - j, Math.max(minZ, maxZ) - k));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/entity/StructureBoxRendering$StructureBox;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/entity/StructureBoxRendering$StructureBox;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/entity/StructureBoxRendering$StructureBox;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/entity/StructureBoxRendering$StructureBox;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/entity/StructureBoxRendering$StructureBox;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/block/entity/StructureBoxRendering$StructureBox;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos localPos() {
/*    */     return this.localPos;
/*    */   }
/*    */   
/*    */   public Vec3i size() {
/*    */     return this.size;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\StructureBoxRendering$StructureBox.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */