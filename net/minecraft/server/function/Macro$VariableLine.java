/*     */ package net.minecraft.server.function;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import java.util.List;
/*     */ import net.minecraft.command.MacroInvocation;
/*     */ import net.minecraft.command.SourcedCommandAction;
/*     */ import net.minecraft.server.command.AbstractServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class VariableLine<T extends AbstractServerCommandSource<T>>
/*     */   implements Macro.Line<T>
/*     */ {
/*     */   private final MacroInvocation invocation;
/*     */   private final IntList variableIndices;
/*     */   private final T source;
/*     */   
/*     */   public VariableLine(MacroInvocation invocation, IntList variableIndices, T source) {
/* 143 */     this.invocation = invocation;
/* 144 */     this.variableIndices = variableIndices;
/* 145 */     this.source = source;
/*     */   }
/*     */ 
/*     */   
/*     */   public IntList getDependentVariables() {
/* 150 */     return this.variableIndices;
/*     */   }
/*     */ 
/*     */   
/*     */   public SourcedCommandAction<T> instantiate(List<String> args, CommandDispatcher<T> dispatcher, Identifier id) throws MacroException {
/* 155 */     String string = this.invocation.apply(args);
/*     */     
/*     */     try {
/* 158 */       return CommandFunction.parse(dispatcher, this.source, new StringReader(string));
/* 159 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 160 */       throw new MacroException(Text.translatable("commands.function.error.parse", new Object[] { Text.of(id), string, commandSyntaxException.getMessage() }));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\Macro$VariableLine.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */