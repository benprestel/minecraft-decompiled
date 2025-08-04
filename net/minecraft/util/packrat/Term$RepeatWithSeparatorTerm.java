/*     */ package net.minecraft.util.packrat;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class RepeatWithSeparatorTerm<S, T>
/*     */   extends Record
/*     */   implements Term<S>
/*     */ {
/*     */   private final ParsingRuleEntry<S, T> element;
/*     */   private final Symbol<List<T>> listName;
/*     */   private final Term<S> separator;
/*     */   private final int minRepetitions;
/*     */   private final boolean allowTrailingSeparator;
/*     */   
/*     */   public RepeatWithSeparatorTerm(ParsingRuleEntry<S, T> parsingRuleEntry, Symbol<List<T>> symbol, Term<S> term, int i, boolean bl) {
/*     */     this.element = parsingRuleEntry;
/*     */     this.listName = symbol;
/*     */     this.separator = term;
/*     */     this.minRepetitions = i;
/*     */     this.allowTrailingSeparator = bl;
/*     */   }
/*     */   
/*     */   public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) {
/* 165 */     int i = state.getCursor();
/* 166 */     List<T> list = new ArrayList<>(this.minRepetitions);
/* 167 */     boolean bl = true;
/*     */     
/*     */     while (true) {
/* 170 */       int j = state.getCursor();
/* 171 */       if (!bl && !this.separator.matches(state, results, cut)) {
/* 172 */         state.setCursor(j);
/*     */         
/*     */         break;
/*     */       } 
/* 176 */       int k = state.getCursor();
/* 177 */       T object = state.parse(this.element);
/* 178 */       if (object != null)
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 192 */         list.add(object); } else { if (bl) { state.setCursor(k); break; }  if (this.allowTrailingSeparator) { state.setCursor(k); break; }  state.setCursor(i); return false; }
/* 193 */        bl = false;
/*     */     } 
/*     */     
/* 196 */     if (list.size() < this.minRepetitions) {
/* 197 */       state.setCursor(i);
/* 198 */       return false;
/*     */     } 
/* 200 */     results.put(this.listName, list);
/* 201 */     return true;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm<TS;TT;>;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm<TS;TT;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm<TS;TT;>;
/*     */   }
/*     */   
/*     */   public ParsingRuleEntry<S, T> element() {
/*     */     return this.element;
/*     */   }
/*     */   
/*     */   public Symbol<List<T>> listName() {
/*     */     return this.listName;
/*     */   }
/*     */   
/*     */   public Term<S> separator() {
/*     */     return this.separator;
/*     */   }
/*     */   
/*     */   public int minRepetitions() {
/*     */     return this.minRepetitions;
/*     */   }
/*     */   
/*     */   public boolean allowTrailingSeparator() {
/*     */     return this.allowTrailingSeparator;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Term$RepeatWithSeparatorTerm.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */