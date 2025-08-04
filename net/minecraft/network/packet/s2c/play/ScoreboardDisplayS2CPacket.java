/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.scoreboard.ScoreboardDisplaySlot;
/*    */ import net.minecraft.scoreboard.ScoreboardObjective;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ScoreboardDisplayS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ScoreboardDisplayS2CPacket> CODEC = Packet.createCodec(ScoreboardDisplayS2CPacket::write, ScoreboardDisplayS2CPacket::new);
/*    */   private final ScoreboardDisplaySlot slot;
/*    */   private final String name;
/*    */   
/*    */   public ScoreboardDisplayS2CPacket(ScoreboardDisplaySlot slot, @Nullable ScoreboardObjective objective) {
/* 22 */     this.slot = slot;
/* 23 */     if (objective == null) {
/* 24 */       this.name = "";
/*    */     } else {
/* 26 */       this.name = objective.getName();
/*    */     } 
/*    */   }
/*    */   
/*    */   private ScoreboardDisplayS2CPacket(PacketByteBuf buf) {
/* 31 */     this.slot = (ScoreboardDisplaySlot)buf.decode(ScoreboardDisplaySlot.FROM_ID);
/* 32 */     this.name = buf.readString();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 36 */     buf.encode(ScoreboardDisplaySlot::getId, this.slot);
/* 37 */     buf.writeString(this.name);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ScoreboardDisplayS2CPacket> getPacketType() {
/* 42 */     return PlayPackets.SET_DISPLAY_OBJECTIVE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 46 */     clientPlayPacketListener.onScoreboardDisplay(this);
/*    */   }
/*    */   
/*    */   public ScoreboardDisplaySlot getSlot() {
/* 50 */     return this.slot;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String getName() {
/* 55 */     return Objects.equals(this.name, "") ? null : this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ScoreboardDisplayS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */