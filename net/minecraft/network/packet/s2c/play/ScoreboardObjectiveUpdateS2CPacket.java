/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.scoreboard.ScoreboardCriterion;
/*    */ import net.minecraft.scoreboard.ScoreboardObjective;
/*    */ import net.minecraft.scoreboard.number.NumberFormat;
/*    */ import net.minecraft.scoreboard.number.NumberFormatTypes;
/*    */ import net.minecraft.screen.ScreenTexts;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ 
/*    */ public class ScoreboardObjectiveUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<RegistryByteBuf, ScoreboardObjectiveUpdateS2CPacket> CODEC = Packet.createCodec(ScoreboardObjectiveUpdateS2CPacket::write, ScoreboardObjectiveUpdateS2CPacket::new);
/*    */   public static final int ADD_MODE = 0;
/*    */   public static final int REMOVE_MODE = 1;
/*    */   public static final int UPDATE_MODE = 2;
/*    */   private final String name;
/*    */   private final Text displayName;
/*    */   private final ScoreboardCriterion.RenderType type;
/*    */   private final Optional<NumberFormat> numberFormat;
/*    */   private final int mode;
/*    */   
/*    */   public ScoreboardObjectiveUpdateS2CPacket(ScoreboardObjective objective, int mode) {
/* 32 */     this.name = objective.getName();
/* 33 */     this.displayName = objective.getDisplayName();
/* 34 */     this.type = objective.getRenderType();
/* 35 */     this.numberFormat = Optional.ofNullable(objective.getNumberFormat());
/* 36 */     this.mode = mode;
/*    */   }
/*    */   
/*    */   private ScoreboardObjectiveUpdateS2CPacket(RegistryByteBuf buf) {
/* 40 */     this.name = buf.readString();
/* 41 */     this.mode = buf.readByte();
/* 42 */     if (this.mode == 0 || this.mode == 2) {
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 47 */       this.displayName = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 48 */       this.type = (ScoreboardCriterion.RenderType)buf.readEnumConstant(ScoreboardCriterion.RenderType.class);
/* 49 */       this.numberFormat = (Optional<NumberFormat>)NumberFormatTypes.OPTIONAL_PACKET_CODEC.decode(buf);
/*    */     } else {
/*    */       this.displayName = ScreenTexts.EMPTY;
/*    */       this.type = ScoreboardCriterion.RenderType.INTEGER;
/*    */       this.numberFormat = Optional.empty();
/* 54 */     }  } private void write(RegistryByteBuf buf) { buf.writeString(this.name);
/* 55 */     buf.writeByte(this.mode);
/* 56 */     if (this.mode == 0 || this.mode == 2) {
/* 57 */       TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.displayName);
/* 58 */       buf.writeEnumConstant((Enum)this.type);
/* 59 */       NumberFormatTypes.OPTIONAL_PACKET_CODEC.encode(buf, this.numberFormat);
/*    */     }  }
/*    */ 
/*    */ 
/*    */   
/*    */   public PacketType<ScoreboardObjectiveUpdateS2CPacket> getPacketType() {
/* 65 */     return PlayPackets.SET_OBJECTIVE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 69 */     clientPlayPacketListener.onScoreboardObjectiveUpdate(this);
/*    */   }
/*    */   
/*    */   public String getName() {
/* 73 */     return this.name;
/*    */   }
/*    */   
/*    */   public Text getDisplayName() {
/* 77 */     return this.displayName;
/*    */   }
/*    */   
/*    */   public int getMode() {
/* 81 */     return this.mode;
/*    */   }
/*    */   
/*    */   public ScoreboardCriterion.RenderType getType() {
/* 85 */     return this.type;
/*    */   }
/*    */   
/*    */   public Optional<NumberFormat> getNumberFormat() {
/* 89 */     return this.numberFormat;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ScoreboardObjectiveUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */