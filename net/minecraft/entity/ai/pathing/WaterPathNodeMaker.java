/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.chunk.ChunkCache;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WaterPathNodeMaker
/*     */   extends PathNodeMaker {
/*     */   private final boolean canJumpOutOfWater;
/*     */   private final Long2ObjectMap<PathNodeType> nodePosToType;
/*     */   
/*     */   public WaterPathNodeMaker(boolean canJumpOutOfWater) {
/*  23 */     this.nodePosToType = (Long2ObjectMap<PathNodeType>)new Long2ObjectOpenHashMap(); this.canJumpOutOfWater = canJumpOutOfWater;
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(ChunkCache cachedWorld, MobEntity entity) {
/*  28 */     super.init(cachedWorld, entity);
/*  29 */     this.nodePosToType.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  34 */     super.clear();
/*  35 */     this.nodePosToType.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNode getStart() {
/*  40 */     return getNode(MathHelper.floor((this.entity.getBoundingBox()).minX), MathHelper.floor((this.entity.getBoundingBox()).minY + 0.5D), MathHelper.floor((this.entity.getBoundingBox()).minZ));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TargetPathNode getNode(double x, double y, double z) {
/*  49 */     return createNode(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSuccessors(PathNode[] successors, PathNode node) {
/*  54 */     int i = 0;
/*  55 */     Map<Direction, PathNode> map = Maps.newEnumMap(Direction.class);
/*     */     
/*  57 */     for (Direction direction : Direction.values()) {
/*  58 */       PathNode pathNode = getPassableNode(node.x + direction.getOffsetX(), node.y + direction.getOffsetY(), node.z + direction.getOffsetZ());
/*  59 */       map.put(direction, pathNode);
/*  60 */       if (hasNotVisited(pathNode)) {
/*  61 */         successors[i++] = pathNode;
/*     */       }
/*     */     } 
/*     */     
/*  65 */     for (Direction direction2 : Direction.Type.HORIZONTAL) {
/*  66 */       Direction direction3 = direction2.rotateYClockwise();
/*  67 */       if (hasPenalty(map.get(direction2)) && hasPenalty(map.get(direction3))) {
/*  68 */         PathNode pathNode2 = getPassableNode(node.x + direction2.getOffsetX() + direction3.getOffsetX(), node.y, node.z + direction2.getOffsetZ() + direction3.getOffsetZ());
/*     */ 
/*     */         
/*  71 */         if (hasNotVisited(pathNode2)) {
/*  72 */           successors[i++] = pathNode2;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  77 */     return i;
/*     */   }
/*     */   
/*     */   protected boolean hasNotVisited(@Nullable PathNode node) {
/*  81 */     return (node != null && !node.visited);
/*     */   }
/*     */   
/*     */   private static boolean hasPenalty(@Nullable PathNode node) {
/*  85 */     return (node != null && node.penalty >= 0.0F);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected PathNode getPassableNode(int x, int y, int z) {
/*  90 */     PathNode pathNode = null;
/*  91 */     PathNodeType pathNodeType = addPathNodePos(x, y, z);
/*  92 */     if ((this.canJumpOutOfWater && pathNodeType == PathNodeType.BREACH) || pathNodeType == PathNodeType.WATER) {
/*  93 */       float f = this.entity.getPathfindingPenalty(pathNodeType);
/*     */       
/*  95 */       pathNode = getNode(x, y, z);
/*  96 */       pathNode.type = pathNodeType;
/*  97 */       pathNode.penalty = Math.max(pathNode.penalty, f);
/*  98 */       if (f >= 0.0F && this.context.getWorld().getFluidState(new BlockPos(x, y, z)).isEmpty()) {
/*  99 */         pathNode.penalty += 8.0F;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 104 */     return pathNode;
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNodeType addPathNodePos(int x, int y, int z) {
/* 109 */     return (PathNodeType)this.nodePosToType.computeIfAbsent(BlockPos.asLong(x, y, z), pos -> getDefaultNodeType(this.context, i, j, k));
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) {
/* 114 */     return getNodeType(context, x, y, z, this.entity);
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNodeType getNodeType(PathContext context, int x, int y, int z, MobEntity mob) {
/* 119 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 121 */     for (int i = x; i < x + this.entityBlockXSize; i++) {
/* 122 */       for (int j = y; j < y + this.entityBlockYSize; j++) {
/* 123 */         for (int k = z; k < z + this.entityBlockZSize; k++) {
/* 124 */           BlockState blockState = context.getBlockState((BlockPos)mutable.set(i, j, k));
/* 125 */           FluidState fluidState = blockState.getFluidState();
/* 126 */           if (fluidState.isEmpty() && blockState.canPathfindThrough(NavigationType.WATER) && blockState.isAir()) {
/* 127 */             return PathNodeType.BREACH;
/*     */           }
/*     */           
/* 130 */           if (!fluidState.isIn(FluidTags.WATER)) {
/* 131 */             return PathNodeType.BLOCKED;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 137 */     BlockState blockState2 = context.getBlockState((BlockPos)mutable);
/* 138 */     return blockState2.canPathfindThrough(NavigationType.WATER) ? PathNodeType.WATER : PathNodeType.BLOCKED;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\WaterPathNodeMaker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */