/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.AbstractList;
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ import org.apache.commons.lang3.Validate;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class DefaultedList<E> extends AbstractList<E> {
/*    */   private final List<E> delegate;
/*    */   @Nullable
/*    */   private final E initialElement;
/*    */   
/*    */   public static <E> DefaultedList<E> of() {
/* 17 */     return new DefaultedList<>(Lists.newArrayList(), null);
/*    */   }
/*    */   
/*    */   public static <E> DefaultedList<E> ofSize(int size) {
/* 21 */     return new DefaultedList<>(Lists.newArrayListWithCapacity(size), null);
/*    */   }
/*    */   
/*    */   public static <E> DefaultedList<E> ofSize(int size, E defaultValue) {
/* 25 */     Validate.notNull(defaultValue);
/* 26 */     Object[] objects = new Object[size];
/* 27 */     Arrays.fill(objects, defaultValue);
/* 28 */     return new DefaultedList<>(Arrays.asList((E[])objects), defaultValue);
/*    */   }
/*    */   
/*    */   @SafeVarargs
/*    */   public static <E> DefaultedList<E> copyOf(E defaultValue, E... values) {
/* 33 */     return new DefaultedList<>(Arrays.asList(values), defaultValue);
/*    */   }
/*    */   
/*    */   protected DefaultedList(List<E> delegate, @Nullable E initialElement) {
/* 37 */     this.delegate = delegate;
/* 38 */     this.initialElement = initialElement;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public E get(int index) {
/* 43 */     return this.delegate.get(index);
/*    */   }
/*    */   
/*    */   public E set(int index, E element) {
/* 47 */     Validate.notNull(element);
/* 48 */     return this.delegate.set(index, element);
/*    */   }
/*    */   
/*    */   public void add(int index, E element) {
/* 52 */     Validate.notNull(element);
/* 53 */     this.delegate.add(index, element);
/*    */   }
/*    */   
/*    */   public E remove(int index) {
/* 57 */     return this.delegate.remove(index);
/*    */   }
/*    */   
/*    */   public int size() {
/* 61 */     return this.delegate.size();
/*    */   }
/*    */   
/*    */   public void clear() {
/* 65 */     if (this.initialElement == null) {
/* 66 */       super.clear();
/*    */     } else {
/* 68 */       for (int i = 0; i < size(); i++)
/* 69 */         set(i, this.initialElement); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\DefaultedList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */