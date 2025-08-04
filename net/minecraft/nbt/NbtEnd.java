/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import java.io.DataInput;
/*    */ import java.io.DataOutput;
/*    */ import java.io.IOException;
/*    */ import net.minecraft.nbt.scanner.NbtScanner;
/*    */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*    */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*    */ 
/*    */ 
/*    */ public final class NbtEnd
/*    */   implements NbtElement
/*    */ {
/*    */   private static final int SIZE = 8;
/*    */   
/*    */   public static final NbtType<NbtEnd> TYPE = new NbtType<NbtEnd>()
/*    */     {
/*    */       public NbtEnd read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) {
/* 19 */         nbtSizeTracker.add(8L);
/* 20 */         return NbtEnd.INSTANCE;
/*    */       }
/*    */ 
/*    */       
/*    */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) {
/* 25 */         tracker.add(8L);
/* 26 */         return visitor.visitEnd();
/*    */       }
/*    */ 
/*    */ 
/*    */       
/*    */       public void skip(DataInput input, int count, NbtSizeTracker tracker) {}
/*    */ 
/*    */ 
/*    */       
/*    */       public void skip(DataInput input, NbtSizeTracker tracker) {}
/*    */ 
/*    */       
/*    */       public String getCrashReportName() {
/* 39 */         return "END";
/*    */       }
/*    */ 
/*    */       
/*    */       public String getCommandFeedbackName() {
/* 44 */         return "TAG_End";
/*    */       }
/*    */     };
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final NbtEnd INSTANCE = new NbtEnd();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void write(DataOutput output) throws IOException {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getSizeInBytes() {
/* 62 */     return 8;
/*    */   }
/*    */ 
/*    */   
/*    */   public byte getType() {
/* 67 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtType<NbtEnd> getNbtType() {
/* 72 */     return TYPE;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 77 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 78 */     stringNbtWriter.visitEnd(this);
/* 79 */     return stringNbtWriter.getString();
/*    */   }
/*    */   
/*    */   public NbtEnd copy() {
/* 83 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public void accept(NbtElementVisitor visitor) {
/* 88 */     visitor.visitEnd(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 93 */     return visitor.visitEnd();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtEnd.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */