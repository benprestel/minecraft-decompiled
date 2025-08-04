/*    */ package net.minecraft.util.crash;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*    */ import java.util.Queue;
/*    */ import net.minecraft.util.collection.ArrayListDeque;
/*    */ 
/*    */ public class SuppressedExceptionsTracker {
/*    */   private static final int MAX_QUEUE_SIZE = 8;
/*    */   private final Queue<Entry> queue = (Queue<Entry>)new ArrayListDeque();
/*    */   private final Object2IntLinkedOpenHashMap<Key> keyToCount = new Object2IntLinkedOpenHashMap();
/*    */   
/*    */   private static long currentTimeMillis() {
/* 15 */     return System.currentTimeMillis();
/*    */   }
/*    */   
/*    */   public synchronized void onSuppressedException(String location, Throwable exception) {
/* 19 */     long l = currentTimeMillis();
/* 20 */     String string = exception.getMessage();
/* 21 */     this.queue.add(new Entry(l, location, (Class)exception.getClass(), string));
/*    */     
/* 23 */     while (this.queue.size() > 8) {
/* 24 */       this.queue.remove();
/*    */     }
/*    */     
/* 27 */     Key key = new Key(location, (Class)exception.getClass());
/* 28 */     int i = this.keyToCount.getInt(key);
/* 29 */     this.keyToCount.putAndMoveToFirst(key, i + 1);
/*    */   }
/*    */   
/*    */   public synchronized String collect() {
/* 33 */     long l = currentTimeMillis();
/* 34 */     StringBuilder stringBuilder = new StringBuilder();
/* 35 */     if (!this.queue.isEmpty()) {
/* 36 */       stringBuilder.append("\n\t\tLatest entries:\n");
/*    */       
/* 38 */       for (Entry entry : this.queue) {
/* 39 */         stringBuilder.append("\t\t\t")
/* 40 */           .append(entry.location)
/* 41 */           .append(":")
/* 42 */           .append(entry.cls)
/* 43 */           .append(": ")
/* 44 */           .append(entry.message)
/* 45 */           .append(" (")
/* 46 */           .append(l - entry.timestampMs)
/* 47 */           .append("ms ago)")
/* 48 */           .append("\n");
/*    */       }
/*    */     } 
/*    */     
/* 52 */     if (!this.keyToCount.isEmpty()) {
/* 53 */       if (stringBuilder.isEmpty()) {
/* 54 */         stringBuilder.append("\n");
/*    */       }
/*    */       
/* 57 */       stringBuilder.append("\t\tEntry counts:\n");
/*    */       
/* 59 */       for (ObjectIterator<Object2IntMap.Entry<Key>> objectIterator = Object2IntMaps.fastIterable((Object2IntMap)this.keyToCount).iterator(); objectIterator.hasNext(); ) { Object2IntMap.Entry<Key> entry2 = objectIterator.next();
/* 60 */         stringBuilder.append("\t\t\t")
/* 61 */           .append(((Key)entry2.getKey()).location)
/* 62 */           .append(":")
/* 63 */           .append(((Key)entry2.getKey()).cls)
/* 64 */           .append(" x ")
/* 65 */           .append(entry2.getIntValue())
/* 66 */           .append("\n"); }
/*    */     
/*    */     } 
/*    */     
/* 70 */     return stringBuilder.isEmpty() ? "~~NONE~~" : stringBuilder.toString(); } private static final class Entry extends Record { final long timestampMs; final String location; final Class<? extends Throwable> cls; final String message; Entry(long l, String string, Class<? extends Throwable> class_, String string2) { this.timestampMs = l; this.location = string; this.cls = class_; this.message = string2; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #70	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 70 */       //   0	7	0	this	Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Entry; } public long timestampMs() { return this.timestampMs; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Entry;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #70	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Entry; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #70	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Entry;
/* 70 */       //   0	8	1	object	Ljava/lang/Object; } public String location() { return this.location; } public Class<? extends Throwable> cls() { return this.cls; } public String message() { return this.message; } } private static final class Key extends Record { final String location; final Class<? extends Throwable> cls; Key(String string, Class<? extends Throwable> class_) { this.location = string; this.cls = class_; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Key;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #70	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Key; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Key;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #70	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Key; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Key;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #70	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/crash/SuppressedExceptionsTracker$Key;
/* 70 */       //   0	8	1	object	Ljava/lang/Object; } public String location() { return this.location; } public Class<? extends Throwable> cls() { return this.cls; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\crash\SuppressedExceptionsTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */