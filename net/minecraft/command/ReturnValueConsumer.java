/*    */ package net.minecraft.command;
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface ReturnValueConsumer
/*    */ {
/*    */   public static final ReturnValueConsumer EMPTY = new ReturnValueConsumer()
/*    */     {
/*    */       public void onResult(boolean bl, int i) {}
/*    */       
/*    */       public String toString() {
/* 11 */         return "<empty>";
/*    */       }
/*    */     };
/*    */   
/*    */   void onResult(boolean paramBoolean, int paramInt);
/*    */   
/*    */   default void onSuccess(int successful) {
/* 18 */     onResult(true, successful);
/*    */   }
/*    */   
/*    */   default void onFailure() {
/* 22 */     onResult(false, 0);
/*    */   }
/*    */   
/*    */   static ReturnValueConsumer chain(ReturnValueConsumer a, ReturnValueConsumer b) {
/* 26 */     if (a == EMPTY) {
/* 27 */       return b;
/*    */     }
/* 29 */     return (b == EMPTY) ? a : ((successful, returnValue) -> {
/*    */         returnValueConsumer.onResult(successful, returnValue);
/*    */         returnValueConsumer2.onResult(successful, returnValue);
/*    */       });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\ReturnValueConsumer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */