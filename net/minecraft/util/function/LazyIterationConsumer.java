/*    */ package net.minecraft.util.function;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface LazyIterationConsumer<T>
/*    */ {
/*    */   NextIteration accept(T paramT);
/*    */   
/*    */   static <T> LazyIterationConsumer<T> forConsumer(Consumer<T> consumer) {
/* 13 */     return value -> {
/*    */         consumer.accept(value);
/*    */         return NextIteration.CONTINUE;
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public enum NextIteration
/*    */   {
/*    */     CONTINUE, ABORT;
/*    */ 
/*    */     
/*    */     public boolean shouldAbort() {
/* 27 */       return (this == ABORT);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\function\LazyIterationConsumer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */