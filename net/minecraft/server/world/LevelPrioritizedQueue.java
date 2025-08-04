/*    */ package net.minecraft.server.world;
/*    */ import com.google.common.collect.Lists;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ 
/*    */ public class LevelPrioritizedQueue {
/*    */   public static final int LEVEL_COUNT = ChunkLevels.INACCESSIBLE + 2;
/*    */   private final List<Long2ObjectLinkedOpenHashMap<List<Runnable>>> values;
/*    */   private volatile int topPriority;
/*    */   private final String name;
/*    */   
/*    */   public LevelPrioritizedQueue(String name) {
/* 14 */     this.values = IntStream.range(0, LEVEL_COUNT).<Long2ObjectLinkedOpenHashMap<List<Runnable>>>mapToObj(level -> new Long2ObjectLinkedOpenHashMap()).toList(); this.topPriority = LEVEL_COUNT;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 20 */     this.name = name;
/*    */   }
/*    */   
/*    */   protected void updateLevel(int fromLevel, ChunkPos pos, int toLevel) {
/* 24 */     if (fromLevel >= LEVEL_COUNT)
/* 25 */       return;  Long2ObjectLinkedOpenHashMap<List<Runnable>> long2ObjectLinkedOpenHashMap = this.values.get(fromLevel);
/* 26 */     List<Runnable> list = (List<Runnable>)long2ObjectLinkedOpenHashMap.remove(pos.toLong());
/* 27 */     if (fromLevel == this.topPriority) {
/* 28 */       while (hasQueuedElement() && ((Long2ObjectLinkedOpenHashMap)this.values.get(this.topPriority)).isEmpty()) {
/* 29 */         this.topPriority++;
/*    */       }
/*    */     }
/*    */     
/* 33 */     if (list != null && !list.isEmpty()) {
/*    */       
/* 35 */       ((List<Runnable>)((Long2ObjectLinkedOpenHashMap)this.values.get(toLevel)).computeIfAbsent(pos.toLong(), chunkPos -> Lists.newArrayList())).addAll(list);
/*    */       
/* 37 */       this.topPriority = Math.min(this.topPriority, toLevel);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void add(Runnable task, long pos, int level) {
/* 44 */     ((List<Runnable>)((Long2ObjectLinkedOpenHashMap)this.values.get(level)).computeIfAbsent(pos, chunkPos -> Lists.newArrayList())).add(task);
/*    */     
/* 46 */     this.topPriority = Math.min(this.topPriority, level);
/*    */   }
/*    */   
/*    */   protected void remove(long pos, boolean removeElement) {
/* 50 */     for (Long2ObjectLinkedOpenHashMap<List<Runnable>> long2ObjectLinkedOpenHashMap : this.values) {
/* 51 */       List<Runnable> list = (List<Runnable>)long2ObjectLinkedOpenHashMap.get(pos);
/* 52 */       if (list == null)
/* 53 */         continue;  if (removeElement) {
/* 54 */         list.clear();
/*    */       }
/*    */       
/* 57 */       if (list.isEmpty()) {
/* 58 */         long2ObjectLinkedOpenHashMap.remove(pos);
/*    */       }
/*    */     } 
/*    */ 
/*    */     
/* 63 */     while (hasQueuedElement() && ((Long2ObjectLinkedOpenHashMap)this.values.get(this.topPriority)).isEmpty()) {
/* 64 */       this.topPriority++;
/*    */     }
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Entry poll() {
/* 70 */     if (!hasQueuedElement()) {
/* 71 */       return null;
/*    */     }
/* 73 */     int i = this.topPriority;
/* 74 */     Long2ObjectLinkedOpenHashMap<List<Runnable>> long2ObjectLinkedOpenHashMap = this.values.get(i);
/* 75 */     long l = long2ObjectLinkedOpenHashMap.firstLongKey();
/* 76 */     List<Runnable> list = (List<Runnable>)long2ObjectLinkedOpenHashMap.removeFirst();
/*    */     
/* 78 */     while (hasQueuedElement() && ((Long2ObjectLinkedOpenHashMap)this.values.get(this.topPriority)).isEmpty()) {
/* 79 */       this.topPriority++;
/*    */     }
/*    */     
/* 82 */     return new Entry(l, list);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasQueuedElement() {
/* 87 */     return (this.topPriority < LEVEL_COUNT);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 91 */     return this.name + " " + this.name + "..."; } public static final class Entry extends Record { private final long chunkPos; private final List<Runnable> tasks; public Entry(long l, List<Runnable> list) { this.chunkPos = l; this.tasks = list; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/world/LevelPrioritizedQueue$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #91	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 91 */       //   0	7	0	this	Lnet/minecraft/server/world/LevelPrioritizedQueue$Entry; } public long chunkPos() { return this.chunkPos; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/world/LevelPrioritizedQueue$Entry;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #91	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/world/LevelPrioritizedQueue$Entry; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/world/LevelPrioritizedQueue$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #91	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/world/LevelPrioritizedQueue$Entry;
/* 91 */       //   0	8	1	object	Ljava/lang/Object; } public List<Runnable> tasks() { return this.tasks; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\LevelPrioritizedQueue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */