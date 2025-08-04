/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.io.DataOutput;
/*    */ import java.io.IOException;
/*    */ 
/*    */ public class DelegatingDataOutput implements DataOutput {
/*    */   private final DataOutput delegate;
/*    */   
/*    */   public DelegatingDataOutput(DataOutput delegate) {
/* 10 */     this.delegate = delegate;
/*    */   }
/*    */   
/*    */   public void write(int v) throws IOException {
/* 14 */     this.delegate.write(v);
/*    */   }
/*    */   
/*    */   public void write(byte[] b) throws IOException {
/* 18 */     this.delegate.write(b);
/*    */   }
/*    */   
/*    */   public void write(byte[] bs, int off, int len) throws IOException {
/* 22 */     this.delegate.write(bs, off, len);
/*    */   }
/*    */   
/*    */   public void writeBoolean(boolean v) throws IOException {
/* 26 */     this.delegate.writeBoolean(v);
/*    */   }
/*    */   
/*    */   public void writeByte(int v) throws IOException {
/* 30 */     this.delegate.writeByte(v);
/*    */   }
/*    */   
/*    */   public void writeShort(int v) throws IOException {
/* 34 */     this.delegate.writeShort(v);
/*    */   }
/*    */   
/*    */   public void writeChar(int v) throws IOException {
/* 38 */     this.delegate.writeChar(v);
/*    */   }
/*    */   
/*    */   public void writeInt(int v) throws IOException {
/* 42 */     this.delegate.writeInt(v);
/*    */   }
/*    */   
/*    */   public void writeLong(long v) throws IOException {
/* 46 */     this.delegate.writeLong(v);
/*    */   }
/*    */   
/*    */   public void writeFloat(float v) throws IOException {
/* 50 */     this.delegate.writeFloat(v);
/*    */   }
/*    */   
/*    */   public void writeDouble(double v) throws IOException {
/* 54 */     this.delegate.writeDouble(v);
/*    */   }
/*    */   
/*    */   public void writeBytes(String s) throws IOException {
/* 58 */     this.delegate.writeBytes(s);
/*    */   }
/*    */   
/*    */   public void writeChars(String s) throws IOException {
/* 62 */     this.delegate.writeChars(s);
/*    */   }
/*    */   
/*    */   public void writeUTF(String s) throws IOException {
/* 66 */     this.delegate.writeUTF(s);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\DelegatingDataOutput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */