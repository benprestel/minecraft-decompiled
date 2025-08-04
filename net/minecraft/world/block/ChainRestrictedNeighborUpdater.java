/*     */ package net.minecraft.world.block;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChainRestrictedNeighborUpdater implements NeighborUpdater {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final World world;
/*     */   private final int maxChainDepth;
/*     */   private final ArrayDeque<Entry> queue;
/*     */   private final List<Entry> pending;
/*     */   private int depth;
/*     */   
/*     */   public ChainRestrictedNeighborUpdater(World world, int maxChainDepth) {
/*  25 */     this.queue = new ArrayDeque<>(); this.pending = new ArrayList<>(); this.depth = 0; this.world = world;
/*  26 */     this.maxChainDepth = maxChainDepth;
/*     */   }
/*     */ 
/*     */   
/*     */   public void replaceWithStateForNeighborUpdate(Direction direction, BlockState neighborState, BlockPos pos, BlockPos neighborPos, int flags, int maxUpdateDepth) {
/*  31 */     enqueue(pos, new StateReplacementEntry(direction, neighborState, pos.toImmutable(), neighborPos.toImmutable(), flags, maxUpdateDepth));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateNeighbor(BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation) {
/*  38 */     enqueue(pos, new SimpleEntry(pos, sourceBlock, orientation));
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation, boolean notify) {
/*  43 */     enqueue(pos, new StatefulEntry(state, pos.toImmutable(), sourceBlock, orientation, notify));
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateNeighbors(BlockPos pos, Block sourceBlock, @Nullable Direction except, @Nullable WireOrientation orientation) {
/*  48 */     enqueue(pos, new SixWayEntry(pos.toImmutable(), sourceBlock, orientation, except));
/*     */   }
/*     */   
/*     */   private void enqueue(BlockPos pos, Entry entry) {
/*  52 */     boolean bl = (this.depth > 0);
/*  53 */     boolean bl2 = (this.maxChainDepth >= 0 && this.depth >= this.maxChainDepth);
/*  54 */     this.depth++;
/*  55 */     if (!bl2) {
/*  56 */       if (bl) {
/*  57 */         this.pending.add(entry);
/*     */       } else {
/*  59 */         this.queue.push(entry);
/*     */       } 
/*  61 */     } else if (this.depth - 1 == this.maxChainDepth) {
/*  62 */       LOGGER.error("Too many chained neighbor updates. Skipping the rest. First skipped position: " + pos.toShortString());
/*     */     } 
/*     */     
/*  65 */     if (!bl) {
/*  66 */       runQueuedUpdates();
/*     */     }
/*     */   }
/*     */   
/*     */   private void runQueuedUpdates() {
/*     */     try {
/*  72 */       while (!this.queue.isEmpty() || !this.pending.isEmpty()) {
/*  73 */         for (int i = this.pending.size() - 1; i >= 0; i--) {
/*  74 */           this.queue.push(this.pending.get(i));
/*     */         }
/*     */         
/*  77 */         this.pending.clear();
/*  78 */         Entry entry = this.queue.peek();
/*     */         
/*  80 */         while (this.pending.isEmpty()) {
/*  81 */           if (!entry.update(this.world)) {
/*  82 */             this.queue.pop();
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } finally {
/*     */       
/*  88 */       this.queue.clear();
/*  89 */       this.pending.clear();
/*  90 */       this.depth = 0;
/*     */     } 
/*     */   }
/*     */   static final class SimpleEntry extends Record implements Entry { private final BlockPos pos; private final Block sourceBlock; @Nullable
/*     */     private final WireOrientation orientation;
/*     */     SimpleEntry(BlockPos blockPos, Block block, @Nullable WireOrientation wireOrientation) {
/*     */       this.pos = blockPos;
/*     */       this.sourceBlock = block;
/*     */       this.orientation = wireOrientation;
/*     */     }
/*     */     
/* 101 */     public boolean update(World world) { BlockState blockState = world.getBlockState(this.pos);
/* 102 */       NeighborUpdater.tryNeighborUpdate(world, blockState, this.pos, this.sourceBlock, this.orientation, false);
/* 103 */       return false; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry; } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$SimpleEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public BlockPos pos() {
/*     */       return this.pos;
/*     */     } public Block sourceBlock() {
/*     */       return this.sourceBlock;
/*     */     } @Nullable
/*     */     public WireOrientation orientation() {
/*     */       return this.orientation;
/*     */     } }
/*     */   static final class SixWayEntry implements Entry { private final BlockPos pos; private final Block sourceBlock; @Nullable
/*     */     private WireOrientation orientation; @Nullable
/*     */     private final Direction except; private int currentDirectionIndex;
/*     */     SixWayEntry(BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation, @Nullable Direction except) {
/* 117 */       this.currentDirectionIndex = 0; this.pos = pos;
/* 118 */       this.sourceBlock = sourceBlock;
/* 119 */       this.orientation = orientation;
/* 120 */       this.except = except;
/* 121 */       if (NeighborUpdater.UPDATE_ORDER[this.currentDirectionIndex] == except) {
/* 122 */         this.currentDirectionIndex++;
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean update(World world) {
/* 128 */       Direction direction = NeighborUpdater.UPDATE_ORDER[this.currentDirectionIndex++];
/* 129 */       BlockPos blockPos = this.pos.offset(direction);
/* 130 */       BlockState blockState = world.getBlockState(blockPos);
/* 131 */       WireOrientation wireOrientation = null;
/* 132 */       if (world.getEnabledFeatures().contains(FeatureFlags.REDSTONE_EXPERIMENTS)) {
/* 133 */         if (this.orientation == null) {
/* 134 */           this.orientation = OrientationHelper.getEmissionOrientation(world, (this.except == null) ? null : this.except.getOpposite(), null);
/*     */         }
/*     */         
/* 137 */         wireOrientation = this.orientation.withFront(direction);
/*     */       } 
/*     */       
/* 140 */       NeighborUpdater.tryNeighborUpdate(world, blockState, blockPos, this.sourceBlock, wireOrientation, false);
/* 141 */       if (this.currentDirectionIndex < NeighborUpdater.UPDATE_ORDER.length && NeighborUpdater.UPDATE_ORDER[this.currentDirectionIndex] == this.except) {
/* 142 */         this.currentDirectionIndex++;
/*     */       }
/*     */       
/* 145 */       return (this.currentDirectionIndex < NeighborUpdater.UPDATE_ORDER.length); } }
/*     */   
/*     */   private static final class StateReplacementEntry extends Record implements Entry
/*     */   {
/*     */     private final Direction direction;
/*     */     private final BlockState neighborState;
/*     */     private final BlockPos pos; private final BlockPos neighborPos; private final int updateFlags; private final int updateLimit; StateReplacementEntry(Direction direction, BlockState blockState, BlockPos blockPos, BlockPos blockPos2, int i, int j) { this.direction = direction; this.neighborState = blockState; this.pos = blockPos; this.neighborPos = blockPos2;
/*     */       this.updateFlags = i;
/*     */       this.updateLimit = j; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StateReplacementEntry;
/* 153 */       //   0	8	1	object	Ljava/lang/Object; } public Direction direction() { return this.direction; } public BlockState neighborState() { return this.neighborState; } public boolean update(World world) { NeighborUpdater.replaceWithStateForNeighborUpdate((WorldAccess)world, this.direction, this.pos, this.neighborPos, this.neighborState, this.updateFlags, this.updateLimit);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 163 */       return false; } public BlockPos pos() { return this.pos; } public BlockPos neighborPos() { return this.neighborPos; } public int updateFlags() { return this.updateFlags; } public int updateLimit() { return this.updateLimit; } } static final class StatefulEntry extends Record implements Entry { public boolean update(World world) { NeighborUpdater.tryNeighborUpdate(world, this.state, this.pos, this.sourceBlock, this.orientation, this.movedByPiston); return false; }
/*     */ 
/*     */     
/*     */     private final BlockState state;
/*     */     private final BlockPos pos;
/*     */     private final Block sourceBlock;
/*     */     @Nullable
/*     */     private final WireOrientation orientation;
/*     */     private final boolean movedByPiston;
/*     */     
/*     */     StatefulEntry(BlockState blockState, BlockPos blockPos, Block block, @Nullable WireOrientation wireOrientation, boolean bl) {
/*     */       this.state = blockState;
/*     */       this.pos = blockPos;
/*     */       this.sourceBlock = block;
/*     */       this.orientation = wireOrientation;
/*     */       this.movedByPiston = bl;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/block/ChainRestrictedNeighborUpdater$StatefulEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockState state() {
/*     */       return this.state;
/*     */     }
/*     */     
/*     */     public BlockPos pos() {
/*     */       return this.pos;
/*     */     }
/*     */     
/*     */     public Block sourceBlock() {
/*     */       return this.sourceBlock;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public WireOrientation orientation() {
/*     */       return this.orientation;
/*     */     }
/*     */     
/*     */     public boolean movedByPiston() {
/*     */       return this.movedByPiston;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static interface Entry {
/*     */     boolean update(World param1World);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\ChainRestrictedNeighborUpdater.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */