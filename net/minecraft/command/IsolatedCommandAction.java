/*    */ package net.minecraft.command;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.server.command.AbstractServerCommandSource;
/*    */ 
/*    */ public class IsolatedCommandAction<T extends AbstractServerCommandSource<T>> implements CommandAction<T> {
/*    */   private final Consumer<ExecutionControl<T>> controlConsumer;
/*    */   private final ReturnValueConsumer returnValueConsumer;
/*    */   
/*    */   public IsolatedCommandAction(Consumer<ExecutionControl<T>> controlConsumer, ReturnValueConsumer returnValueConsumer) {
/* 11 */     this.controlConsumer = controlConsumer;
/* 12 */     this.returnValueConsumer = returnValueConsumer;
/*    */   }
/*    */ 
/*    */   
/*    */   public void execute(CommandExecutionContext<T> commandExecutionContext, Frame frame) {
/* 17 */     int i = frame.depth() + 1;
/* 18 */     Frame frame2 = new Frame(i, this.returnValueConsumer, commandExecutionContext.getEscapeControl(i));
/* 19 */     this.controlConsumer.accept(ExecutionControl.of(commandExecutionContext, frame2));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\IsolatedCommandAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */