/*     */ package net.minecraft.util.packrat;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public interface Term<S> {
/*     */   boolean matches(ParsingState<S> paramParsingState, ParseResults paramParseResults, Cut paramCut);
/*     */   
/*     */   static <S, T> Term<S> always(Symbol<T> symbol, T value) {
/*  10 */     return new AlwaysTerm<>(symbol, value);
/*     */   }
/*     */   
/*     */   @SafeVarargs
/*     */   static <S> Term<S> sequence(Term<S>... terms) {
/*  15 */     return new SequenceTerm<>(terms);
/*     */   }
/*     */   
/*     */   @SafeVarargs
/*     */   static <S> Term<S> anyOf(Term<S>... terms) {
/*  20 */     return new AnyOfTerm<>(terms);
/*     */   }
/*     */   
/*     */   static <S> Term<S> optional(Term<S> term) {
/*  24 */     return new OptionalTerm<>(term);
/*     */   }
/*     */   
/*     */   static <S, T> Term<S> repeated(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName) {
/*  28 */     return repeated(element, listName, 0);
/*     */   }
/*     */   
/*     */   static <S, T> Term<S> repeated(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, int minRepetitions) {
/*  32 */     return new RepeatedTerm<>(element, listName, minRepetitions);
/*     */   }
/*     */   
/*     */   static <S, T> Term<S> repeatWithPossiblyTrailingSeparator(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator) {
/*  36 */     return repeatWithPossiblyTrailingSeparator(element, listName, separator, 0);
/*     */   }
/*     */   
/*     */   static <S, T> Term<S> repeatWithPossiblyTrailingSeparator(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator, int minRepetitions) {
/*  40 */     return new RepeatWithSeparatorTerm<>(element, listName, separator, minRepetitions, true);
/*     */   }
/*     */   
/*     */   static <S, T> Term<S> repeatWithSeparator(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator) {
/*  44 */     return repeatWithSeparator(element, listName, separator, 0);
/*     */   }
/*     */   
/*     */   static <S, T> Term<S> repeatWithSeparator(ParsingRuleEntry<S, T> element, Symbol<List<T>> listName, Term<S> separator, int minRepetitions) {
/*  48 */     return new RepeatWithSeparatorTerm<>(element, listName, separator, minRepetitions, false);
/*     */   }
/*     */   
/*     */   static <S> Term<S> positiveLookahead(Term<S> term) {
/*  52 */     return new LookaheadTerm<>(term, true);
/*     */   }
/*     */   
/*     */   static <S> Term<S> negativeLookahead(Term<S> term) {
/*  56 */     return new LookaheadTerm<>(term, false);
/*     */   }
/*     */   
/*     */   static <S> Term<S> cutting() {
/*  60 */     return new Term<S>()
/*     */       {
/*     */         public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) {
/*  63 */           cut.cut();
/*  64 */           return true;
/*     */         }
/*     */         
/*     */         public String toString() {
/*  68 */           return "↑";
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static <S> Term<S> epsilon() {
/*  74 */     return new Term<S>()
/*     */       {
/*     */         public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) {
/*  77 */           return true;
/*     */         }
/*     */         
/*     */         public String toString() {
/*  81 */           return "ε";
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static <S> Term<S> fail(Object reason) {
/*  87 */     return new Term<S>(reason)
/*     */       {
/*     */         public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) {
/*  90 */           state.getErrors().add(state.getCursor(), this.field_57535);
/*  91 */           return false;
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         public String toString()
/*     */         {
/* 243 */           return "fail"; } }; } public static final class AlwaysTerm<S, T> extends Record implements Term<S> { private final Symbol<T> name; private final T value; public AlwaysTerm(Symbol<T> symbol, T object) { this.name = symbol; this.value = object; } public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { results.put(this.name, this.value); return true; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/Term$AlwaysTerm;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$AlwaysTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$AlwaysTerm<TS;TT;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Term$AlwaysTerm;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$AlwaysTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$AlwaysTerm<TS;TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Term$AlwaysTerm;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$AlwaysTerm;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$AlwaysTerm<TS;TT;>; } public Symbol<T> name() { return this.name; } public T value() { return this.value; } } public static final class AnyOfTerm<S> extends Record implements Term<S> { private final Term<S>[] elements; public AnyOfTerm(Term<S>[] terms) { this.elements = terms; } public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { Cut cut2 = state.pushCutter(); try { int i = state.getCursor(); results.duplicateFrames(); for (Term<S> term : this.elements) { if (term.matches(state, results, cut2)) { results.chooseCurrentFrame(); return true; }  results.clearFrameValues(); state.setCursor(i); if (cut2.isCut()) break;  }  results.popFrame(); return false; } finally { state.popCutter(); }  } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/Term$AnyOfTerm;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$AnyOfTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$AnyOfTerm<TS;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Term$AnyOfTerm;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$AnyOfTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$AnyOfTerm<TS;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Term$AnyOfTerm;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$AnyOfTerm;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$AnyOfTerm<TS;>; } public Term<S>[] elements() { return this.elements; } } public static final class LookaheadTerm<S> extends Record implements Term<S> { private final Term<S> term; private final boolean positive; public LookaheadTerm(Term<S> term, boolean bl) { this.term = term; this.positive = bl; } public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { int i = state.getCursor(); boolean bl = this.term.matches(state.getErrorSuppressingState(), results, cut); state.setCursor(i); return (this.positive == bl); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/Term$LookaheadTerm;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$LookaheadTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$LookaheadTerm<TS;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Term$LookaheadTerm;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$LookaheadTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$LookaheadTerm<TS;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Term$LookaheadTerm;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$LookaheadTerm;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$LookaheadTerm<TS;>; } public Term<S> term() { return this.term; } public boolean positive() { return this.positive; } } public static final class OptionalTerm<S> extends Record implements Term<S> { private final Term<S> term; public OptionalTerm(Term<S> term) { this.term = term; } public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { int i = state.getCursor(); if (!this.term.matches(state, results, cut)) state.setCursor(i);  return true; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/Term$OptionalTerm;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$OptionalTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$OptionalTerm<TS;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Term$OptionalTerm;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$OptionalTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$OptionalTerm<TS;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Term$OptionalTerm;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$OptionalTerm;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$OptionalTerm<TS;>; } public Term<S> term() { return this.term; } } public static final class RepeatWithSeparatorTerm<S, T> extends Record implements Term<S> { private final ParsingRuleEntry<S, T> element; private final Symbol<List<T>> listName; private final Term<S> separator; private final int minRepetitions; private final boolean allowTrailingSeparator; public RepeatWithSeparatorTerm(ParsingRuleEntry<S, T> parsingRuleEntry, Symbol<List<T>> symbol, Term<S> term, int i, boolean bl) { this.element = parsingRuleEntry; this.listName = symbol; this.separator = term; this.minRepetitions = i; this.allowTrailingSeparator = bl; } public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { int i = state.getCursor(); List<T> list = new ArrayList<>(this.minRepetitions); boolean bl = true; while (true) { int j = state.getCursor(); if (!bl && !this.separator.matches(state, results, cut)) { state.setCursor(j); break; }  int k = state.getCursor(); T object = state.parse(this.element); if (object != null) { list.add(object); } else { if (bl) { state.setCursor(k); break; }  if (this.allowTrailingSeparator) { state.setCursor(k); break; }  state.setCursor(i); return false; }  bl = false; }  if (list.size() < this.minRepetitions) { state.setCursor(i); return false; }  results.put(this.listName, list); return true; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm<TS;TT;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm<TS;TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$RepeatWithSeparatorTerm<TS;TT;>; } public ParsingRuleEntry<S, T> element() { return this.element; } public Symbol<List<T>> listName() { return this.listName; } public Term<S> separator() { return this.separator; } public int minRepetitions() { return this.minRepetitions; } public boolean allowTrailingSeparator() { return this.allowTrailingSeparator; } } public static final class RepeatedTerm<S, T> extends Record implements Term<S> { private final ParsingRuleEntry<S, T> element; private final Symbol<List<T>> listName; private final int minRepetitions; public RepeatedTerm(ParsingRuleEntry<S, T> parsingRuleEntry, Symbol<List<T>> symbol, int i) { this.element = parsingRuleEntry; this.listName = symbol; this.minRepetitions = i; } public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { int i = state.getCursor(); List<T> list = new ArrayList<>(this.minRepetitions); while (true) { int j = state.getCursor(); T object = state.parse(this.element); if (object != null) { list.add(object); continue; }  state.setCursor(j); if (list.size() < this.minRepetitions) { state.setCursor(i); return false; }  results.put(this.listName, list); return true; }  } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/Term$RepeatedTerm;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatedTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatedTerm<TS;TT;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Term$RepeatedTerm;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatedTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$RepeatedTerm<TS;TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Term$RepeatedTerm;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$RepeatedTerm;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 243 */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$RepeatedTerm<TS;TT;>; } public ParsingRuleEntry<S, T> element() { return this.element; } public Symbol<List<T>> listName() { return this.listName; } public int minRepetitions() { return this.minRepetitions; } } public static final class SequenceTerm<S> extends Record implements Term<S> { public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { int i = state.getCursor(); for (Term<S> term : this.elements) { if (!term.matches(state, results, cut)) { state.setCursor(i); return false; }  }  return true; }
/*     */ 
/*     */     
/*     */     private final Term<S>[] elements;
/*     */     
/*     */     public SequenceTerm(Term<S>[] terms) {
/*     */       this.elements = terms;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/Term$SequenceTerm;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$SequenceTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$SequenceTerm<TS;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Term$SequenceTerm;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$SequenceTerm;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/Term$SequenceTerm<TS;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Term$SequenceTerm;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$SequenceTerm;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/Term$SequenceTerm<TS;>;
/*     */     }
/*     */     
/*     */     public Term<S>[] elements() {
/*     */       return this.elements;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Term.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */