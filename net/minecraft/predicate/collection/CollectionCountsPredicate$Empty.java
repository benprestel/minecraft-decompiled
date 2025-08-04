/*    */ package net.minecraft.predicate.collection;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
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
/*    */ public class Empty<T, P extends Predicate<T>>
/*    */   implements CollectionCountsPredicate<T, P>
/*    */ {
/*    */   public boolean test(Iterable<T> iterable) {
/* 33 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<CollectionCountsPredicate.Entry<T, P>> getEntries() {
/* 38 */     return List.of();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\collection\CollectionCountsPredicate$Empty.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */