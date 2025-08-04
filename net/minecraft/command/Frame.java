/*    */ package net.minecraft.command;
/*    */ public final class Frame extends Record { private final int depth;
/*    */   private final ReturnValueConsumer returnValueConsumer;
/*    */   
/*  5 */   public void succeed(int returnValue) { this.returnValueConsumer.onSuccess(returnValue); }
/*    */   private final Control frameControl; public Frame(int i, ReturnValueConsumer returnValueConsumer, Control control) { this.depth = i;
/*    */     this.returnValueConsumer = returnValueConsumer;
/*    */     this.frameControl = control; } public void fail() {
/*  9 */     this.returnValueConsumer.onFailure();
/*    */   }
/*    */   
/*    */   public void doReturn() {
/* 13 */     this.frameControl.discard();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/Frame;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/Frame;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/Frame;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/Frame;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/Frame;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/command/Frame;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int depth() {
/*    */     return this.depth;
/*    */   }
/*    */   
/*    */   public ReturnValueConsumer returnValueConsumer() {
/*    */     return this.returnValueConsumer;
/*    */   }
/*    */   
/*    */   public Control frameControl() {
/*    */     return this.frameControl;
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Control {
/*    */     void discard();
/*    */   } }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\Frame.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */