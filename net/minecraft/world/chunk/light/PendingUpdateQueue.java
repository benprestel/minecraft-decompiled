/*    */ package net.minecraft.world.chunk.light;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
/*    */ 
/*    */ public class PendingUpdateQueue {
/*    */   private final int levelCount;
/*    */   private final LongLinkedOpenHashSet[] pendingIdUpdatesByLevel;
/*    */   private int minPendingLevel;
/*    */   
/*    */   public PendingUpdateQueue(int levelCount, int expectedLevelSize) {
/* 11 */     this.levelCount = levelCount;
/* 12 */     this.pendingIdUpdatesByLevel = new LongLinkedOpenHashSet[levelCount];
/*    */     
/* 14 */     for (int i = 0; i < levelCount; i++) {
/* 15 */       this.pendingIdUpdatesByLevel[i] = new LongLinkedOpenHashSet(this, expectedLevelSize, 0.5F, expectedLevelSize)
/*    */         {
/*    */           protected void rehash(int newN) {
/* 18 */             if (newN > this.field_43402) {
/* 19 */               super.rehash(newN);
/*    */             }
/*    */           }
/*    */         };
/*    */     } 
/*    */     
/* 25 */     this.minPendingLevel = levelCount;
/*    */   }
/*    */   
/*    */   public long dequeue() {
/* 29 */     LongLinkedOpenHashSet longLinkedOpenHashSet = this.pendingIdUpdatesByLevel[this.minPendingLevel];
/* 30 */     long l = longLinkedOpenHashSet.removeFirstLong();
/* 31 */     if (longLinkedOpenHashSet.isEmpty()) {
/* 32 */       increaseMinPendingLevel(this.levelCount);
/*    */     }
/*    */     
/* 35 */     return l;
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 39 */     return (this.minPendingLevel >= this.levelCount);
/*    */   }
/*    */   
/*    */   public void remove(long id, int level, int levelCount) {
/* 43 */     LongLinkedOpenHashSet longLinkedOpenHashSet = this.pendingIdUpdatesByLevel[level];
/* 44 */     longLinkedOpenHashSet.remove(id);
/* 45 */     if (longLinkedOpenHashSet.isEmpty() && this.minPendingLevel == level) {
/* 46 */       increaseMinPendingLevel(levelCount);
/*    */     }
/*    */   }
/*    */   
/*    */   public void enqueue(long id, int level) {
/* 51 */     this.pendingIdUpdatesByLevel[level].add(id);
/* 52 */     if (this.minPendingLevel > level) {
/* 53 */       this.minPendingLevel = level;
/*    */     }
/*    */   }
/*    */   
/*    */   private void increaseMinPendingLevel(int maxLevel) {
/* 58 */     int i = this.minPendingLevel;
/* 59 */     this.minPendingLevel = maxLevel;
/*    */     
/* 61 */     for (int j = i + 1; j < maxLevel; j++) {
/* 62 */       if (!this.pendingIdUpdatesByLevel[j].isEmpty()) {
/* 63 */         this.minPendingLevel = j;
/*    */         break;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\PendingUpdateQueue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */