/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.BitSet;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.chunk.light.LightingProvider;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class LightUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, LightUpdateS2CPacket> CODEC = Packet.createCodec(LightUpdateS2CPacket::write, LightUpdateS2CPacket::new);
/*    */   private final int chunkX;
/*    */   
/*    */   public LightUpdateS2CPacket(ChunkPos chunkPos, LightingProvider lightProvider, @Nullable BitSet skyBits, @Nullable BitSet blockBits) {
/* 21 */     this.chunkX = chunkPos.x;
/* 22 */     this.chunkZ = chunkPos.z;
/* 23 */     this.data = new LightData(chunkPos, lightProvider, skyBits, blockBits);
/*    */   }
/*    */   private final int chunkZ; private final LightData data;
/*    */   private LightUpdateS2CPacket(PacketByteBuf buf) {
/* 27 */     this.chunkX = buf.readVarInt();
/* 28 */     this.chunkZ = buf.readVarInt();
/* 29 */     this.data = new LightData(buf, this.chunkX, this.chunkZ);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 33 */     buf.writeVarInt(this.chunkX);
/* 34 */     buf.writeVarInt(this.chunkZ);
/* 35 */     this.data.write(buf);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<LightUpdateS2CPacket> getPacketType() {
/* 40 */     return PlayPackets.LIGHT_UPDATE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 44 */     clientPlayPacketListener.onLightUpdate(this);
/*    */   }
/*    */   
/*    */   public int getChunkX() {
/* 48 */     return this.chunkX;
/*    */   }
/*    */   
/*    */   public int getChunkZ() {
/* 52 */     return this.chunkZ;
/*    */   }
/*    */   
/*    */   public LightData getData() {
/* 56 */     return this.data;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\LightUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */