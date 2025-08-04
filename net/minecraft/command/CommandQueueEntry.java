/*   */ package net.minecraft.command;
/*   */ 
/*   */ public final class CommandQueueEntry<T> extends Record {
/*   */   public void execute(CommandExecutionContext<T> context) {
/* 5 */     this.action.execute(context, this.frame);
/*   */   }
/*   */   
/*   */   private final Frame frame;
/*   */   private final CommandAction<T> action;
/*   */   
/*   */   public CommandQueueEntry(Frame frame, CommandAction<T> commandAction) {
/*   */     this.frame = frame;
/*   */     this.action = commandAction;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/CommandQueueEntry;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/command/CommandQueueEntry;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	7	0	this	Lnet/minecraft/command/CommandQueueEntry<TT;>;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/CommandQueueEntry;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/command/CommandQueueEntry;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	7	0	this	Lnet/minecraft/command/CommandQueueEntry<TT;>;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/CommandQueueEntry;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/command/CommandQueueEntry;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	8	0	this	Lnet/minecraft/command/CommandQueueEntry<TT;>;
/*   */   }
/*   */   
/*   */   public Frame frame() {
/*   */     return this.frame;
/*   */   }
/*   */   
/*   */   public CommandAction<T> action() {
/*   */     return this.action;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\CommandQueueEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */