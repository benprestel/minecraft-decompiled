/*    */ package net.minecraft.util;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ThrowableDeliverer<T extends Throwable> {
/*    */   @Nullable
/*    */   private T throwable;
/*    */   
/*    */   public void add(T throwable) {
/* 10 */     if (this.throwable == null) {
/* 11 */       this.throwable = throwable;
/*    */     } else {
/* 13 */       this.throwable.addSuppressed((Throwable)throwable);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void deliver() throws T {
/* 18 */     if (this.throwable != null)
/* 19 */       throw this.throwable; 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ThrowableDeliverer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */