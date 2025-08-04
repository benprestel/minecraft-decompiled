/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import net.minecraft.advancement.AdvancementEntry;
/*    */ import net.minecraft.advancement.AdvancementProgress;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class AdvancementUpdateS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<RegistryByteBuf, AdvancementUpdateS2CPacket> CODEC = Packet.createCodec(AdvancementUpdateS2CPacket::write, AdvancementUpdateS2CPacket::new);
/*    */   private final boolean clearCurrent;
/*    */   private final List<AdvancementEntry> toEarn;
/*    */   private final Set<Identifier> toRemove;
/*    */   private final Map<Identifier, AdvancementProgress> toSetProgress;
/*    */   private final boolean showToast;
/*    */   
/*    */   public AdvancementUpdateS2CPacket(boolean clearCurrent, Collection<AdvancementEntry> toEarn, Set<Identifier> toRemove, Map<Identifier, AdvancementProgress> toSetProgress, boolean showToast) {
/* 32 */     this.clearCurrent = clearCurrent;
/* 33 */     this.toEarn = List.copyOf(toEarn);
/* 34 */     this.toRemove = Set.copyOf(toRemove);
/* 35 */     this.toSetProgress = Map.copyOf(toSetProgress);
/* 36 */     this.showToast = showToast;
/*    */   }
/*    */   
/*    */   private AdvancementUpdateS2CPacket(RegistryByteBuf buf) {
/* 40 */     this.clearCurrent = buf.readBoolean();
/* 41 */     this.toEarn = (List<AdvancementEntry>)AdvancementEntry.LIST_PACKET_CODEC.decode(buf);
/* 42 */     this.toRemove = (Set<Identifier>)buf.readCollection(Sets::newLinkedHashSetWithExpectedSize, PacketByteBuf::readIdentifier);
/* 43 */     this.toSetProgress = buf.readMap(PacketByteBuf::readIdentifier, AdvancementProgress::fromPacket);
/* 44 */     this.showToast = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 48 */     buf.writeBoolean(this.clearCurrent);
/* 49 */     AdvancementEntry.LIST_PACKET_CODEC.encode(buf, this.toEarn);
/* 50 */     buf.writeCollection(this.toRemove, PacketByteBuf::writeIdentifier);
/* 51 */     buf.writeMap(this.toSetProgress, PacketByteBuf::writeIdentifier, (buf2, progress) -> progress.toPacket(buf2));
/* 52 */     buf.writeBoolean(this.showToast);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<AdvancementUpdateS2CPacket> getPacketType() {
/* 57 */     return PlayPackets.UPDATE_ADVANCEMENTS;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 61 */     clientPlayPacketListener.onAdvancements(this);
/*    */   }
/*    */   
/*    */   public List<AdvancementEntry> getAdvancementsToEarn() {
/* 65 */     return this.toEarn;
/*    */   }
/*    */   
/*    */   public Set<Identifier> getAdvancementIdsToRemove() {
/* 69 */     return this.toRemove;
/*    */   }
/*    */   
/*    */   public Map<Identifier, AdvancementProgress> getAdvancementsToProgress() {
/* 73 */     return this.toSetProgress;
/*    */   }
/*    */   
/*    */   public boolean shouldClearCurrent() {
/* 77 */     return this.clearCurrent;
/*    */   }
/*    */   
/*    */   public boolean shouldShowToast() {
/* 81 */     return this.showToast;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\AdvancementUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */