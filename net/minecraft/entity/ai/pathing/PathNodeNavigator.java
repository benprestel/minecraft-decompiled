/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Sets;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.util.profiler.SampleType;
/*     */ import net.minecraft.world.chunk.ChunkCache;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PathNodeNavigator {
/*     */   private static final float TARGET_DISTANCE_MULTIPLIER = 1.5F;
/*     */   private final PathNode[] successors;
/*     */   private int range;
/*     */   private final PathNodeMaker pathNodeMaker;
/*     */   private static final boolean field_31808 = false;
/*     */   private final PathMinHeap minHeap;
/*     */   
/*     */   public PathNodeNavigator(PathNodeMaker pathNodeMaker, int range) {
/*  30 */     this.successors = new PathNode[32]; this.minHeap = new PathMinHeap(); this.pathNodeMaker = pathNodeMaker;
/*  31 */     this.range = range;
/*     */   }
/*     */   
/*     */   public void setRange(int range) {
/*  35 */     this.range = range;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path findPathToAny(ChunkCache world, MobEntity mob, Set<BlockPos> positions, float followRange, int distance, float rangeMultiplier) {
/*  40 */     this.minHeap.clear();
/*  41 */     this.pathNodeMaker.init(world, mob);
/*  42 */     PathNode pathNode = this.pathNodeMaker.getStart();
/*  43 */     if (pathNode == null) {
/*  44 */       return null;
/*     */     }
/*     */     
/*  47 */     Map<TargetPathNode, BlockPos> map = (Map<TargetPathNode, BlockPos>)positions.stream().collect(Collectors.toMap(pos -> this.pathNodeMaker.getNode(pos.getX(), pos.getY(), pos.getZ()), Function.identity()));
/*  48 */     Path path = findPathToAny(pathNode, map, followRange, distance, rangeMultiplier);
/*  49 */     this.pathNodeMaker.clear();
/*  50 */     return path;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Path findPathToAny(PathNode startNode, Map<TargetPathNode, BlockPos> positions, float followRange, int distance, float rangeMultiplier) {
/*  56 */     Profiler profiler = Profilers.get();
/*  57 */     profiler.push("find_path");
/*  58 */     profiler.markSampleType(SampleType.PATH_FINDING);
/*  59 */     Set<TargetPathNode> set = positions.keySet();
/*  60 */     startNode.penalizedPathLength = 0.0F;
/*  61 */     startNode.distanceToNearestTarget = calculateDistances(startNode, set);
/*  62 */     startNode.heapWeight = startNode.distanceToNearestTarget;
/*  63 */     this.minHeap.clear();
/*  64 */     this.minHeap.push(startNode);
/*  65 */     ImmutableSet immutableSet = ImmutableSet.of();
/*  66 */     int i = 0;
/*  67 */     Set<TargetPathNode> set3 = Sets.newHashSetWithExpectedSize(set.size());
/*  68 */     int j = (int)(this.range * rangeMultiplier);
/*     */     
/*  70 */     while (!this.minHeap.isEmpty() && ++i < j) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  75 */       PathNode pathNode = this.minHeap.pop();
/*  76 */       pathNode.visited = true;
/*     */       
/*  78 */       for (TargetPathNode targetPathNode : set) {
/*  79 */         if (pathNode.getManhattanDistance(targetPathNode) <= distance) {
/*  80 */           targetPathNode.markReached();
/*  81 */           set3.add(targetPathNode);
/*     */         } 
/*     */       } 
/*     */       
/*  85 */       if (!set3.isEmpty()) {
/*     */         break;
/*     */       }
/*     */       
/*  89 */       if (pathNode.getDistance(startNode) >= followRange)
/*  90 */         continue;  int k = this.pathNodeMaker.getSuccessors(this.successors, pathNode);
/*     */       
/*  92 */       for (int l = 0; l < k; l++) {
/*  93 */         PathNode pathNode2 = this.successors[l];
/*  94 */         float f = getDistance(pathNode, pathNode2);
/*  95 */         pathNode.pathLength += f;
/*  96 */         float g = pathNode.penalizedPathLength + f + pathNode2.penalty;
/*  97 */         if (pathNode2.pathLength < followRange && (!pathNode2.isInHeap() || g < pathNode2.penalizedPathLength)) {
/*  98 */           pathNode2.previous = pathNode;
/*  99 */           pathNode2.penalizedPathLength = g;
/* 100 */           pathNode2.distanceToNearestTarget = calculateDistances(pathNode2, set) * 1.5F;
/* 101 */           if (pathNode2.isInHeap()) {
/* 102 */             this.minHeap.setNodeWeight(pathNode2, pathNode2.penalizedPathLength + pathNode2.distanceToNearestTarget);
/*     */           } else {
/* 104 */             pathNode2.heapWeight = pathNode2.penalizedPathLength + pathNode2.distanceToNearestTarget;
/* 105 */             this.minHeap.push(pathNode2);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     Optional<Path> optional = !set3.isEmpty() ? set3.stream().map(node -> createPath(node.getNearestNode(), (BlockPos)map.get(node), true)).min(Comparator.comparingInt(Path::getLength)) : set.stream().map(targetPathNode -> createPath(targetPathNode.getNearestNode(), (BlockPos)map.get(targetPathNode), false)).min(Comparator.<Path>comparingDouble(Path::getManhattanDistanceFromTarget).thenComparingInt(Path::getLength));
/* 117 */     profiler.pop();
/* 118 */     return optional.isEmpty() ? null : optional.get();
/*     */   }
/*     */   
/*     */   protected float getDistance(PathNode a, PathNode b) {
/* 122 */     return a.getDistance(b);
/*     */   }
/*     */   
/*     */   private float calculateDistances(PathNode node, Set<TargetPathNode> targets) {
/* 126 */     float f = Float.MAX_VALUE;
/*     */     
/* 128 */     for (TargetPathNode targetPathNode : targets) {
/* 129 */       float g = node.getDistance(targetPathNode);
/* 130 */       targetPathNode.updateNearestNode(g, node);
/* 131 */       f = Math.min(g, f);
/*     */     } 
/*     */     
/* 134 */     return f;
/*     */   }
/*     */   
/*     */   private Path createPath(PathNode endNode, BlockPos target, boolean reachesTarget) {
/* 138 */     List<PathNode> list = Lists.newArrayList();
/* 139 */     PathNode pathNode = endNode;
/* 140 */     list.add(0, pathNode);
/*     */     
/* 142 */     while (pathNode.previous != null) {
/* 143 */       pathNode = pathNode.previous;
/* 144 */       list.add(0, pathNode);
/*     */     } 
/*     */     
/* 147 */     return new Path(list, target, reachesTarget);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\PathNodeNavigator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */