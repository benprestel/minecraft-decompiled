/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.chunk.ChunkCache;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AmphibiousPathNodeMaker extends LandPathNodeMaker {
/*     */   private final boolean penalizeDeepWater;
/*     */   private float oldWalkablePenalty;
/*     */   private float oldWaterBorderPenalty;
/*     */   
/*     */   public AmphibiousPathNodeMaker(boolean penalizeDeepWater) {
/*  16 */     this.penalizeDeepWater = penalizeDeepWater;
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(ChunkCache cachedWorld, MobEntity entity) {
/*  21 */     super.init(cachedWorld, entity);
/*  22 */     entity.setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*  23 */     this.oldWalkablePenalty = entity.getPathfindingPenalty(PathNodeType.WALKABLE);
/*  24 */     entity.setPathfindingPenalty(PathNodeType.WALKABLE, 6.0F);
/*  25 */     this.oldWaterBorderPenalty = entity.getPathfindingPenalty(PathNodeType.WATER_BORDER);
/*  26 */     entity.setPathfindingPenalty(PathNodeType.WATER_BORDER, 4.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  31 */     this.entity.setPathfindingPenalty(PathNodeType.WALKABLE, this.oldWalkablePenalty);
/*  32 */     this.entity.setPathfindingPenalty(PathNodeType.WATER_BORDER, this.oldWaterBorderPenalty);
/*  33 */     super.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNode getStart() {
/*  38 */     if (!this.entity.isTouchingWater())
/*  39 */       return super.getStart(); 
/*  40 */     return getStart(new BlockPos(MathHelper.floor((this.entity.getBoundingBox()).minX), MathHelper.floor((this.entity.getBoundingBox()).minY + 0.5D), MathHelper.floor((this.entity.getBoundingBox()).minZ)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TargetPathNode getNode(double x, double y, double z) {
/*  51 */     return createNode(x, y + 0.5D, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSuccessors(PathNode[] successors, PathNode node) {
/*  56 */     int j, i = super.getSuccessors(successors, node);
/*  57 */     PathNodeType pathNodeType = getNodeType(node.x, node.y + 1, node.z);
/*  58 */     PathNodeType pathNodeType2 = getNodeType(node.x, node.y, node.z);
/*     */     
/*  60 */     if (this.entity.getPathfindingPenalty(pathNodeType) >= 0.0F && pathNodeType2 != PathNodeType.STICKY_HONEY) {
/*  61 */       j = MathHelper.floor(Math.max(1.0F, this.entity.getStepHeight()));
/*     */     } else {
/*  63 */       j = 0;
/*     */     } 
/*     */     
/*  66 */     double d = getFeetY(new BlockPos(node.x, node.y, node.z));
/*  67 */     PathNode pathNode = getPathNode(node.x, node.y + 1, node.z, Math.max(0, j - 1), d, Direction.UP, pathNodeType2);
/*  68 */     PathNode pathNode2 = getPathNode(node.x, node.y - 1, node.z, j, d, Direction.DOWN, pathNodeType2);
/*  69 */     if (isValidAquaticAdjacentSuccessor(pathNode, node)) {
/*  70 */       successors[i++] = pathNode;
/*     */     }
/*     */     
/*  73 */     if (isValidAquaticAdjacentSuccessor(pathNode2, node) && pathNodeType2 != PathNodeType.TRAPDOOR) {
/*  74 */       successors[i++] = pathNode2;
/*     */     }
/*     */     
/*  77 */     for (int k = 0; k < i; k++) {
/*  78 */       PathNode pathNode3 = successors[k];
/*  79 */       if (pathNode3.type == PathNodeType.WATER && this.penalizeDeepWater && pathNode3.y < this.entity.getWorld().getSeaLevel() - 10) {
/*  80 */         pathNode3.penalty++;
/*     */       }
/*     */     } 
/*     */     
/*  84 */     return i;
/*     */   }
/*     */   
/*     */   private boolean isValidAquaticAdjacentSuccessor(@Nullable PathNode node, PathNode successor) {
/*  88 */     return (isValidAdjacentSuccessor(node, successor) && node.type == PathNodeType.WATER);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isAmphibious() {
/*  93 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) {
/*  98 */     PathNodeType pathNodeType = context.getNodeType(x, y, z);
/*  99 */     if (pathNodeType == PathNodeType.WATER) {
/* 100 */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */       
/* 102 */       for (Direction direction : Direction.values()) {
/* 103 */         mutable.set(x, y, z).move(direction);
/* 104 */         PathNodeType pathNodeType2 = context.getNodeType(mutable.getX(), mutable.getY(), mutable.getZ());
/* 105 */         if (pathNodeType2 == PathNodeType.BLOCKED) {
/* 106 */           return PathNodeType.WATER_BORDER;
/*     */         }
/*     */       } 
/*     */       
/* 110 */       return PathNodeType.WATER;
/*     */     } 
/* 112 */     return super.getDefaultNodeType(context, x, y, z);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\AmphibiousPathNodeMaker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */