/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectList;
/*    */ import java.util.List;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AcknowledgmentValidator
/*    */ {
/*    */   private final int size;
/*    */   private final ObjectList<AcknowledgedMessage> messages;
/*    */   @Nullable
/*    */   private MessageSignatureData lastSignature;
/*    */   
/*    */   public AcknowledgmentValidator(int size) {
/* 23 */     this.messages = (ObjectList<AcknowledgedMessage>)new ObjectArrayList(); this.size = size;
/*    */     
/* 25 */     for (int i = 0; i < size; i++) {
/* 26 */       this.messages.add(null);
/*    */     }
/*    */   }
/*    */   
/*    */   public void addPending(MessageSignatureData signature) {
/* 31 */     if (!signature.equals(this.lastSignature)) {
/* 32 */       this.messages.add(new AcknowledgedMessage(signature, true));
/* 33 */       this.lastSignature = signature;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getMessageCount() {
/* 38 */     return this.messages.size();
/*    */   }
/*    */   
/*    */   public void removeUntil(int index) throws ValidationException {
/* 42 */     int i = this.messages.size() - this.size;
/* 43 */     if (index < 0 || index > i)
/*    */     {
/*    */       
/* 46 */       throw new ValidationException("Advanced last seen window by " + index + " messages, but expected at most " + i); } 
/*    */     this.messages.removeElements(0, index);
/*    */   }
/*    */   
/*    */   public LastSeenMessageList validate(LastSeenMessageList.Acknowledgment acknowledgment) throws ValidationException {
/* 51 */     removeUntil(acknowledgment.offset());
/* 52 */     ObjectArrayList objectArrayList = new ObjectArrayList(acknowledgment.acknowledged().cardinality());
/* 53 */     if (acknowledgment.acknowledged().length() > this.size)
/*    */     {
/* 55 */       throw new ValidationException("Last seen update contained " + acknowledgment.acknowledged().length() + " messages, but maximum window size is " + this.size);
/*    */     }
/*    */     
/* 58 */     for (int i = 0; i < this.size; i++) {
/* 59 */       boolean bl = acknowledgment.acknowledged().get(i);
/* 60 */       AcknowledgedMessage acknowledgedMessage = (AcknowledgedMessage)this.messages.get(i);
/* 61 */       if (bl) {
/* 62 */         if (acknowledgedMessage == null) {
/* 63 */           throw new ValidationException("Last seen update acknowledged unknown or previously ignored message at index " + i);
/*    */         }
/*    */         
/* 66 */         this.messages.set(i, acknowledgedMessage.unmarkAsPending());
/* 67 */         objectArrayList.add(acknowledgedMessage.signature());
/*    */       } else {
/* 69 */         if (acknowledgedMessage != null && !acknowledgedMessage.pending())
/*    */         {
/* 71 */           throw new ValidationException("Last seen update ignored previously acknowledged message at index " + i + " and signature " + String.valueOf(acknowledgedMessage.signature()));
/*    */         }
/*    */ 
/*    */         
/* 75 */         this.messages.set(i, null);
/*    */       } 
/*    */     } 
/*    */     
/* 79 */     LastSeenMessageList lastSeenMessageList = new LastSeenMessageList((List<MessageSignatureData>)objectArrayList);
/* 80 */     if (!acknowledgment.checksumEquals(lastSeenMessageList)) {
/* 81 */       throw new ValidationException("Checksum mismatch on last seen update: the client and server must have desynced");
/*    */     }
/* 83 */     return lastSeenMessageList;
/*    */   }
/*    */   
/*    */   public static class ValidationException
/*    */     extends Exception
/*    */   {
/*    */     public ValidationException(String message) {
/* 90 */       super(message);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\AcknowledgmentValidator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */