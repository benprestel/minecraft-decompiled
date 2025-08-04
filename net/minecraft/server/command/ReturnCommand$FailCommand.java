/*    */ package net.minecraft.server.command;
/*    */ 
/*    */ import com.mojang.brigadier.context.ContextChain;
/*    */ import net.minecraft.command.ControlFlowAware;
/*    */ import net.minecraft.command.ExecutionControl;
/*    */ import net.minecraft.command.ExecutionFlags;
/*    */ import net.minecraft.command.Frame;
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
/*    */ class FailCommand<T extends AbstractServerCommandSource<T>>
/*    */   implements ControlFlowAware.Command<T>
/*    */ {
/*    */   public void execute(T abstractServerCommandSource, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) {
/* 29 */     abstractServerCommandSource.getReturnValueConsumer().onFailure();
/* 30 */     Frame frame = executionControl.getFrame();
/* 31 */     frame.fail();
/* 32 */     frame.doReturn();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ReturnCommand$FailCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */