/*    */ package net.minecraft.command;
/*    */ 
/*    */ import net.minecraft.server.command.AbstractServerCommandSource;
/*    */ 
/*    */ public class FallthroughCommandAction<T extends AbstractServerCommandSource<T>> implements CommandAction<T> {
/*    */   private static final FallthroughCommandAction<? extends AbstractServerCommandSource<?>> INSTANCE = new FallthroughCommandAction();
/*    */   
/*    */   public static <T extends AbstractServerCommandSource<T>> CommandAction<T> getInstance() {
/*  9 */     return (CommandAction)INSTANCE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void execute(CommandExecutionContext<T> commandExecutionContext, Frame frame) {
/* 14 */     frame.fail();
/* 15 */     frame.doReturn();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\FallthroughCommandAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */