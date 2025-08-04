/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Class2IntMap
/*    */ {
/*    */   public static final int MISSING = -1;
/*    */   private final Object2IntMap<Class<?>> backingMap;
/*    */   
/*    */   public Class2IntMap() {
/* 15 */     this.backingMap = (Object2IntMap<Class<?>>)Util.make(new Object2IntOpenHashMap(), object2IntOpenHashMap -> object2IntOpenHashMap.defaultReturnValue(-1));
/*    */   }
/*    */   
/*    */   public int get(Class<?> clazz) {
/* 19 */     int i = this.backingMap.getInt(clazz);
/* 20 */     if (i != -1) {
/* 21 */       return i;
/*    */     }
/* 23 */     Class<?> class_ = clazz;
/*    */     
/* 25 */     while ((class_ = class_.getSuperclass()) != Object.class) {
/* 26 */       int j = this.backingMap.getInt(class_);
/* 27 */       if (j != -1) {
/* 28 */         return j;
/*    */       }
/*    */     } 
/*    */     
/* 32 */     return -1;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getNext(Class<?> clazz) {
/* 37 */     return get(clazz) + 1;
/*    */   }
/*    */   
/*    */   public int put(Class<?> clazz) {
/* 41 */     int i = get(clazz);
/* 42 */     int j = (i == -1) ? 0 : (i + 1);
/* 43 */     this.backingMap.put(clazz, j);
/* 44 */     return j;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\Class2IntMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */