/*    */ package net.minecraft.command;
/*    */ 
/*    */ import java.util.List;
/*    */ 
/*    */ public class SteppedCommandAction<T, P> implements CommandAction<T> {
/*    */   private final ActionWrapper<T, P> wrapper;
/*    */   private final List<P> actions;
/*    */   private final CommandQueueEntry<T> selfCommandQueueEntry;
/*    */   private int nextActionIndex;
/*    */   
/*    */   private SteppedCommandAction(ActionWrapper<T, P> wrapper, List<P> actions, Frame frame) {
/* 12 */     this.wrapper = wrapper;
/* 13 */     this.actions = actions;
/* 14 */     this.selfCommandQueueEntry = new CommandQueueEntry<>(frame, this);
/*    */   }
/*    */ 
/*    */   
/*    */   public void execute(CommandExecutionContext<T> commandExecutionContext, Frame frame) {
/* 19 */     P object = this.actions.get(this.nextActionIndex);
/* 20 */     commandExecutionContext.enqueueCommand(this.wrapper.create(frame, object));
/* 21 */     if (++this.nextActionIndex < this.actions.size()) {
/* 22 */       commandExecutionContext.enqueueCommand(this.selfCommandQueueEntry);
/*    */     }
/*    */   }
/*    */   
/*    */   public static <T, P> void enqueueCommands(CommandExecutionContext<T> context, Frame frame, List<P> actions, ActionWrapper<T, P> wrapper) {
/* 27 */     int i = actions.size();
/* 28 */     switch (i) {
/*    */       case 0:
/*    */         return;
/*    */       case 1:
/* 32 */         context.enqueueCommand(wrapper.create(frame, actions.get(0)));
/*    */       
/*    */       case 2:
/* 35 */         context.enqueueCommand(wrapper.create(frame, actions.get(0)));
/* 36 */         context.enqueueCommand(wrapper.create(frame, actions.get(1)));
/*    */     } 
/*    */     
/* 39 */     context.enqueueCommand((CommandQueueEntry)(new SteppedCommandAction(wrapper, actions, frame)).selfCommandQueueEntry);
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface ActionWrapper<T, P> {
/*    */     CommandQueueEntry<T> create(Frame param1Frame, P param1P);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\SteppedCommandAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */