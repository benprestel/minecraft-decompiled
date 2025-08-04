/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class RequestCommandCompletionsC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, RequestCommandCompletionsC2SPacket> CODEC = Packet.createCodec(RequestCommandCompletionsC2SPacket::write, RequestCommandCompletionsC2SPacket::new);
/*    */   private final int completionId;
/*    */   private final String partialCommand;
/*    */   
/*    */   public RequestCommandCompletionsC2SPacket(int completionId, String partialCommand) {
/* 18 */     this.completionId = completionId;
/* 19 */     this.partialCommand = partialCommand;
/*    */   }
/*    */   
/*    */   private RequestCommandCompletionsC2SPacket(PacketByteBuf buf) {
/* 23 */     this.completionId = buf.readVarInt();
/* 24 */     this.partialCommand = buf.readString(32500);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeVarInt(this.completionId);
/* 29 */     buf.writeString(this.partialCommand, 32500);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<RequestCommandCompletionsC2SPacket> getPacketType() {
/* 34 */     return PlayPackets.COMMAND_SUGGESTION;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 38 */     serverPlayPacketListener.onRequestCommandCompletions(this);
/*    */   }
/*    */   
/*    */   public int getCompletionId() {
/* 42 */     return this.completionId;
/*    */   }
/*    */   
/*    */   public String getPartialCommand() {
/* 46 */     return this.partialCommand;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\RequestCommandCompletionsC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */