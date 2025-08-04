/*    */ package net.minecraft.command;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.context.ContextChain;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.server.command.AbstractServerCommandSource;
/*    */ import net.minecraft.server.function.Tracer;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface ControlFlowAware<T> {
/*    */   void execute(T paramT, ContextChain<T> paramContextChain, ExecutionFlags paramExecutionFlags, ExecutionControl<T> paramExecutionControl);
/*    */   
/*    */   public static interface Command<T>
/*    */     extends com.mojang.brigadier.Command<T>, ControlFlowAware<T> {
/*    */     default int run(CommandContext<T> context) throws CommandSyntaxException {
/* 16 */       throw new UnsupportedOperationException("This function should not run");
/*    */     }
/*    */   }
/*    */   
/*    */   public static abstract class Helper<T extends AbstractServerCommandSource<T>> implements ControlFlowAware<T> {
/*    */     public final void execute(T abstractServerCommandSource, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) {
/*    */       try {
/* 23 */         executeInner(abstractServerCommandSource, contextChain, executionFlags, executionControl);
/* 24 */       } catch (CommandSyntaxException commandSyntaxException) {
/* 25 */         sendError(commandSyntaxException, abstractServerCommandSource, executionFlags, executionControl.getTracer());
/* 26 */         abstractServerCommandSource.getReturnValueConsumer().onFailure();
/*    */       } 
/*    */     }
/*    */     
/*    */     protected void sendError(CommandSyntaxException exception, T source, ExecutionFlags flags, @Nullable Tracer tracer) {
/* 31 */       source.handleException(exception, flags.isSilent(), tracer);
/*    */     }
/*    */     
/*    */     protected abstract void executeInner(T param1T, ContextChain<T> param1ContextChain, ExecutionFlags param1ExecutionFlags, ExecutionControl<T> param1ExecutionControl) throws CommandSyntaxException;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\ControlFlowAware.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */