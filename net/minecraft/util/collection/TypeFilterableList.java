/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Iterators;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.AbstractCollection;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.util.Util;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TypeFilterableList<T>
/*     */   extends AbstractCollection<T>
/*     */ {
/*     */   private final Map<Class<?>, List<T>> elementsByType;
/*     */   private final Class<T> elementType;
/*     */   private final List<T> allElements;
/*     */   
/*     */   public TypeFilterableList(Class<T> elementType) {
/*  32 */     this.elementsByType = Maps.newHashMap(); this.allElements = Lists.newArrayList(); this.elementType = elementType;
/*  33 */     this.elementsByType.put(elementType, this.allElements);
/*     */   }
/*     */   
/*     */   public boolean add(T e) {
/*  37 */     boolean bl = false;
/*     */     
/*  39 */     for (Map.Entry<Class<?>, List<T>> entry : this.elementsByType.entrySet()) {
/*  40 */       if (((Class)entry.getKey()).isInstance(e)) {
/*  41 */         bl |= ((List<T>)entry.getValue()).add(e);
/*     */       }
/*     */     } 
/*     */     
/*  45 */     return bl;
/*     */   }
/*     */   
/*     */   public boolean remove(Object o) {
/*  49 */     boolean bl = false;
/*     */     
/*  51 */     for (Map.Entry<Class<?>, List<T>> entry : this.elementsByType.entrySet()) {
/*  52 */       if (((Class)entry.getKey()).isInstance(o)) {
/*  53 */         List<T> list = entry.getValue();
/*  54 */         bl |= list.remove(o);
/*     */       } 
/*     */     } 
/*     */     
/*  58 */     return bl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(Object o) {
/*  68 */     return getAllOfType(o.getClass()).contains(o);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <S> Collection<S> getAllOfType(Class<S> type) {
/*  85 */     if (!this.elementType.isAssignableFrom(type)) {
/*  86 */       throw new IllegalArgumentException("Don't know how to search for " + String.valueOf(type));
/*     */     }
/*     */     
/*  89 */     List<? extends T> list = this.elementsByType.computeIfAbsent(type, typeClass -> { Objects.requireNonNull(typeClass); return (List)this.allElements.stream().filter(typeClass::isInstance).collect(Util.toArrayList());
/*  90 */         }); return Collections.unmodifiableCollection(list);
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<T> iterator() {
/*  95 */     return (Iterator<T>)(this.allElements.isEmpty() ? Collections.emptyIterator() : Iterators.unmodifiableIterator(this.allElements.iterator()));
/*     */   }
/*     */   
/*     */   public List<T> copy() {
/*  99 */     return (List<T>)ImmutableList.copyOf(this.allElements);
/*     */   }
/*     */   
/*     */   public int size() {
/* 103 */     return this.allElements.size();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\TypeFilterableList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */