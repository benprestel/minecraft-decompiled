/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.boss.BossBar;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class AddAction
/*     */   implements BossBarS2CPacket.Action
/*     */ {
/*     */   private final Text name;
/*     */   private final float percent;
/*     */   private final BossBar.Color color;
/*     */   private final BossBar.Style style;
/*     */   private final boolean darkenSky;
/*     */   private final boolean dragonMusic;
/*     */   private final boolean thickenFog;
/*     */   
/*     */   AddAction(BossBar bar) {
/* 127 */     this.name = bar.getName();
/* 128 */     this.percent = bar.getPercent();
/* 129 */     this.color = bar.getColor();
/* 130 */     this.style = bar.getStyle();
/* 131 */     this.darkenSky = bar.shouldDarkenSky();
/* 132 */     this.dragonMusic = bar.hasDragonMusic();
/* 133 */     this.thickenFog = bar.shouldThickenFog();
/*     */   }
/*     */   
/*     */   private AddAction(RegistryByteBuf buf) {
/* 137 */     this.name = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 138 */     this.percent = buf.readFloat();
/* 139 */     this.color = (BossBar.Color)buf.readEnumConstant(BossBar.Color.class);
/* 140 */     this.style = (BossBar.Style)buf.readEnumConstant(BossBar.Style.class);
/* 141 */     int i = buf.readUnsignedByte();
/* 142 */     this.darkenSky = ((i & 0x1) > 0);
/* 143 */     this.dragonMusic = ((i & 0x2) > 0);
/* 144 */     this.thickenFog = ((i & 0x4) > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public BossBarS2CPacket.Type getType() {
/* 149 */     return BossBarS2CPacket.Type.ADD;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) {
/* 154 */     consumer.add(uuid, this.name, this.percent, this.color, this.style, this.darkenSky, this.dragonMusic, this.thickenFog);
/*     */   }
/*     */ 
/*     */   
/*     */   public void toPacket(RegistryByteBuf buf) {
/* 159 */     TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.name);
/* 160 */     buf.writeFloat(this.percent);
/* 161 */     buf.writeEnumConstant((Enum)this.color);
/* 162 */     buf.writeEnumConstant((Enum)this.style);
/* 163 */     buf.writeByte(BossBarS2CPacket.maskProperties(this.darkenSky, this.dragonMusic, this.thickenFog));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BossBarS2CPacket$AddAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */