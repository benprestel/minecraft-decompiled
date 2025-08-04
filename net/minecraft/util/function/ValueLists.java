/*    */ package net.minecraft.util.function;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*    */ import java.util.Arrays;
/*    */ import java.util.Objects;
/*    */ import java.util.function.IntFunction;
/*    */ import java.util.function.ToIntFunction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class ValueLists
/*    */ {
/*    */   private static <T> IntFunction<T> createIndexToValueFunction(ToIntFunction<T> valueToIndexFunction, T[] values) {
/* 13 */     if (values.length == 0) {
/* 14 */       throw new IllegalArgumentException("Empty value list");
/*    */     }
/* 16 */     Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
/*    */     
/* 18 */     for (T object : values) {
/* 19 */       int i = valueToIndexFunction.applyAsInt(object);
/* 20 */       T object2 = (T)int2ObjectOpenHashMap.put(i, object);
/* 21 */       if (object2 != null) {
/* 22 */         throw new IllegalArgumentException("Duplicate entry on id " + i + ": current=" + String.valueOf(object) + ", previous=" + String.valueOf(object2));
/*    */       }
/*    */     } 
/*    */     
/* 26 */     return (IntFunction<T>)int2ObjectOpenHashMap;
/*    */   }
/*    */ 
/*    */   
/*    */   public static <T> IntFunction<T> createIndexToValueFunction(ToIntFunction<T> valueToIndexFunction, T[] values, T fallback) {
/* 31 */     IntFunction<T> intFunction = createIndexToValueFunction(valueToIndexFunction, values);
/* 32 */     return index -> Objects.requireNonNullElse(intFunction.apply(index), object);
/*    */   }
/*    */   
/*    */   private static <T> T[] validate(ToIntFunction<T> valueToIndexFunction, T[] values) {
/* 36 */     int i = values.length;
/* 37 */     if (i == 0) {
/* 38 */       throw new IllegalArgumentException("Empty value list");
/*    */     }
/* 40 */     T[] objects = (T[])values.clone();
/* 41 */     Arrays.fill((Object[])objects, (Object)null);
/*    */     
/* 43 */     for (T object : values) {
/* 44 */       int j = valueToIndexFunction.applyAsInt(object);
/* 45 */       if (j < 0 || j >= i) {
/* 46 */         throw new IllegalArgumentException("Values are not continous, found index " + j + " for value " + String.valueOf(object));
/*    */       }
/*    */       
/* 49 */       T object2 = objects[j];
/* 50 */       if (object2 != null) {
/* 51 */         throw new IllegalArgumentException("Duplicate entry on id " + j + ": current=" + String.valueOf(object) + ", previous=" + String.valueOf(object2));
/*    */       }
/*    */       
/* 54 */       objects[j] = object;
/*    */     } 
/*    */     
/* 57 */     for (int k = 0; k < i; k++) {
/* 58 */       if (objects[k] == null) {
/* 59 */         throw new IllegalArgumentException("Missing value at index: " + k);
/*    */       }
/*    */     } 
/*    */     
/* 63 */     return objects;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> IntFunction<T> createIndexToValueFunction(ToIntFunction<T> valueToIndexFunction, T[] values, OutOfBoundsHandling outOfBoundsHandling) {
/* 70 */     T object, objects[] = validate(valueToIndexFunction, values);
/* 71 */     int i = objects.length;
/*    */     
/* 73 */     switch (outOfBoundsHandling.ordinal()) { default: throw new MatchException(null, null);
/*    */       case 0:
/* 75 */         object = objects[0];
/*    */       case 1:
/*    */       
/*    */       case 2:
/*    */         break; }
/*    */     
/*    */     return index -> objects[MathHelper.clamp(index, 0, i - 1)];
/*    */   }
/*    */   
/*    */   public enum OutOfBoundsHandling {
/*    */     ZERO, WRAP, CLAMP;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\function\ValueLists.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */