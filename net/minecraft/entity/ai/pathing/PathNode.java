/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PathNode {
/*     */   public final int x;
/*     */   public final int y;
/*     */   public final int z;
/*     */   private final int hashCode;
/*     */   public int heapIndex;
/*     */   public float penalizedPathLength;
/*     */   public float distanceToNearestTarget;
/*     */   public float heapWeight;
/*     */   @Nullable
/*     */   public PathNode previous;
/*     */   public boolean visited;
/*     */   public float pathLength;
/*     */   public float penalty;
/*     */   public PathNodeType type;
/*     */   
/*     */   public PathNode(int x, int y, int z) {
/*  26 */     this.heapIndex = -1; this.type = PathNodeType.BLOCKED; this.x = x;
/*  27 */     this.y = y;
/*  28 */     this.z = z;
/*  29 */     this.hashCode = hash(x, y, z);
/*     */   }
/*     */   
/*     */   public PathNode copyWithNewPosition(int x, int y, int z) {
/*  33 */     PathNode pathNode = new PathNode(x, y, z);
/*  34 */     pathNode.heapIndex = this.heapIndex;
/*  35 */     pathNode.penalizedPathLength = this.penalizedPathLength;
/*  36 */     pathNode.distanceToNearestTarget = this.distanceToNearestTarget;
/*  37 */     pathNode.heapWeight = this.heapWeight;
/*  38 */     pathNode.previous = this.previous;
/*  39 */     pathNode.visited = this.visited;
/*  40 */     pathNode.pathLength = this.pathLength;
/*  41 */     pathNode.penalty = this.penalty;
/*  42 */     pathNode.type = this.type;
/*  43 */     return pathNode;
/*     */   }
/*     */   
/*     */   public static int hash(int x, int y, int z) {
/*  47 */     return y & 0xFF | (x & 0x7FFF) << 8 | (z & 0x7FFF) << 24 | ((x < 0) ? Integer.MIN_VALUE : 0) | ((z < 0) ? 32768 : 0);
/*     */   }
/*     */   
/*     */   public float getDistance(PathNode node) {
/*  51 */     float f = (node.x - this.x);
/*  52 */     float g = (node.y - this.y);
/*  53 */     float h = (node.z - this.z);
/*  54 */     return MathHelper.sqrt(f * f + g * g + h * h);
/*     */   }
/*     */   
/*     */   public float getHorizontalDistance(PathNode node) {
/*  58 */     float f = (node.x - this.x);
/*  59 */     float g = (node.z - this.z);
/*  60 */     return MathHelper.sqrt(f * f + g * g);
/*     */   }
/*     */   
/*     */   public float getDistance(BlockPos pos) {
/*  64 */     float f = (pos.getX() - this.x);
/*  65 */     float g = (pos.getY() - this.y);
/*  66 */     float h = (pos.getZ() - this.z);
/*  67 */     return MathHelper.sqrt(f * f + g * g + h * h);
/*     */   }
/*     */   
/*     */   public float getSquaredDistance(PathNode node) {
/*  71 */     float f = (node.x - this.x);
/*  72 */     float g = (node.y - this.y);
/*  73 */     float h = (node.z - this.z);
/*  74 */     return f * f + g * g + h * h;
/*     */   }
/*     */   
/*     */   public float getSquaredDistance(BlockPos pos) {
/*  78 */     float f = (pos.getX() - this.x);
/*  79 */     float g = (pos.getY() - this.y);
/*  80 */     float h = (pos.getZ() - this.z);
/*  81 */     return f * f + g * g + h * h;
/*     */   }
/*     */   
/*     */   public float getManhattanDistance(PathNode node) {
/*  85 */     float f = Math.abs(node.x - this.x);
/*  86 */     float g = Math.abs(node.y - this.y);
/*  87 */     float h = Math.abs(node.z - this.z);
/*  88 */     return f + g + h;
/*     */   }
/*     */   
/*     */   public float getManhattanDistance(BlockPos pos) {
/*  92 */     float f = Math.abs(pos.getX() - this.x);
/*  93 */     float g = Math.abs(pos.getY() - this.y);
/*  94 */     float h = Math.abs(pos.getZ() - this.z);
/*  95 */     return f + g + h;
/*     */   }
/*     */   
/*     */   public BlockPos getBlockPos() {
/*  99 */     return new BlockPos(this.x, this.y, this.z);
/*     */   }
/*     */   
/*     */   public Vec3d getPos() {
/* 103 */     return new Vec3d(this.x, this.y, this.z);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 107 */     if (o instanceof PathNode) { PathNode pathNode = (PathNode)o; return (this.hashCode == pathNode.hashCode && this.x == pathNode.x && this.y == pathNode.y && this.z == pathNode.z); }  return false;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 111 */     return this.hashCode;
/*     */   }
/*     */   
/*     */   public boolean isInHeap() {
/* 115 */     return (this.heapIndex >= 0);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 119 */     return "Node{x=" + this.x + ", y=" + this.y + ", z=" + this.z + "}";
/*     */   }
/*     */   
/*     */   public void write(PacketByteBuf buf) {
/* 123 */     buf.writeInt(this.x);
/* 124 */     buf.writeInt(this.y);
/* 125 */     buf.writeInt(this.z);
/* 126 */     buf.writeFloat(this.pathLength);
/* 127 */     buf.writeFloat(this.penalty);
/* 128 */     buf.writeBoolean(this.visited);
/* 129 */     buf.writeEnumConstant(this.type);
/* 130 */     buf.writeFloat(this.heapWeight);
/*     */   }
/*     */   
/*     */   public static PathNode fromBuf(PacketByteBuf buf) {
/* 134 */     PathNode pathNode = new PathNode(buf.readInt(), buf.readInt(), buf.readInt());
/* 135 */     readFromBuf(buf, pathNode);
/* 136 */     return pathNode;
/*     */   }
/*     */   
/*     */   protected static void readFromBuf(PacketByteBuf buf, PathNode target) {
/* 140 */     target.pathLength = buf.readFloat();
/* 141 */     target.penalty = buf.readFloat();
/* 142 */     target.visited = buf.readBoolean();
/* 143 */     target.type = (PathNodeType)buf.readEnumConstant(PathNodeType.class);
/* 144 */     target.heapWeight = buf.readFloat();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\PathNode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */