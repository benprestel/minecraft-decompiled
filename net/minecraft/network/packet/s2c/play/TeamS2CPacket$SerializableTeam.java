/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.scoreboard.AbstractTeam;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Formatting;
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
/*     */ public class SerializableTeam
/*     */ {
/*     */   private final Text displayName;
/*     */   private final Text prefix;
/*     */   private final Text suffix;
/*     */   private final AbstractTeam.VisibilityRule nameTagVisibilityRule;
/*     */   private final AbstractTeam.CollisionRule collisionRule;
/*     */   private final Formatting color;
/*     */   private final int friendlyFlags;
/*     */   
/*     */   public SerializableTeam(Team team) {
/* 179 */     this.displayName = team.getDisplayName();
/* 180 */     this.friendlyFlags = team.getFriendlyFlagsBitwise();
/* 181 */     this.nameTagVisibilityRule = team.getNameTagVisibilityRule();
/* 182 */     this.collisionRule = team.getCollisionRule();
/* 183 */     this.color = team.getColor();
/* 184 */     this.prefix = team.getPrefix();
/* 185 */     this.suffix = team.getSuffix();
/*     */   }
/*     */   
/*     */   public SerializableTeam(RegistryByteBuf buf) {
/* 189 */     this.displayName = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 190 */     this.friendlyFlags = buf.readByte();
/* 191 */     this.nameTagVisibilityRule = (AbstractTeam.VisibilityRule)AbstractTeam.VisibilityRule.PACKET_CODEC.decode(buf);
/* 192 */     this.collisionRule = (AbstractTeam.CollisionRule)AbstractTeam.CollisionRule.PACKET_CODEC.decode(buf);
/* 193 */     this.color = (Formatting)buf.readEnumConstant(Formatting.class);
/* 194 */     this.prefix = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 195 */     this.suffix = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/*     */   }
/*     */   
/*     */   public Text getDisplayName() {
/* 199 */     return this.displayName;
/*     */   }
/*     */   
/*     */   public int getFriendlyFlagsBitwise() {
/* 203 */     return this.friendlyFlags;
/*     */   }
/*     */   
/*     */   public Formatting getColor() {
/* 207 */     return this.color;
/*     */   }
/*     */   
/*     */   public AbstractTeam.VisibilityRule getNameTagVisibilityRule() {
/* 211 */     return this.nameTagVisibilityRule;
/*     */   }
/*     */   
/*     */   public AbstractTeam.CollisionRule getCollisionRule() {
/* 215 */     return this.collisionRule;
/*     */   }
/*     */   
/*     */   public Text getPrefix() {
/* 219 */     return this.prefix;
/*     */   }
/*     */   
/*     */   public Text getSuffix() {
/* 223 */     return this.suffix;
/*     */   }
/*     */   
/*     */   public void write(RegistryByteBuf buf) {
/* 227 */     TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.displayName);
/* 228 */     buf.writeByte(this.friendlyFlags);
/* 229 */     AbstractTeam.VisibilityRule.PACKET_CODEC.encode(buf, this.nameTagVisibilityRule);
/* 230 */     AbstractTeam.CollisionRule.PACKET_CODEC.encode(buf, this.collisionRule);
/* 231 */     buf.writeEnumConstant((Enum)this.color);
/* 232 */     TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.prefix);
/* 233 */     TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.suffix);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\TeamS2CPacket$SerializableTeam.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */