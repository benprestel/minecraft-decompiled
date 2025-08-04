/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.advancement.AdvancementEntry;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class AdvancementTabC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, AdvancementTabC2SPacket> CODEC = Packet.createCodec(AdvancementTabC2SPacket::write, AdvancementTabC2SPacket::new);
/*    */   private final Action action;
/*    */   @Nullable
/*    */   private final Identifier tabToOpen;
/*    */   
/*    */   public AdvancementTabC2SPacket(Action action, @Nullable Identifier tab) {
/* 22 */     this.action = action;
/* 23 */     this.tabToOpen = tab;
/*    */   }
/*    */   
/*    */   public static AdvancementTabC2SPacket open(AdvancementEntry advancement) {
/* 27 */     return new AdvancementTabC2SPacket(Action.OPENED_TAB, advancement.id());
/*    */   }
/*    */   
/*    */   public static AdvancementTabC2SPacket close() {
/* 31 */     return new AdvancementTabC2SPacket(Action.CLOSED_SCREEN, null);
/*    */   }
/*    */   
/*    */   private AdvancementTabC2SPacket(PacketByteBuf buf) {
/* 35 */     this.action = (Action)buf.readEnumConstant(Action.class);
/* 36 */     if (this.action == Action.OPENED_TAB) {
/* 37 */       this.tabToOpen = buf.readIdentifier();
/*    */     } else {
/* 39 */       this.tabToOpen = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 44 */     buf.writeEnumConstant(this.action);
/* 45 */     if (this.action == Action.OPENED_TAB) {
/* 46 */       buf.writeIdentifier(this.tabToOpen);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<AdvancementTabC2SPacket> getPacketType() {
/* 52 */     return PlayPackets.SEEN_ADVANCEMENTS;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 56 */     serverPlayPacketListener.onAdvancementTab(this);
/*    */   }
/*    */   
/*    */   public Action getAction() {
/* 60 */     return this.action;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Identifier getTabToOpen() {
/* 65 */     return this.tabToOpen; } public enum Action { OPENED_TAB, CLOSED_SCREEN; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\AdvancementTabC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */