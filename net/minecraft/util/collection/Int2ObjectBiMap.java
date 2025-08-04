/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import com.google.common.base.Predicates;
/*     */ import com.google.common.collect.Iterators;
/*     */ import java.util.Arrays;
/*     */ import java.util.Iterator;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class Int2ObjectBiMap<K> implements IndexedIterable<K> {
/*     */   private static final int ABSENT = -1;
/*     */   private static final Object EMPTY = null;
/*     */   private static final float LOAD_FACTOR = 0.8F;
/*     */   private K[] values;
/*     */   private int[] ids;
/*     */   private K[] idToValues;
/*     */   private int nextId;
/*     */   private int size;
/*     */   
/*     */   private Int2ObjectBiMap(int size) {
/*  21 */     this.values = (K[])new Object[size];
/*  22 */     this.ids = new int[size];
/*  23 */     this.idToValues = (K[])new Object[size];
/*     */   }
/*     */   
/*     */   private Int2ObjectBiMap(K[] values, int[] ids, K[] idToValues, int nextId, int size) {
/*  27 */     this.values = values;
/*  28 */     this.ids = ids;
/*  29 */     this.idToValues = idToValues;
/*  30 */     this.nextId = nextId;
/*  31 */     this.size = size;
/*     */   }
/*     */   
/*     */   public static <A> Int2ObjectBiMap<A> create(int expectedSize) {
/*  35 */     return new Int2ObjectBiMap<>((int)(expectedSize / 0.8F));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRawId(@Nullable K value) {
/*  40 */     return getIdFromIndex(findIndex(value, getIdealIndex(value)));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public K get(int index) {
/*  46 */     return (index < 0 || index >= this.idToValues.length) ? null : this.idToValues[index];
/*     */   }
/*     */   
/*     */   private int getIdFromIndex(int index) {
/*  50 */     return (index == -1) ? -1 : this.ids[index];
/*     */   }
/*     */   
/*     */   public boolean contains(K value) {
/*  54 */     return (getRawId(value) != -1);
/*     */   }
/*     */   
/*     */   public boolean containsKey(int index) {
/*  58 */     return (get(index) != null);
/*     */   }
/*     */   
/*     */   public int add(K value) {
/*  62 */     int i = nextId();
/*  63 */     put(value, i);
/*  64 */     return i;
/*     */   }
/*     */   
/*     */   private int nextId() {
/*  68 */     while (this.nextId < this.idToValues.length && this.idToValues[this.nextId] != null) {
/*  69 */       this.nextId++;
/*     */     }
/*     */     
/*  72 */     return this.nextId;
/*     */   }
/*     */   
/*     */   private void resize(int newSize) {
/*  76 */     K[] objects = this.values;
/*  77 */     int[] is = this.ids;
/*  78 */     Int2ObjectBiMap<K> int2ObjectBiMap = new Int2ObjectBiMap(newSize);
/*     */     
/*  80 */     for (int i = 0; i < objects.length; i++) {
/*  81 */       if (objects[i] != null) {
/*  82 */         int2ObjectBiMap.put(objects[i], is[i]);
/*     */       }
/*     */     } 
/*     */     
/*  86 */     this.values = int2ObjectBiMap.values;
/*  87 */     this.ids = int2ObjectBiMap.ids;
/*  88 */     this.idToValues = int2ObjectBiMap.idToValues;
/*  89 */     this.nextId = int2ObjectBiMap.nextId;
/*  90 */     this.size = int2ObjectBiMap.size;
/*     */   }
/*     */   
/*     */   public void put(K value, int id) {
/*  94 */     int i = Math.max(id, this.size + 1);
/*  95 */     if (i >= this.values.length * 0.8F) {
/*  96 */       int k = this.values.length << 1;
/*     */       
/*  98 */       while (k < id) {
/*  99 */         k <<= 1;
/*     */       }
/*     */       
/* 102 */       resize(k);
/*     */     } 
/*     */     
/* 105 */     int j = findFree(getIdealIndex(value));
/* 106 */     this.values[j] = value;
/* 107 */     this.ids[j] = id;
/* 108 */     this.idToValues[id] = value;
/* 109 */     this.size++;
/* 110 */     if (id == this.nextId) {
/* 111 */       this.nextId++;
/*     */     }
/*     */   }
/*     */   
/*     */   private int getIdealIndex(@Nullable K value) {
/* 116 */     return (MathHelper.idealHash(System.identityHashCode(value)) & Integer.MAX_VALUE) % this.values.length;
/*     */   }
/*     */   private int findIndex(@Nullable K value, int id) {
/*     */     int i;
/* 120 */     for (i = id; i < this.values.length; i++) {
/* 121 */       if (this.values[i] == value) {
/* 122 */         return i;
/*     */       }
/*     */       
/* 125 */       if (this.values[i] == EMPTY) {
/* 126 */         return -1;
/*     */       }
/*     */     } 
/*     */     
/* 130 */     for (i = 0; i < id; i++) {
/* 131 */       if (this.values[i] == value) {
/* 132 */         return i;
/*     */       }
/*     */       
/* 135 */       if (this.values[i] == EMPTY) {
/* 136 */         return -1;
/*     */       }
/*     */     } 
/*     */     
/* 140 */     return -1;
/*     */   }
/*     */   private int findFree(int size) {
/*     */     int i;
/* 144 */     for (i = size; i < this.values.length; i++) {
/* 145 */       if (this.values[i] == EMPTY) {
/* 146 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 150 */     for (i = 0; i < size; i++) {
/* 151 */       if (this.values[i] == EMPTY) {
/* 152 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 156 */     throw new RuntimeException("Overflowed :(");
/*     */   }
/*     */   
/*     */   public Iterator<K> iterator() {
/* 160 */     return (Iterator<K>)Iterators.filter((Iterator)Iterators.forArray((Object[])this.idToValues), Predicates.notNull());
/*     */   }
/*     */   
/*     */   public void clear() {
/* 164 */     Arrays.fill((Object[])this.values, (Object)null);
/* 165 */     Arrays.fill((Object[])this.idToValues, (Object)null);
/* 166 */     this.nextId = 0;
/* 167 */     this.size = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 172 */     return this.size;
/*     */   }
/*     */   
/*     */   public Int2ObjectBiMap<K> copy() {
/* 176 */     return new Int2ObjectBiMap((K[])this.values.clone(), (int[])this.ids.clone(), (K[])this.idToValues.clone(), this.nextId, this.size);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\Int2ObjectBiMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */