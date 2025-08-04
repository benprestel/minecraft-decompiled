/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.ValueFirstEncoder;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface CustomPayload
/*    */ {
/*    */   Id<? extends CustomPayload> getId();
/*    */   
/*    */   static <B extends io.netty.buffer.ByteBuf, T extends CustomPayload> PacketCodec<B, T> codecOf(ValueFirstEncoder<B, T> encoder, PacketDecoder<B, T> decoder) {
/* 17 */     return PacketCodec.of(encoder, decoder);
/*    */   }
/*    */   
/*    */   static <T extends CustomPayload> Id<T> id(String id) {
/* 21 */     return new Id<>(Identifier.ofVanilla(id));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static <B extends PacketByteBuf> PacketCodec<B, CustomPayload> createCodec(CodecFactory<B> unknownCodecFactory, List<Type<? super B, ?>> types) {
/* 28 */     Map<Identifier, PacketCodec<? super B, ? extends CustomPayload>> map = (Map<Identifier, PacketCodec<? super B, ? extends CustomPayload>>)types.stream().collect(Collectors.toUnmodifiableMap(type -> type.id().id(), Type::codec));
/* 29 */     return new PacketCodec<B, CustomPayload>(map, unknownCodecFactory) {
/*    */         private PacketCodec<? super B, ? extends CustomPayload> getCodec(Identifier id) {
/* 31 */           PacketCodec<? super B, ? extends CustomPayload> packetCodec = (PacketCodec<? super B, ? extends CustomPayload>)this.field_48658.get(id);
/* 32 */           return (packetCodec != null) ? packetCodec : this.field_48659.create(id);
/*    */         }
/*    */         
/*    */         private <T extends CustomPayload> void encode(B value, CustomPayload.Id<T> id, CustomPayload payload) {
/* 36 */           value.writeIdentifier(id.id());
/* 37 */           PacketCodec<B, T> packetCodec = (PacketCodec)getCodec(id.id);
/* 38 */           packetCodec.encode(value, payload);
/*    */         }
/*    */         
/*    */         public void encode(B packetByteBuf, CustomPayload customPayload) {
/* 42 */           encode(packetByteBuf, customPayload.getId(), customPayload);
/*    */         }
/*    */         
/*    */         public CustomPayload decode(B packetByteBuf) {
/* 46 */           Identifier identifier = packetByteBuf.readIdentifier();
/* 47 */           return (CustomPayload)getCodec(identifier).decode(packetByteBuf);
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   public static final class Id<T extends CustomPayload> extends Record {
/*    */     final Identifier id;
/*    */     
/*    */     public Id(Identifier identifier) {
/*    */       this.id = identifier;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/CustomPayload$Id;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Id;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Id<TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/CustomPayload$Id;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Id;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Id<TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/CustomPayload$Id;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/CustomPayload$Id;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/CustomPayload$Id<TT;>;
/*    */     }
/*    */     
/*    */     public Identifier id() {
/*    */       return this.id;
/*    */     }
/*    */   }
/*    */   
/*    */   public static interface CodecFactory<B extends PacketByteBuf> {
/*    */     PacketCodec<B, ? extends CustomPayload> create(Identifier param1Identifier);
/*    */   }
/*    */   
/*    */   public static final class Type<B extends PacketByteBuf, T extends CustomPayload> extends Record {
/*    */     private final CustomPayload.Id<T> id;
/*    */     private final PacketCodec<B, T> codec;
/*    */     
/*    */     public Type(CustomPayload.Id<T> id, PacketCodec<B, T> packetCodec) {
/*    */       this.id = id;
/*    */       this.codec = packetCodec;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/CustomPayload$Type;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Type;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Type<TB;TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/CustomPayload$Type;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Type;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Type<TB;TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/CustomPayload$Type;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/CustomPayload$Type;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/CustomPayload$Type<TB;TT;>;
/*    */     }
/*    */     
/*    */     public CustomPayload.Id<T> id() {
/*    */       return this.id;
/*    */     }
/*    */     
/*    */     public PacketCodec<B, T> codec() {
/*    */       return this.codec;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\CustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */