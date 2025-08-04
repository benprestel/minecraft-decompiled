/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ 
/*     */ public class PathMinHeap {
/*     */   private PathNode[] pathNodes = new PathNode[128];
/*     */   private int count;
/*     */   
/*     */   public PathNode push(PathNode node) {
/*  10 */     if (node.heapIndex >= 0) {
/*  11 */       throw new IllegalStateException("OW KNOWS!");
/*     */     }
/*  13 */     if (this.count == this.pathNodes.length) {
/*  14 */       PathNode[] pathNodes = new PathNode[this.count << 1];
/*  15 */       System.arraycopy(this.pathNodes, 0, pathNodes, 0, this.count);
/*  16 */       this.pathNodes = pathNodes;
/*     */     } 
/*     */     
/*  19 */     this.pathNodes[this.count] = node;
/*  20 */     node.heapIndex = this.count;
/*  21 */     shiftUp(this.count++);
/*  22 */     return node;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  27 */     this.count = 0;
/*     */   }
/*     */   
/*     */   public PathNode getStart() {
/*  31 */     return this.pathNodes[0];
/*     */   }
/*     */   
/*     */   public PathNode pop() {
/*  35 */     PathNode pathNode = this.pathNodes[0];
/*  36 */     this.pathNodes[0] = this.pathNodes[--this.count];
/*  37 */     this.pathNodes[this.count] = null;
/*  38 */     if (this.count > 0) {
/*  39 */       shiftDown(0);
/*     */     }
/*     */     
/*  42 */     pathNode.heapIndex = -1;
/*  43 */     return pathNode;
/*     */   }
/*     */   
/*     */   public void popNode(PathNode node) {
/*  47 */     this.pathNodes[node.heapIndex] = this.pathNodes[--this.count];
/*  48 */     this.pathNodes[this.count] = null;
/*  49 */     if (this.count > node.heapIndex) {
/*  50 */       if ((this.pathNodes[node.heapIndex]).heapWeight < node.heapWeight) {
/*  51 */         shiftUp(node.heapIndex);
/*     */       } else {
/*  53 */         shiftDown(node.heapIndex);
/*     */       } 
/*     */     }
/*     */     
/*  57 */     node.heapIndex = -1;
/*     */   }
/*     */   
/*     */   public void setNodeWeight(PathNode node, float weight) {
/*  61 */     float f = node.heapWeight;
/*  62 */     node.heapWeight = weight;
/*  63 */     if (weight < f) {
/*  64 */       shiftUp(node.heapIndex);
/*     */     } else {
/*  66 */       shiftDown(node.heapIndex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getCount() {
/*  71 */     return this.count;
/*     */   }
/*     */   
/*     */   private void shiftUp(int index) {
/*  75 */     PathNode pathNode = this.pathNodes[index];
/*  76 */     float f = pathNode.heapWeight;
/*     */     
/*  78 */     while (index > 0) {
/*  79 */       int i = index - 1 >> 1;
/*  80 */       PathNode pathNode2 = this.pathNodes[i];
/*  81 */       if (f < pathNode2.heapWeight) {
/*     */ 
/*     */ 
/*     */         
/*  85 */         this.pathNodes[index] = pathNode2;
/*  86 */         pathNode2.heapIndex = index;
/*  87 */         index = i;
/*     */       } 
/*     */     } 
/*  90 */     this.pathNodes[index] = pathNode;
/*  91 */     pathNode.heapIndex = index;
/*     */   }
/*     */   
/*     */   private void shiftDown(int index) {
/*  95 */     PathNode pathNode = this.pathNodes[index];
/*  96 */     float f = pathNode.heapWeight; while (true) {
/*     */       PathNode pathNode3;
/*     */       float h;
/*  99 */       int i = 1 + (index << 1);
/* 100 */       int j = i + 1;
/* 101 */       if (i >= this.count) {
/*     */         break;
/*     */       }
/*     */       
/* 105 */       PathNode pathNode2 = this.pathNodes[i];
/* 106 */       float g = pathNode2.heapWeight;
/*     */ 
/*     */       
/* 109 */       if (j >= this.count) {
/* 110 */         pathNode3 = null;
/* 111 */         h = Float.POSITIVE_INFINITY;
/*     */       } else {
/* 113 */         pathNode3 = this.pathNodes[j];
/* 114 */         h = pathNode3.heapWeight;
/*     */       } 
/*     */       
/* 117 */       if (g < h) {
/* 118 */         if (g < f) {
/*     */ 
/*     */ 
/*     */           
/* 122 */           this.pathNodes[index] = pathNode2;
/* 123 */           pathNode2.heapIndex = index;
/* 124 */           index = i; continue;
/*     */         }  break;
/* 126 */       }  if (h < f) {
/*     */ 
/*     */ 
/*     */         
/* 130 */         this.pathNodes[index] = pathNode3;
/* 131 */         pathNode3.heapIndex = index;
/* 132 */         index = j; continue;
/*     */       } 
/*     */       break;
/*     */     } 
/* 136 */     this.pathNodes[index] = pathNode;
/* 137 */     pathNode.heapIndex = index;
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 141 */     return (this.count == 0);
/*     */   }
/*     */   
/*     */   public PathNode[] getNodes() {
/* 145 */     return Arrays.<PathNode>copyOf(this.pathNodes, this.count);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\PathMinHeap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */