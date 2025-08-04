/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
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
/*    */ public final class Profileless
/*    */   extends Record
/*    */   implements SentMessage
/*    */ {
/*    */   private final Text content;
/*    */   
/*    */   public Profileless(Text text) {
/*    */     this.content = text;
/*    */   }
/*    */   
/*    */   public Text content() {
/*    */     return this.content;
/*    */   }
/*    */   
/*    */   public void send(ServerPlayerEntity sender, boolean filterMaskEnabled, MessageType.Parameters params) {
/* 48 */     sender.networkHandler.sendProfilelessChatMessage(this.content, params);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/SentMessage$Profileless;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/SentMessage$Profileless;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/SentMessage$Profileless;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/SentMessage$Profileless;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/SentMessage$Profileless;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/message/SentMessage$Profileless;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\SentMessage$Profileless.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */