/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import java.util.BitSet;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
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
/*    */ public class LastSeenMessagesCollector
/*    */ {
/*    */   private final AcknowledgedMessage[] acknowledgedMessages;
/*    */   private int nextIndex;
/*    */   private int messageCount;
/*    */   @Nullable
/*    */   private MessageSignatureData lastAdded;
/*    */   
/*    */   public LastSeenMessagesCollector(int size) {
/* 33 */     this.acknowledgedMessages = new AcknowledgedMessage[size];
/*    */   }
/*    */   
/*    */   public boolean add(MessageSignatureData signature, boolean displayed) {
/* 37 */     if (Objects.equals(signature, this.lastAdded)) {
/* 38 */       return false;
/*    */     }
/* 40 */     this.lastAdded = signature;
/* 41 */     add(displayed ? new AcknowledgedMessage(signature, true) : null);
/* 42 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private void add(@Nullable AcknowledgedMessage message) {
/* 47 */     int i = this.nextIndex;
/* 48 */     this.nextIndex = (i + 1) % this.acknowledgedMessages.length;
/* 49 */     this.messageCount++;
/* 50 */     this.acknowledgedMessages[i] = message;
/*    */   }
/*    */   
/*    */   public void remove(MessageSignatureData signature) {
/* 54 */     for (int i = 0; i < this.acknowledgedMessages.length; i++) {
/* 55 */       AcknowledgedMessage acknowledgedMessage = this.acknowledgedMessages[i];
/* 56 */       if (acknowledgedMessage != null && acknowledgedMessage.pending() && signature.equals(acknowledgedMessage.signature())) {
/* 57 */         this.acknowledgedMessages[i] = null;
/*    */         break;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public int resetMessageCount() {
/* 64 */     int i = this.messageCount;
/* 65 */     this.messageCount = 0;
/* 66 */     return i;
/*    */   }
/*    */   
/*    */   public LastSeenMessages collect() {
/* 70 */     int i = resetMessageCount();
/* 71 */     BitSet bitSet = new BitSet(this.acknowledgedMessages.length);
/* 72 */     ObjectArrayList objectArrayList = new ObjectArrayList(this.acknowledgedMessages.length);
/*    */     
/* 74 */     for (int j = 0; j < this.acknowledgedMessages.length; j++) {
/* 75 */       int k = (this.nextIndex + j) % this.acknowledgedMessages.length;
/* 76 */       AcknowledgedMessage acknowledgedMessage = this.acknowledgedMessages[k];
/* 77 */       if (acknowledgedMessage != null) {
/* 78 */         bitSet.set(j, true);
/* 79 */         objectArrayList.add(acknowledgedMessage.signature());
/* 80 */         this.acknowledgedMessages[k] = acknowledgedMessage.unmarkAsPending();
/*    */       } 
/*    */     } 
/*    */     
/* 84 */     LastSeenMessageList lastSeenMessageList = new LastSeenMessageList((List<MessageSignatureData>)objectArrayList);
/* 85 */     LastSeenMessageList.Acknowledgment acknowledgment = new LastSeenMessageList.Acknowledgment(i, bitSet, lastSeenMessageList.calculateChecksum());
/* 86 */     return new LastSeenMessages(lastSeenMessageList, acknowledgment);
/*    */   }
/*    */   
/*    */   public int getMessageCount() {
/* 90 */     return this.messageCount; } public static final class LastSeenMessages extends Record { private final LastSeenMessageList lastSeen; private final LastSeenMessageList.Acknowledgment update; public LastSeenMessages(LastSeenMessageList lastSeenMessageList, LastSeenMessageList.Acknowledgment acknowledgment) { this.lastSeen = lastSeenMessageList; this.update = acknowledgment; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/LastSeenMessagesCollector$LastSeenMessages;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #90	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 90 */       //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessagesCollector$LastSeenMessages; } public LastSeenMessageList lastSeen() { return this.lastSeen; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/LastSeenMessagesCollector$LastSeenMessages;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #90	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessagesCollector$LastSeenMessages; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/LastSeenMessagesCollector$LastSeenMessages;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #90	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/message/LastSeenMessagesCollector$LastSeenMessages;
/* 90 */       //   0	8	1	object	Ljava/lang/Object; } public LastSeenMessageList.Acknowledgment update() { return this.update; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\LastSeenMessagesCollector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */