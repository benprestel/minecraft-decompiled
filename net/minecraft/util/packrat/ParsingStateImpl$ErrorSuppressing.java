/*     */ package net.minecraft.util.packrat;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ErrorSuppressing
/*     */   implements ParsingState<S>
/*     */ {
/*     */   private final ParseErrorList<S> errors = new ParseErrorList.Noop<>();
/*     */   
/*     */   ErrorSuppressing(ParsingStateImpl parsingStateImpl) {}
/*     */   
/*     */   public ParseErrorList<S> getErrors() {
/* 134 */     return this.errors;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParseResults getResults() {
/* 139 */     return this.field_57520.getResults();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T parse(ParsingRuleEntry<S, T> rule) {
/* 145 */     return this.field_57520.parse(rule);
/*     */   }
/*     */ 
/*     */   
/*     */   public S getReader() {
/* 150 */     return this.field_57520.getReader();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCursor() {
/* 155 */     return this.field_57520.getCursor();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCursor(int cursor) {
/* 160 */     this.field_57520.setCursor(cursor);
/*     */   }
/*     */ 
/*     */   
/*     */   public Cut pushCutter() {
/* 165 */     return this.field_57520.pushCutter();
/*     */   }
/*     */ 
/*     */   
/*     */   public void popCutter() {
/* 170 */     this.field_57520.popCutter();
/*     */   }
/*     */ 
/*     */   
/*     */   public ParsingState<S> getErrorSuppressingState() {
/* 175 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParsingStateImpl$ErrorSuppressing.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */