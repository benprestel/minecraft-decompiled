/*    */ package net.minecraft.command;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.context.ContextChain;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.server.command.AbstractServerCommandSource;
/*    */ import net.minecraft.server.function.Tracer;
/*    */ 
/*    */ public class FixedCommandAction<T extends AbstractServerCommandSource<T>>
/*    */   implements SourcedCommandAction<T> {
/*    */   private final String command;
/*    */   private final ExecutionFlags flags;
/*    */   private final CommandContext<T> context;
/*    */   
/*    */   public FixedCommandAction(String command, ExecutionFlags flags, CommandContext<T> context) {
/* 16 */     this.command = command;
/* 17 */     this.flags = flags;
/* 18 */     this.context = context;
/*    */   }
/*    */   
/*    */   public void execute(T abstractServerCommandSource, CommandExecutionContext<T> commandExecutionContext, Frame frame) {
/* 22 */     commandExecutionContext.getProfiler().push(() -> "execute " + this.command);
/*    */     
/*    */     try {
/* 25 */       commandExecutionContext.decrementCommandQuota();
/* 26 */       int i = ContextChain.runExecutable(this.context, abstractServerCommandSource, AbstractServerCommandSource.asResultConsumer(), this.flags.isSilent());
/* 27 */       Tracer tracer = commandExecutionContext.getTracer();
/* 28 */       if (tracer != null) {
/* 29 */         tracer.traceCommandEnd(frame.depth(), this.command, i);
/*    */       }
/* 31 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 32 */       abstractServerCommandSource.handleException(commandSyntaxException, this.flags.isSilent(), commandExecutionContext.getTracer());
/*    */     } finally {
/* 34 */       commandExecutionContext.getProfiler().pop();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\FixedCommandAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */