/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.chunk.ChunkCache;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BirdPathNodeMaker
/*     */   extends LandPathNodeMaker
/*     */ {
/*     */   private final Long2ObjectMap<PathNodeType> pathNodes = (Long2ObjectMap<PathNodeType>)new Long2ObjectOpenHashMap();
/*     */   private static final float field_49843 = 1.0F;
/*     */   private static final float field_41681 = 1.1F;
/*     */   private static final int field_41682 = 10;
/*     */   
/*     */   public void init(ChunkCache cachedWorld, MobEntity entity) {
/*  24 */     super.init(cachedWorld, entity);
/*  25 */     this.pathNodes.clear();
/*  26 */     entity.onStartPathfinding();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  31 */     this.entity.onFinishPathfinding();
/*  32 */     this.pathNodes.clear();
/*  33 */     super.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNode getStart() {
/*     */     int i;
/*  39 */     if (canSwim() && this.entity.isTouchingWater()) {
/*  40 */       i = this.entity.getBlockY();
/*  41 */       BlockPos.Mutable mutable = new BlockPos.Mutable(this.entity.getX(), i, this.entity.getZ());
/*     */       
/*  43 */       for (BlockState blockState = this.context.getBlockState((BlockPos)mutable); blockState.isOf(Blocks.WATER); blockState = this.context.getBlockState((BlockPos)mutable)) {
/*  44 */         mutable.set(this.entity.getX(), ++i, this.entity.getZ());
/*     */       }
/*     */     } else {
/*  47 */       i = MathHelper.floor(this.entity.getY() + 0.5D);
/*     */     } 
/*     */     
/*  50 */     BlockPos blockPos = BlockPos.ofFloored(this.entity.getX(), i, this.entity.getZ());
/*  51 */     if (!canPathThrough(blockPos)) {
/*  52 */       for (BlockPos blockPos2 : getPotentialEscapePositions(this.entity)) {
/*  53 */         if (canPathThrough(blockPos2)) {
/*  54 */           return getStart(blockPos2);
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  59 */     return getStart(blockPos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathThrough(BlockPos pos) {
/*  64 */     PathNodeType pathNodeType = getNodeType(pos.getX(), pos.getY(), pos.getZ());
/*  65 */     return (this.entity.getPathfindingPenalty(pathNodeType) >= 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public TargetPathNode getNode(double x, double y, double z) {
/*  70 */     return createNode(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSuccessors(PathNode[] successors, PathNode node) {
/*  75 */     int i = 0;
/*  76 */     PathNode pathNode = getPassableNode(node.x, node.y, node.z + 1);
/*  77 */     if (unvisited(pathNode)) {
/*  78 */       successors[i++] = pathNode;
/*     */     }
/*     */     
/*  81 */     PathNode pathNode2 = getPassableNode(node.x - 1, node.y, node.z);
/*  82 */     if (unvisited(pathNode2)) {
/*  83 */       successors[i++] = pathNode2;
/*     */     }
/*     */     
/*  86 */     PathNode pathNode3 = getPassableNode(node.x + 1, node.y, node.z);
/*  87 */     if (unvisited(pathNode3)) {
/*  88 */       successors[i++] = pathNode3;
/*     */     }
/*     */     
/*  91 */     PathNode pathNode4 = getPassableNode(node.x, node.y, node.z - 1);
/*  92 */     if (unvisited(pathNode4)) {
/*  93 */       successors[i++] = pathNode4;
/*     */     }
/*     */     
/*  96 */     PathNode pathNode5 = getPassableNode(node.x, node.y + 1, node.z);
/*  97 */     if (unvisited(pathNode5)) {
/*  98 */       successors[i++] = pathNode5;
/*     */     }
/*     */     
/* 101 */     PathNode pathNode6 = getPassableNode(node.x, node.y - 1, node.z);
/* 102 */     if (unvisited(pathNode6)) {
/* 103 */       successors[i++] = pathNode6;
/*     */     }
/*     */     
/* 106 */     PathNode pathNode7 = getPassableNode(node.x, node.y + 1, node.z + 1);
/* 107 */     if (unvisited(pathNode7) && isPassable(pathNode) && isPassable(pathNode5)) {
/* 108 */       successors[i++] = pathNode7;
/*     */     }
/*     */     
/* 111 */     PathNode pathNode8 = getPassableNode(node.x - 1, node.y + 1, node.z);
/* 112 */     if (unvisited(pathNode8) && isPassable(pathNode2) && isPassable(pathNode5)) {
/* 113 */       successors[i++] = pathNode8;
/*     */     }
/*     */     
/* 116 */     PathNode pathNode9 = getPassableNode(node.x + 1, node.y + 1, node.z);
/* 117 */     if (unvisited(pathNode9) && isPassable(pathNode3) && isPassable(pathNode5)) {
/* 118 */       successors[i++] = pathNode9;
/*     */     }
/*     */     
/* 121 */     PathNode pathNode10 = getPassableNode(node.x, node.y + 1, node.z - 1);
/* 122 */     if (unvisited(pathNode10) && isPassable(pathNode4) && isPassable(pathNode5)) {
/* 123 */       successors[i++] = pathNode10;
/*     */     }
/*     */     
/* 126 */     PathNode pathNode11 = getPassableNode(node.x, node.y - 1, node.z + 1);
/* 127 */     if (unvisited(pathNode11) && isPassable(pathNode) && isPassable(pathNode6)) {
/* 128 */       successors[i++] = pathNode11;
/*     */     }
/*     */     
/* 131 */     PathNode pathNode12 = getPassableNode(node.x - 1, node.y - 1, node.z);
/* 132 */     if (unvisited(pathNode12) && isPassable(pathNode2) && isPassable(pathNode6)) {
/* 133 */       successors[i++] = pathNode12;
/*     */     }
/*     */     
/* 136 */     PathNode pathNode13 = getPassableNode(node.x + 1, node.y - 1, node.z);
/* 137 */     if (unvisited(pathNode13) && isPassable(pathNode3) && isPassable(pathNode6)) {
/* 138 */       successors[i++] = pathNode13;
/*     */     }
/*     */     
/* 141 */     PathNode pathNode14 = getPassableNode(node.x, node.y - 1, node.z - 1);
/* 142 */     if (unvisited(pathNode14) && isPassable(pathNode4) && isPassable(pathNode6)) {
/* 143 */       successors[i++] = pathNode14;
/*     */     }
/*     */     
/* 146 */     PathNode pathNode15 = getPassableNode(node.x + 1, node.y, node.z - 1);
/* 147 */     if (unvisited(pathNode15) && isPassable(pathNode4) && isPassable(pathNode3)) {
/* 148 */       successors[i++] = pathNode15;
/*     */     }
/*     */     
/* 151 */     PathNode pathNode16 = getPassableNode(node.x + 1, node.y, node.z + 1);
/* 152 */     if (unvisited(pathNode16) && isPassable(pathNode) && isPassable(pathNode3)) {
/* 153 */       successors[i++] = pathNode16;
/*     */     }
/*     */     
/* 156 */     PathNode pathNode17 = getPassableNode(node.x - 1, node.y, node.z - 1);
/* 157 */     if (unvisited(pathNode17) && isPassable(pathNode4) && isPassable(pathNode2)) {
/* 158 */       successors[i++] = pathNode17;
/*     */     }
/*     */     
/* 161 */     PathNode pathNode18 = getPassableNode(node.x - 1, node.y, node.z + 1);
/* 162 */     if (unvisited(pathNode18) && isPassable(pathNode) && isPassable(pathNode2)) {
/* 163 */       successors[i++] = pathNode18;
/*     */     }
/*     */     
/* 166 */     PathNode pathNode19 = getPassableNode(node.x + 1, node.y + 1, node.z - 1);
/* 167 */     if (unvisited(pathNode19) && isPassable(pathNode15) && isPassable(pathNode4) && isPassable(pathNode3) && isPassable(pathNode5) && isPassable(pathNode10) && isPassable(pathNode9))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 174 */       successors[i++] = pathNode19;
/*     */     }
/*     */     
/* 177 */     PathNode pathNode20 = getPassableNode(node.x + 1, node.y + 1, node.z + 1);
/* 178 */     if (unvisited(pathNode20) && isPassable(pathNode16) && isPassable(pathNode) && isPassable(pathNode3) && isPassable(pathNode5) && isPassable(pathNode7) && isPassable(pathNode9))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 185 */       successors[i++] = pathNode20;
/*     */     }
/*     */     
/* 188 */     PathNode pathNode21 = getPassableNode(node.x - 1, node.y + 1, node.z - 1);
/* 189 */     if (unvisited(pathNode21) && isPassable(pathNode17) && isPassable(pathNode4) && isPassable(pathNode2) && isPassable(pathNode5) && isPassable(pathNode10) && isPassable(pathNode8))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 196 */       successors[i++] = pathNode21;
/*     */     }
/*     */     
/* 199 */     PathNode pathNode22 = getPassableNode(node.x - 1, node.y + 1, node.z + 1);
/* 200 */     if (unvisited(pathNode22) && isPassable(pathNode18) && isPassable(pathNode) && isPassable(pathNode2) && isPassable(pathNode5) && isPassable(pathNode7) && isPassable(pathNode8))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 207 */       successors[i++] = pathNode22;
/*     */     }
/*     */     
/* 210 */     PathNode pathNode23 = getPassableNode(node.x + 1, node.y - 1, node.z - 1);
/* 211 */     if (unvisited(pathNode23) && isPassable(pathNode15) && isPassable(pathNode4) && isPassable(pathNode3) && isPassable(pathNode6) && isPassable(pathNode14) && isPassable(pathNode13))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 218 */       successors[i++] = pathNode23;
/*     */     }
/*     */     
/* 221 */     PathNode pathNode24 = getPassableNode(node.x + 1, node.y - 1, node.z + 1);
/* 222 */     if (unvisited(pathNode24) && isPassable(pathNode16) && isPassable(pathNode) && isPassable(pathNode3) && isPassable(pathNode6) && isPassable(pathNode11) && isPassable(pathNode13))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 229 */       successors[i++] = pathNode24;
/*     */     }
/*     */     
/* 232 */     PathNode pathNode25 = getPassableNode(node.x - 1, node.y - 1, node.z - 1);
/* 233 */     if (unvisited(pathNode25) && isPassable(pathNode17) && isPassable(pathNode4) && isPassable(pathNode2) && isPassable(pathNode6) && isPassable(pathNode14) && isPassable(pathNode12))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 240 */       successors[i++] = pathNode25;
/*     */     }
/*     */     
/* 243 */     PathNode pathNode26 = getPassableNode(node.x - 1, node.y - 1, node.z + 1);
/* 244 */     if (unvisited(pathNode26) && isPassable(pathNode18) && isPassable(pathNode) && isPassable(pathNode2) && isPassable(pathNode6) && isPassable(pathNode11) && isPassable(pathNode12))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 251 */       successors[i++] = pathNode26;
/*     */     }
/*     */     
/* 254 */     return i;
/*     */   }
/*     */   
/*     */   private boolean isPassable(@Nullable PathNode node) {
/* 258 */     return (node != null && node.penalty >= 0.0F);
/*     */   }
/*     */   
/*     */   private boolean unvisited(@Nullable PathNode node) {
/* 262 */     return (node != null && !node.visited);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected PathNode getPassableNode(int x, int y, int z) {
/* 267 */     PathNode pathNode = null;
/* 268 */     PathNodeType pathNodeType = getNodeType(x, y, z);
/* 269 */     float f = this.entity.getPathfindingPenalty(pathNodeType);
/* 270 */     if (f >= 0.0F) {
/* 271 */       pathNode = getNode(x, y, z);
/* 272 */       pathNode.type = pathNodeType;
/* 273 */       pathNode.penalty = Math.max(pathNode.penalty, f);
/* 274 */       if (pathNodeType == PathNodeType.WALKABLE) {
/* 275 */         pathNode.penalty++;
/*     */       }
/*     */     } 
/*     */     
/* 279 */     return pathNode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected PathNodeType getNodeType(int x, int y, int z) {
/* 285 */     return (PathNodeType)this.pathNodes.computeIfAbsent(BlockPos.asLong(x, y, z), pos -> getNodeType(this.context, i, j, k, this.entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) {
/* 290 */     PathNodeType pathNodeType = context.getNodeType(x, y, z);
/* 291 */     if (pathNodeType == PathNodeType.OPEN && y >= context.getWorld().getBottomY() + 1) {
/* 292 */       BlockPos blockPos = new BlockPos(x, y - 1, z);
/* 293 */       PathNodeType pathNodeType2 = context.getNodeType(blockPos.getX(), blockPos.getY(), blockPos.getZ());
/* 294 */       if (pathNodeType2 == PathNodeType.DAMAGE_FIRE || pathNodeType2 == PathNodeType.LAVA) {
/* 295 */         pathNodeType = PathNodeType.DAMAGE_FIRE;
/* 296 */       } else if (pathNodeType2 == PathNodeType.DAMAGE_OTHER) {
/* 297 */         pathNodeType = PathNodeType.DAMAGE_OTHER;
/* 298 */       } else if (pathNodeType2 == PathNodeType.COCOA) {
/* 299 */         pathNodeType = PathNodeType.COCOA;
/* 300 */       } else if (pathNodeType2 == PathNodeType.FENCE) {
/* 301 */         if (!blockPos.equals(context.getEntityPos())) {
/* 302 */           pathNodeType = PathNodeType.FENCE;
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 307 */         pathNodeType = (pathNodeType2 == PathNodeType.WALKABLE || pathNodeType2 == PathNodeType.OPEN || pathNodeType2 == PathNodeType.WATER) ? PathNodeType.OPEN : PathNodeType.WALKABLE;
/*     */       } 
/*     */     } 
/*     */     
/* 311 */     if (pathNodeType == PathNodeType.WALKABLE || pathNodeType == PathNodeType.OPEN) {
/* 312 */       pathNodeType = getNodeTypeFromNeighbors(context, x, y, z, pathNodeType);
/*     */     }
/*     */     
/* 315 */     return pathNodeType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Iterable<BlockPos> getPotentialEscapePositions(MobEntity entity) {
/* 325 */     Box box = entity.getBoundingBox();
/* 326 */     boolean bl = (box.getAverageSideLength() < 1.0D);
/* 327 */     if (!bl) {
/* 328 */       return List.of(
/* 329 */           BlockPos.ofFloored(box.minX, entity.getBlockY(), box.minZ), 
/* 330 */           BlockPos.ofFloored(box.minX, entity.getBlockY(), box.maxZ), 
/* 331 */           BlockPos.ofFloored(box.maxX, entity.getBlockY(), box.minZ), 
/* 332 */           BlockPos.ofFloored(box.maxX, entity.getBlockY(), box.maxZ));
/*     */     }
/*     */     
/* 335 */     double d = Math.max(0.0D, 1.100000023841858D - box.getLengthZ());
/* 336 */     double e = Math.max(0.0D, 1.100000023841858D - box.getLengthX());
/* 337 */     double f = Math.max(0.0D, 1.100000023841858D - box.getLengthY());
/* 338 */     Box box2 = box.expand(e, f, d);
/* 339 */     return BlockPos.iterateRandomly(entity.getRandom(), 10, 
/*     */ 
/*     */         
/* 342 */         MathHelper.floor(box2.minX), MathHelper.floor(box2.minY), MathHelper.floor(box2.minZ), 
/*     */ 
/*     */         
/* 345 */         MathHelper.floor(box2.maxX), MathHelper.floor(box2.maxY), MathHelper.floor(box2.maxZ));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\BirdPathNodeMaker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */