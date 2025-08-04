/*     */ package net.minecraft.entity.ai.pathing;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class Path {
/*     */   private final List<PathNode> nodes;
/*     */   @Nullable
/*     */   private DebugNodeInfo debugNodeInfos;
/*     */   private int currentNodeIndex;
/*     */   private final BlockPos target;
/*     */   private final float manhattanDistanceFromTarget;
/*     */   private final boolean reachesTarget;
/*     */   
/*     */   public Path(List<PathNode> nodes, BlockPos target, boolean reachesTarget) {
/*  23 */     this.nodes = nodes;
/*  24 */     this.target = target;
/*  25 */     this.manhattanDistanceFromTarget = nodes.isEmpty() ? Float.MAX_VALUE : ((PathNode)this.nodes.get(this.nodes.size() - 1)).getManhattanDistance(this.target);
/*  26 */     this.reachesTarget = reachesTarget;
/*     */   }
/*     */   
/*     */   public void next() {
/*  30 */     this.currentNodeIndex++;
/*     */   }
/*     */   
/*     */   public boolean isStart() {
/*  34 */     return (this.currentNodeIndex <= 0);
/*     */   }
/*     */   
/*     */   public boolean isFinished() {
/*  38 */     return (this.currentNodeIndex >= this.nodes.size());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PathNode getEnd() {
/*  43 */     return !this.nodes.isEmpty() ? this.nodes.get(this.nodes.size() - 1) : null;
/*     */   }
/*     */   
/*     */   public PathNode getNode(int index) {
/*  47 */     return this.nodes.get(index);
/*     */   }
/*     */   
/*     */   public void setLength(int length) {
/*  51 */     if (this.nodes.size() > length) {
/*  52 */       this.nodes.subList(length, this.nodes.size()).clear();
/*     */     }
/*     */   }
/*     */   
/*     */   public void setNode(int index, PathNode node) {
/*  57 */     this.nodes.set(index, node);
/*     */   }
/*     */   
/*     */   public int getLength() {
/*  61 */     return this.nodes.size();
/*     */   }
/*     */   
/*     */   public int getCurrentNodeIndex() {
/*  65 */     return this.currentNodeIndex;
/*     */   }
/*     */   
/*     */   public void setCurrentNodeIndex(int nodeIndex) {
/*  69 */     this.currentNodeIndex = nodeIndex;
/*     */   }
/*     */   
/*     */   public Vec3d getNodePosition(Entity entity, int index) {
/*  73 */     PathNode pathNode = this.nodes.get(index);
/*  74 */     double d = pathNode.x + (int)(entity.getWidth() + 1.0F) * 0.5D;
/*  75 */     double e = pathNode.y;
/*  76 */     double f = pathNode.z + (int)(entity.getWidth() + 1.0F) * 0.5D;
/*  77 */     return new Vec3d(d, e, f);
/*     */   }
/*     */   
/*     */   public BlockPos getNodePos(int index) {
/*  81 */     return ((PathNode)this.nodes.get(index)).getBlockPos();
/*     */   }
/*     */   
/*     */   public Vec3d getNodePosition(Entity entity) {
/*  85 */     return getNodePosition(entity, this.currentNodeIndex);
/*     */   }
/*     */   
/*     */   public BlockPos getCurrentNodePos() {
/*  89 */     return ((PathNode)this.nodes.get(this.currentNodeIndex)).getBlockPos();
/*     */   }
/*     */   
/*     */   public PathNode getCurrentNode() {
/*  93 */     return this.nodes.get(this.currentNodeIndex);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PathNode getLastNode() {
/*  98 */     return (this.currentNodeIndex > 0) ? this.nodes.get(this.currentNodeIndex - 1) : null;
/*     */   }
/*     */   
/*     */   public boolean equalsPath(@Nullable Path o) {
/* 102 */     if (o == null)
/* 103 */       return false; 
/* 104 */     if (o.nodes.size() != this.nodes.size()) {
/* 105 */       return false;
/*     */     }
/* 107 */     for (int i = 0; i < this.nodes.size(); i++) {
/* 108 */       PathNode pathNode = this.nodes.get(i);
/* 109 */       PathNode pathNode2 = o.nodes.get(i);
/* 110 */       if (pathNode.x != pathNode2.x || pathNode.y != pathNode2.y || pathNode.z != pathNode2.z) {
/* 111 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 115 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean reachesTarget() {
/* 120 */     return this.reachesTarget;
/*     */   }
/*     */   
/*     */   @Debug
/*     */   void setDebugInfo(PathNode[] debugNodes, PathNode[] debugSecondNodes, Set<TargetPathNode> debugTargetNodes) {
/* 125 */     this.debugNodeInfos = new DebugNodeInfo(debugNodes, debugSecondNodes, debugTargetNodes);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public DebugNodeInfo getDebugNodeInfos() {
/* 130 */     return this.debugNodeInfos;
/*     */   }
/*     */   
/*     */   public void toBuf(PacketByteBuf buf) {
/* 134 */     if (this.debugNodeInfos == null || this.debugNodeInfos.targetNodes.isEmpty())
/* 135 */       return;  buf.writeBoolean(this.reachesTarget);
/* 136 */     buf.writeInt(this.currentNodeIndex);
/* 137 */     buf.writeBlockPos(this.target);
/* 138 */     buf.writeCollection(this.nodes, (buf, node) -> node.write(buf));
/* 139 */     this.debugNodeInfos.write(buf);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Path fromBuf(PacketByteBuf buf) {
/* 144 */     boolean bl = buf.readBoolean();
/* 145 */     int i = buf.readInt();
/* 146 */     BlockPos blockPos = buf.readBlockPos();
/* 147 */     List<PathNode> list = buf.readList(PathNode::fromBuf);
/* 148 */     DebugNodeInfo debugNodeInfo = DebugNodeInfo.fromBuf(buf);
/* 149 */     Path path = new Path(list, blockPos, bl);
/* 150 */     path.debugNodeInfos = debugNodeInfo;
/* 151 */     path.currentNodeIndex = i;
/* 152 */     return path;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 156 */     return "Path(length=" + this.nodes.size() + ")";
/*     */   }
/*     */   
/*     */   public BlockPos getTarget() {
/* 160 */     return this.target;
/*     */   }
/*     */   
/*     */   public float getManhattanDistanceFromTarget() {
/* 164 */     return this.manhattanDistanceFromTarget;
/*     */   }
/*     */   
/*     */   static PathNode[] nodesFromBuf(PacketByteBuf buf) {
/* 168 */     PathNode[] pathNodes = new PathNode[buf.readVarInt()];
/*     */     
/* 170 */     for (int i = 0; i < pathNodes.length; i++) {
/* 171 */       pathNodes[i] = PathNode.fromBuf(buf);
/*     */     }
/*     */     
/* 174 */     return pathNodes;
/*     */   }
/*     */   
/*     */   static void write(PacketByteBuf buf, PathNode[] nodes) {
/* 178 */     buf.writeVarInt(nodes.length);
/*     */     
/* 180 */     for (PathNode pathNode : nodes) {
/* 181 */       pathNode.write(buf);
/*     */     }
/*     */   }
/*     */   
/*     */   public Path copy() {
/* 186 */     Path path = new Path(this.nodes, this.target, this.reachesTarget);
/* 187 */     path.debugNodeInfos = this.debugNodeInfos;
/* 188 */     path.currentNodeIndex = this.currentNodeIndex;
/* 189 */     return path;
/*     */   }
/*     */   
/*     */   public static final class DebugNodeInfo extends Record { private final PathNode[] openSet;
/*     */     
/*     */     public void write(PacketByteBuf buf) {
/* 195 */       buf.writeCollection(this.targetNodes, (buf, node) -> node.write(buf));
/* 196 */       Path.write(buf, this.openSet);
/* 197 */       Path.write(buf, this.closedSet);
/*     */     }
/*     */     private final PathNode[] closedSet; final Set<TargetPathNode> targetNodes;
/*     */     public static DebugNodeInfo fromBuf(PacketByteBuf buf) {
/* 201 */       HashSet<TargetPathNode> hashSet = (HashSet<TargetPathNode>)buf.readCollection(HashSet::new, TargetPathNode::fromBuffer);
/* 202 */       PathNode[] pathNodes = Path.nodesFromBuf(buf);
/* 203 */       PathNode[] pathNodes2 = Path.nodesFromBuf(buf);
/* 204 */       return new DebugNodeInfo(pathNodes, pathNodes2, hashSet);
/*     */     }
/*     */     
/*     */     public DebugNodeInfo(PathNode[] pathNodes, PathNode[] pathNodes2, Set<TargetPathNode> set) {
/*     */       this.openSet = pathNodes;
/*     */       this.closedSet = pathNodes2;
/*     */       this.targetNodes = set;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/ai/pathing/Path$DebugNodeInfo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/ai/pathing/Path$DebugNodeInfo;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/ai/pathing/Path$DebugNodeInfo;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/ai/pathing/Path$DebugNodeInfo;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/ai/pathing/Path$DebugNodeInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/ai/pathing/Path$DebugNodeInfo;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public PathNode[] openSet() {
/*     */       return this.openSet;
/*     */     }
/*     */     
/*     */     public PathNode[] closedSet() {
/*     */       return this.closedSet;
/*     */     }
/*     */     
/*     */     public Set<TargetPathNode> targetNodes() {
/*     */       return this.targetNodes;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\Path.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */