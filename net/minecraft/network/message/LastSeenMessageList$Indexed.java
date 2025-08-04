/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.PacketByteBuf;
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
/*    */ 
/*    */ public final class Indexed
/*    */   extends Record
/*    */ {
/*    */   private final List<MessageSignatureData.Indexed> buf;
/*    */   public static final Indexed EMPTY = new Indexed(List.of());
/*    */   
/*    */   public Indexed(PacketByteBuf buf) {
/* 72 */     this((List<MessageSignatureData.Indexed>)buf.readCollection(PacketByteBuf.getMaxValidator(ArrayList::new, 20), MessageSignatureData.Indexed::fromBuf));
/*    */   }
/*    */   
/*    */   public void write(PacketByteBuf buf) {
/* 76 */     buf.writeCollection(this.buf, MessageSignatureData.Indexed::write);
/*    */   } public Indexed(List<MessageSignatureData.Indexed> list) {
/*    */     this.buf = list;
/*    */   } public Optional<LastSeenMessageList> unpack(MessageSignatureStorage storage) {
/* 80 */     List<MessageSignatureData> list = new ArrayList<>(this.buf.size());
/*    */     
/* 82 */     for (MessageSignatureData.Indexed indexed : this.buf) {
/* 83 */       Optional<MessageSignatureData> optional = indexed.getSignature(storage);
/* 84 */       if (optional.isEmpty()) {
/* 85 */         return Optional.empty();
/*    */       }
/*    */       
/* 88 */       list.add(optional.get());
/*    */     } 
/*    */     
/* 91 */     return Optional.of(new LastSeenMessageList(list));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/LastSeenMessageList$Indexed;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Indexed;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/LastSeenMessageList$Indexed;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Indexed;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/LastSeenMessageList$Indexed;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Indexed;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<MessageSignatureData.Indexed> buf() {
/*    */     return this.buf;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\LastSeenMessageList$Indexed.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */