/*     */ package net.minecraft.util;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Nullables
/*     */ {
/*     */   @Deprecated
/*     */   public static <T> T requireNonNullElse(@Nullable T first, T second) {
/*  16 */     return Objects.requireNonNullElse(first, second);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static <T, R> R map(@Nullable T value, Function<T, R> mapper) {
/*  27 */     return (value == null) ? null : mapper.apply(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T, R> R mapOrElse(@Nullable T value, Function<T, R> mapper, R other) {
/*  38 */     return (value == null) ? other : mapper.apply(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T, R> R mapOrElseGet(@Nullable T value, Function<T, R> mapper, Supplier<R> getter) {
/*  49 */     return (value == null) ? getter.get() : mapper.apply(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static <T> T getFirst(Collection<T> collection) {
/*  57 */     Iterator<T> iterator = collection.iterator();
/*  58 */     return iterator.hasNext() ? iterator.next() : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T getFirstOrElse(Collection<T> collection, T defaultValue) {
/*  65 */     Iterator<T> iterator = collection.iterator();
/*  66 */     return iterator.hasNext() ? iterator.next() : defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> T getFirstOrElseGet(Collection<T> collection, Supplier<T> getter) {
/*  73 */     Iterator<T> iterator = collection.iterator();
/*  74 */     return iterator.hasNext() ? iterator.next() : getter.get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> boolean isEmpty(@Nullable T[] array) {
/*  81 */     return (array == null || array.length == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable boolean[] array) {
/*  88 */     return (array == null || array.length == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable byte[] array) {
/*  95 */     return (array == null || array.length == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable char[] array) {
/* 102 */     return (array == null || array.length == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable short[] array) {
/* 109 */     return (array == null || array.length == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable int[] array) {
/* 116 */     return (array == null || array.length == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable long[] array) {
/* 123 */     return (array == null || array.length == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable float[] array) {
/* 130 */     return (array == null || array.length == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable double[] array) {
/* 137 */     return (array == null || array.length == 0);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Nullables.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */