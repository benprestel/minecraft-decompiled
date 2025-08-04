/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ 
/*    */ public final class BrandCustomPayload extends Record implements CustomPayload {
/*    */   private final String brand;
/*    */   
/*    */   private BrandCustomPayload(PacketByteBuf buf) {
/* 11 */     this(buf.readString());
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, BrandCustomPayload> CODEC = CustomPayload.codecOf(BrandCustomPayload::write, BrandCustomPayload::new); public static final CustomPayload.Id<BrandCustomPayload> ID = CustomPayload.id("brand");
/*    */   private void write(PacketByteBuf buf) {
/* 15 */     buf.writeString(this.brand);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<BrandCustomPayload> getId() {
/* 20 */     return ID;
/*    */   }
/*    */   
/*    */   public BrandCustomPayload(String string) {
/*    */     this.brand = string;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/BrandCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/BrandCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/BrandCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/BrandCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/BrandCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/BrandCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String brand() {
/*    */     return this.brand;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\BrandCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */