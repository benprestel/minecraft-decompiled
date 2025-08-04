/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.boss.BossBar;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ 
/*     */ public class BossBarS2CPacket implements Packet<ClientPlayPacketListener> {
/*     */   public static final PacketCodec<RegistryByteBuf, BossBarS2CPacket> CODEC = Packet.createCodec(BossBarS2CPacket::write, BossBarS2CPacket::new);
/*     */   private static final int DARKEN_SKY_MASK = 1;
/*     */   private static final int DRAGON_MUSIC_MASK = 2;
/*     */   private static final int THICKEN_FOG_MASK = 4;
/*     */   private final UUID uuid;
/*     */   private final Action action;
/*     */   
/*     */   static final Action REMOVE_ACTION = new Action() {
/*     */       public BossBarS2CPacket.Type getType() {
/*  25 */         return BossBarS2CPacket.Type.REMOVE;
/*     */       }
/*     */ 
/*     */       
/*     */       public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) {
/*  30 */         consumer.remove(uuid);
/*     */       }
/*     */ 
/*     */       
/*     */       public void toPacket(RegistryByteBuf buf) {}
/*     */     };
/*     */ 
/*     */   
/*     */   private BossBarS2CPacket(UUID uuid, Action action) {
/*  39 */     this.uuid = uuid;
/*  40 */     this.action = action;
/*     */   }
/*     */   
/*     */   private BossBarS2CPacket(RegistryByteBuf buf) {
/*  44 */     this.uuid = buf.readUuid();
/*  45 */     Type type = (Type)buf.readEnumConstant(Type.class);
/*  46 */     this.action = (Action)type.parser.decode(buf);
/*     */   }
/*     */   
/*     */   public static BossBarS2CPacket add(BossBar bar) {
/*  50 */     return new BossBarS2CPacket(bar.getUuid(), new AddAction(bar));
/*     */   }
/*     */   
/*     */   public static BossBarS2CPacket remove(UUID uuid) {
/*  54 */     return new BossBarS2CPacket(uuid, REMOVE_ACTION);
/*     */   }
/*     */   
/*     */   public static BossBarS2CPacket updateProgress(BossBar bar) {
/*  58 */     return new BossBarS2CPacket(bar.getUuid(), new UpdateProgressAction(bar.getPercent()));
/*     */   }
/*     */   
/*     */   public static BossBarS2CPacket updateName(BossBar bar) {
/*  62 */     return new BossBarS2CPacket(bar.getUuid(), new UpdateNameAction(bar.getName()));
/*     */   }
/*     */   
/*     */   public static BossBarS2CPacket updateStyle(BossBar bar) {
/*  66 */     return new BossBarS2CPacket(bar.getUuid(), new UpdateStyleAction(bar.getColor(), bar.getStyle()));
/*     */   }
/*     */   
/*     */   public static BossBarS2CPacket updateProperties(BossBar bar) {
/*  70 */     return new BossBarS2CPacket(bar.getUuid(), new UpdatePropertiesAction(bar.shouldDarkenSky(), bar.hasDragonMusic(), bar.shouldThickenFog()));
/*     */   }
/*     */   
/*     */   private void write(RegistryByteBuf buf) {
/*  74 */     buf.writeUuid(this.uuid);
/*  75 */     buf.writeEnumConstant(this.action.getType());
/*  76 */     this.action.toPacket(buf);
/*     */   }
/*     */   
/*     */   static int maskProperties(boolean darkenSky, boolean dragonMusic, boolean thickenFog) {
/*  80 */     int i = 0;
/*  81 */     if (darkenSky) {
/*  82 */       i |= 0x1;
/*     */     }
/*     */     
/*  85 */     if (dragonMusic) {
/*  86 */       i |= 0x2;
/*     */     }
/*     */     
/*  89 */     if (thickenFog) {
/*  90 */       i |= 0x4;
/*     */     }
/*     */     
/*  93 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<BossBarS2CPacket> getPacketType() {
/*  98 */     return PlayPackets.BOSS_EVENT;
/*     */   }
/*     */   
/*     */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 102 */     clientPlayPacketListener.onBossBar(this);
/*     */   }
/*     */   
/*     */   public void accept(Consumer consumer) {
/* 106 */     this.action.accept(this.uuid, consumer);
/*     */   }
/*     */ 
/*     */   
/*     */   private static class AddAction
/*     */     implements Action
/*     */   {
/*     */     private final Text name;
/*     */     
/*     */     private final float percent;
/*     */     
/*     */     private final BossBar.Color color;
/*     */     
/*     */     private final BossBar.Style style;
/*     */     
/*     */     private final boolean darkenSky;
/*     */     
/*     */     private final boolean dragonMusic;
/*     */     private final boolean thickenFog;
/*     */     
/*     */     AddAction(BossBar bar) {
/* 127 */       this.name = bar.getName();
/* 128 */       this.percent = bar.getPercent();
/* 129 */       this.color = bar.getColor();
/* 130 */       this.style = bar.getStyle();
/* 131 */       this.darkenSky = bar.shouldDarkenSky();
/* 132 */       this.dragonMusic = bar.hasDragonMusic();
/* 133 */       this.thickenFog = bar.shouldThickenFog();
/*     */     }
/*     */     
/*     */     private AddAction(RegistryByteBuf buf) {
/* 137 */       this.name = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 138 */       this.percent = buf.readFloat();
/* 139 */       this.color = (BossBar.Color)buf.readEnumConstant(BossBar.Color.class);
/* 140 */       this.style = (BossBar.Style)buf.readEnumConstant(BossBar.Style.class);
/* 141 */       int i = buf.readUnsignedByte();
/* 142 */       this.darkenSky = ((i & 0x1) > 0);
/* 143 */       this.dragonMusic = ((i & 0x2) > 0);
/* 144 */       this.thickenFog = ((i & 0x4) > 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public BossBarS2CPacket.Type getType() {
/* 149 */       return BossBarS2CPacket.Type.ADD;
/*     */     }
/*     */ 
/*     */     
/*     */     public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) {
/* 154 */       consumer.add(uuid, this.name, this.percent, this.color, this.style, this.darkenSky, this.dragonMusic, this.thickenFog);
/*     */     }
/*     */ 
/*     */     
/*     */     public void toPacket(RegistryByteBuf buf) {
/* 159 */       TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.name);
/* 160 */       buf.writeFloat(this.percent);
/* 161 */       buf.writeEnumConstant((Enum)this.color);
/* 162 */       buf.writeEnumConstant((Enum)this.style);
/* 163 */       buf.writeByte(BossBarS2CPacket.maskProperties(this.darkenSky, this.dragonMusic, this.thickenFog));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static interface Consumer
/*     */   {
/*     */     default void add(UUID uuid, Text name, float percent, BossBar.Color color, BossBar.Style style, boolean darkenSky, boolean dragonMusic, boolean thickenFog) {}
/*     */ 
/*     */     
/*     */     default void remove(UUID uuid) {}
/*     */ 
/*     */     
/*     */     default void updateProgress(UUID uuid, float percent) {}
/*     */ 
/*     */     
/*     */     default void updateName(UUID uuid, Text name) {}
/*     */ 
/*     */     
/*     */     default void updateStyle(UUID id, BossBar.Color color, BossBar.Style style) {}
/*     */     
/*     */     default void updateProperties(UUID uuid, boolean darkenSky, boolean dragonMusic, boolean thickenFog) {}
/*     */   }
/*     */   
/*     */   private enum Type
/*     */   {
/* 189 */     ADD((String)AddAction::new), REMOVE((String)(buf -> BossBarS2CPacket.REMOVE_ACTION)), UPDATE_PROGRESS((String)UpdateProgressAction::new), UPDATE_NAME((String)UpdateNameAction::new), UPDATE_STYLE((String)UpdateStyleAction::new), UPDATE_PROPERTIES((String)UpdatePropertiesAction::new);
/*     */ 
/*     */ 
/*     */     
/*     */     final PacketDecoder<RegistryByteBuf, BossBarS2CPacket.Action> parser;
/*     */ 
/*     */ 
/*     */     
/*     */     Type(PacketDecoder<RegistryByteBuf, BossBarS2CPacket.Action> parser) {
/* 198 */       this.parser = parser;
/*     */     } }
/*     */   
/*     */   private static final class UpdateNameAction extends Record implements Action { private final Text name;
/*     */     
/*     */     private UpdateNameAction(RegistryByteBuf buf) {
/* 204 */       this((Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf));
/*     */     } UpdateNameAction(Text name) {
/*     */       this.name = name;
/*     */     }
/*     */     public BossBarS2CPacket.Type getType() {
/* 209 */       return BossBarS2CPacket.Type.UPDATE_NAME;
/*     */     }
/*     */ 
/*     */     
/*     */     public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) {
/* 214 */       consumer.updateName(uuid, this.name); } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateNameAction;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateNameAction;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateNameAction;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateNameAction;
/*     */     } public void toPacket(RegistryByteBuf buf) {
/* 219 */       TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.name);
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateNameAction;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateNameAction;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public Text name() {
/*     */       return this.name;
/*     */     } } private static final class UpdateProgressAction extends Record implements Action { private final float progress; private UpdateProgressAction(RegistryByteBuf buf) {
/* 225 */       this(buf.readFloat());
/*     */     } UpdateProgressAction(float percent) {
/*     */       this.progress = percent;
/*     */     }
/*     */     public BossBarS2CPacket.Type getType() {
/* 230 */       return BossBarS2CPacket.Type.UPDATE_PROGRESS;
/*     */     }
/*     */ 
/*     */     
/*     */     public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) {
/* 235 */       consumer.updateProgress(uuid, this.progress);
/*     */     }
/*     */ 
/*     */     
/*     */     public void toPacket(RegistryByteBuf buf) {
/* 240 */       buf.writeFloat(this.progress);
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateProgressAction;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateProgressAction;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateProgressAction;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateProgressAction;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateProgressAction;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/BossBarS2CPacket$UpdateProgressAction;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public float progress() {
/*     */       return this.progress;
/*     */     } } private static class UpdatePropertiesAction implements Action { private final boolean darkenSky; private final boolean dragonMusic; private final boolean thickenFog; UpdatePropertiesAction(boolean darkenSky, boolean dragonMusic, boolean thickenFog) {
/* 250 */       this.darkenSky = darkenSky;
/* 251 */       this.dragonMusic = dragonMusic;
/* 252 */       this.thickenFog = thickenFog;
/*     */     }
/*     */     
/*     */     private UpdatePropertiesAction(RegistryByteBuf buf) {
/* 256 */       int i = buf.readUnsignedByte();
/* 257 */       this.darkenSky = ((i & 0x1) > 0);
/* 258 */       this.dragonMusic = ((i & 0x2) > 0);
/* 259 */       this.thickenFog = ((i & 0x4) > 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public BossBarS2CPacket.Type getType() {
/* 264 */       return BossBarS2CPacket.Type.UPDATE_PROPERTIES;
/*     */     }
/*     */ 
/*     */     
/*     */     public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) {
/* 269 */       consumer.updateProperties(uuid, this.darkenSky, this.dragonMusic, this.thickenFog);
/*     */     }
/*     */ 
/*     */     
/*     */     public void toPacket(RegistryByteBuf buf) {
/* 274 */       buf.writeByte(BossBarS2CPacket.maskProperties(this.darkenSky, this.dragonMusic, this.thickenFog));
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class UpdateStyleAction implements Action {
/*     */     private final BossBar.Color color;
/*     */     private final BossBar.Style style;
/*     */     
/*     */     UpdateStyleAction(BossBar.Color color, BossBar.Style style) {
/* 283 */       this.color = color;
/* 284 */       this.style = style;
/*     */     }
/*     */     
/*     */     private UpdateStyleAction(RegistryByteBuf buf) {
/* 288 */       this.color = (BossBar.Color)buf.readEnumConstant(BossBar.Color.class);
/* 289 */       this.style = (BossBar.Style)buf.readEnumConstant(BossBar.Style.class);
/*     */     }
/*     */ 
/*     */     
/*     */     public BossBarS2CPacket.Type getType() {
/* 294 */       return BossBarS2CPacket.Type.UPDATE_STYLE;
/*     */     }
/*     */ 
/*     */     
/*     */     public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) {
/* 299 */       consumer.updateStyle(uuid, this.color, this.style);
/*     */     }
/*     */ 
/*     */     
/*     */     public void toPacket(RegistryByteBuf buf) {
/* 304 */       buf.writeEnumConstant((Enum)this.color);
/* 305 */       buf.writeEnumConstant((Enum)this.style);
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface Action {
/*     */     BossBarS2CPacket.Type getType();
/*     */     
/*     */     void accept(UUID param1UUID, BossBarS2CPacket.Consumer param1Consumer);
/*     */     
/*     */     void toPacket(RegistryByteBuf param1RegistryByteBuf);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BossBarS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */