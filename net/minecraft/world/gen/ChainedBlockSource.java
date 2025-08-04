/*    */ package net.minecraft.world.gen;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
/*    */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ChainedBlockSource
/*    */   extends Record implements ChunkNoiseSampler.BlockStateSampler {
/*    */   @Nullable
/*    */   public BlockState sample(DensityFunction.NoisePos pos) {
/* 12 */     for (ChunkNoiseSampler.BlockStateSampler blockStateSampler : this.samplers) {
/* 13 */       BlockState blockState = blockStateSampler.sample(pos);
/* 14 */       if (blockState != null) {
/* 15 */         return blockState;
/*    */       }
/*    */     } 
/*    */     
/* 19 */     return null;
/*    */   }
/*    */   
/*    */   private final ChunkNoiseSampler.BlockStateSampler[] samplers;
/*    */   
/*    */   public ChainedBlockSource(ChunkNoiseSampler.BlockStateSampler[] blockStateSamplers) {
/*    */     this.samplers = blockStateSamplers;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/ChainedBlockSource;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/ChainedBlockSource;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/ChainedBlockSource;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/ChainedBlockSource;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/ChainedBlockSource;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/ChainedBlockSource;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ChunkNoiseSampler.BlockStateSampler[] samplers() {
/*    */     return this.samplers;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\ChainedBlockSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */