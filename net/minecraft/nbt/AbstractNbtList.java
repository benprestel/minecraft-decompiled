/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ import java.util.NoSuchElementException;
/*    */ import java.util.stream.Stream;
/*    */ import java.util.stream.StreamSupport;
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
/*    */ public interface AbstractNbtList
/*    */   extends Iterable<NbtElement>, NbtElement
/*    */ {
/*    */   void clear();
/*    */   
/*    */   boolean setElement(int paramInt, NbtElement paramNbtElement);
/*    */   
/*    */   boolean addElement(int paramInt, NbtElement paramNbtElement);
/*    */   
/*    */   NbtElement method_10536(int paramInt);
/*    */   
/*    */   NbtElement method_10534(int paramInt);
/*    */   
/*    */   int size();
/*    */   
/*    */   default boolean isEmpty() {
/* 37 */     return (size() == 0);
/*    */   }
/*    */   
/*    */   default Iterator<NbtElement> iterator() {
/* 41 */     return new Iterator<NbtElement>(this) {
/*    */         private int current;
/*    */         
/*    */         public boolean hasNext() {
/* 45 */           return (this.current < this.field_57975.size());
/*    */         }
/*    */         
/*    */         public NbtElement next() {
/* 49 */           if (!hasNext()) {
/* 50 */             throw new NoSuchElementException();
/*    */           }
/* 52 */           return this.field_57975.method_10534(this.current++);
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */   
/*    */   default Stream<NbtElement> stream() {
/* 59 */     return StreamSupport.stream(spliterator(), false);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\AbstractNbtList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */