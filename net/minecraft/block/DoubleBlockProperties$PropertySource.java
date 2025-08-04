/*    */ package net.minecraft.block;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface PropertySource<S>
/*    */ {
/*    */   <T> T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> paramPropertyRetriever);
/*    */   
/*    */   public static final class Pair<S>
/*    */     implements PropertySource<S>
/*    */   {
/*    */     private final S first;
/*    */     private final S second;
/*    */     
/*    */     public Pair(S first, S second) {
/* 74 */       this.first = first;
/* 75 */       this.second = second;
/*    */     }
/*    */ 
/*    */     
/*    */     public <T> T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> propertyRetriever) {
/* 80 */       return propertyRetriever.getFromBoth(this.first, this.second);
/*    */     }
/*    */   }
/*    */   
/*    */   public static final class Single<S> implements PropertySource<S> {
/*    */     private final S single;
/*    */     
/*    */     public Single(S single) {
/* 88 */       this.single = single;
/*    */     }
/*    */ 
/*    */     
/*    */     public <T> T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> propertyRetriever) {
/* 93 */       return propertyRetriever.getFrom(this.single);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DoubleBlockProperties$PropertySource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */