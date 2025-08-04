/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class NbtQueryResponseS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, NbtQueryResponseS2CPacket> CODEC = Packet.createCodec(NbtQueryResponseS2CPacket::write, NbtQueryResponseS2CPacket::new);
/*    */   
/*    */   public NbtQueryResponseS2CPacket(int transactionId, @Nullable NbtCompound nbt) {
/* 21 */     this.transactionId = transactionId;
/* 22 */     this.nbt = nbt;
/*    */   } private final int transactionId; @Nullable
/*    */   private final NbtCompound nbt;
/*    */   private NbtQueryResponseS2CPacket(PacketByteBuf buf) {
/* 26 */     this.transactionId = buf.readVarInt();
/* 27 */     this.nbt = buf.readNbt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 31 */     buf.writeVarInt(this.transactionId);
/* 32 */     buf.writeNbt((NbtElement)this.nbt);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<NbtQueryResponseS2CPacket> getPacketType() {
/* 37 */     return PlayPackets.TAG_QUERY;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 41 */     clientPlayPacketListener.onNbtQueryResponse(this);
/*    */   }
/*    */   
/*    */   public int getTransactionId() {
/* 45 */     return this.transactionId;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public NbtCompound getNbt() {
/* 50 */     return this.nbt;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isWritingErrorSkippable() {
/* 55 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\NbtQueryResponseS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */