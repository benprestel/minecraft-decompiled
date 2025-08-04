/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.recipe.RecipeDisplayEntry;
/*    */ 
/*    */ public final class RecipeBookAddS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final List<Entry> entries;
/*    */   private final boolean replace;
/*    */   public static final PacketCodec<RegistryByteBuf, RecipeBookAddS2CPacket> CODEC = PacketCodec.tuple(Entry.PACKET_CODEC.collect(PacketCodecs.toList()), RecipeBookAddS2CPacket::entries, PacketCodecs.BOOLEAN, RecipeBookAddS2CPacket::replace, RecipeBookAddS2CPacket::new);
/*    */   
/*    */   public RecipeBookAddS2CPacket(List<Entry> list, boolean bl) {
/*    */     this.entries = list;
/*    */     this.replace = bl;
/*    */   }
/*    */   
/* 24 */   public PacketType<RecipeBookAddS2CPacket> getPacketType() { return PlayPackets.RECIPE_BOOK_ADD; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 28 */     clientPlayPacketListener.onRecipeBookAdd(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Entry> entries() {
/*    */     return this.entries;
/*    */   }
/*    */   
/*    */   public boolean replace() {
/*    */     return this.replace;
/*    */   }
/*    */   
/*    */   public static final class Entry
/*    */     extends Record
/*    */   {
/*    */     private final RecipeDisplayEntry contents;
/*    */     private final byte flags;
/*    */     public static final byte SHOW_NOTIFICATION = 1;
/*    */     public static final byte HIGHLIGHTED = 2;
/*    */     public static final PacketCodec<RegistryByteBuf, Entry> PACKET_CODEC = PacketCodec.tuple(RecipeDisplayEntry.PACKET_CODEC, Entry::contents, PacketCodecs.BYTE, Entry::flags, Entry::new);
/*    */     
/*    */     public Entry(RecipeDisplayEntry display, boolean showNotification, boolean highlighted) {
/* 50 */       this(display, (byte)((showNotification ? 1 : 0) | (highlighted ? 2 : 0))); } public Entry(RecipeDisplayEntry recipeDisplayEntry, byte b) {
/*    */       this.contents = recipeDisplayEntry;
/*    */       this.flags = b;
/*    */     } public boolean shouldShowNotification() {
/* 54 */       return ((this.flags & 0x1) != 0);
/*    */     }
/*    */     
/*    */     public boolean isHighlighted() {
/* 58 */       return ((this.flags & 0x2) != 0);
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket$Entry;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket$Entry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket$Entry;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/RecipeBookAddS2CPacket$Entry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public RecipeDisplayEntry contents() {
/*    */       return this.contents;
/*    */     }
/*    */     
/*    */     public byte flags() {
/*    */       return this.flags;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\RecipeBookAddS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */