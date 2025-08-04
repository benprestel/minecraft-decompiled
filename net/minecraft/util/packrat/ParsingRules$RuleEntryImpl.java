/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.function.Supplier;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ class RuleEntryImpl<S, T>
/*    */   implements ParsingRuleEntry<S, T>, Supplier<String>
/*    */ {
/*    */   private final Symbol<T> symbol;
/*    */   @Nullable
/*    */   ParsingRule<S, T> rule;
/*    */   
/*    */   private RuleEntryImpl(Symbol<T> symbol) {
/* 65 */     this.symbol = symbol;
/*    */   }
/*    */ 
/*    */   
/*    */   public Symbol<T> getSymbol() {
/* 70 */     return this.symbol;
/*    */   }
/*    */ 
/*    */   
/*    */   public ParsingRule<S, T> getRule() {
/* 75 */     return Objects.<ParsingRule<S, T>>requireNonNull(this.rule, this);
/*    */   }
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
/*    */   
/*    */   public String get() {
/* 91 */     return "Unbound rule " + String.valueOf(this.symbol);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParsingRules$RuleEntryImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */