/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import com.google.common.primitives.Ints;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.security.SignatureException;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.encryption.SignatureUpdatable;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.Uuids;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class MessageLink extends Record {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.fieldOf("index").forGetter(MessageLink::index), (App)Uuids.INT_STREAM_CODEC.fieldOf("sender").forGetter(MessageLink::sender), (App)Uuids.INT_STREAM_CODEC.fieldOf("session_id").forGetter(MessageLink::sessionId)).apply((Applicative)instance, MessageLink::new));
/*    */   }
/*    */   
/*    */   private final int index;
/*    */   private final UUID sender;
/*    */   private final UUID sessionId;
/*    */   public static final Codec<MessageLink> CODEC;
/*    */   
/*    */   public static MessageLink of(UUID sender) {
/* 28 */     return of(sender, Util.NIL_UUID);
/*    */   }
/*    */   
/*    */   public static MessageLink of(UUID sender, UUID sessionId) {
/* 32 */     return new MessageLink(0, sender, sessionId);
/*    */   }
/*    */   
/*    */   public void update(SignatureUpdatable.SignatureUpdater updater) throws SignatureException {
/* 36 */     updater.update(Uuids.toByteArray(this.sender));
/* 37 */     updater.update(Uuids.toByteArray(this.sessionId));
/* 38 */     updater.update(Ints.toByteArray(this.index));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean linksTo(MessageLink preceding) {
/* 48 */     return (this.index > preceding.index() && this.sender.equals(preceding.sender()) && this.sessionId.equals(preceding.sessionId()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public MessageLink next() {
/* 59 */     return (this.index == Integer.MAX_VALUE) ? null : new MessageLink(this.index + 1, this.sender, this.sessionId);
/*    */   }
/*    */   
/*    */   public MessageLink(int i, UUID uUID, UUID uUID2) {
/*    */     this.index = i;
/*    */     this.sender = uUID;
/*    */     this.sessionId = uUID2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/MessageLink;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/MessageLink;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/MessageLink;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/MessageLink;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/MessageLink;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/message/MessageLink;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int index() {
/*    */     return this.index;
/*    */   }
/*    */   
/*    */   public UUID sender() {
/*    */     return this.sender;
/*    */   }
/*    */   
/*    */   public UUID sessionId() {
/*    */     return this.sessionId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageLink.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */