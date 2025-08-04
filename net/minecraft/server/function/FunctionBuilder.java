/*    */ package net.minecraft.server.function;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.command.MacroInvocation;
/*    */ import net.minecraft.command.SourcedCommandAction;
/*    */ import net.minecraft.server.command.AbstractServerCommandSource;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ class FunctionBuilder<T extends AbstractServerCommandSource<T>> {
/*    */   @Nullable
/*    */   private List<SourcedCommandAction<T>> actions = new ArrayList<>();
/*    */   @Nullable
/*    */   private List<Macro.Line<T>> macroLines;
/*    */   private final List<String> usedVariables = new ArrayList<>();
/*    */   
/*    */   public void addAction(SourcedCommandAction<T> action) {
/* 21 */     if (this.macroLines != null) {
/* 22 */       this.macroLines.add(new Macro.FixedLine<>(action));
/*    */     } else {
/* 24 */       this.actions.add(action);
/*    */     } 
/*    */   }
/*    */   
/*    */   private int indexOfVariable(String variable) {
/* 29 */     int i = this.usedVariables.indexOf(variable);
/* 30 */     if (i == -1) {
/* 31 */       i = this.usedVariables.size();
/* 32 */       this.usedVariables.add(variable);
/*    */     } 
/*    */     
/* 35 */     return i;
/*    */   }
/*    */   
/*    */   private IntList indicesOfVariables(List<String> variables) {
/* 39 */     IntArrayList intArrayList = new IntArrayList(variables.size());
/*    */     
/* 41 */     for (String string : variables) {
/* 42 */       intArrayList.add(indexOfVariable(string));
/*    */     }
/*    */     
/* 45 */     return (IntList)intArrayList;
/*    */   }
/*    */   
/*    */   public void addMacroCommand(String command, int lineNum, T source) {
/*    */     MacroInvocation macroInvocation;
/*    */     try {
/* 51 */       macroInvocation = MacroInvocation.parse(command);
/* 52 */     } catch (Exception exception) {
/* 53 */       throw new IllegalArgumentException("Can't parse function line " + lineNum + ": '" + command + "'", exception);
/*    */     } 
/*    */     
/* 56 */     if (this.actions != null) {
/* 57 */       this.macroLines = new ArrayList<>(this.actions.size() + 1);
/*    */       
/* 59 */       for (SourcedCommandAction<T> sourcedCommandAction : this.actions) {
/* 60 */         this.macroLines.add(new Macro.FixedLine<>(sourcedCommandAction));
/*    */       }
/*    */       
/* 63 */       this.actions = null;
/*    */     } 
/*    */     
/* 66 */     this.macroLines.add(new Macro.VariableLine<>(macroInvocation, indicesOfVariables(macroInvocation.variables()), source));
/*    */   }
/*    */   
/*    */   public CommandFunction<T> toCommandFunction(Identifier id) {
/* 70 */     return (CommandFunction<T>)((this.macroLines != null) ? new Macro<>(id, this.macroLines, this.usedVariables) : new ExpandedMacro<>(id, this.actions));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\FunctionBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */