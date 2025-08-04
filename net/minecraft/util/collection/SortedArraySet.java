/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrays;
/*     */ import java.util.AbstractSet;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.NoSuchElementException;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SortedArraySet<T> extends AbstractSet<T> {
/*     */   private static final int DEFAULT_CAPACITY = 10;
/*     */   private final Comparator<T> comparator;
/*     */   T[] elements;
/*     */   int size;
/*     */   
/*     */   private SortedArraySet(int initialCapacity, Comparator<T> comparator) {
/*  19 */     this.comparator = comparator;
/*  20 */     if (initialCapacity < 0) {
/*  21 */       throw new IllegalArgumentException("Initial capacity (" + initialCapacity + ") is negative");
/*     */     }
/*  23 */     this.elements = cast(new Object[initialCapacity]);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T extends Comparable<T>> SortedArraySet<T> create() {
/*  28 */     return create(10);
/*     */   }
/*     */   
/*     */   public static <T extends Comparable<T>> SortedArraySet<T> create(int initialCapacity) {
/*  32 */     return new SortedArraySet<>(initialCapacity, (Comparator)Comparator.naturalOrder());
/*     */   }
/*     */   
/*     */   public static <T> SortedArraySet<T> create(Comparator<T> comparator) {
/*  36 */     return create(comparator, 10);
/*     */   }
/*     */   
/*     */   public static <T> SortedArraySet<T> create(Comparator<T> comparator, int initialCapacity) {
/*  40 */     return new SortedArraySet<>(initialCapacity, comparator);
/*     */   }
/*     */   
/*     */   private static <T> T[] cast(Object[] array) {
/*  44 */     return (T[])array;
/*     */   }
/*     */   
/*     */   private int binarySearch(T object) {
/*  48 */     return Arrays.binarySearch(this.elements, 0, this.size, object, this.comparator);
/*     */   }
/*     */   
/*     */   private static int insertionPoint(int binarySearchResult) {
/*  52 */     return -binarySearchResult - 1;
/*     */   }
/*     */   
/*     */   public boolean add(T object) {
/*  56 */     int i = binarySearch(object);
/*  57 */     if (i >= 0) {
/*  58 */       return false;
/*     */     }
/*  60 */     int j = insertionPoint(i);
/*  61 */     add(object, j);
/*  62 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void ensureCapacity(int minCapacity) {
/*  67 */     if (minCapacity <= this.elements.length)
/*  68 */       return;  if (this.elements != ObjectArrays.DEFAULT_EMPTY_ARRAY) {
/*  69 */       minCapacity = Util.nextCapacity(this.elements.length, minCapacity);
/*  70 */     } else if (minCapacity < 10) {
/*  71 */       minCapacity = 10;
/*     */     } 
/*     */     
/*  74 */     Object[] objects = new Object[minCapacity];
/*  75 */     System.arraycopy(this.elements, 0, objects, 0, this.size);
/*  76 */     this.elements = cast(objects);
/*     */   }
/*     */ 
/*     */   
/*     */   private void add(T object, int index) {
/*  81 */     ensureCapacity(this.size + 1);
/*  82 */     if (index != this.size) {
/*  83 */       System.arraycopy(this.elements, index, this.elements, index + 1, this.size - index);
/*     */     }
/*     */     
/*  86 */     this.elements[index] = object;
/*  87 */     this.size++;
/*     */   }
/*     */   
/*     */   void remove(int index) {
/*  91 */     this.size--;
/*  92 */     if (index != this.size) {
/*  93 */       System.arraycopy(this.elements, index + 1, this.elements, index, this.size - index);
/*     */     }
/*     */     
/*  96 */     this.elements[this.size] = null;
/*     */   }
/*     */   
/*     */   private T get(int index) {
/* 100 */     return this.elements[index];
/*     */   }
/*     */   
/*     */   public T addAndGet(T object) {
/* 104 */     int i = binarySearch(object);
/* 105 */     if (i >= 0) {
/* 106 */       return get(i);
/*     */     }
/* 108 */     add(object, insertionPoint(i));
/* 109 */     return object;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(Object object) {
/* 114 */     int i = binarySearch((T)object);
/* 115 */     if (i >= 0) {
/* 116 */       remove(i);
/* 117 */       return true;
/*     */     } 
/* 119 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public T getIfContains(T object) {
/* 125 */     int i = binarySearch(object);
/* 126 */     return (i >= 0) ? get(i) : null;
/*     */   }
/*     */   
/*     */   public T first() {
/* 130 */     return get(0);
/*     */   }
/*     */   
/*     */   public T last() {
/* 134 */     return get(this.size - 1);
/*     */   }
/*     */   
/*     */   public boolean contains(Object object) {
/* 138 */     int i = binarySearch((T)object);
/* 139 */     return (i >= 0);
/*     */   }
/*     */   
/*     */   public Iterator<T> iterator() {
/* 143 */     return new SetIterator(this);
/*     */   }
/*     */   
/*     */   public int size() {
/* 147 */     return this.size;
/*     */   }
/*     */   
/*     */   public Object[] toArray() {
/* 151 */     return Arrays.copyOf(this.elements, this.size, Object[].class);
/*     */   }
/*     */   
/*     */   public <U> U[] toArray(U[] array) {
/* 155 */     if (array.length < this.size) {
/* 156 */       return Arrays.copyOf(this.elements, this.size, (Class)array.getClass());
/*     */     }
/* 158 */     System.arraycopy(this.elements, 0, array, 0, this.size);
/* 159 */     if (array.length > this.size) {
/* 160 */       array[this.size] = null;
/*     */     }
/*     */     
/* 163 */     return array;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 168 */     Arrays.fill((Object[])this.elements, 0, this.size, (Object)null);
/* 169 */     this.size = 0;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 173 */     if (this == o) {
/* 174 */       return true;
/*     */     }
/* 176 */     if (o instanceof SortedArraySet) { SortedArraySet<?> sortedArraySet = (SortedArraySet)o; if (this.comparator.equals(sortedArraySet.comparator)) {
/* 177 */         return (this.size == sortedArraySet.size && Arrays.equals((Object[])this.elements, (Object[])sortedArraySet.elements));
/*     */       } }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 207 */     return super.equals(o);
/*     */   }
/*     */   
/*     */   private class SetIterator implements Iterator<T> {
/*     */     private int nextIndex;
/*     */     private int lastIndex = -1;
/*     */     
/*     */     SetIterator(SortedArraySet sortedArraySet) {}
/*     */     
/*     */     public boolean hasNext() {
/*     */       return (this.nextIndex < this.field_21565.size);
/*     */     }
/*     */     
/*     */     public T next() {
/*     */       if (this.nextIndex >= this.field_21565.size)
/*     */         throw new NoSuchElementException(); 
/*     */       this.lastIndex = this.nextIndex++;
/*     */       return this.field_21565.elements[this.lastIndex];
/*     */     }
/*     */     
/*     */     public void remove() {
/*     */       if (this.lastIndex == -1)
/*     */         throw new IllegalStateException(); 
/*     */       this.field_21565.remove(this.lastIndex);
/*     */       this.nextIndex--;
/*     */       this.lastIndex = -1;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\SortedArraySet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */