/*    */ package net.minecraft.text;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import it.unimi.dsi.fastutil.ints.Int2IntFunction;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface OrderedText
/*    */ {
/*    */   public static final OrderedText EMPTY = visitor -> true;
/*    */   
/*    */   static OrderedText styled(int codePoint, Style style) {
/* 21 */     return visitor -> visitor.accept(0, style, i);
/*    */   }
/*    */   
/*    */   static OrderedText styledForwardsVisitedString(String string, Style style) {
/* 25 */     return string.isEmpty() ? EMPTY : (visitor -> TextVisitFactory.visitForwards(string, style, visitor));
/*    */   }
/*    */   
/*    */   static OrderedText styledForwardsVisitedString(String string, Style style, Int2IntFunction codePointMapper) {
/* 29 */     return string.isEmpty() ? EMPTY : (visitor -> TextVisitFactory.visitForwards(string, style, map(visitor, int2IntFunction)));
/*    */   }
/*    */   
/*    */   static OrderedText styledBackwardsVisitedString(String string, Style style) {
/* 33 */     return string.isEmpty() ? EMPTY : (visitor -> TextVisitFactory.visitBackwards(string, style, visitor));
/*    */   }
/*    */   
/*    */   static OrderedText styledBackwardsVisitedString(String string, Style style, Int2IntFunction codePointMapper) {
/* 37 */     return string.isEmpty() ? EMPTY : (visitor -> TextVisitFactory.visitBackwards(string, style, map(visitor, int2IntFunction)));
/*    */   }
/*    */   
/*    */   static CharacterVisitor map(CharacterVisitor visitor, Int2IntFunction codePointMapper) {
/* 41 */     return (charIndex, style, charPoint) -> characterVisitor.accept(charIndex, style, ((Integer)int2IntFunction.apply(Integer.valueOf(charPoint))).intValue());
/*    */   }
/*    */   
/*    */   static OrderedText empty() {
/* 45 */     return EMPTY;
/*    */   }
/*    */   
/*    */   static OrderedText of(OrderedText text) {
/* 49 */     return text;
/*    */   }
/*    */   
/*    */   static OrderedText concat(OrderedText first, OrderedText second) {
/* 53 */     return innerConcat(first, second);
/*    */   }
/*    */   
/*    */   static OrderedText concat(OrderedText... texts) {
/* 57 */     return innerConcat((List<OrderedText>)ImmutableList.copyOf((Object[])texts));
/*    */   }
/*    */   
/*    */   static OrderedText concat(List<OrderedText> texts) {
/* 61 */     int i = texts.size();
/* 62 */     switch (i) {
/*    */       case 0:
/* 64 */         return EMPTY;
/*    */       case 1:
/* 66 */         return texts.get(0);
/*    */       case 2:
/* 68 */         return innerConcat(texts.get(0), texts.get(1));
/*    */     } 
/* 70 */     return innerConcat((List<OrderedText>)ImmutableList.copyOf(texts));
/*    */   }
/*    */ 
/*    */   
/*    */   static OrderedText innerConcat(OrderedText text1, OrderedText text2) {
/* 75 */     return visitor -> (orderedText.accept(visitor) && orderedText2.accept(visitor));
/*    */   }
/*    */   
/*    */   static OrderedText innerConcat(List<OrderedText> texts) {
/* 79 */     return visitor -> {
/*    */         for (OrderedText orderedText : list) {
/*    */           if (!orderedText.accept(visitor))
/*    */             return false; 
/*    */         } 
/*    */         return true;
/*    */       };
/*    */   }
/*    */   
/*    */   boolean accept(CharacterVisitor paramCharacterVisitor);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\OrderedText.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */