/*    */ package net.minecraft.entity.ai.pathing;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ 
/*    */ public class TargetPathNode extends PathNode {
/*    */   private float nearestNodeDistance;
/*    */   private PathNode nearestNode;
/*    */   private boolean reached;
/*    */   
/*    */   public TargetPathNode(PathNode node) {
/* 11 */     super(node.x, node.y, node.z); this.nearestNodeDistance = Float.MAX_VALUE;
/*    */   }
/*    */   
/*    */   public TargetPathNode(int i, int j, int k) {
/* 15 */     super(i, j, k); this.nearestNodeDistance = Float.MAX_VALUE;
/*    */   }
/*    */   
/*    */   public void updateNearestNode(float distance, PathNode node) {
/* 19 */     if (distance < this.nearestNodeDistance) {
/* 20 */       this.nearestNodeDistance = distance;
/* 21 */       this.nearestNode = node;
/*    */     } 
/*    */   }
/*    */   
/*    */   public PathNode getNearestNode() {
/* 26 */     return this.nearestNode;
/*    */   }
/*    */   
/*    */   public void markReached() {
/* 30 */     this.reached = true;
/*    */   }
/*    */   
/*    */   public boolean isReached() {
/* 34 */     return this.reached;
/*    */   }
/*    */   
/*    */   public static TargetPathNode fromBuffer(PacketByteBuf buffer) {
/* 38 */     TargetPathNode targetPathNode = new TargetPathNode(buffer.readInt(), buffer.readInt(), buffer.readInt());
/* 39 */     readFromBuf(buffer, targetPathNode);
/* 40 */     return targetPathNode;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\TargetPathNode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */