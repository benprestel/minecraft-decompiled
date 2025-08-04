/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.text.ClickEvent;
/*     */ import net.minecraft.text.OrderedText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SignText {
/*     */   private static final Codec<Text[]> MESSAGES_CODEC;
/*     */   public static final Codec<SignText> CODEC;
/*     */   
/*     */   static {
/*  28 */     MESSAGES_CODEC = TextCodecs.CODEC.listOf().comapFlatMap(messages -> Util.decodeFixedLengthList(messages, 4).map(()), messages -> List.of(messages[0], messages[1], messages[2], messages[3])); CODEC = RecordCodecBuilder.create(instance -> instance.group((App)MESSAGES_CODEC.fieldOf("messages").forGetter(()), (App)MESSAGES_CODEC.lenientOptionalFieldOf("filtered_messages").forGetter(SignText::getFilteredMessages), (App)DyeColor.CODEC.fieldOf("color").orElse(DyeColor.BLACK).forGetter(()), (App)Codec.BOOL.fieldOf("has_glowing_text").orElse(Boolean.valueOf(false)).forGetter(())).apply((Applicative)instance, SignText::create));
/*     */   }
/*     */ 
/*     */   
/*     */   public static final int field_43299 = 4;
/*     */   
/*     */   private final Text[] messages;
/*     */   
/*     */   private final Text[] filteredMessages;
/*     */   
/*     */   private final DyeColor color;
/*     */   
/*     */   private final boolean glowing;
/*     */   @Nullable
/*     */   private OrderedText[] orderedMessages;
/*     */   private boolean filtered;
/*     */   
/*     */   public SignText() {
/*  46 */     this(getDefaultText(), getDefaultText(), DyeColor.BLACK, false);
/*     */   }
/*     */   
/*     */   public SignText(Text[] messages, Text[] filteredMessages, DyeColor color, boolean glowing) {
/*  50 */     this.messages = messages;
/*  51 */     this.filteredMessages = filteredMessages;
/*  52 */     this.color = color;
/*  53 */     this.glowing = glowing;
/*     */   }
/*     */   
/*     */   private static Text[] getDefaultText() {
/*  57 */     return new Text[] { ScreenTexts.EMPTY, ScreenTexts.EMPTY, ScreenTexts.EMPTY, ScreenTexts.EMPTY };
/*     */   }
/*     */   
/*     */   private static SignText create(Text[] messages, Optional<Text[]> filteredMessages, DyeColor color, boolean glowing) {
/*  61 */     return new SignText(messages, filteredMessages.orElse(Arrays.<Text>copyOf(messages, messages.length)), color, glowing);
/*     */   }
/*     */   
/*     */   public boolean isGlowing() {
/*  65 */     return this.glowing;
/*     */   }
/*     */   
/*     */   public SignText withGlowing(boolean glowing) {
/*  69 */     return (glowing == this.glowing) ? this : new SignText(this.messages, this.filteredMessages, this.color, glowing);
/*     */   }
/*     */   
/*     */   public DyeColor getColor() {
/*  73 */     return this.color;
/*     */   }
/*     */   
/*     */   public SignText withColor(DyeColor color) {
/*  77 */     return (color == getColor()) ? this : new SignText(this.messages, this.filteredMessages, color, this.glowing);
/*     */   }
/*     */   
/*     */   public Text getMessage(int line, boolean filtered) {
/*  81 */     return getMessages(filtered)[line];
/*     */   }
/*     */   
/*     */   public SignText withMessage(int line, Text message) {
/*  85 */     return withMessage(line, message, message);
/*     */   }
/*     */   
/*     */   public SignText withMessage(int line, Text message, Text filteredMessage) {
/*  89 */     Text[] texts = Arrays.<Text>copyOf(this.messages, this.messages.length);
/*  90 */     Text[] texts2 = Arrays.<Text>copyOf(this.filteredMessages, this.filteredMessages.length);
/*  91 */     texts[line] = message;
/*  92 */     texts2[line] = filteredMessage;
/*  93 */     return new SignText(texts, texts2, this.color, this.glowing);
/*     */   }
/*     */   
/*     */   public boolean hasText(PlayerEntity player) {
/*  97 */     return Arrays.<Text>stream(getMessages(player.shouldFilterText())).anyMatch(text -> !text.getString().isEmpty());
/*     */   }
/*     */   
/*     */   public Text[] getMessages(boolean filtered) {
/* 101 */     return filtered ? this.filteredMessages : this.messages;
/*     */   }
/*     */   
/*     */   public OrderedText[] getOrderedMessages(boolean filtered, Function<Text, OrderedText> messageOrderer) {
/* 105 */     if (this.orderedMessages == null || this.filtered != filtered) {
/* 106 */       this.filtered = filtered;
/* 107 */       this.orderedMessages = new OrderedText[4];
/*     */       
/* 109 */       for (int i = 0; i < 4; i++) {
/* 110 */         this.orderedMessages[i] = messageOrderer.apply(getMessage(i, filtered));
/*     */       }
/*     */     } 
/*     */     
/* 114 */     return this.orderedMessages;
/*     */   }
/*     */   
/*     */   private Optional<Text[]> getFilteredMessages() {
/* 118 */     for (int i = 0; i < 4; i++) {
/* 119 */       if (!this.filteredMessages[i].equals(this.messages[i])) {
/* 120 */         return (Optional)Optional.of(this.filteredMessages);
/*     */       }
/*     */     } 
/*     */     
/* 124 */     return (Optional)Optional.empty();
/*     */   }
/*     */   
/*     */   public boolean hasRunCommandClickEvent(PlayerEntity player) {
/* 128 */     for (Text text : getMessages(player.shouldFilterText())) {
/* 129 */       Style style = text.getStyle();
/* 130 */       ClickEvent clickEvent = style.getClickEvent();
/* 131 */       if (clickEvent != null && clickEvent.getAction() == ClickEvent.Action.RUN_COMMAND) {
/* 132 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 136 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SignText.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */