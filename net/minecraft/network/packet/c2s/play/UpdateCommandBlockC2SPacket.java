/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.block.entity.CommandBlockBlockEntity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class UpdateCommandBlockC2SPacket
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, UpdateCommandBlockC2SPacket> CODEC = Packet.createCodec(UpdateCommandBlockC2SPacket::write, UpdateCommandBlockC2SPacket::new);
/*    */   private static final int TRACK_OUTPUT_MASK = 1;
/*    */   private static final int CONDITIONAL_MASK = 2;
/*    */   private static final int ALWAYS_ACTIVE_MASK = 4;
/*    */   private final BlockPos pos;
/*    */   private final String command;
/*    */   private final boolean trackOutput;
/*    */   private final boolean conditional;
/*    */   private final boolean alwaysActive;
/*    */   private final CommandBlockBlockEntity.Type type;
/*    */   
/*    */   public UpdateCommandBlockC2SPacket(BlockPos pos, String command, CommandBlockBlockEntity.Type type, boolean trackOutput, boolean conditional, boolean alwaysActive) {
/* 29 */     this.pos = pos;
/* 30 */     this.command = command;
/* 31 */     this.trackOutput = trackOutput;
/* 32 */     this.conditional = conditional;
/* 33 */     this.alwaysActive = alwaysActive;
/* 34 */     this.type = type;
/*    */   }
/*    */   
/*    */   private UpdateCommandBlockC2SPacket(PacketByteBuf buf) {
/* 38 */     this.pos = buf.readBlockPos();
/* 39 */     this.command = buf.readString();
/* 40 */     this.type = (CommandBlockBlockEntity.Type)buf.readEnumConstant(CommandBlockBlockEntity.Type.class);
/* 41 */     int i = buf.readByte();
/* 42 */     this.trackOutput = ((i & 0x1) != 0);
/* 43 */     this.conditional = ((i & 0x2) != 0);
/* 44 */     this.alwaysActive = ((i & 0x4) != 0);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 48 */     buf.writeBlockPos(this.pos);
/* 49 */     buf.writeString(this.command);
/* 50 */     buf.writeEnumConstant((Enum)this.type);
/* 51 */     int i = 0;
/* 52 */     if (this.trackOutput) {
/* 53 */       i |= 0x1;
/*    */     }
/*    */     
/* 56 */     if (this.conditional) {
/* 57 */       i |= 0x2;
/*    */     }
/*    */     
/* 60 */     if (this.alwaysActive) {
/* 61 */       i |= 0x4;
/*    */     }
/*    */     
/* 64 */     buf.writeByte(i);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<UpdateCommandBlockC2SPacket> getPacketType() {
/* 69 */     return PlayPackets.SET_COMMAND_BLOCK;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 73 */     serverPlayPacketListener.onUpdateCommandBlock(this);
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 77 */     return this.pos;
/*    */   }
/*    */   
/*    */   public String getCommand() {
/* 81 */     return this.command;
/*    */   }
/*    */   
/*    */   public boolean shouldTrackOutput() {
/* 85 */     return this.trackOutput;
/*    */   }
/*    */   
/*    */   public boolean isConditional() {
/* 89 */     return this.conditional;
/*    */   }
/*    */   
/*    */   public boolean isAlwaysActive() {
/* 93 */     return this.alwaysActive;
/*    */   }
/*    */   
/*    */   public CommandBlockBlockEntity.Type getType() {
/* 97 */     return this.type;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdateCommandBlockC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */