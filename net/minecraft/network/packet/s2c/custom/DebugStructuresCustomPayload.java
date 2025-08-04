/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public final class DebugStructuresCustomPayload extends Record implements CustomPayload {
/*    */   private final RegistryKey<World> dimension;
/*    */   private final BlockBox mainBB;
/*    */   private final List<Piece> pieces;
/*    */   public static final PacketCodec<PacketByteBuf, DebugStructuresCustomPayload> CODEC = CustomPayload.codecOf(DebugStructuresCustomPayload::write, DebugStructuresCustomPayload::new);
/*    */   public static final CustomPayload.Id<DebugStructuresCustomPayload> ID = CustomPayload.id("debug/structures");
/*    */   
/*    */   private DebugStructuresCustomPayload(PacketByteBuf buf) {
/* 20 */     this(buf.readRegistryKey(RegistryKeys.WORLD), readBox(buf), buf.readList(Piece::new));
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 24 */     buf.writeRegistryKey(this.dimension);
/* 25 */     writeBox(buf, this.mainBB);
/* 26 */     buf.writeCollection(this.pieces, (buf2, piece) -> piece.write(packetByteBuf));
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugStructuresCustomPayload> getId() {
/* 31 */     return ID;
/*    */   }
/*    */   
/*    */   static BlockBox readBox(PacketByteBuf buf) {
/* 35 */     return new BlockBox(buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt());
/*    */   }
/*    */   public DebugStructuresCustomPayload(RegistryKey<World> registryKey, BlockBox blockBox, List<Piece> list) { this.dimension = registryKey; this.mainBB = blockBox; this.pieces = list; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload;
/* 39 */     //   0	8	1	object	Ljava/lang/Object; } static void writeBox(PacketByteBuf buf, BlockBox box) { buf.writeInt(box.getMinX());
/* 40 */     buf.writeInt(box.getMinY());
/* 41 */     buf.writeInt(box.getMinZ());
/* 42 */     buf.writeInt(box.getMaxX());
/* 43 */     buf.writeInt(box.getMaxY());
/* 44 */     buf.writeInt(box.getMaxZ()); } public RegistryKey<World> dimension() { return this.dimension; } public BlockBox mainBB() { return this.mainBB; } public List<Piece> pieces() {
/*    */     return this.pieces;
/*    */   } public static final class Piece extends Record
/*    */   {
/*    */     private final BlockBox boundingBox; private final boolean isStart; public Piece(PacketByteBuf buf) {
/* 49 */       this(DebugStructuresCustomPayload.readBox(buf), buf.readBoolean()); } public Piece(BlockBox blockBox, boolean bl) {
/*    */       this.boundingBox = blockBox;
/*    */       this.isStart = bl;
/*    */     } public void write(PacketByteBuf buf) {
/* 53 */       DebugStructuresCustomPayload.writeBox(buf, this.boundingBox);
/* 54 */       buf.writeBoolean(this.isStart);
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload$Piece;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload$Piece;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload$Piece;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload$Piece;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload$Piece;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugStructuresCustomPayload$Piece;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public BlockBox boundingBox() {
/*    */       return this.boundingBox;
/*    */     }
/*    */     
/*    */     public boolean isStart() {
/*    */       return this.isStart;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugStructuresCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */