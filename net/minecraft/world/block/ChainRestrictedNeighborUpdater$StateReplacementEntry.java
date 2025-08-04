/*     */ package net.minecraft.world.block;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class StateReplacementEntry
/*     */   extends Record
/*     */   implements ChainRestrictedNeighborUpdater.Entry
/*     */ {
/*     */   private final Direction direction;
/*     */   private final BlockState neighborState;
/*     */   private final BlockPos pos;
/*     */   private final BlockPos neighborPos;
/*     */   private final int updateFlags;
/*     */   private final int updateLimit;
/*     */   
/*     */   StateReplacementEntry(Direction direction, BlockState blockState, BlockPos blockPos, BlockPos blockPos2, int i, int j) {
/*     */     this.direction = direction;
/*     */     this.neighborState = blockState;
/*     */     this.pos = blockPos;
/*     */     this.neighborPos = blockPos2;
/*     */     this.updateFlags = i;
/*     */     this.updateLimit = j;
/*     */   }
/*     */   
/*     */   public boolean update(World world) {
/* 153 */     NeighborUpdater.replaceWithStateForNeighborUpdate((WorldAccess)world, this.direction, this.pos, this.neighborPos, this.neighborState, this.updateFlags, this.updateLimit);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 163 */     return false;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Direction direction() {
/*     */     return this.direction;
/*     */   }
/*     */   
/*     */   public BlockState neighborState() {
/*     */     return this.neighborState;
/*     */   }
/*     */   
/*     */   public BlockPos pos() {
/*     */     return this.pos;
/*     */   }
/*     */   
/*     */   public BlockPos neighborPos() {
/*     */     return this.neighborPos;
/*     */   }
/*     */   
/*     */   public int updateFlags() {
/*     */     return this.updateFlags;
/*     */   }
/*     */   
/*     */   public int updateLimit() {
/*     */     return this.updateLimit;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\ChainRestrictedNeighborUpdater$StateReplacementEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */