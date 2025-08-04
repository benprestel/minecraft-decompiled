/*     */ package net.minecraft.network.packet.c2s.play;
/*     */ 
/*     */ import net.minecraft.block.entity.JigsawBlockEntity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UpdateJigsawC2SPacket
/*     */   implements Packet<ServerPlayPacketListener>
/*     */ {
/*     */   public static final PacketCodec<PacketByteBuf, UpdateJigsawC2SPacket> CODEC = Packet.createCodec(UpdateJigsawC2SPacket::write, UpdateJigsawC2SPacket::new);
/*     */   private final BlockPos pos;
/*     */   private final Identifier name;
/*     */   private final Identifier target;
/*     */   private final Identifier pool;
/*     */   private final String finalState;
/*     */   private final JigsawBlockEntity.Joint jointType;
/*     */   private final int selectionPriority;
/*     */   private final int placementPriority;
/*     */   
/*     */   public UpdateJigsawC2SPacket(BlockPos pos, Identifier name, Identifier target, Identifier pool, String finalState, JigsawBlockEntity.Joint jointType, int selectionPriority, int placementPriority) {
/*  34 */     this.pos = pos;
/*  35 */     this.name = name;
/*  36 */     this.target = target;
/*  37 */     this.pool = pool;
/*  38 */     this.finalState = finalState;
/*  39 */     this.jointType = jointType;
/*  40 */     this.selectionPriority = selectionPriority;
/*  41 */     this.placementPriority = placementPriority;
/*     */   }
/*     */   
/*     */   private UpdateJigsawC2SPacket(PacketByteBuf buf) {
/*  45 */     this.pos = buf.readBlockPos();
/*  46 */     this.name = buf.readIdentifier();
/*  47 */     this.target = buf.readIdentifier();
/*  48 */     this.pool = buf.readIdentifier();
/*  49 */     this.finalState = buf.readString();
/*  50 */     this.jointType = (JigsawBlockEntity.Joint)JigsawBlockEntity.Joint.CODEC.byId(buf.readString(), (Enum)JigsawBlockEntity.Joint.ALIGNED);
/*  51 */     this.selectionPriority = buf.readVarInt();
/*  52 */     this.placementPriority = buf.readVarInt();
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/*  56 */     buf.writeBlockPos(this.pos);
/*  57 */     buf.writeIdentifier(this.name);
/*  58 */     buf.writeIdentifier(this.target);
/*  59 */     buf.writeIdentifier(this.pool);
/*  60 */     buf.writeString(this.finalState);
/*  61 */     buf.writeString(this.jointType.asString());
/*  62 */     buf.writeVarInt(this.selectionPriority);
/*  63 */     buf.writeVarInt(this.placementPriority);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<UpdateJigsawC2SPacket> getPacketType() {
/*  68 */     return PlayPackets.SET_JIGSAW_BLOCK;
/*     */   }
/*     */   
/*     */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/*  72 */     serverPlayPacketListener.onUpdateJigsaw(this);
/*     */   }
/*     */   
/*     */   public BlockPos getPos() {
/*  76 */     return this.pos;
/*     */   }
/*     */   
/*     */   public Identifier getName() {
/*  80 */     return this.name;
/*     */   }
/*     */   
/*     */   public Identifier getTarget() {
/*  84 */     return this.target;
/*     */   }
/*     */   
/*     */   public Identifier getPool() {
/*  88 */     return this.pool;
/*     */   }
/*     */   
/*     */   public String getFinalState() {
/*  92 */     return this.finalState;
/*     */   }
/*     */   
/*     */   public JigsawBlockEntity.Joint getJointType() {
/*  96 */     return this.jointType;
/*     */   }
/*     */   
/*     */   public int getSelectionPriority() {
/* 100 */     return this.selectionPriority;
/*     */   }
/*     */   
/*     */   public int getPlacementPriority() {
/* 104 */     return this.placementPriority;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdateJigsawC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */