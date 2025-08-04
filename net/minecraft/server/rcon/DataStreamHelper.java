/*    */ package net.minecraft.server.rcon;
/*    */ 
/*    */ import java.io.ByteArrayOutputStream;
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
/*    */ 
/*    */ public class DataStreamHelper {
/*    */   private final ByteArrayOutputStream byteArrayOutputStream;
/*    */   private final DataOutputStream dataOutputStream;
/*    */   
/*    */   public DataStreamHelper(int size) {
/* 12 */     this.byteArrayOutputStream = new ByteArrayOutputStream(size);
/* 13 */     this.dataOutputStream = new DataOutputStream(this.byteArrayOutputStream);
/*    */   }
/*    */   
/*    */   public void write(byte[] values) throws IOException {
/* 17 */     this.dataOutputStream.write(values, 0, values.length);
/*    */   }
/*    */   
/*    */   public void writeBytes(String value) throws IOException {
/* 21 */     this.dataOutputStream.writeBytes(value);
/* 22 */     this.dataOutputStream.write(0);
/*    */   }
/*    */   
/*    */   public void write(int value) throws IOException {
/* 26 */     this.dataOutputStream.write(value);
/*    */   }
/*    */   
/*    */   public void writeShort(short value) throws IOException {
/* 30 */     this.dataOutputStream.writeShort(Short.reverseBytes(value));
/*    */   }
/*    */   
/*    */   public void writeInt(int value) throws IOException {
/* 34 */     this.dataOutputStream.writeInt(Integer.reverseBytes(value));
/*    */   }
/*    */   
/*    */   public void writeFloat(float value) throws IOException {
/* 38 */     this.dataOutputStream.writeInt(Integer.reverseBytes(Float.floatToIntBits(value)));
/*    */   }
/*    */   
/*    */   public byte[] bytes() {
/* 42 */     return this.byteArrayOutputStream.toByteArray();
/*    */   }
/*    */   
/*    */   public void reset() {
/* 46 */     this.byteArrayOutputStream.reset();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\rcon\DataStreamHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */