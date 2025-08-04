/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import java.util.IdentityHashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ParsingRules<S> {
/*    */   private final Map<Symbol<?>, RuleEntryImpl<S, ?>> rules = new IdentityHashMap<>();
/*    */   
/*    */   public <T> ParsingRuleEntry<S, T> set(Symbol<T> symbol, ParsingRule<S, T> rule) {
/* 15 */     RuleEntryImpl<S, T> ruleEntryImpl = (RuleEntryImpl<S, T>)this.rules.computeIfAbsent(symbol, RuleEntryImpl::new);
/* 16 */     if (ruleEntryImpl.rule != null) {
/* 17 */       throw new IllegalArgumentException("Trying to override rule: " + String.valueOf(symbol));
/*    */     }
/* 19 */     ruleEntryImpl.rule = rule;
/* 20 */     return ruleEntryImpl;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> ParsingRuleEntry<S, T> set(Symbol<T> symbol, Term<S> term, ParsingRule.RuleAction<S, T> action) {
/* 25 */     return set(symbol, ParsingRule.of(term, action));
/*    */   }
/*    */   
/*    */   public <T> ParsingRuleEntry<S, T> set(Symbol<T> symbol, Term<S> term, ParsingRule.StatelessAction<S, T> action) {
/* 29 */     return set(symbol, ParsingRule.of(term, action));
/*    */   }
/*    */   
/*    */   public void ensureBound() {
/* 33 */     List<? extends Symbol<?>> list = this.rules.entrySet().stream().filter(entry -> (entry.getValue() == null)).map(Map.Entry::getKey).toList();
/* 34 */     if (!list.isEmpty()) {
/* 35 */       throw new IllegalStateException("Unbound names: " + String.valueOf(list));
/*    */     }
/*    */   }
/*    */   
/*    */   public <T> ParsingRuleEntry<S, T> get(Symbol<T> symbol) {
/* 40 */     return Objects.<ParsingRuleEntry<S, T>>requireNonNull((RuleEntryImpl)this.rules.get(symbol), () -> "No rule called " + String.valueOf(symbol));
/*    */   }
/*    */   
/*    */   public <T> ParsingRuleEntry<S, T> getOrCreate(Symbol<T> symbol) {
/* 44 */     return getOrCreateInternal(symbol);
/*    */   }
/*    */   
/*    */   private <T> RuleEntryImpl<S, T> getOrCreateInternal(Symbol<T> symbol) {
/* 48 */     return (RuleEntryImpl<S, T>)this.rules.computeIfAbsent(symbol, RuleEntryImpl::new);
/*    */   }
/*    */   
/*    */   public <T> Term<S> term(Symbol<T> symbol) {
/* 52 */     return new RuleTerm<>(getOrCreateInternal(symbol), symbol);
/*    */   }
/*    */   
/*    */   public <T> Term<S> term(Symbol<T> symbol, Symbol<T> nameToStore) {
/* 56 */     return new RuleTerm<>(getOrCreateInternal(symbol), nameToStore);
/*    */   }
/*    */   
/*    */   private static class RuleEntryImpl<S, T> implements ParsingRuleEntry<S, T>, Supplier<String> {
/*    */     private final Symbol<T> symbol;
/*    */     @Nullable
/*    */     ParsingRule<S, T> rule;
/*    */     
/*    */     private RuleEntryImpl(Symbol<T> symbol) {
/* 65 */       this.symbol = symbol;
/*    */     }
/*    */ 
/*    */     
/*    */     public Symbol<T> getSymbol() {
/* 70 */       return this.symbol;
/*    */     }
/*    */ 
/*    */     
/*    */     public ParsingRule<S, T> getRule() {
/* 75 */       return Objects.<ParsingRule<S, T>>requireNonNull(this.rule, this);
/*    */     }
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
/*    */     public String get()
/*    */     {
/* 91 */       return "Unbound rule " + String.valueOf(this.symbol); } } private static final class RuleTerm<S, T> extends Record implements Term<S> { public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) { T object = state.parse(this.ruleToParse); if (object == null) return false;  results.put(this.nameToStore, object); return true; }
/*    */ 
/*    */     
/*    */     private final ParsingRules.RuleEntryImpl<S, T> ruleToParse;
/*    */     private final Symbol<T> nameToStore;
/*    */     
/*    */     RuleTerm(ParsingRules.RuleEntryImpl<S, T> ruleEntryImpl, Symbol<T> symbol) {
/*    */       this.ruleToParse = ruleEntryImpl;
/*    */       this.nameToStore = symbol;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm<TS;TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm<TS;TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm<TS;TT;>;
/*    */     }
/*    */     
/*    */     public ParsingRules.RuleEntryImpl<S, T> ruleToParse() {
/*    */       return this.ruleToParse;
/*    */     }
/*    */     
/*    */     public Symbol<T> nameToStore() {
/*    */       return this.nameToStore;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParsingRules.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */