/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Language;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class MutableText
/*     */   implements Text
/*     */ {
/*     */   private final TextContent content;
/*     */   private final List<Text> siblings;
/*     */   private Style style;
/*     */   private OrderedText ordered;
/*     */   @Nullable
/*     */   private Language language;
/*     */   
/*     */   MutableText(TextContent content, List<Text> siblings, Style style) {
/*  23 */     this.ordered = OrderedText.EMPTY; this.content = content;
/*  24 */     this.siblings = siblings;
/*  25 */     this.style = style;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MutableText of(TextContent content) {
/*  33 */     return new MutableText(content, Lists.newArrayList(), Style.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   public TextContent getContent() {
/*  38 */     return this.content;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Text> getSiblings() {
/*  43 */     return this.siblings;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MutableText setStyle(Style style) {
/*  50 */     this.style = style;
/*  51 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Style getStyle() {
/*  56 */     return this.style;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MutableText append(String text) {
/*  63 */     return text.isEmpty() ? this : append(Text.literal(text));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MutableText append(Text text) {
/*  72 */     this.siblings.add(text);
/*  73 */     return this;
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
/*     */   public MutableText styled(UnaryOperator<Style> styleUpdater) {
/*  85 */     setStyle(styleUpdater.apply(getStyle()));
/*  86 */     return this;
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
/*     */   public MutableText fillStyle(Style styleOverride) {
/*  98 */     setStyle(styleOverride.withParent(getStyle()));
/*  99 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MutableText formatted(Formatting... formattings) {
/* 108 */     setStyle(getStyle().withFormatting(formattings));
/* 109 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MutableText formatted(Formatting formatting) {
/* 118 */     setStyle(getStyle().withFormatting(formatting));
/* 119 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MutableText withColor(int color) {
/* 126 */     setStyle(getStyle().withColor(color));
/* 127 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public OrderedText asOrderedText() {
/* 132 */     Language language = Language.getInstance();
/* 133 */     if (this.language != language) {
/* 134 */       this.ordered = language.reorder(this);
/* 135 */       this.language = language;
/*     */     } 
/*     */     
/* 138 */     return this.ordered;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 142 */     if (this == o) {
/* 143 */       return true;
/*     */     }
/* 145 */     if (o instanceof MutableText) { MutableText mutableText = (MutableText)o;
/*     */       
/* 147 */       return (this.content.equals(mutableText.content) && this.style.equals(mutableText.style) && this.siblings.equals(mutableText.siblings)); }
/*     */     
/*     */     return false;
/*     */   }
/*     */   public int hashCode() {
/* 152 */     return Objects.hash(new Object[] { this.content, this.style, this.siblings });
/*     */   }
/*     */   
/*     */   public String toString() {
/* 156 */     StringBuilder stringBuilder = new StringBuilder(this.content.toString());
/* 157 */     boolean bl = !this.style.isEmpty();
/* 158 */     boolean bl2 = !this.siblings.isEmpty();
/* 159 */     if (bl || bl2) {
/* 160 */       stringBuilder.append('[');
/* 161 */       if (bl) {
/* 162 */         stringBuilder.append("style=");
/* 163 */         stringBuilder.append(this.style);
/*     */       } 
/*     */       
/* 166 */       if (bl && bl2) {
/* 167 */         stringBuilder.append(", ");
/*     */       }
/*     */       
/* 170 */       if (bl2) {
/* 171 */         stringBuilder.append("siblings=");
/* 172 */         stringBuilder.append(this.siblings);
/*     */       } 
/*     */       
/* 175 */       stringBuilder.append(']');
/*     */     } 
/*     */     
/* 178 */     return stringBuilder.toString();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\MutableText.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */