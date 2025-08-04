/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.AbstractList;
/*     */ import java.util.Deque;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.NoSuchElementException;
/*     */ import java.util.Objects;
/*     */ import java.util.SequencedCollection;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.UnaryOperator;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ArrayListDeque<T> extends AbstractList<T> implements ListDeque<T> {
/*     */   private static final int MISSING = 1;
/*     */   private Object[] array;
/*     */   
/*     */   public ArrayListDeque() {
/*  21 */     this(1);
/*     */   }
/*     */   private int startIndex; private int size;
/*     */   public ArrayListDeque(int size) {
/*  25 */     this.array = new Object[size];
/*  26 */     this.startIndex = 0;
/*  27 */     this.size = 0;
/*     */   }
/*     */   
/*     */   public int size() {
/*  31 */     return this.size;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public int getArrayLength() {
/*  36 */     return this.array.length;
/*     */   }
/*     */   
/*     */   private int wrap(int index) {
/*  40 */     return (index + this.startIndex) % this.array.length;
/*     */   }
/*     */   
/*     */   public T get(int index) {
/*  44 */     checkBounds(index);
/*  45 */     return getRaw(wrap(index));
/*     */   }
/*     */   
/*     */   private static void checkBounds(int start, int end) {
/*  49 */     if (start < 0 || start >= end) {
/*  50 */       throw new IndexOutOfBoundsException(start);
/*     */     }
/*     */   }
/*     */   
/*     */   private void checkBounds(int index) {
/*  55 */     checkBounds(index, this.size);
/*     */   }
/*     */   
/*     */   private T getRaw(int index) {
/*  59 */     return (T)this.array[index];
/*     */   }
/*     */   
/*     */   public T set(int index, T value) {
/*  63 */     checkBounds(index);
/*  64 */     Objects.requireNonNull(value);
/*  65 */     int i = wrap(index);
/*  66 */     T object = getRaw(i);
/*  67 */     this.array[i] = value;
/*  68 */     return object;
/*     */   }
/*     */   
/*     */   public void add(int index, T value) {
/*  72 */     checkBounds(index, this.size + 1);
/*  73 */     Objects.requireNonNull(value);
/*  74 */     if (this.size == this.array.length) {
/*  75 */       enlarge();
/*     */     }
/*     */     
/*  78 */     int i = wrap(index);
/*  79 */     if (index == this.size) {
/*  80 */       this.array[i] = value;
/*  81 */     } else if (index == 0) {
/*  82 */       this.startIndex--;
/*  83 */       if (this.startIndex < 0) {
/*  84 */         this.startIndex += this.array.length;
/*     */       }
/*     */       
/*  87 */       this.array[wrap(0)] = value;
/*     */     } else {
/*  89 */       for (int j = this.size - 1; j >= index; j--) {
/*  90 */         this.array[wrap(j + 1)] = this.array[wrap(j)];
/*     */       }
/*     */       
/*  93 */       this.array[i] = value;
/*     */     } 
/*     */     
/*  96 */     this.modCount++;
/*  97 */     this.size++;
/*     */   }
/*     */   
/*     */   private void enlarge() {
/* 101 */     int i = this.array.length + Math.max(this.array.length >> 1, 1);
/* 102 */     Object[] objects = new Object[i];
/* 103 */     copyTo(objects, this.size);
/* 104 */     this.startIndex = 0;
/* 105 */     this.array = objects;
/*     */   }
/*     */   
/*     */   public T remove(int index) {
/* 109 */     checkBounds(index);
/* 110 */     int i = wrap(index);
/* 111 */     T object = getRaw(i);
/* 112 */     if (index == 0) {
/* 113 */       this.array[i] = null;
/* 114 */       this.startIndex++;
/* 115 */     } else if (index == this.size - 1) {
/* 116 */       this.array[i] = null;
/*     */     } else {
/* 118 */       for (int j = index + 1; j < this.size; j++) {
/* 119 */         this.array[wrap(j - 1)] = get(j);
/*     */       }
/*     */       
/* 122 */       this.array[wrap(this.size - 1)] = null;
/*     */     } 
/*     */     
/* 125 */     this.modCount++;
/* 126 */     this.size--;
/* 127 */     return object;
/*     */   }
/*     */   
/*     */   public boolean removeIf(Predicate<? super T> predicate) {
/* 131 */     int i = 0;
/*     */     
/* 133 */     for (int j = 0; j < this.size; j++) {
/* 134 */       T object = get(j);
/* 135 */       if (predicate.test(object)) {
/* 136 */         i++;
/* 137 */       } else if (i != 0) {
/* 138 */         this.array[wrap(j - i)] = object;
/* 139 */         this.array[wrap(j)] = null;
/*     */       } 
/*     */     } 
/*     */     
/* 143 */     this.modCount += i;
/* 144 */     this.size -= i;
/* 145 */     return (i != 0);
/*     */   }
/*     */   
/*     */   private void copyTo(Object[] array, int size) {
/* 149 */     for (int i = 0; i < size; i++) {
/* 150 */       array[i] = get(i);
/*     */     }
/*     */   }
/*     */   
/*     */   public void replaceAll(UnaryOperator<T> mapper) {
/* 155 */     for (int i = 0; i < this.size; i++) {
/* 156 */       int j = wrap(i);
/* 157 */       this.array[j] = Objects.requireNonNull(mapper.apply(getRaw(i)));
/*     */     } 
/*     */   }
/*     */   
/*     */   public void forEach(Consumer<? super T> consumer) {
/* 162 */     for (int i = 0; i < this.size; i++) {
/* 163 */       consumer.accept(get(i));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addFirst(T value) {
/* 169 */     add(0, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addLast(T value) {
/* 174 */     add(this.size, value);
/*     */   }
/*     */   
/*     */   public boolean offerFirst(T value) {
/* 178 */     addFirst(value);
/* 179 */     return true;
/*     */   }
/*     */   
/*     */   public boolean offerLast(T value) {
/* 183 */     addLast(value);
/* 184 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public T removeFirst() {
/* 189 */     if (this.size == 0) {
/* 190 */       throw new NoSuchElementException();
/*     */     }
/* 192 */     return remove(0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T removeLast() {
/* 198 */     if (this.size == 0) {
/* 199 */       throw new NoSuchElementException();
/*     */     }
/* 201 */     return remove(this.size - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ListDeque<T> reversed() {
/* 207 */     return new ReversedWrapper(this, this);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public T pollFirst() {
/* 212 */     return (this.size == 0) ? null : removeFirst();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public T pollLast() {
/* 217 */     return (this.size == 0) ? null : removeLast();
/*     */   }
/*     */ 
/*     */   
/*     */   public T getFirst() {
/* 222 */     if (this.size == 0) {
/* 223 */       throw new NoSuchElementException();
/*     */     }
/* 225 */     return get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T getLast() {
/* 231 */     if (this.size == 0) {
/* 232 */       throw new NoSuchElementException();
/*     */     }
/* 234 */     return get(this.size - 1);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public T peekFirst() {
/* 240 */     return (this.size == 0) ? null : getFirst();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public T peekLast() {
/* 245 */     return (this.size == 0) ? null : getLast();
/*     */   }
/*     */   
/*     */   public boolean removeFirstOccurrence(Object value) {
/* 249 */     for (int i = 0; i < this.size; i++) {
/* 250 */       T object = get(i);
/* 251 */       if (Objects.equals(value, object)) {
/* 252 */         remove(i);
/* 253 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 257 */     return false;
/*     */   }
/*     */   
/*     */   public boolean removeLastOccurrence(Object value) {
/* 261 */     for (int i = this.size - 1; i >= 0; i--) {
/* 262 */       T object = get(i);
/* 263 */       if (Objects.equals(value, object)) {
/* 264 */         remove(i);
/* 265 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 269 */     return false;
/*     */   }
/*     */   
/*     */   public Iterator<T> descendingIterator() {
/* 273 */     return new IteratorImpl(this);
/*     */   }
/*     */   
/*     */   private class IteratorImpl implements Iterator<T> {
/*     */     private int currentIndex;
/*     */     
/*     */     public IteratorImpl(ArrayListDeque arrayListDeque) {
/* 280 */       this.currentIndex = arrayListDeque.size() - 1;
/*     */     }
/*     */     public boolean hasNext() {
/* 283 */       return (this.currentIndex >= 0);
/*     */     }
/*     */     
/*     */     public T next() {
/* 287 */       return this.field_45071.get(this.currentIndex--);
/*     */     }
/*     */     
/*     */     public void remove() {
/* 291 */       this.field_45071.remove(this.currentIndex + 1);
/*     */     }
/*     */   }
/*     */   
/*     */   private class ReversedWrapper extends AbstractList<T> implements ListDeque<T> {
/*     */     private final ArrayListDeque<T> original;
/*     */     
/*     */     public ReversedWrapper(ArrayListDeque arrayListDeque, ArrayListDeque<T> original) {
/* 299 */       this.original = original;
/*     */     }
/*     */ 
/*     */     
/*     */     public ListDeque<T> reversed() {
/* 304 */       return this.original;
/*     */     }
/*     */ 
/*     */     
/*     */     public T getFirst() {
/* 309 */       return this.original.getLast();
/*     */     }
/*     */ 
/*     */     
/*     */     public T getLast() {
/* 314 */       return this.original.getFirst();
/*     */     }
/*     */ 
/*     */     
/*     */     public void addFirst(T object) {
/* 319 */       this.original.addLast(object);
/*     */     }
/*     */ 
/*     */     
/*     */     public void addLast(T object) {
/* 324 */       this.original.addFirst(object);
/*     */     }
/*     */     
/*     */     public boolean offerFirst(T value) {
/* 328 */       return this.original.offerLast(value);
/*     */     }
/*     */     
/*     */     public boolean offerLast(T value) {
/* 332 */       return this.original.offerFirst(value);
/*     */     }
/*     */     
/*     */     public T pollFirst() {
/* 336 */       return this.original.pollLast();
/*     */     }
/*     */     
/*     */     public T pollLast() {
/* 340 */       return this.original.pollFirst();
/*     */     }
/*     */     
/*     */     public T peekFirst() {
/* 344 */       return this.original.peekLast();
/*     */     }
/*     */     
/*     */     public T peekLast() {
/* 348 */       return this.original.peekFirst();
/*     */     }
/*     */ 
/*     */     
/*     */     public T removeFirst() {
/* 353 */       return this.original.removeLast();
/*     */     }
/*     */ 
/*     */     
/*     */     public T removeLast() {
/* 358 */       return this.original.removeFirst();
/*     */     }
/*     */     
/*     */     public boolean removeFirstOccurrence(Object value) {
/* 362 */       return this.original.removeLastOccurrence(value);
/*     */     }
/*     */     
/*     */     public boolean removeLastOccurrence(Object value) {
/* 366 */       return this.original.removeFirstOccurrence(value);
/*     */     }
/*     */     
/*     */     public Iterator<T> descendingIterator() {
/* 370 */       return this.original.iterator();
/*     */     }
/*     */     
/*     */     public int size() {
/* 374 */       return this.original.size();
/*     */     }
/*     */     
/*     */     public boolean isEmpty() {
/* 378 */       return this.original.isEmpty();
/*     */     }
/*     */     
/*     */     public boolean contains(Object value) {
/* 382 */       return this.original.contains(value);
/*     */     }
/*     */     
/*     */     public T get(int index) {
/* 386 */       return this.original.get(getReversedIndex(index));
/*     */     }
/*     */     
/*     */     public T set(int index, T value) {
/* 390 */       return this.original.set(getReversedIndex(index), value);
/*     */     }
/*     */     
/*     */     public void add(int index, T value) {
/* 394 */       this.original.add(getReversedIndex(index) + 1, value);
/*     */     }
/*     */     
/*     */     public T remove(int index) {
/* 398 */       return this.original.remove(getReversedIndex(index));
/*     */     }
/*     */     
/*     */     public int indexOf(Object value) {
/* 402 */       return getReversedIndex(this.original.lastIndexOf(value));
/*     */     }
/*     */     
/*     */     public int lastIndexOf(Object value) {
/* 406 */       return getReversedIndex(this.original.indexOf(value));
/*     */     }
/*     */     
/*     */     public List<T> subList(int start, int end) {
/* 410 */       return this.original.subList(getReversedIndex(end) + 1, getReversedIndex(start) + 1).reversed();
/*     */     }
/*     */     
/*     */     public Iterator<T> iterator() {
/* 414 */       return this.original.descendingIterator();
/*     */     }
/*     */     
/*     */     public void clear() {
/* 418 */       this.original.clear();
/*     */     }
/*     */     
/*     */     private int getReversedIndex(int index) {
/* 422 */       return (index == -1) ? -1 : (this.original.size() - 1 - index);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\ArrayListDeque.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */