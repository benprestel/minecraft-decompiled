/*    */ package net.minecraft.nbt;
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
/*    */ public class NbtTypes
/*    */ {
/*    */   private static final NbtType<?>[] VALUES = new NbtType[] { 
/*    */       NbtEnd.TYPE, NbtByte.TYPE, NbtShort.TYPE, NbtInt.TYPE, NbtLong.TYPE, NbtFloat.TYPE, NbtDouble.TYPE, NbtByteArray.TYPE, NbtString.TYPE, NbtList.TYPE, 
/*    */       NbtCompound.TYPE, NbtIntArray.TYPE, NbtLongArray.TYPE };
/*    */   
/*    */   public static NbtType<?> byId(int id) {
/* 31 */     return (id < 0 || id >= VALUES.length) ? NbtType.createInvalid(id) : VALUES[id];
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */