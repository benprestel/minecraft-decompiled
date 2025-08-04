/*    */ package net.minecraft.util.function;
/*    */ 
/*    */ import java.util.Objects;
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface CharPredicate
/*    */ {
/*    */   default CharPredicate and(CharPredicate predicate) {
/* 10 */     Objects.requireNonNull(predicate);
/* 11 */     return c -> (test(c) && charPredicate.test(c));
/*    */   }
/*    */   
/*    */   default CharPredicate negate() {
/* 15 */     return c -> !test(c);
/*    */   }
/*    */   
/*    */   default CharPredicate or(CharPredicate predicate) {
/* 19 */     Objects.requireNonNull(predicate);
/* 20 */     return c -> (test(c) || charPredicate.test(c));
/*    */   }
/*    */   
/*    */   boolean test(char paramChar);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\function\CharPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */