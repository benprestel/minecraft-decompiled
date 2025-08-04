/*    */ package net.minecraft.nbt.scanner;
/*    */ 
/*    */ import net.minecraft.nbt.NbtType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface SimpleNbtScanner
/*    */   extends NbtScanner
/*    */ {
/*    */   public static final SimpleNbtScanner NOOP = new SimpleNbtScanner()
/*    */     {
/*    */     
/*    */     };
/*    */   
/*    */   default NbtScanner.Result visitEnd() {
/* 17 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitString(String value) {
/* 22 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitByte(byte value) {
/* 27 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitShort(short value) {
/* 32 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitInt(int value) {
/* 37 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitLong(long value) {
/* 42 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitFloat(float value) {
/* 47 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitDouble(double value) {
/* 52 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitByteArray(byte[] value) {
/* 57 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitIntArray(int[] value) {
/* 62 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitLongArray(long[] value) {
/* 67 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result visitListMeta(NbtType<?> entryType, int length) {
/* 72 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.NestedResult startListItem(NbtType<?> type, int index) {
/* 77 */     return NbtScanner.NestedResult.SKIP;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.NestedResult visitSubNbtType(NbtType<?> type) {
/* 82 */     return NbtScanner.NestedResult.SKIP;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.NestedResult startSubNbt(NbtType<?> type, String key) {
/* 87 */     return NbtScanner.NestedResult.SKIP;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result endNested() {
/* 92 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   default NbtScanner.Result start(NbtType<?> rootType) {
/* 97 */     return NbtScanner.Result.CONTINUE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\scanner\SimpleNbtScanner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */