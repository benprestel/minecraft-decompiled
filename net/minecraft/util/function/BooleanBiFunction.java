/*    */ package net.minecraft.util.function;
/*    */ 
/*    */ public interface BooleanBiFunction
/*    */ {
/*    */   public static final BooleanBiFunction FALSE = (a, b) -> false;
/*    */   public static final BooleanBiFunction NOT_OR;
/*    */   public static final BooleanBiFunction ONLY_SECOND;
/*    */   public static final BooleanBiFunction NOT_FIRST;
/*    */   public static final BooleanBiFunction ONLY_FIRST;
/*    */   public static final BooleanBiFunction NOT_SECOND;
/*    */   public static final BooleanBiFunction NOT_SAME;
/*    */   
/*    */   static {
/* 14 */     NOT_OR = ((a, b) -> (!a && !b));
/*    */ 
/*    */ 
/*    */     
/* 18 */     ONLY_SECOND = ((a, b) -> (b && !a));
/*    */ 
/*    */ 
/*    */     
/* 22 */     NOT_FIRST = ((a, b) -> !a);
/*    */ 
/*    */ 
/*    */     
/* 26 */     ONLY_FIRST = ((a, b) -> (a && !b));
/*    */ 
/*    */ 
/*    */     
/* 30 */     NOT_SECOND = ((a, b) -> !b);
/*    */ 
/*    */ 
/*    */     
/* 34 */     NOT_SAME = ((a, b) -> (a != b));
/*    */ 
/*    */ 
/*    */     
/* 38 */     NOT_AND = ((a, b) -> (!a || !b));
/*    */ 
/*    */ 
/*    */     
/* 42 */     AND = ((a, b) -> (a && b));
/*    */ 
/*    */ 
/*    */     
/* 46 */     SAME = ((a, b) -> (a == b));
/*    */ 
/*    */ 
/*    */     
/* 50 */     SECOND = ((a, b) -> b);
/*    */ 
/*    */ 
/*    */     
/* 54 */     CAUSES = ((a, b) -> (!a || b));
/*    */ 
/*    */ 
/*    */     
/* 58 */     FIRST = ((a, b) -> a);
/*    */ 
/*    */ 
/*    */     
/* 62 */     CAUSED_BY = ((a, b) -> (a || !b));
/*    */ 
/*    */ 
/*    */     
/* 66 */     OR = ((a, b) -> (a || b));
/*    */   }
/*    */   
/*    */   public static final BooleanBiFunction NOT_AND;
/*    */   public static final BooleanBiFunction AND;
/*    */   public static final BooleanBiFunction SAME;
/*    */   public static final BooleanBiFunction SECOND;
/*    */   public static final BooleanBiFunction CAUSES;
/*    */   public static final BooleanBiFunction FIRST;
/*    */   public static final BooleanBiFunction CAUSED_BY;
/*    */   public static final BooleanBiFunction OR;
/*    */   public static final BooleanBiFunction TRUE = (a, b) -> true;
/*    */   
/*    */   boolean apply(boolean paramBoolean1, boolean paramBoolean2);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\function\BooleanBiFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */