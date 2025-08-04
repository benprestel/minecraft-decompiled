/*    */ package net.minecraft.util;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface TypeFilter<B, T extends B>
/*    */ {
/*    */   static <B, T extends B> TypeFilter<B, T> instanceOf(Class<T> cls) {
/* 17 */     return new TypeFilter<B, T>(cls)
/*    */       {
/*    */         @Nullable
/*    */         public T downcast(B obj) {
/* 21 */           return this.field_27257.isInstance(obj) ? (T)obj : null;
/*    */         }
/*    */ 
/*    */         
/*    */         public Class<? extends B> getBaseClass() {
/* 26 */           return this.field_27257;
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static <B, T extends B> TypeFilter<B, T> equals(Class<T> cls) {
/* 35 */     return new TypeFilter<B, T>(cls)
/*    */       {
/*    */         @Nullable
/*    */         public T downcast(B obj) {
/* 39 */           return this.field_47524.equals(obj.getClass()) ? (T)obj : null;
/*    */         }
/*    */ 
/*    */         
/*    */         public Class<? extends B> getBaseClass() {
/* 44 */           return this.field_47524;
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   T downcast(B paramB);
/*    */   
/*    */   Class<? extends B> getBaseClass();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\TypeFilter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */