/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.NetworkSide;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ public class SideValidatingDispatchingCodecBuilder<B extends ByteBuf, L extends PacketListener>
/*    */ {
/*    */   private final PacketCodecDispatcher.Builder<B, Packet<? super L>, PacketType<? extends Packet<? super L>>> backingBuilder;
/*    */   private final NetworkSide side;
/*    */   
/*    */   public SideValidatingDispatchingCodecBuilder(NetworkSide side) {
/* 17 */     this.backingBuilder = PacketCodecDispatcher.builder(Packet::getPacketType); this.side = side;
/*    */   }
/*    */   
/*    */   public <T extends Packet<? super L>> SideValidatingDispatchingCodecBuilder<B, L> add(PacketType<T> id, PacketCodec<? super B, T> codec) {
/* 21 */     if (id.side() != this.side) {
/* 22 */       throw new IllegalArgumentException("Invalid packet flow for packet " + String.valueOf(id) + ", expected " + this.side.name());
/*    */     }
/* 24 */     this.backingBuilder.add(id, codec);
/* 25 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketCodec<B, Packet<? super L>> build() {
/* 30 */     return this.backingBuilder.build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\SideValidatingDispatchingCodecBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */