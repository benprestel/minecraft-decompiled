/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ import java.util.NoSuchElementException;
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
/*    */ class null
/*    */   implements Iterator<NbtElement>
/*    */ {
/*    */   private int current;
/*    */   
/*    */   null(AbstractNbtList abstractNbtList) {}
/*    */   
/*    */   public boolean hasNext() {
/* 45 */     return (this.current < this.field_57975.size());
/*    */   }
/*    */   
/*    */   public NbtElement next() {
/* 49 */     if (!hasNext()) {
/* 50 */       throw new NoSuchElementException();
/*    */     }
/* 52 */     return this.field_57975.method_10534(this.current++);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\AbstractNbtList$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */