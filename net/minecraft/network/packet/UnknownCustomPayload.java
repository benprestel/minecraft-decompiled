/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class UnknownCustomPayload extends Record implements CustomPayload {
/*    */   public static <T extends PacketByteBuf> PacketCodec<T, UnknownCustomPayload> createCodec(Identifier id, int maxBytes) {
/*  9 */     return (PacketCodec)CustomPayload.codecOf((value, buf) -> {
/*    */         
/*    */         }buf -> {
/*    */           int j = buf.readableBytes();
/*    */           if (j < 0 || j > i) {
/*    */             throw new IllegalArgumentException("Payload may not be larger than " + i + " bytes");
/*    */           }
/*    */           buf.skipBytes(j);
/*    */           return new UnknownCustomPayload(identifier);
/*    */         });
/*    */   }
/*    */   
/*    */   public CustomPayload.Id<UnknownCustomPayload> getId() {
/* 22 */     return new CustomPayload.Id<>(this.id);
/*    */   }
/*    */   
/*    */   private final Identifier id;
/*    */   
/*    */   public UnknownCustomPayload(Identifier identifier) {
/*    */     this.id = identifier;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/UnknownCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/UnknownCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/UnknownCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/UnknownCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/UnknownCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/UnknownCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\UnknownCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */