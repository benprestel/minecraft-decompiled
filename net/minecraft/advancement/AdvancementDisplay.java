/*     */ package net.minecraft.advancement;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function8;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.AssetInfo;
/*     */ 
/*     */ public class AdvancementDisplay {
/*  15 */   public static final PacketCodec<RegistryByteBuf, AdvancementDisplay> PACKET_CODEC = PacketCodec.of(AdvancementDisplay::toPacket, AdvancementDisplay::fromPacket); public static final Codec<AdvancementDisplay> CODEC; private final Text title; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ItemStack.VALIDATED_CODEC.fieldOf("icon").forGetter(AdvancementDisplay::getIcon), (App)TextCodecs.CODEC.fieldOf("title").forGetter(AdvancementDisplay::getTitle), (App)TextCodecs.CODEC.fieldOf("description").forGetter(AdvancementDisplay::getDescription), (App)AssetInfo.CODEC.optionalFieldOf("background").forGetter(AdvancementDisplay::getBackground), (App)AdvancementFrame.CODEC.optionalFieldOf("frame", AdvancementFrame.TASK).forGetter(AdvancementDisplay::getFrame), (App)Codec.BOOL.optionalFieldOf("show_toast", Boolean.valueOf(true)).forGetter(AdvancementDisplay::shouldShowToast), (App)Codec.BOOL.optionalFieldOf("announce_to_chat", Boolean.valueOf(true)).forGetter(AdvancementDisplay::shouldAnnounceToChat), (App)Codec.BOOL.optionalFieldOf("hidden", Boolean.valueOf(false)).forGetter(AdvancementDisplay::isHidden)).apply((Applicative)instance, AdvancementDisplay::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Text description;
/*     */ 
/*     */ 
/*     */   
/*     */   private final ItemStack icon;
/*     */ 
/*     */   
/*     */   private final Optional<AssetInfo> background;
/*     */ 
/*     */   
/*     */   private final AdvancementFrame frame;
/*     */ 
/*     */   
/*     */   private final boolean showToast;
/*     */ 
/*     */   
/*     */   private final boolean announceToChat;
/*     */ 
/*     */   
/*     */   private final boolean hidden;
/*     */ 
/*     */   
/*     */   private float x;
/*     */ 
/*     */   
/*     */   private float y;
/*     */ 
/*     */ 
/*     */   
/*     */   public AdvancementDisplay(ItemStack icon, Text title, Text description, Optional<AssetInfo> background, AdvancementFrame frame, boolean showToast, boolean announceToChat, boolean hidden) {
/*  51 */     this.title = title;
/*  52 */     this.description = description;
/*  53 */     this.icon = icon;
/*  54 */     this.background = background;
/*  55 */     this.frame = frame;
/*  56 */     this.showToast = showToast;
/*  57 */     this.announceToChat = announceToChat;
/*  58 */     this.hidden = hidden;
/*     */   }
/*     */   
/*     */   public void setPos(float x, float y) {
/*  62 */     this.x = x;
/*  63 */     this.y = y;
/*     */   }
/*     */   
/*     */   public Text getTitle() {
/*  67 */     return this.title;
/*     */   }
/*     */   
/*     */   public Text getDescription() {
/*  71 */     return this.description;
/*     */   }
/*     */   
/*     */   public ItemStack getIcon() {
/*  75 */     return this.icon;
/*     */   }
/*     */   
/*     */   public Optional<AssetInfo> getBackground() {
/*  79 */     return this.background;
/*     */   }
/*     */   
/*     */   public AdvancementFrame getFrame() {
/*  83 */     return this.frame;
/*     */   }
/*     */   
/*     */   public float getX() {
/*  87 */     return this.x;
/*     */   }
/*     */   
/*     */   public float getY() {
/*  91 */     return this.y;
/*     */   }
/*     */   
/*     */   public boolean shouldShowToast() {
/*  95 */     return this.showToast;
/*     */   }
/*     */   
/*     */   public boolean shouldAnnounceToChat() {
/*  99 */     return this.announceToChat;
/*     */   }
/*     */   
/*     */   public boolean isHidden() {
/* 103 */     return this.hidden;
/*     */   }
/*     */   
/*     */   private void toPacket(RegistryByteBuf buf) {
/* 107 */     TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.title);
/* 108 */     TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.description);
/* 109 */     ItemStack.PACKET_CODEC.encode(buf, this.icon);
/* 110 */     buf.writeEnumConstant(this.frame);
/* 111 */     int i = 0;
/* 112 */     if (this.background.isPresent()) {
/* 113 */       i |= 0x1;
/*     */     }
/*     */     
/* 116 */     if (this.showToast) {
/* 117 */       i |= 0x2;
/*     */     }
/*     */     
/* 120 */     if (this.hidden) {
/* 121 */       i |= 0x4;
/*     */     }
/*     */     
/* 124 */     buf.writeInt(i);
/* 125 */     Objects.requireNonNull(buf); this.background.map(AssetInfo::id).ifPresent(buf::writeIdentifier);
/* 126 */     buf.writeFloat(this.x);
/* 127 */     buf.writeFloat(this.y);
/*     */   }
/*     */   
/*     */   private static AdvancementDisplay fromPacket(RegistryByteBuf buf) {
/* 131 */     Text text = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 132 */     Text text2 = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 133 */     ItemStack itemStack = (ItemStack)ItemStack.PACKET_CODEC.decode(buf);
/* 134 */     AdvancementFrame advancementFrame = (AdvancementFrame)buf.readEnumConstant(AdvancementFrame.class);
/* 135 */     int i = buf.readInt();
/* 136 */     Optional<AssetInfo> optional = ((i & 0x1) != 0) ? Optional.<AssetInfo>of(new AssetInfo(buf.readIdentifier())) : Optional.<AssetInfo>empty();
/* 137 */     boolean bl = ((i & 0x2) != 0);
/* 138 */     boolean bl2 = ((i & 0x4) != 0);
/* 139 */     AdvancementDisplay advancementDisplay = new AdvancementDisplay(itemStack, text, text2, optional, advancementFrame, bl, false, bl2);
/* 140 */     advancementDisplay.setPos(buf.readFloat(), buf.readFloat());
/* 141 */     return advancementDisplay;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */