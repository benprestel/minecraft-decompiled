/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class GameStateChangeS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, GameStateChangeS2CPacket> CODEC = Packet.createCodec(GameStateChangeS2CPacket::write, GameStateChangeS2CPacket::new);
/*    */   public static final Reason NO_RESPAWN_BLOCK = new Reason(0);
/*    */   public static final Reason RAIN_STARTED = new Reason(1);
/*    */   public static final Reason RAIN_STOPPED = new Reason(2);
/*    */   public static final Reason GAME_MODE_CHANGED = new Reason(3);
/*    */   public static final Reason GAME_WON = new Reason(4);
/*    */   public static final Reason DEMO_MESSAGE_SHOWN = new Reason(5);
/*    */   public static final Reason PROJECTILE_HIT_PLAYER = new Reason(6);
/*    */   public static final Reason RAIN_GRADIENT_CHANGED = new Reason(7);
/*    */   public static final Reason THUNDER_GRADIENT_CHANGED = new Reason(8);
/*    */   public static final Reason PUFFERFISH_STING = new Reason(9);
/*    */   public static final Reason ELDER_GUARDIAN_EFFECT = new Reason(10);
/*    */   public static final Reason IMMEDIATE_RESPAWN = new Reason(11);
/*    */   public static final Reason LIMITED_CRAFTING_TOGGLED = new Reason(12);
/*    */   public static final Reason INITIAL_CHUNKS_COMING = new Reason(13);
/*    */   public static final int DEMO_OPEN_SCREEN = 0;
/*    */   public static final int DEMO_MOVEMENT_HELP = 101;
/*    */   public static final int DEMO_JUMP_HELP = 102;
/*    */   public static final int DEMO_INVENTORY_HELP = 103;
/*    */   public static final int DEMO_EXPIRY_NOTICE = 104;
/*    */   private final Reason reason;
/*    */   private final float value;
/*    */   
/*    */   public GameStateChangeS2CPacket(Reason reason, float value) {
/* 39 */     this.reason = reason;
/* 40 */     this.value = value;
/*    */   }
/*    */   
/*    */   private GameStateChangeS2CPacket(PacketByteBuf buf) {
/* 44 */     this.reason = (Reason)Reason.REASONS.get(buf.readUnsignedByte());
/* 45 */     this.value = buf.readFloat();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 49 */     buf.writeByte(this.reason.id);
/* 50 */     buf.writeFloat(this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<GameStateChangeS2CPacket> getPacketType() {
/* 55 */     return PlayPackets.GAME_EVENT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 59 */     clientPlayPacketListener.onGameStateChange(this);
/*    */   }
/*    */   
/*    */   public Reason getReason() {
/* 63 */     return this.reason;
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Reason
/*    */   {
/*    */     static final Int2ObjectMap<Reason> REASONS = (Int2ObjectMap<Reason>)new Int2ObjectOpenHashMap();
/*    */     
/*    */     final int id;
/*    */ 
/*    */     
/*    */     public Reason(int id) {
/* 75 */       this.id = id;
/* 76 */       REASONS.put(id, this); } } public float getValue() {
/* 77 */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\GameStateChangeS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */