/*   */ package net.minecraft.util.math;
/*   */ 
/*   */ import net.minecraft.block.BlockState;
/*   */ import net.minecraft.block.entity.DispenserBlockEntity;
/*   */ import net.minecraft.server.world.ServerWorld;
/*   */ 
/*   */ public final class BlockPointer extends Record {
/*   */   public Vec3d centerPos() {
/* 9 */     return this.pos.toCenterPos();
/*   */   }
/*   */   
/*   */   private final ServerWorld world;
/*   */   private final BlockPos pos;
/*   */   private final BlockState state;
/*   */   private final DispenserBlockEntity blockEntity;
/*   */   
/*   */   public BlockPointer(ServerWorld serverWorld, BlockPos blockPos, BlockState blockState, DispenserBlockEntity dispenserBlockEntity) {
/*   */     this.world = serverWorld;
/*   */     this.pos = blockPos;
/*   */     this.state = blockState;
/*   */     this.blockEntity = dispenserBlockEntity;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/BlockPointer;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/math/BlockPointer;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/BlockPointer;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/math/BlockPointer;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/BlockPointer;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/util/math/BlockPointer;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public ServerWorld world() {
/*   */     return this.world;
/*   */   }
/*   */   
/*   */   public BlockPos pos() {
/*   */     return this.pos;
/*   */   }
/*   */   
/*   */   public BlockState state() {
/*   */     return this.state;
/*   */   }
/*   */   
/*   */   public DispenserBlockEntity blockEntity() {
/*   */     return this.blockEntity;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\BlockPointer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */