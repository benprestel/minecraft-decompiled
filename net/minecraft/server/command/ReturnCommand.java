/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.Command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*    */ import com.mojang.brigadier.context.ContextChain;
/*    */ import com.mojang.brigadier.tree.CommandNode;
/*    */ import java.util.List;
/*    */ import net.minecraft.command.ControlFlowAware;
/*    */ import net.minecraft.command.ExecutionControl;
/*    */ import net.minecraft.command.ExecutionFlags;
/*    */ import net.minecraft.command.FallthroughCommandAction;
/*    */ import net.minecraft.command.Forkable;
/*    */ import net.minecraft.command.Frame;
/*    */ 
/*    */ public class ReturnCommand {
/*    */   public static <T extends AbstractServerCommandSource<T>> void register(CommandDispatcher<T> dispatcher) {
/* 19 */     dispatcher.register(
/* 20 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)LiteralArgumentBuilder.literal("return").requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 21 */         .then(RequiredArgumentBuilder.argument("value", (ArgumentType)IntegerArgumentType.integer()).executes((Command)new ValueCommand<>())))
/* 22 */         .then(LiteralArgumentBuilder.literal("fail").executes((Command)new FailCommand<>())))
/* 23 */         .then(LiteralArgumentBuilder.literal("run").forward((CommandNode)dispatcher.getRoot(), (RedirectModifier)new ReturnRunRedirector<>(), false)));
/*    */   }
/*    */   
/*    */   private static class FailCommand<T extends AbstractServerCommandSource<T>>
/*    */     implements ControlFlowAware.Command<T> {
/*    */     public void execute(T abstractServerCommandSource, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) {
/* 29 */       abstractServerCommandSource.getReturnValueConsumer().onFailure();
/* 30 */       Frame frame = executionControl.getFrame();
/* 31 */       frame.fail();
/* 32 */       frame.doReturn();
/*    */     }
/*    */   }
/*    */   
/*    */   private static class ReturnRunRedirector<T extends AbstractServerCommandSource<T>>
/*    */     implements Forkable.RedirectModifier<T>
/*    */   {
/*    */     public void execute(T abstractServerCommandSource, List<T> list, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) {
/* 40 */       if (list.isEmpty()) {
/* 41 */         if (executionFlags.isInsideReturnRun())
/* 42 */           executionControl.enqueueAction(FallthroughCommandAction.getInstance()); 
/*    */         return;
/*    */       } 
/* 45 */       executionControl.getFrame().doReturn();
/* 46 */       ContextChain<T> contextChain2 = contextChain.nextStage();
/* 47 */       String string = contextChain2.getTopContext().getInput();
/* 48 */       executionControl.enqueueAction((CommandAction)new SingleCommandAction.MultiSource(string, contextChain2, executionFlags.setInsideReturnRun(), (AbstractServerCommandSource)abstractServerCommandSource, list));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   private static class ValueCommand<T extends AbstractServerCommandSource<T>>
/*    */     implements ControlFlowAware.Command<T>
/*    */   {
/*    */     public void execute(T abstractServerCommandSource, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) {
/* 57 */       int i = IntegerArgumentType.getInteger(contextChain.getTopContext(), "value");
/* 58 */       abstractServerCommandSource.getReturnValueConsumer().onSuccess(i);
/* 59 */       Frame frame = executionControl.getFrame();
/* 60 */       frame.succeed(i);
/* 61 */       frame.doReturn();
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ReturnCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */