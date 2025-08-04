/*    */ package net.minecraft.server.dedicated;
/*    */ 
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ 
/*    */ public class PendingServerCommand {
/*    */   public final String command;
/*    */   public final ServerCommandSource source;
/*    */   
/*    */   public PendingServerCommand(String command, ServerCommandSource commandSource) {
/* 10 */     this.command = command;
/* 11 */     this.source = commandSource;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\PendingServerCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */