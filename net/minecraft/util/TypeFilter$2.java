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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements TypeFilter<B, T>
/*    */ {
/*    */   null(Class class_) {}
/*    */   
/*    */   @Nullable
/*    */   public T downcast(B obj) {
/* 39 */     return this.field_47524.equals(obj.getClass()) ? (T)obj : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<? extends B> getBaseClass() {
/* 44 */     return this.field_47524;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\TypeFilter$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */