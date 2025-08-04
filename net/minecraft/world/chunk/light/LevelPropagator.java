/*     */ package net.minecraft.world.chunk.light;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import it.unimi.dsi.fastutil.longs.LongList;
/*     */ import java.util.function.LongPredicate;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public abstract class LevelPropagator {
/*     */   public static final long field_43397 = 9223372036854775807L;
/*     */   private static final int MAX_LEVEL = 255;
/*     */   protected final int levelCount;
/*     */   private final PendingUpdateQueue pendingUpdateQueue;
/*     */   private final Long2ByteMap pendingUpdates;
/*     */   private volatile boolean hasPendingUpdates;
/*     */   
/*     */   protected LevelPropagator(int levelCount, int expectedLevelSize, int expectedTotalSize) {
/*  19 */     if (levelCount >= 254) {
/*  20 */       throw new IllegalArgumentException("Level count must be < 254.");
/*     */     }
/*  22 */     this.levelCount = levelCount;
/*  23 */     this.pendingUpdateQueue = new PendingUpdateQueue(levelCount, expectedLevelSize);
/*  24 */     this.pendingUpdates = (Long2ByteMap)new Long2ByteOpenHashMap(this, expectedTotalSize, 0.5F, expectedTotalSize)
/*     */       {
/*     */         protected void rehash(int newN) {
/*  27 */           if (newN > this.field_43398) {
/*  28 */             super.rehash(newN);
/*     */           }
/*     */         }
/*     */       };
/*  32 */     this.pendingUpdates.defaultReturnValue((byte)-1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void removePendingUpdate(long id) {
/*  37 */     int i = this.pendingUpdates.remove(id) & 0xFF;
/*  38 */     if (i == 255)
/*  39 */       return;  int j = getLevel(id);
/*  40 */     int k = calculateLevel(j, i);
/*  41 */     this.pendingUpdateQueue.remove(id, k, this.levelCount);
/*  42 */     this.hasPendingUpdates = !this.pendingUpdateQueue.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public void removePendingUpdateIf(LongPredicate predicate) {
/*  47 */     LongArrayList longArrayList = new LongArrayList();
/*  48 */     this.pendingUpdates.keySet().forEach(l -> {
/*     */           if (longPredicate.test(l)) {
/*     */             longList.add(l);
/*     */           }
/*     */         });
/*  53 */     longArrayList.forEach(this::removePendingUpdate);
/*     */   }
/*     */   
/*     */   private int calculateLevel(int a, int b) {
/*  57 */     return Math.min(Math.min(a, b), this.levelCount - 1);
/*     */   }
/*     */   
/*     */   protected void resetLevel(long id) {
/*  61 */     updateLevel(id, id, this.levelCount - 1, false);
/*     */   }
/*     */   
/*     */   protected void updateLevel(long sourceId, long id, int level, boolean decrease) {
/*  65 */     updateLevel(sourceId, id, level, getLevel(id), this.pendingUpdates.get(id) & 0xFF, decrease);
/*  66 */     this.hasPendingUpdates = !this.pendingUpdateQueue.isEmpty();
/*     */   }
/*     */   private void updateLevel(long sourceId, long id, int level, int currentLevel, int i, boolean decrease) {
/*     */     int j;
/*  70 */     if (isMarker(id))
/*  71 */       return;  level = MathHelper.clamp(level, 0, this.levelCount - 1);
/*  72 */     currentLevel = MathHelper.clamp(currentLevel, 0, this.levelCount - 1);
/*  73 */     boolean bl = (i == 255);
/*  74 */     if (bl) {
/*  75 */       i = currentLevel;
/*     */     }
/*     */ 
/*     */     
/*  79 */     if (decrease) {
/*  80 */       j = Math.min(i, level);
/*     */     } else {
/*  82 */       j = MathHelper.clamp(recalculateLevel(id, sourceId, level), 0, this.levelCount - 1);
/*     */     } 
/*     */     
/*  85 */     int k = calculateLevel(currentLevel, i);
/*  86 */     if (currentLevel != j) {
/*  87 */       int l = calculateLevel(currentLevel, j);
/*  88 */       if (k != l && !bl) {
/*  89 */         this.pendingUpdateQueue.remove(id, k, l);
/*     */       }
/*     */       
/*  92 */       this.pendingUpdateQueue.enqueue(id, l);
/*  93 */       this.pendingUpdates.put(id, (byte)j);
/*  94 */     } else if (!bl) {
/*  95 */       this.pendingUpdateQueue.remove(id, k, this.levelCount);
/*  96 */       this.pendingUpdates.remove(id);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected final void propagateLevel(long sourceId, long targetId, int level, boolean decrease) {
/* 102 */     int i = this.pendingUpdates.get(targetId) & 0xFF;
/* 103 */     int j = MathHelper.clamp(getPropagatedLevel(sourceId, targetId, level), 0, this.levelCount - 1);
/* 104 */     if (decrease) {
/* 105 */       updateLevel(sourceId, targetId, j, getLevel(targetId), i, decrease);
/*     */     } else {
/* 107 */       int k; boolean bl = (i == 255);
/*     */       
/* 109 */       if (bl) {
/* 110 */         k = MathHelper.clamp(getLevel(targetId), 0, this.levelCount - 1);
/*     */       } else {
/* 112 */         k = i;
/*     */       } 
/*     */       
/* 115 */       if (j == k) {
/* 116 */         updateLevel(sourceId, targetId, this.levelCount - 1, bl ? k : getLevel(targetId), i, decrease);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final boolean hasPendingUpdates() {
/* 122 */     return this.hasPendingUpdates;
/*     */   }
/*     */   
/*     */   protected final int applyPendingUpdates(int maxSteps) {
/* 126 */     if (this.pendingUpdateQueue.isEmpty()) {
/* 127 */       return maxSteps;
/*     */     }
/* 129 */     while (!this.pendingUpdateQueue.isEmpty() && maxSteps > 0) {
/* 130 */       maxSteps--;
/* 131 */       long l = this.pendingUpdateQueue.dequeue();
/* 132 */       int i = MathHelper.clamp(getLevel(l), 0, this.levelCount - 1);
/* 133 */       int j = this.pendingUpdates.remove(l) & 0xFF;
/* 134 */       if (j < i) {
/* 135 */         setLevel(l, j);
/* 136 */         propagateLevel(l, j, true); continue;
/* 137 */       }  if (j > i) {
/* 138 */         setLevel(l, this.levelCount - 1);
/* 139 */         if (j != this.levelCount - 1) {
/* 140 */           this.pendingUpdateQueue.enqueue(l, calculateLevel(this.levelCount - 1, j));
/* 141 */           this.pendingUpdates.put(l, (byte)j);
/*     */         } 
/*     */         
/* 144 */         propagateLevel(l, i, false);
/*     */       } 
/*     */     } 
/*     */     
/* 148 */     this.hasPendingUpdates = !this.pendingUpdateQueue.isEmpty();
/* 149 */     return maxSteps;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPendingUpdateCount() {
/* 154 */     return this.pendingUpdates.size();
/*     */   }
/*     */   
/*     */   protected boolean isMarker(long id) {
/* 158 */     return (id == Long.MAX_VALUE);
/*     */   }
/*     */   
/*     */   protected abstract int recalculateLevel(long paramLong1, long paramLong2, int paramInt);
/*     */   
/*     */   protected abstract void propagateLevel(long paramLong, int paramInt, boolean paramBoolean);
/*     */   
/*     */   protected abstract int getLevel(long paramLong);
/*     */   
/*     */   protected abstract void setLevel(long paramLong, int paramInt);
/*     */   
/*     */   protected abstract int getPropagatedLevel(long paramLong1, long paramLong2, int paramInt);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\LevelPropagator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */