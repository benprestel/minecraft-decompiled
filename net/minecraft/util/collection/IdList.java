/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import com.google.common.collect.Iterators;
/*    */ import com.google.common.collect.Lists;
/*    */ import it.unimi.dsi.fastutil.objects.Reference2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class IdList<T> implements IndexedIterable<T> {
/*    */   private int nextId;
/*    */   private final Reference2IntMap<T> idMap;
/*    */   private final List<T> list;
/*    */   
/*    */   public IdList() {
/* 18 */     this(512);
/*    */   }
/*    */   
/*    */   public IdList(int initialSize) {
/* 22 */     this.list = Lists.newArrayListWithExpectedSize(initialSize);
/* 23 */     this.idMap = (Reference2IntMap<T>)new Reference2IntOpenHashMap(initialSize);
/* 24 */     this.idMap.defaultReturnValue(-1);
/*    */   }
/*    */   
/*    */   public void set(T value, int id) {
/* 28 */     this.idMap.put(value, id);
/*    */     
/* 30 */     while (this.list.size() <= id) {
/* 31 */       this.list.add(null);
/*    */     }
/*    */     
/* 34 */     this.list.set(id, value);
/* 35 */     if (this.nextId <= id) {
/* 36 */       this.nextId = id + 1;
/*    */     }
/*    */   }
/*    */   
/*    */   public void add(T value) {
/* 41 */     set(value, this.nextId);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRawId(T value) {
/* 46 */     return this.idMap.getInt(value);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final T get(int index) {
/* 52 */     return (index >= 0 && index < this.list.size()) ? this.list.get(index) : null;
/*    */   }
/*    */   
/*    */   public Iterator<T> iterator() {
/* 56 */     return (Iterator<T>)Iterators.filter(this.list.iterator(), Objects::nonNull);
/*    */   }
/*    */   
/*    */   public boolean containsKey(int index) {
/* 60 */     return (get(index) != null);
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 65 */     return this.idMap.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\IdList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */