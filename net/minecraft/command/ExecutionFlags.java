/*    */ package net.minecraft.command;
/*    */ 
/*    */ public final class ExecutionFlags
/*    */   extends Record {
/*    */   private final byte flags;
/*    */   public static final ExecutionFlags NONE = new ExecutionFlags((byte)0);
/*    */   
/*    */   private ExecutionFlags set(byte flag) {
/*  9 */     int i = this.flags | flag;
/* 10 */     return (i != this.flags) ? new ExecutionFlags((byte)i) : this;
/*    */   } private static final byte SILENT = 1; private static final byte INSIDE_RETURN_RUN = 2; public ExecutionFlags(byte b) {
/*    */     this.flags = b;
/*    */   } public boolean isSilent() {
/* 14 */     return ((this.flags & 0x1) != 0);
/*    */   }
/*    */   
/*    */   public ExecutionFlags setSilent() {
/* 18 */     return set((byte)1);
/*    */   }
/*    */   
/*    */   public boolean isInsideReturnRun() {
/* 22 */     return ((this.flags & 0x2) != 0);
/*    */   }
/*    */   
/*    */   public ExecutionFlags setInsideReturnRun() {
/* 26 */     return set((byte)2);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/ExecutionFlags;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/ExecutionFlags;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/ExecutionFlags;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/ExecutionFlags;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/ExecutionFlags;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/command/ExecutionFlags;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public byte flags() {
/*    */     return this.flags;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\ExecutionFlags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */