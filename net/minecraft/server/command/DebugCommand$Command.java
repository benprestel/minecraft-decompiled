/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.context.ContextChain;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.command.CommandExecutionContext;
/*     */ import net.minecraft.command.CommandFunctionAction;
/*     */ import net.minecraft.command.ControlFlowAware;
/*     */ import net.minecraft.command.ExecutionControl;
/*     */ import net.minecraft.command.ExecutionFlags;
/*     */ import net.minecraft.command.Frame;
/*     */ import net.minecraft.command.ReturnValueConsumer;
/*     */ import net.minecraft.command.argument.CommandFunctionArgumentType;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.function.CommandFunction;
/*     */ import net.minecraft.server.function.MacroException;
/*     */ import net.minecraft.server.function.Procedure;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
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
/*     */ class Command
/*     */   extends ControlFlowAware.Helper<ServerCommandSource>
/*     */   implements ControlFlowAware.Command<ServerCommandSource>
/*     */ {
/*     */   public void executeInner(ServerCommandSource serverCommandSource, ContextChain<ServerCommandSource> contextChain, ExecutionFlags executionFlags, ExecutionControl<ServerCommandSource> executionControl) throws CommandSyntaxException {
/*  96 */     if (executionFlags.isInsideReturnRun())
/*  97 */       throw DebugCommand.NO_RETURN_RUN_EXCEPTION.create(); 
/*  98 */     if (executionControl.getTracer() != null) {
/*  99 */       throw DebugCommand.NO_RECURSION_EXCEPTION.create();
/*     */     }
/* 101 */     CommandContext<ServerCommandSource> commandContext = contextChain.getTopContext();
/* 102 */     Collection<CommandFunction<ServerCommandSource>> collection = CommandFunctionArgumentType.getFunctions(commandContext, "name");
/* 103 */     MinecraftServer minecraftServer = serverCommandSource.getServer();
/* 104 */     String string = "debug-trace-" + Util.getFormattedCurrentTime() + ".txt";
/* 105 */     CommandDispatcher<ServerCommandSource> commandDispatcher = serverCommandSource.getServer().getCommandFunctionManager().getDispatcher();
/* 106 */     int i = 0;
/*     */     
/*     */     try {
/* 109 */       Path path = minecraftServer.getPath("debug");
/* 110 */       Files.createDirectories(path, (FileAttribute<?>[])new FileAttribute[0]);
/* 111 */       PrintWriter printWriter = new PrintWriter(Files.newBufferedWriter(path.resolve(string), StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]));
/* 112 */       DebugCommand.Tracer tracer = new DebugCommand.Tracer(printWriter);
/* 113 */       executionControl.setTracer(tracer);
/*     */       
/* 115 */       for (CommandFunction<ServerCommandSource> commandFunction : collection) {
/*     */         try {
/* 117 */           ServerCommandSource serverCommandSource2 = serverCommandSource.withOutput(tracer).withMaxLevel(2);
/* 118 */           Procedure<ServerCommandSource> procedure = commandFunction.withMacroReplaced(null, commandDispatcher);
/* 119 */           executionControl.enqueueAction((new CommandFunctionAction<ServerCommandSource>(this, procedure, ReturnValueConsumer.EMPTY, false, printWriter, commandFunction) {
/*     */                 public void execute(ServerCommandSource serverCommandSource, CommandExecutionContext<ServerCommandSource> commandExecutionContext, Frame frame) {
/* 121 */                   this.field_46639.println(this.field_46640.id());
/* 122 */                   super.execute(serverCommandSource, commandExecutionContext, frame);
/*     */                 }
/* 124 */               }).bind(serverCommandSource2));
/* 125 */           i += procedure.entries().size();
/* 126 */         } catch (MacroException macroException) {
/* 127 */           serverCommandSource.sendError(macroException.getMessage());
/*     */         } 
/*     */       } 
/* 130 */     } catch (UncheckedIOException|java.io.IOException exception) {
/* 131 */       DebugCommand.LOGGER.warn("Tracing failed", exception);
/* 132 */       serverCommandSource.sendError((Text)Text.translatable("commands.debug.function.traceFailed"));
/*     */     } 
/*     */     
/* 135 */     int j = i;
/* 136 */     executionControl.enqueueAction((context, frame) -> {
/*     */           if (collection.size() == 1) {
/*     */             serverCommandSource.sendFeedback((), true);
/*     */           } else {
/*     */             serverCommandSource.sendFeedback((), true);
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DebugCommand$Command.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */