/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface ParsingState<S> {
/*    */   ParseResults getResults();
/*    */   
/*    */   ParseErrorList<S> getErrors();
/*    */   
/*    */   default <T> Optional<T> startParsing(ParsingRuleEntry<S, T> rule) {
/* 12 */     T object = parse(rule);
/* 13 */     if (object != null) {
/* 14 */       getErrors().setCursor(getCursor());
/*    */     }
/*    */     
/* 17 */     if (!getResults().areFramesPlacedCorrectly()) {
/* 18 */       throw new IllegalStateException("Malformed scope: " + String.valueOf(getResults()));
/*    */     }
/* 20 */     return Optional.ofNullable(object);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   <T> T parse(ParsingRuleEntry<S, T> paramParsingRuleEntry);
/*    */   
/*    */   S getReader();
/*    */   
/*    */   int getCursor();
/*    */   
/*    */   void setCursor(int paramInt);
/*    */   
/*    */   Cut pushCutter();
/*    */   
/*    */   void popCutter();
/*    */   
/*    */   ParsingState<S> getErrorSuppressingState();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParsingState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */