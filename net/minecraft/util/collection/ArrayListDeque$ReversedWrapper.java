/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import java.util.AbstractList;
/*     */ import java.util.Deque;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.SequencedCollection;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ReversedWrapper
/*     */   extends AbstractList<T>
/*     */   implements ListDeque<T>
/*     */ {
/*     */   private final ArrayListDeque<T> original;
/*     */   
/*     */   public ReversedWrapper(ArrayListDeque arrayListDeque, ArrayListDeque<T> original) {
/* 299 */     this.original = original;
/*     */   }
/*     */ 
/*     */   
/*     */   public ListDeque<T> reversed() {
/* 304 */     return this.original;
/*     */   }
/*     */ 
/*     */   
/*     */   public T getFirst() {
/* 309 */     return this.original.getLast();
/*     */   }
/*     */ 
/*     */   
/*     */   public T getLast() {
/* 314 */     return this.original.getFirst();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addFirst(T object) {
/* 319 */     this.original.addLast(object);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addLast(T object) {
/* 324 */     this.original.addFirst(object);
/*     */   }
/*     */   
/*     */   public boolean offerFirst(T value) {
/* 328 */     return this.original.offerLast(value);
/*     */   }
/*     */   
/*     */   public boolean offerLast(T value) {
/* 332 */     return this.original.offerFirst(value);
/*     */   }
/*     */   
/*     */   public T pollFirst() {
/* 336 */     return this.original.pollLast();
/*     */   }
/*     */   
/*     */   public T pollLast() {
/* 340 */     return this.original.pollFirst();
/*     */   }
/*     */   
/*     */   public T peekFirst() {
/* 344 */     return this.original.peekLast();
/*     */   }
/*     */   
/*     */   public T peekLast() {
/* 348 */     return this.original.peekFirst();
/*     */   }
/*     */ 
/*     */   
/*     */   public T removeFirst() {
/* 353 */     return this.original.removeLast();
/*     */   }
/*     */ 
/*     */   
/*     */   public T removeLast() {
/* 358 */     return this.original.removeFirst();
/*     */   }
/*     */   
/*     */   public boolean removeFirstOccurrence(Object value) {
/* 362 */     return this.original.removeLastOccurrence(value);
/*     */   }
/*     */   
/*     */   public boolean removeLastOccurrence(Object value) {
/* 366 */     return this.original.removeFirstOccurrence(value);
/*     */   }
/*     */   
/*     */   public Iterator<T> descendingIterator() {
/* 370 */     return this.original.iterator();
/*     */   }
/*     */   
/*     */   public int size() {
/* 374 */     return this.original.size();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 378 */     return this.original.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean contains(Object value) {
/* 382 */     return this.original.contains(value);
/*     */   }
/*     */   
/*     */   public T get(int index) {
/* 386 */     return this.original.get(getReversedIndex(index));
/*     */   }
/*     */   
/*     */   public T set(int index, T value) {
/* 390 */     return this.original.set(getReversedIndex(index), value);
/*     */   }
/*     */   
/*     */   public void add(int index, T value) {
/* 394 */     this.original.add(getReversedIndex(index) + 1, value);
/*     */   }
/*     */   
/*     */   public T remove(int index) {
/* 398 */     return this.original.remove(getReversedIndex(index));
/*     */   }
/*     */   
/*     */   public int indexOf(Object value) {
/* 402 */     return getReversedIndex(this.original.lastIndexOf(value));
/*     */   }
/*     */   
/*     */   public int lastIndexOf(Object value) {
/* 406 */     return getReversedIndex(this.original.indexOf(value));
/*     */   }
/*     */   
/*     */   public List<T> subList(int start, int end) {
/* 410 */     return this.original.subList(getReversedIndex(end) + 1, getReversedIndex(start) + 1).reversed();
/*     */   }
/*     */   
/*     */   public Iterator<T> iterator() {
/* 414 */     return this.original.descendingIterator();
/*     */   }
/*     */   
/*     */   public void clear() {
/* 418 */     this.original.clear();
/*     */   }
/*     */   
/*     */   private int getReversedIndex(int index) {
/* 422 */     return (index == -1) ? -1 : (this.original.size() - 1 - index);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\ArrayListDeque$ReversedWrapper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */