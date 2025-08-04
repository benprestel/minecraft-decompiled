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
/*     */ final class SimpleEntry
/*     */   extends Record
/*     */   implements ChainRestrictedNeighborUpdater.Entry
/*     */ {
/*     */   private final BlockPos pos;
/*     */   private final Block sourceBlock;
/*     */   @Nullable
/*     */   private final WireOrientation orientation;
/*     */   
/*     */   SimpleEntry(BlockPos blockPos, Block block, @Nullable WireOrientation wireOrientation) {
/*     */     this.pos = blockPos;
/*     */     this.sourceBlock = block;
/*     */     this.orientation = wireOrientation;
/*     */   }
/*     */   
/*     */   public boolean update(World world) {
/* 101 */     BlockState blockState = world.getBlockState(this.pos);
/* 102 */     NeighborUpdater.tryNeighborUpdate(world, blockState, this.pos, this.sourceBlock, this.orientation, false);
/* 103 */     return false;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;
/*     */     //   0	8	1	object	Ljava/lang/Object;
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
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\ChainRestrictedNeighborUpdater$SimpleEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */