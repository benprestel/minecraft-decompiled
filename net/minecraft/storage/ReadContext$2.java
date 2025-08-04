/*    */ package net.minecraft.storage;
/*    */ 
/*    */ import java.util.Collections;
/*    */ import java.util.Iterator;
/*    */ import java.util.stream.Stream;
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
/*    */   implements ReadView.TypedListReadView<Object>
/*    */ {
/*    */   null(ReadContext readContext) {}
/*    */   
/*    */   public boolean isEmpty() {
/* 34 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<Object> stream() {
/* 39 */     return Stream.empty();
/*    */   }
/*    */   
/*    */   public Iterator<Object> iterator() {
/* 43 */     return Collections.emptyIterator();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\ReadContext$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */