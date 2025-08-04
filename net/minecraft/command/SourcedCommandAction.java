/*   */ package net.minecraft.command;
/*   */ 
/*   */ @FunctionalInterface
/*   */ public interface SourcedCommandAction<T> {
/*   */   void execute(T paramT, CommandExecutionContext<T> paramCommandExecutionContext, Frame paramFrame);
/*   */   
/*   */   default CommandAction<T> bind(T source) {
/* 8 */     return (context, frame) -> execute((T)object, context, frame);
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\SourcedCommandAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */