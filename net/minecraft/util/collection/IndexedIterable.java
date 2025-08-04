/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface IndexedIterable<T>
/*    */   extends Iterable<T>
/*    */ {
/*    */   public static final int ABSENT_RAW_ID = -1;
/*    */   
/*    */   int getRawId(T paramT);
/*    */   
/*    */   @Nullable
/*    */   T get(int paramInt);
/*    */   
/*    */   default T getOrThrow(int index) {
/* 19 */     T object = get(index);
/* 20 */     if (object == null) {
/* 21 */       throw new IllegalArgumentException("No value with id " + index);
/*    */     }
/* 23 */     return object;
/*    */   }
/*    */ 
/*    */   
/*    */   default int getRawIdOrThrow(T value) {
/* 28 */     int i = getRawId(value);
/* 29 */     if (i == -1) {
/* 30 */       throw new IllegalArgumentException("Can't find id for '" + String.valueOf(value) + "' in map " + String.valueOf(this));
/*    */     }
/* 32 */     return i;
/*    */   }
/*    */   
/*    */   int size();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\IndexedIterable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */