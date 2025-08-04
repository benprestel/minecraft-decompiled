/*    */ package net.minecraft.server.command;
/*    */ 
/*    */ import com.mojang.brigadier.context.ContextChain;
/*    */ import java.util.List;
/*    */ import net.minecraft.command.CommandAction;
/*    */ import net.minecraft.command.ExecutionControl;
/*    */ import net.minecraft.command.ExecutionFlags;
/*    */ import net.minecraft.command.FallthroughCommandAction;
/*    */ import net.minecraft.command.Forkable;
/*    */ import net.minecraft.command.SingleCommandAction;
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
/*    */ class ReturnRunRedirector<T extends AbstractServerCommandSource<T>>
/*    */   implements Forkable.RedirectModifier<T>
/*    */ {
/*    */   public void execute(T abstractServerCommandSource, List<T> list, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) {
/* 40 */     if (list.isEmpty()) {
/* 41 */       if (executionFlags.isInsideReturnRun())
/* 42 */         executionControl.enqueueAction(FallthroughCommandAction.getInstance()); 
/*    */       return;
/*    */     } 
/* 45 */     executionControl.getFrame().doReturn();
/* 46 */     ContextChain<T> contextChain2 = contextChain.nextStage();
/* 47 */     String string = contextChain2.getTopContext().getInput();
/* 48 */     executionControl.enqueueAction((CommandAction)new SingleCommandAction.MultiSource(string, contextChain2, executionFlags.setInsideReturnRun(), (AbstractServerCommandSource)abstractServerCommandSource, list));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ReturnCommand$ReturnRunRedirector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */