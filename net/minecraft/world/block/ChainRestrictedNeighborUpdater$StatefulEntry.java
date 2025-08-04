/*     */ package net.minecraft.world.block;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class StatefulEntry
/*     */   extends Record
/*     */   implements ChainRestrictedNeighborUpdater.Entry
/*     */ {
/*     */   private final BlockState state;
/*     */   private final BlockPos pos;
/*     */   private final Block sourceBlock;
/*     */   @Nullable
/*     */   private final WireOrientation orientation;
/*     */   private final boolean movedByPiston;
/*     */   
/*     */   StatefulEntry(BlockState blockState, BlockPos blockPos, Block block, @Nullable WireOrientation wireOrientation, boolean bl) {
/*     */     this.state = blockState;
/*     */     this.pos = blockPos;
/*     */     this.sourceBlock = block;
/*     */     this.orientation = wireOrientation;
/*     */     this.movedByPiston = bl;
/*     */   }
/*     */   
/*     */   public boolean update(World world) {
/* 162 */     NeighborUpdater.tryNeighborUpdate(world, this.state, this.pos, this.sourceBlock, this.orientation, this.movedByPiston);
/* 163 */     return false;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public BlockState state() {
/*     */     return this.state;
/*     */   }
/*     */   
/*     */   public BlockPos pos() {
/*     */     return this.pos;
/*     */   }
/*     */   
/*     */   public Block sourceBlock() {
/*     */     return this.sourceBlock;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public WireOrientation orientation() {
/*     */     return this.orientation;
/*     */   }
/*     */   
/*     */   public boolean movedByPiston() {
/*     */     return this.movedByPiston;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\ChainRestrictedNeighborUpdater$StatefulEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */