/*    */ package net.minecraft.util.logging;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ class null
/*    */   implements LogReader<T>
/*    */ {
/*    */   private volatile long pos;
/*    */   
/*    */   null(LogWriter logWriter, LogReader logReader) {}
/*    */   
/*    */   @Nullable
/*    */   public T read() throws IOException {
/*    */     try {
/* 57 */       this.field_41300.channel.position(this.pos);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 63 */       return (T)this.field_41299.read();
/*    */     } finally {
/*    */       this.pos = this.field_41300.channel.position();
/*    */     }  } public void close() throws IOException {
/* 67 */     this.field_41300.closeIfNotReferenced();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\LogWriter$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */