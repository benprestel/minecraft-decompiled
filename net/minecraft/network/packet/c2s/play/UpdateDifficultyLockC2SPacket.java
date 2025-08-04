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
/*    */ public class UpdateDifficultyLockC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, UpdateDifficultyLockC2SPacket> CODEC = Packet.createCodec(UpdateDifficultyLockC2SPacket::write, UpdateDifficultyLockC2SPacket::new);
/*    */   private final boolean difficultyLocked;
/*    */   
/*    */   public UpdateDifficultyLockC2SPacket(boolean difficultyLocked) {
/* 17 */     this.difficultyLocked = difficultyLocked;
/*    */   }
/*    */   
/*    */   private UpdateDifficultyLockC2SPacket(PacketByteBuf buf) {
/* 21 */     this.difficultyLocked = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 25 */     buf.writeBoolean(this.difficultyLocked);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<UpdateDifficultyLockC2SPacket> getPacketType() {
/* 30 */     return PlayPackets.LOCK_DIFFICULTY;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 34 */     serverPlayPacketListener.onUpdateDifficultyLock(this);
/*    */   }
/*    */   
/*    */   public boolean isDifficultyLocked() {
/* 38 */     return this.difficultyLocked;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdateDifficultyLockC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */