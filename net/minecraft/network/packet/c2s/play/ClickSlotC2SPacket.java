/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.screen.slot.SlotActionType;
/*    */ import net.minecraft.screen.sync.ItemStackHash;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ClickSlotC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   private final int syncId;
/*    */   private final int revision;
/*    */   private final short slot;
/*    */   private final byte button;
/*    */   private final SlotActionType actionType;
/*    */   private final Int2ObjectMap<ItemStackHash> modifiedStacks;
/*    */   private final ItemStackHash cursor;
/*    */   private static final int MAX_MODIFIED_STACKS = 128;
/*    */   private static final PacketCodec<RegistryByteBuf, Int2ObjectMap<ItemStackHash>> STACK_MAP_CODEC = PacketCodecs.map(it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap::new, PacketCodecs.SHORT.xmap(Short::intValue, Integer::shortValue), ItemStackHash.PACKET_CODEC, 128);
/*    */   public static final PacketCodec<RegistryByteBuf, ClickSlotC2SPacket> CODEC = PacketCodec.tuple(PacketCodecs.SYNC_ID, ClickSlotC2SPacket::syncId, PacketCodecs.VAR_INT, ClickSlotC2SPacket::revision, PacketCodecs.SHORT, ClickSlotC2SPacket::slot, PacketCodecs.BYTE, ClickSlotC2SPacket::button, SlotActionType.PACKET_CODEC, ClickSlotC2SPacket::actionType, STACK_MAP_CODEC, ClickSlotC2SPacket::modifiedStacks, ItemStackHash.PACKET_CODEC, ClickSlotC2SPacket::cursor, ClickSlotC2SPacket::new);
/*    */   
/*    */   public ClickSlotC2SPacket(int i, int j, short s, byte b, SlotActionType slotActionType, Int2ObjectMap<ItemStackHash> int2ObjectMap, ItemStackHash itemStackHash) {
/* 44 */     int2ObjectMap = Int2ObjectMaps.unmodifiable(int2ObjectMap);
/* 45 */     this.syncId = i; this.revision = j; this.slot = s; this.button = b; this.actionType = slotActionType; this.modifiedStacks = int2ObjectMap; this.cursor = itemStackHash;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PacketType<ClickSlotC2SPacket> getPacketType() {
/* 56 */     return PlayPackets.CONTAINER_CLICK;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 60 */     serverPlayPacketListener.onClickSlot(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/ClickSlotC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/ClickSlotC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/ClickSlotC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/ClickSlotC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/ClickSlotC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/ClickSlotC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int syncId() {
/*    */     return this.syncId;
/*    */   }
/*    */   
/*    */   public int revision() {
/*    */     return this.revision;
/*    */   }
/*    */   
/*    */   public short slot() {
/*    */     return this.slot;
/*    */   }
/*    */   
/*    */   public byte button() {
/*    */     return this.button;
/*    */   }
/*    */   
/*    */   public SlotActionType actionType() {
/*    */     return this.actionType;
/*    */   }
/*    */   
/*    */   public Int2ObjectMap<ItemStackHash> modifiedStacks() {
/*    */     return this.modifiedStacks;
/*    */   }
/*    */   
/*    */   public ItemStackHash cursor() {
/*    */     return this.cursor;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\ClickSlotC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */