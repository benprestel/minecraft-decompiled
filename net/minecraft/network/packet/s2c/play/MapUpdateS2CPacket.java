/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.type.MapIdComponent;
/*    */ import net.minecraft.item.map.MapDecoration;
/*    */ import net.minecraft.item.map.MapState;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class MapUpdateS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final MapIdComponent mapId;
/*    */   private final byte scale;
/*    */   private final boolean locked;
/*    */   private final Optional<List<MapDecoration>> decorations;
/*    */   private final Optional<MapState.UpdateData> updateData;
/*    */   public static final PacketCodec<RegistryByteBuf, MapUpdateS2CPacket> CODEC = PacketCodec.tuple(MapIdComponent.PACKET_CODEC, MapUpdateS2CPacket::mapId, PacketCodecs.BYTE, MapUpdateS2CPacket::scale, PacketCodecs.BOOLEAN, MapUpdateS2CPacket::locked, MapDecoration.CODEC.collect(PacketCodecs.toList()).collect(PacketCodecs::optional), MapUpdateS2CPacket::decorations, MapState.UpdateData.CODEC, MapUpdateS2CPacket::updateData, MapUpdateS2CPacket::new);
/*    */   
/*    */   public MapUpdateS2CPacket(MapIdComponent mapId, byte scale, boolean locked, @Nullable Collection<MapDecoration> decorations, @Nullable MapState.UpdateData updateData) {
/* 38 */     this(mapId, scale, locked, (decorations != null) ? Optional.<List<MapDecoration>>of(List.copyOf(decorations)) : Optional.<List<MapDecoration>>empty(), Optional.ofNullable(updateData));
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<MapUpdateS2CPacket> getPacketType() {
/* 43 */     return PlayPackets.MAP_ITEM_DATA; }
/*    */   public MapUpdateS2CPacket(MapIdComponent mapIdComponent, byte b, boolean bl, Optional<List<MapDecoration>> optional, Optional<MapState.UpdateData> optional2) { this.mapId = mapIdComponent; this.scale = b;
/*    */     this.locked = bl;
/*    */     this.decorations = optional;
/* 47 */     this.updateData = optional2; } public void apply(ClientPlayPacketListener clientPlayPacketListener) { clientPlayPacketListener.onMapUpdate(this); }
/*    */ 
/*    */   
/*    */   public void apply(MapState mapState) {
/* 51 */     Objects.requireNonNull(mapState); this.decorations.ifPresent(mapState::replaceDecorations);
/* 52 */     this.updateData.ifPresent(updateData -> updateData.setColorsTo(mapState));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/MapUpdateS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/MapUpdateS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/MapUpdateS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/MapUpdateS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/MapUpdateS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/MapUpdateS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public MapIdComponent mapId() {
/*    */     return this.mapId;
/*    */   }
/*    */   
/*    */   public byte scale() {
/*    */     return this.scale;
/*    */   }
/*    */   
/*    */   public boolean locked() {
/*    */     return this.locked;
/*    */   }
/*    */   
/*    */   public Optional<List<MapDecoration>> decorations() {
/*    */     return this.decorations;
/*    */   }
/*    */   
/*    */   public Optional<MapState.UpdateData> updateData() {
/*    */     return this.updateData;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\MapUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */