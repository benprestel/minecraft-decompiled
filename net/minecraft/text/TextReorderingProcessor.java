/*    */ package net.minecraft.text;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.google.common.collect.Lists;
/*    */ import it.unimi.dsi.fastutil.ints.Int2IntFunction;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.UnaryOperator;
/*    */ 
/*    */ public class TextReorderingProcessor {
/*    */   private final String string;
/*    */   private final List<Style> styles;
/*    */   private final Int2IntFunction reverser;
/*    */   
/*    */   private TextReorderingProcessor(String string, List<Style> styles, Int2IntFunction reverser) {
/* 16 */     this.string = string;
/* 17 */     this.styles = (List<Style>)ImmutableList.copyOf(styles);
/* 18 */     this.reverser = reverser;
/*    */   }
/*    */   
/*    */   public String getString() {
/* 22 */     return this.string;
/*    */   }
/*    */   
/*    */   public List<OrderedText> process(int start, int length, boolean reverse) {
/* 26 */     if (length == 0) {
/* 27 */       return (List<OrderedText>)ImmutableList.of();
/*    */     }
/* 29 */     List<OrderedText> list = Lists.newArrayList();
/* 30 */     Style style = this.styles.get(start);
/* 31 */     int i = start;
/*    */     
/* 33 */     for (int j = 1; j < length; j++) {
/* 34 */       int k = start + j;
/* 35 */       Style style2 = this.styles.get(k);
/* 36 */       if (!style2.equals(style)) {
/* 37 */         String string = this.string.substring(i, k);
/* 38 */         list.add(reverse ? OrderedText.styledBackwardsVisitedString(string, style, this.reverser) : OrderedText.styledForwardsVisitedString(string, style));
/* 39 */         style = style2;
/* 40 */         i = k;
/*    */       } 
/*    */     } 
/*    */     
/* 44 */     if (i < start + length) {
/* 45 */       String string2 = this.string.substring(i, start + length);
/* 46 */       list.add(reverse ? OrderedText.styledBackwardsVisitedString(string2, style, this.reverser) : OrderedText.styledForwardsVisitedString(string2, style));
/*    */     } 
/*    */     
/* 49 */     return reverse ? Lists.reverse(list) : list;
/*    */   }
/*    */ 
/*    */   
/*    */   public static TextReorderingProcessor create(StringVisitable visitable) {
/* 54 */     return create(visitable, codePoint -> codePoint, string -> string);
/*    */   }
/*    */   
/*    */   public static TextReorderingProcessor create(StringVisitable visitable, Int2IntFunction reverser, UnaryOperator<String> shaper) {
/* 58 */     StringBuilder stringBuilder = new StringBuilder();
/* 59 */     List<Style> list = Lists.newArrayList();
/* 60 */     visitable.visit((style, text) -> { TextVisitFactory.visitFormatted(text, style, ()); return Optional.empty(); }Style.EMPTY);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 73 */     return new TextReorderingProcessor(shaper.apply(stringBuilder.toString()), list, reverser);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TextReorderingProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */