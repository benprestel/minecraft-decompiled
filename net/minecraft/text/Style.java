/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class Style
/*     */ {
/*     */   public static final Style EMPTY = new Style(null, null, null, null, null, null, null, null, null, null, null);
/*     */   public static final Identifier DEFAULT_FONT_ID = Identifier.ofVanilla("default");
/*     */   @Nullable
/*     */   final TextColor color;
/*     */   @Nullable
/*     */   final Integer shadowColor;
/*     */   @Nullable
/*     */   final Boolean bold;
/*     */   @Nullable
/*     */   final Boolean italic;
/*     */   @Nullable
/*     */   final Boolean underlined;
/*     */   @Nullable
/*     */   final Boolean strikethrough;
/*     */   @Nullable
/*     */   final Boolean obfuscated;
/*     */   @Nullable
/*     */   final ClickEvent clickEvent;
/*     */   @Nullable
/*     */   final HoverEvent hoverEvent;
/*     */   @Nullable
/*     */   final String insertion;
/*     */   @Nullable
/*     */   final Identifier font;
/*     */   
/*     */   private static Style of(Optional<TextColor> color, Optional<Integer> shadowColor, Optional<Boolean> bold, Optional<Boolean> italic, Optional<Boolean> underlined, Optional<Boolean> strikethrough, Optional<Boolean> obfuscated, Optional<ClickEvent> clickEvent, Optional<HoverEvent> hoverEvent, Optional<String> insertion, Optional<Identifier> font) {
/*  69 */     Style style = new Style(color.orElse(null), shadowColor.orElse(null), bold.orElse(null), italic.orElse(null), underlined.orElse(null), strikethrough.orElse(null), obfuscated.orElse(null), clickEvent.orElse(null), hoverEvent.orElse(null), insertion.orElse(null), font.orElse(null));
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
/*  81 */     return style.equals(EMPTY) ? EMPTY : style;
/*     */   }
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
/*     */   private Style(@Nullable TextColor color, @Nullable Integer shadowColor, @Nullable Boolean bold, @Nullable Boolean italic, @Nullable Boolean underlined, @Nullable Boolean strikethrough, @Nullable Boolean obfuscated, @Nullable ClickEvent clickEvent, @Nullable HoverEvent hoverEvent, @Nullable String insertion, @Nullable Identifier font) {
/*  97 */     this.color = color;
/*  98 */     this.shadowColor = shadowColor;
/*  99 */     this.bold = bold;
/* 100 */     this.italic = italic;
/* 101 */     this.underlined = underlined;
/* 102 */     this.strikethrough = strikethrough;
/* 103 */     this.obfuscated = obfuscated;
/* 104 */     this.clickEvent = clickEvent;
/* 105 */     this.hoverEvent = hoverEvent;
/* 106 */     this.insertion = insertion;
/* 107 */     this.font = font;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public TextColor getColor() {
/* 115 */     return this.color;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Integer getShadowColor() {
/* 120 */     return this.shadowColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBold() {
/* 129 */     return (this.bold == Boolean.TRUE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isItalic() {
/* 138 */     return (this.italic == Boolean.TRUE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStrikethrough() {
/* 147 */     return (this.strikethrough == Boolean.TRUE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isUnderlined() {
/* 156 */     return (this.underlined == Boolean.TRUE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isObfuscated() {
/* 165 */     return (this.obfuscated == Boolean.TRUE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 174 */     return (this == EMPTY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ClickEvent getClickEvent() {
/* 182 */     return this.clickEvent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public HoverEvent getHoverEvent() {
/* 190 */     return this.hoverEvent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public String getInsertion() {
/* 201 */     return this.insertion;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Identifier getFont() {
/* 208 */     return (this.font != null) ? this.font : DEFAULT_FONT_ID;
/*     */   }
/*     */   
/*     */   private static <T> Style with(Style newStyle, @Nullable T oldAttribute, @Nullable T newAttribute) {
/* 212 */     return (oldAttribute != null && newAttribute == null && newStyle.equals(EMPTY)) ? EMPTY : newStyle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Style withColor(@Nullable TextColor color) {
/* 222 */     if (Objects.equals(this.color, color)) {
/* 223 */       return this;
/*     */     }
/*     */     
/* 226 */     return with(new Style(color, this.shadowColor, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.font), this.color, color);
/*     */   }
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
/*     */   public Style withColor(@Nullable Formatting color) {
/* 250 */     return withColor((color != null) ? TextColor.fromFormatting(color) : null);
/*     */   }
/*     */   
/*     */   public Style withColor(int rgbColor) {
/* 254 */     return withColor(TextColor.fromRgb(rgbColor));
/*     */   }
/*     */   
/*     */   public Style withShadowColor(int shadowColor) {
/* 258 */     return with(new Style(this.color, 
/*     */ 
/*     */           
/* 261 */           Integer.valueOf(shadowColor), this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.font), this.shadowColor, 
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
/* 273 */         Integer.valueOf(shadowColor));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Style withBold(@Nullable Boolean bold) {
/* 282 */     if (Objects.equals(this.bold, bold)) {
/* 283 */       return this;
/*     */     }
/*     */     
/* 286 */     return with(new Style(this.color, this.shadowColor, bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.font), this.bold, bold);
/*     */   }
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
/*     */   public Style withItalic(@Nullable Boolean italic) {
/* 310 */     if (Objects.equals(this.italic, italic)) {
/* 311 */       return this;
/*     */     }
/*     */     
/* 314 */     return with(new Style(this.color, this.shadowColor, this.bold, italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.font), this.italic, italic);
/*     */   }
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
/*     */   public Style withUnderline(@Nullable Boolean underline) {
/* 336 */     if (Objects.equals(this.underlined, underline)) {
/* 337 */       return this;
/*     */     }
/*     */     
/* 340 */     return with(new Style(this.color, this.shadowColor, this.bold, this.italic, underline, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.font), this.underlined, underline);
/*     */   }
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
/*     */   public Style withStrikethrough(@Nullable Boolean strikethrough) {
/* 358 */     if (Objects.equals(this.strikethrough, strikethrough)) {
/* 359 */       return this;
/*     */     }
/*     */     
/* 362 */     return with(new Style(this.color, this.shadowColor, this.bold, this.italic, this.underlined, strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.font), this.strikethrough, strikethrough);
/*     */   }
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
/*     */   public Style withObfuscated(@Nullable Boolean obfuscated) {
/* 380 */     if (Objects.equals(this.obfuscated, obfuscated)) {
/* 381 */       return this;
/*     */     }
/*     */     
/* 384 */     return with(new Style(this.color, this.shadowColor, this.bold, this.italic, this.underlined, this.strikethrough, obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.font), this.obfuscated, obfuscated);
/*     */   }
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
/*     */   public Style withClickEvent(@Nullable ClickEvent clickEvent) {
/* 408 */     if (Objects.equals(this.clickEvent, clickEvent)) {
/* 409 */       return this;
/*     */     }
/*     */     
/* 412 */     return with(new Style(this.color, this.shadowColor, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, clickEvent, this.hoverEvent, this.insertion, this.font), this.clickEvent, clickEvent);
/*     */   }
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
/*     */   public Style withHoverEvent(@Nullable HoverEvent hoverEvent) {
/* 436 */     if (Objects.equals(this.hoverEvent, hoverEvent)) {
/* 437 */       return this;
/*     */     }
/*     */     
/* 440 */     return with(new Style(this.color, this.shadowColor, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, hoverEvent, this.insertion, this.font), this.hoverEvent, hoverEvent);
/*     */   }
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
/*     */   public Style withInsertion(@Nullable String insertion) {
/* 464 */     if (Objects.equals(this.insertion, insertion)) {
/* 465 */       return this;
/*     */     }
/*     */     
/* 468 */     return with(new Style(this.color, this.shadowColor, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, insertion, this.font), this.insertion, insertion);
/*     */   }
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
/*     */   public Style withFont(@Nullable Identifier font) {
/* 492 */     if (Objects.equals(this.font, font)) {
/* 493 */       return this;
/*     */     }
/*     */     
/* 496 */     return with(new Style(this.color, this.shadowColor, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, font), this.font, font);
/*     */   }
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
/*     */   public Style withFormatting(Formatting formatting) {
/* 520 */     TextColor textColor = this.color;
/* 521 */     Boolean boolean_ = this.bold;
/* 522 */     Boolean boolean2 = this.italic;
/* 523 */     Boolean boolean3 = this.strikethrough;
/* 524 */     Boolean boolean4 = this.underlined;
/* 525 */     Boolean boolean5 = this.obfuscated;
/* 526 */     switch (null.field_11751[formatting.ordinal()])
/*     */     { case 1:
/* 528 */         boolean5 = Boolean.valueOf(true);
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
/* 548 */         return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 2: boolean_ = Boolean.valueOf(true); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 3: boolean3 = Boolean.valueOf(true); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 4: boolean4 = Boolean.valueOf(true); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 5: boolean2 = Boolean.valueOf(true); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 6: return EMPTY; }  textColor = TextColor.fromFormatting(formatting); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);
/*     */   }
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
/*     */   public Style withExclusiveFormatting(Formatting formatting) {
/* 562 */     TextColor textColor = this.color;
/* 563 */     Boolean boolean_ = this.bold;
/* 564 */     Boolean boolean2 = this.italic;
/* 565 */     Boolean boolean3 = this.strikethrough;
/* 566 */     Boolean boolean4 = this.underlined;
/* 567 */     Boolean boolean5 = this.obfuscated;
/* 568 */     switch (null.field_11751[formatting.ordinal()])
/*     */     { case 1:
/* 570 */         boolean5 = Boolean.valueOf(true);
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
/* 595 */         return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 2: boolean_ = Boolean.valueOf(true); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 3: boolean3 = Boolean.valueOf(true); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 4: boolean4 = Boolean.valueOf(true); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 5: boolean2 = Boolean.valueOf(true); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);case 6: return EMPTY; }  boolean5 = Boolean.valueOf(false); boolean_ = Boolean.valueOf(false); boolean3 = Boolean.valueOf(false); boolean4 = Boolean.valueOf(false); boolean2 = Boolean.valueOf(false); textColor = TextColor.fromFormatting(formatting); return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Style withFormatting(Formatting... formattings) {
/* 605 */     TextColor textColor = this.color;
/* 606 */     Boolean boolean_ = this.bold;
/* 607 */     Boolean boolean2 = this.italic;
/* 608 */     Boolean boolean3 = this.strikethrough;
/* 609 */     Boolean boolean4 = this.underlined;
/* 610 */     Boolean boolean5 = this.obfuscated;
/*     */     
/* 612 */     for (Formatting formatting : formattings) {
/* 613 */       switch (null.field_11751[formatting.ordinal()]) {
/*     */         case 1:
/* 615 */           boolean5 = Boolean.valueOf(true);
/*     */           break;
/*     */         case 2:
/* 618 */           boolean_ = Boolean.valueOf(true);
/*     */           break;
/*     */         case 3:
/* 621 */           boolean3 = Boolean.valueOf(true);
/*     */           break;
/*     */         case 4:
/* 624 */           boolean4 = Boolean.valueOf(true);
/*     */           break;
/*     */         case 5:
/* 627 */           boolean2 = Boolean.valueOf(true);
/*     */           break;
/*     */         case 6:
/* 630 */           return EMPTY;
/*     */         default:
/* 632 */           textColor = TextColor.fromFormatting(formatting);
/*     */           break;
/*     */       } 
/*     */     } 
/* 636 */     return new Style(textColor, this.shadowColor, boolean_, boolean2, boolean4, boolean3, boolean5, this.clickEvent, this.hoverEvent, this.insertion, this.font);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Style withParent(Style parent) {
/* 646 */     if (this == EMPTY) {
/* 647 */       return parent;
/*     */     }
/* 649 */     if (parent == EMPTY)
/* 650 */       return this;  return new Style(
/*     */         
/* 652 */         (this.color != null) ? this.color : parent.color, 
/* 653 */         (this.shadowColor != null) ? this.shadowColor : parent.shadowColor, 
/* 654 */         (this.bold != null) ? this.bold : parent.bold, 
/* 655 */         (this.italic != null) ? this.italic : parent.italic, 
/* 656 */         (this.underlined != null) ? this.underlined : parent.underlined, 
/* 657 */         (this.strikethrough != null) ? this.strikethrough : parent.strikethrough, 
/* 658 */         (this.obfuscated != null) ? this.obfuscated : parent.obfuscated, 
/* 659 */         (this.clickEvent != null) ? this.clickEvent : parent.clickEvent, 
/* 660 */         (this.hoverEvent != null) ? this.hoverEvent : parent.hoverEvent, 
/* 661 */         (this.insertion != null) ? this.insertion : parent.insertion, 
/* 662 */         (this.font != null) ? this.font : parent.font);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 668 */     StringBuilder stringBuilder = new StringBuilder("{");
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
/* 702 */     Writer writer = new Writer(this, stringBuilder);
/* 703 */     writer.append("color", this.color);
/* 704 */     writer.append("shadowColor", this.shadowColor);
/* 705 */     writer.append("bold", this.bold);
/* 706 */     writer.append("italic", this.italic);
/* 707 */     writer.append("underlined", this.underlined);
/* 708 */     writer.append("strikethrough", this.strikethrough);
/* 709 */     writer.append("obfuscated", this.obfuscated);
/* 710 */     writer.append("clickEvent", this.clickEvent);
/* 711 */     writer.append("hoverEvent", this.hoverEvent);
/* 712 */     writer.append("insertion", this.insertion);
/* 713 */     writer.append("font", this.font);
/* 714 */     stringBuilder.append("}");
/* 715 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 719 */     if (this == o) {
/* 720 */       return true;
/*     */     }
/* 722 */     if (o instanceof Style) { Style style = (Style)o;
/*     */       
/* 724 */       return (this.bold == style.bold && 
/* 725 */         Objects.equals(getColor(), style.getColor()) && 
/* 726 */         Objects.equals(getShadowColor(), style.getShadowColor()) && this.italic == style.italic && this.obfuscated == style.obfuscated && this.strikethrough == style.strikethrough && this.underlined == style.underlined && 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 731 */         Objects.equals(this.clickEvent, style.clickEvent) && 
/* 732 */         Objects.equals(this.hoverEvent, style.hoverEvent) && 
/* 733 */         Objects.equals(this.insertion, style.insertion) && 
/* 734 */         Objects.equals(this.font, style.font)); }
/*     */     
/*     */     return false;
/*     */   } class Writer {
/*     */     private boolean shouldAppendComma; Writer(Style style, StringBuilder stringBuilder) {}
/*     */     private void appendComma() {
/*     */       if (this.shouldAppendComma)
/*     */         this.field_39010.append(','); 
/*     */       this.shouldAppendComma = true;
/*     */     }
/*     */     void append(String key, @Nullable Boolean value) {
/*     */       if (value != null) {
/*     */         appendComma();
/*     */         if (!value.booleanValue())
/*     */           this.field_39010.append('!'); 
/*     */         this.field_39010.append(key);
/*     */       } 
/*     */     }
/*     */     void append(String key, @Nullable Object value) {
/*     */       if (value != null) {
/*     */         appendComma();
/*     */         this.field_39010.append(key);
/*     */         this.field_39010.append('=');
/*     */         this.field_39010.append(value);
/*     */       } 
/*     */     } }
/* 760 */   public static class Codecs { public static final MapCodec<Style> MAP_CODEC; public static final Codec<Style> CODEC = MAP_CODEC.codec(); public static final PacketCodec<RegistryByteBuf, Style> PACKET_CODEC = PacketCodecs.unlimitedRegistryCodec(CODEC); static { MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextColor.CODEC.optionalFieldOf("color").forGetter(()), (App)net.minecraft.util.dynamic.Codecs.ARGB.optionalFieldOf("shadow_color").forGetter(()), (App)Codec.BOOL.optionalFieldOf("bold").forGetter(()), (App)Codec.BOOL.optionalFieldOf("italic").forGetter(()), (App)Codec.BOOL.optionalFieldOf("underlined").forGetter(()), (App)Codec.BOOL.optionalFieldOf("strikethrough").forGetter(()), (App)Codec.BOOL.optionalFieldOf("obfuscated").forGetter(()), (App)ClickEvent.CODEC.optionalFieldOf("click_event").forGetter(()), (App)HoverEvent.CODEC.optionalFieldOf("hover_event").forGetter(()), (App)Codec.STRING.optionalFieldOf("insertion").forGetter(()), (App)Identifier.CODEC.optionalFieldOf("font").forGetter(())).apply((Applicative)instance, Style::of)); }
/*     */      }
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
/*     */   public int hashCode() {
/* 773 */     return Objects.hash(new Object[] { this.color, this.shadowColor, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\Style.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */