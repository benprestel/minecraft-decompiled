/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*    */ import java.util.ArrayDeque;
/*    */ import java.util.List;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.jetbrains.annotations.VisibleForTesting;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MessageSignatureStorage
/*    */ {
/*    */   public static final int MISSING = -1;
/*    */   private static final int MAX_ENTRIES = 128;
/*    */   private final MessageSignatureData[] signatures;
/*    */   
/*    */   public MessageSignatureStorage(int maxEntries) {
/* 19 */     this.signatures = new MessageSignatureData[maxEntries];
/*    */   }
/*    */   
/*    */   public static MessageSignatureStorage create() {
/* 23 */     return new MessageSignatureStorage(128);
/*    */   }
/*    */   
/*    */   public int indexOf(MessageSignatureData signature) {
/* 27 */     for (int i = 0; i < this.signatures.length; i++) {
/* 28 */       if (signature.equals(this.signatures[i])) {
/* 29 */         return i;
/*    */       }
/*    */     } 
/*    */     
/* 33 */     return -1;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public MessageSignatureData get(int index) {
/* 38 */     return this.signatures[index];
/*    */   }
/*    */   
/*    */   public void add(MessageBody body, @Nullable MessageSignatureData signature) {
/* 42 */     List<MessageSignatureData> list = body.lastSeenMessages().entries();
/* 43 */     ArrayDeque<MessageSignatureData> arrayDeque = new ArrayDeque<>(list.size() + 1);
/* 44 */     arrayDeque.addAll(list);
/* 45 */     if (signature != null) {
/* 46 */       arrayDeque.add(signature);
/*    */     }
/*    */     
/* 49 */     addFrom(arrayDeque);
/*    */   }
/*    */   
/*    */   @VisibleForTesting
/*    */   void addFrom(List<MessageSignatureData> signatures) {
/* 54 */     addFrom(new ArrayDeque<>(signatures));
/*    */   }
/*    */   
/*    */   private void addFrom(ArrayDeque<MessageSignatureData> deque) {
/* 58 */     ObjectOpenHashSet objectOpenHashSet = new ObjectOpenHashSet(deque);
/*    */     
/* 60 */     for (int i = 0; !deque.isEmpty() && i < this.signatures.length; i++) {
/* 61 */       MessageSignatureData messageSignatureData = this.signatures[i];
/* 62 */       this.signatures[i] = deque.removeLast();
/* 63 */       if (messageSignatureData != null && !objectOpenHashSet.contains(messageSignatureData))
/* 64 */         deque.addFirst(messageSignatureData); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageSignatureStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */