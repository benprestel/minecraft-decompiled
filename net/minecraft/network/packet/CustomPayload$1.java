/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.util.Identifier;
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
/*    */ class null
/*    */   implements PacketCodec<B, CustomPayload>
/*    */ {
/*    */   null(Map map, CustomPayload.CodecFactory codecFactory) {}
/*    */   
/*    */   private PacketCodec<? super B, ? extends CustomPayload> getCodec(Identifier id) {
/* 31 */     PacketCodec<? super B, ? extends CustomPayload> packetCodec = (PacketCodec<? super B, ? extends CustomPayload>)this.field_48658.get(id);
/* 32 */     return (packetCodec != null) ? packetCodec : this.field_48659.create(id);
/*    */   }
/*    */   
/*    */   private <T extends CustomPayload> void encode(B value, CustomPayload.Id<T> id, CustomPayload payload) {
/* 36 */     value.writeIdentifier(id.id());
/* 37 */     PacketCodec<B, T> packetCodec = (PacketCodec)getCodec(id.id);
/* 38 */     packetCodec.encode(value, payload);
/*    */   }
/*    */   
/*    */   public void encode(B packetByteBuf, CustomPayload customPayload) {
/* 42 */     encode(packetByteBuf, customPayload.getId(), customPayload);
/*    */   }
/*    */   
/*    */   public CustomPayload decode(B packetByteBuf) {
/* 46 */     Identifier identifier = packetByteBuf.readIdentifier();
/* 47 */     return (CustomPayload)getCodec(identifier).decode(packetByteBuf);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\CustomPayload$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */