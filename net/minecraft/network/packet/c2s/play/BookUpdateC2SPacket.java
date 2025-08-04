/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class BookUpdateC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   private final int slot;
/*    */   private final List<String> pages;
/*    */   private final Optional<String> title;
/*    */   public static final PacketCodec<PacketByteBuf, BookUpdateC2SPacket> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, BookUpdateC2SPacket::slot, PacketCodecs.string(1024).collect(PacketCodecs.toList(100)), BookUpdateC2SPacket::pages, PacketCodecs.string(32).collect(PacketCodecs::optional), BookUpdateC2SPacket::title, BookUpdateC2SPacket::new);
/*    */   
/*    */   public BookUpdateC2SPacket(int slot, List<String> pages, Optional<String> title) {
/* 25 */     pages = List.copyOf(pages);
/* 26 */     this.slot = slot; this.pages = pages; this.title = title;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PacketType<BookUpdateC2SPacket> getPacketType() {
/* 33 */     return PlayPackets.EDIT_BOOK;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 37 */     serverPlayPacketListener.onBookUpdate(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/BookUpdateC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/BookUpdateC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/BookUpdateC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/BookUpdateC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/BookUpdateC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/BookUpdateC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int slot() {
/*    */     return this.slot;
/*    */   }
/*    */   
/*    */   public List<String> pages() {
/*    */     return this.pages;
/*    */   }
/*    */   
/*    */   public Optional<String> title() {
/*    */     return this.title;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\BookUpdateC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */