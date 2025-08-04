/*    */ package net.minecraft.util.packrat;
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
/*    */ final class RuleTerm<S, T>
/*    */   extends Record
/*    */   implements Term<S>
/*    */ {
/*    */   private final ParsingRules.RuleEntryImpl<S, T> ruleToParse;
/*    */   private final Symbol<T> nameToStore;
/*    */   
/*    */   RuleTerm(ParsingRules.RuleEntryImpl<S, T> ruleEntryImpl, Symbol<T> symbol) {
/*    */     this.ruleToParse = ruleEntryImpl;
/*    */     this.nameToStore = symbol;
/*    */   }
/*    */   
/*    */   public boolean matches(ParsingState<S> state, ParseResults results, Cut cut) {
/* 86 */     T object = state.parse(this.ruleToParse);
/* 87 */     if (object == null) {
/* 88 */       return false;
/*    */     }
/* 90 */     results.put(this.nameToStore, object);
/* 91 */     return true;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm<TS;TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm<TS;TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/util/packrat/ParsingRules$RuleTerm<TS;TT;>;
/*    */   }
/*    */   
/*    */   public ParsingRules.RuleEntryImpl<S, T> ruleToParse() {
/*    */     return this.ruleToParse;
/*    */   }
/*    */   
/*    */   public Symbol<T> nameToStore() {
/*    */     return this.nameToStore;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParsingRules$RuleTerm.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */