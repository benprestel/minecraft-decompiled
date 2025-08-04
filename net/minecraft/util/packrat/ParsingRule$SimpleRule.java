/*    */ package net.minecraft.util.packrat;
/*    */ 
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
/*    */ public final class SimpleRule<S, T>
/*    */   extends Record
/*    */   implements ParsingRule<S, T>
/*    */ {
/*    */   private final ParsingRule.RuleAction<S, T> action;
/*    */   private final Term<S> child;
/*    */   
/*    */   public SimpleRule(ParsingRule.RuleAction<S, T> ruleAction, Term<S> term) {
/*    */     this.action = ruleAction;
/*    */     this.child = term;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public T parse(ParsingState<S> state) {
/* 27 */     ParseResults parseResults = state.getResults();
/* 28 */     parseResults.pushFrame();
/*    */ 
/*    */     
/*    */     try {
/* 32 */       if (this.child.matches(state, parseResults, Cut.NOOP))
/*    */       {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 41 */         return this.action.run(state);
/*    */       }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       return null;
/*    */     } finally {
/* 51 */       parseResults.popFrame();
/*    */     } 
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/ParsingRule$SimpleRule;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRule$SimpleRule;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRule$SimpleRule<TS;TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/ParsingRule$SimpleRule;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRule$SimpleRule;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingRule$SimpleRule<TS;TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/ParsingRule$SimpleRule;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/packrat/ParsingRule$SimpleRule;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/util/packrat/ParsingRule$SimpleRule<TS;TT;>;
/*    */   }
/*    */   
/*    */   public ParsingRule.RuleAction<S, T> action() {
/*    */     return this.action;
/*    */   }
/*    */   
/*    */   public Term<S> child() {
/*    */     return this.child;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParsingRule$SimpleRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */