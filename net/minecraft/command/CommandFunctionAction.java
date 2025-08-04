/*    */ package net.minecraft.command;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.server.command.AbstractServerCommandSource;
/*    */ import net.minecraft.server.function.Procedure;
/*    */ import net.minecraft.server.function.Tracer;
/*    */ 
/*    */ public class CommandFunctionAction<T extends AbstractServerCommandSource<T>> implements SourcedCommandAction<T> {
/*    */   private final Procedure<T> function;
/*    */   private final ReturnValueConsumer returnValueConsumer;
/*    */   private final boolean propagateReturn;
/*    */   
/*    */   public CommandFunctionAction(Procedure<T> function, ReturnValueConsumer returnValueConsumer, boolean propagateReturn) {
/* 14 */     this.function = function;
/* 15 */     this.returnValueConsumer = returnValueConsumer;
/* 16 */     this.propagateReturn = propagateReturn;
/*    */   }
/*    */   
/*    */   public void execute(T abstractServerCommandSource, CommandExecutionContext<T> commandExecutionContext, Frame frame) {
/* 20 */     commandExecutionContext.decrementCommandQuota();
/* 21 */     List<SourcedCommandAction<T>> list = this.function.entries();
/* 22 */     Tracer tracer = commandExecutionContext.getTracer();
/* 23 */     if (tracer != null) {
/* 24 */       tracer.traceFunctionCall(frame.depth(), this.function.id(), this.function.entries().size());
/*    */     }
/*    */     
/* 27 */     int i = frame.depth() + 1;
/* 28 */     Frame.Control control = this.propagateReturn ? frame.frameControl() : commandExecutionContext.getEscapeControl(i);
/* 29 */     Frame frame2 = new Frame(i, this.returnValueConsumer, control);
/*    */     
/* 31 */     SteppedCommandAction.enqueueCommands(commandExecutionContext, frame2, list, (frame, action) -> new CommandQueueEntry(frame, action.bind(abstractServerCommandSource)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\CommandFunctionAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */