/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import java.io.PrintWriter;
/*     */ import net.minecraft.command.CommandExecutionContext;
/*     */ import net.minecraft.command.CommandFunctionAction;
/*     */ import net.minecraft.command.Frame;
/*     */ import net.minecraft.command.ReturnValueConsumer;
/*     */ import net.minecraft.server.function.CommandFunction;
/*     */ import net.minecraft.server.function.Procedure;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends CommandFunctionAction<ServerCommandSource>
/*     */ {
/*     */   null(DebugCommand.Command command, Procedure<ServerCommandSource> procedure, ReturnValueConsumer returnValueConsumer, boolean bl, PrintWriter printWriter, CommandFunction commandFunction) {
/* 119 */     super(procedure, returnValueConsumer, bl);
/*     */   } public void execute(ServerCommandSource serverCommandSource, CommandExecutionContext<ServerCommandSource> commandExecutionContext, Frame frame) {
/* 121 */     this.field_46639.println(this.field_46640.id());
/* 122 */     super.execute(serverCommandSource, commandExecutionContext, frame);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DebugCommand$Command$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */