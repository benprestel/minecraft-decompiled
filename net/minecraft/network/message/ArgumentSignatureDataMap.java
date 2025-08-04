/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.command.argument.SignedArgumentList;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public final class ArgumentSignatureDataMap
/*    */   extends Record
/*    */ {
/*    */   private final List<Entry> entries;
/*    */   public static final ArgumentSignatureDataMap EMPTY = new ArgumentSignatureDataMap(List.of());
/*    */   private static final int MAX_ARGUMENTS = 8;
/*    */   private static final int MAX_ARGUMENT_NAME_LENGTH = 16;
/*    */   
/*    */   public ArgumentSignatureDataMap(PacketByteBuf buf) {
/* 21 */     this((List<Entry>)buf.readCollection(PacketByteBuf.getMaxValidator(java.util.ArrayList::new, 8), Entry::new));
/*    */   } public ArgumentSignatureDataMap(List<Entry> list) { this.entries = list; } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/ArgumentSignatureDataMap;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/ArgumentSignatureDataMap;
/*    */   } public void write(PacketByteBuf buf) {
/* 25 */     buf.writeCollection(this.entries, (buf2, entry) -> entry.write(buf2));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/ArgumentSignatureDataMap;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/ArgumentSignatureDataMap;
/*    */   }
/*    */ 
/*    */   
/*    */   public static ArgumentSignatureDataMap sign(SignedArgumentList<?> arguments, ArgumentSigner signer) {
/* 36 */     List<Entry> list = arguments.arguments().stream().map(argument -> { MessageSignatureData messageSignatureData = argumentSigner.sign(argument.value()); return (messageSignatureData != null) ? new Entry(argument.getNodeName(), messageSignatureData) : null; }).filter(Objects::nonNull).toList();
/* 37 */     return new ArgumentSignatureDataMap(list);
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/ArgumentSignatureDataMap;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/message/ArgumentSignatureDataMap;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public List<Entry> entries() {
/*    */     return this.entries;
/*    */   }
/*    */   @FunctionalInterface
/*    */   public static interface ArgumentSigner {
/*    */     @Nullable
/*    */     MessageSignatureData sign(String param1String); }
/*    */   
/*    */   public static final class Entry extends Record { private final String name;
/*    */     private final MessageSignatureData signature;
/*    */     
/*    */     public Entry(PacketByteBuf buf) {
/* 54 */       this(buf.readString(16), MessageSignatureData.fromBuf(buf)); } public Entry(String string, MessageSignatureData messageSignatureData) {
/*    */       this.name = string;
/*    */       this.signature = messageSignatureData;
/*    */     } public void write(PacketByteBuf buf) {
/* 58 */       buf.writeString(this.name, 16);
/* 59 */       MessageSignatureData.write(buf, this.signature);
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/ArgumentSignatureDataMap$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/ArgumentSignatureDataMap$Entry;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/ArgumentSignatureDataMap$Entry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/ArgumentSignatureDataMap$Entry;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/ArgumentSignatureDataMap$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/message/ArgumentSignatureDataMap$Entry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public String name() {
/*    */       return this.name;
/*    */     }
/*    */     
/*    */     public MessageSignatureData signature() {
/*    */       return this.signature;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\ArgumentSignatureDataMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */