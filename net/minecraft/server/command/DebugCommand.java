/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.context.ContextChain;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.PrintWriter;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Collection;
/*     */ import java.util.Locale;
/*     */ import java.util.function.Predicate;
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
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.profiler.ProfileResult;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DebugCommand {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final SimpleCommandExceptionType NOT_RUNNING_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.debug.notRunning"));
/*     */   private static final SimpleCommandExceptionType ALREADY_RUNNING_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.debug.alreadyRunning"));
/*     */   static final SimpleCommandExceptionType NO_RECURSION_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.debug.function.noRecursion"));
/*     */   static final SimpleCommandExceptionType NO_RETURN_RUN_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.debug.function.noReturnRun"));
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  45 */     dispatcher.register(
/*  46 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("debug")
/*  47 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/*  48 */         .then(CommandManager.literal("start").executes(context -> executeStart((ServerCommandSource)context.getSource()))))
/*  49 */         .then(CommandManager.literal("stop").executes(context -> executeStop((ServerCommandSource)context.getSource()))))
/*  50 */         .then((
/*  51 */           (LiteralArgumentBuilder)CommandManager.literal("function").requires((Predicate)CommandManager.requirePermissionLevel(3)))
/*     */           
/*  53 */           .then(
/*  54 */             CommandManager.<T>argument("name", (ArgumentType<T>)CommandFunctionArgumentType.commandFunction())
/*  55 */             .suggests(FunctionCommand.SUGGESTION_PROVIDER)
/*  56 */             .executes((com.mojang.brigadier.Command)new Command()))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeStart(ServerCommandSource source) throws CommandSyntaxException {
/*  63 */     MinecraftServer minecraftServer = source.getServer();
/*  64 */     if (minecraftServer.isDebugRunning()) {
/*  65 */       throw ALREADY_RUNNING_EXCEPTION.create();
/*     */     }
/*  67 */     minecraftServer.startDebug();
/*  68 */     source.sendFeedback(() -> Text.translatable("commands.debug.started"), true);
/*  69 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeStop(ServerCommandSource source) throws CommandSyntaxException {
/*  74 */     MinecraftServer minecraftServer = source.getServer();
/*  75 */     if (!minecraftServer.isDebugRunning()) {
/*  76 */       throw NOT_RUNNING_EXCEPTION.create();
/*     */     }
/*  78 */     ProfileResult profileResult = minecraftServer.stopDebug();
/*  79 */     double d = profileResult.getTimeSpan() / TimeHelper.SECOND_IN_NANOS;
/*  80 */     double e = profileResult.getTickSpan() / d;
/*     */     
/*  82 */     source.sendFeedback(() -> Text.translatable("commands.debug.stopped", new Object[] { String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(d) }), Integer.valueOf(profileResult.getTickSpan()), String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(e) }) }), true);
/*     */ 
/*     */     
/*  85 */     return (int)e;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class Command
/*     */     extends ControlFlowAware.Helper<ServerCommandSource>
/*     */     implements ControlFlowAware.Command<ServerCommandSource>
/*     */   {
/*     */     public void executeInner(ServerCommandSource serverCommandSource, ContextChain<ServerCommandSource> contextChain, ExecutionFlags executionFlags, ExecutionControl<ServerCommandSource> executionControl) throws CommandSyntaxException {
/*  96 */       if (executionFlags.isInsideReturnRun())
/*  97 */         throw DebugCommand.NO_RETURN_RUN_EXCEPTION.create(); 
/*  98 */       if (executionControl.getTracer() != null) {
/*  99 */         throw DebugCommand.NO_RECURSION_EXCEPTION.create();
/*     */       }
/* 101 */       CommandContext<ServerCommandSource> commandContext = contextChain.getTopContext();
/* 102 */       Collection<CommandFunction<ServerCommandSource>> collection = CommandFunctionArgumentType.getFunctions(commandContext, "name");
/* 103 */       MinecraftServer minecraftServer = serverCommandSource.getServer();
/* 104 */       String string = "debug-trace-" + Util.getFormattedCurrentTime() + ".txt";
/* 105 */       CommandDispatcher<ServerCommandSource> commandDispatcher = serverCommandSource.getServer().getCommandFunctionManager().getDispatcher();
/* 106 */       int i = 0;
/*     */       
/*     */       try {
/* 109 */         Path path = minecraftServer.getPath("debug");
/* 110 */         Files.createDirectories(path, (FileAttribute<?>[])new FileAttribute[0]);
/* 111 */         PrintWriter printWriter = new PrintWriter(Files.newBufferedWriter(path.resolve(string), StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]));
/* 112 */         DebugCommand.Tracer tracer = new DebugCommand.Tracer(printWriter);
/* 113 */         executionControl.setTracer(tracer);
/*     */         
/* 115 */         for (CommandFunction<ServerCommandSource> commandFunction : collection) {
/*     */           try {
/* 117 */             ServerCommandSource serverCommandSource2 = serverCommandSource.withOutput(tracer).withMaxLevel(2);
/* 118 */             Procedure<ServerCommandSource> procedure = commandFunction.withMacroReplaced(null, commandDispatcher);
/* 119 */             executionControl.enqueueAction((new CommandFunctionAction<ServerCommandSource>(this, procedure, ReturnValueConsumer.EMPTY, false, printWriter, commandFunction) {
/*     */                   public void execute(ServerCommandSource serverCommandSource, CommandExecutionContext<ServerCommandSource> commandExecutionContext, Frame frame) {
/* 121 */                     this.field_46639.println(this.field_46640.id());
/* 122 */                     super.execute(serverCommandSource, commandExecutionContext, frame);
/*     */                   }
/* 124 */                 }).bind(serverCommandSource2));
/* 125 */             i += procedure.entries().size();
/* 126 */           } catch (MacroException macroException) {
/* 127 */             serverCommandSource.sendError(macroException.getMessage());
/*     */           } 
/*     */         } 
/* 130 */       } catch (UncheckedIOException|java.io.IOException exception) {
/* 131 */         DebugCommand.LOGGER.warn("Tracing failed", exception);
/* 132 */         serverCommandSource.sendError((Text)Text.translatable("commands.debug.function.traceFailed"));
/*     */       } 
/*     */       
/* 135 */       int j = i;
/* 136 */       executionControl.enqueueAction((context, frame) -> {
/*     */             if (collection.size() == 1) {
/*     */               serverCommandSource.sendFeedback((), true);
/*     */             } else {
/*     */               serverCommandSource.sendFeedback((), true);
/*     */             } 
/*     */           });
/*     */     }
/*     */   }
/*     */   class null extends CommandFunctionAction<ServerCommandSource> { null(DebugCommand.Command command, Procedure<ServerCommandSource> procedure, ReturnValueConsumer returnValueConsumer, boolean bl, PrintWriter printWriter, CommandFunction commandFunction) {
/*     */       super(procedure, returnValueConsumer, bl);
/*     */     }
/*     */     
/*     */     public void execute(ServerCommandSource serverCommandSource, CommandExecutionContext<ServerCommandSource> commandExecutionContext, Frame frame) {
/*     */       this.field_46639.println(this.field_46640.id());
/*     */       super.execute(serverCommandSource, commandExecutionContext, frame);
/*     */     } }
/*     */   
/*     */   private static class Tracer implements CommandOutput, net.minecraft.server.function.Tracer { public static final int MARGIN = 1;
/*     */     private final PrintWriter writer;
/*     */     
/*     */     Tracer(PrintWriter writer) {
/* 158 */       this.writer = writer;
/*     */     }
/*     */     private int lastIndentWidth; private boolean expectsCommandResult;
/*     */     private void writeIndent(int width) {
/* 162 */       writeIndentWithoutRememberingWidth(width);
/* 163 */       this.lastIndentWidth = width;
/*     */     }
/*     */     
/*     */     private void writeIndentWithoutRememberingWidth(int width) {
/* 167 */       for (int i = 0; i < width + 1; i++) {
/* 168 */         this.writer.write("    ");
/*     */       }
/*     */     }
/*     */     
/*     */     private void writeNewLine() {
/* 173 */       if (this.expectsCommandResult) {
/* 174 */         this.writer.println();
/* 175 */         this.expectsCommandResult = false;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void traceCommandStart(int depth, String command) {
/* 181 */       writeNewLine();
/* 182 */       writeIndent(depth);
/* 183 */       this.writer.print("[C] ");
/* 184 */       this.writer.print(command);
/* 185 */       this.expectsCommandResult = true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void traceCommandEnd(int depth, String command, int result) {
/* 190 */       if (this.expectsCommandResult) {
/* 191 */         this.writer.print(" -> ");
/* 192 */         this.writer.println(result);
/* 193 */         this.expectsCommandResult = false;
/*     */       } else {
/* 195 */         writeIndent(depth);
/* 196 */         this.writer.print("[R = ");
/* 197 */         this.writer.print(result);
/* 198 */         this.writer.print("] ");
/* 199 */         this.writer.println(command);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void traceFunctionCall(int depth, Identifier function, int size) {
/* 205 */       writeNewLine();
/* 206 */       writeIndent(depth);
/* 207 */       this.writer.print("[F] ");
/* 208 */       this.writer.print(function);
/* 209 */       this.writer.print(" size=");
/* 210 */       this.writer.println(size);
/*     */     }
/*     */ 
/*     */     
/*     */     public void traceError(String message) {
/* 215 */       writeNewLine();
/* 216 */       writeIndent(this.lastIndentWidth + 1);
/* 217 */       this.writer.print("[E] ");
/* 218 */       this.writer.print(message);
/*     */     }
/*     */ 
/*     */     
/*     */     public void sendMessage(Text message) {
/* 223 */       writeNewLine();
/* 224 */       writeIndentWithoutRememberingWidth(this.lastIndentWidth + 1);
/* 225 */       this.writer.print("[M] ");
/* 226 */       this.writer.println(message.getString());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldReceiveFeedback() {
/* 231 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldTrackOutput() {
/* 236 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldBroadcastConsoleToOps() {
/* 241 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean cannotBeSilenced() {
/* 246 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void close() {
/* 251 */       IOUtils.closeQuietly(this.writer);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DebugCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */