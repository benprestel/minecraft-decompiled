/*     */ package net.minecraft.server.dedicated.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.util.Locale;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.SystemDetails;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.ZipCompressor;
/*     */ import net.minecraft.util.profiler.EmptyProfileResult;
/*     */ import net.minecraft.util.profiler.ProfileResult;
/*     */ import net.minecraft.util.profiler.RecordDumper;
/*     */ import org.apache.commons.io.FileUtils;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class PerfCommand {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final SimpleCommandExceptionType NOT_RUNNING_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.perf.notRunning"));
/*     */   private static final SimpleCommandExceptionType ALREADY_RUNNING_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.perf.alreadyRunning"));
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  34 */     dispatcher.register(
/*  35 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("perf")
/*  36 */         .requires((Predicate)CommandManager.requirePermissionLevel(4)))
/*  37 */         .then(CommandManager.literal("start").executes(context -> executeStart((ServerCommandSource)context.getSource()))))
/*  38 */         .then(CommandManager.literal("stop").executes(context -> executeStop((ServerCommandSource)context.getSource()))));
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeStart(ServerCommandSource source) throws CommandSyntaxException {
/*  43 */     MinecraftServer minecraftServer = source.getServer();
/*  44 */     if (minecraftServer.isRecorderActive()) {
/*  45 */       throw ALREADY_RUNNING_EXCEPTION.create();
/*     */     }
/*  47 */     Consumer<ProfileResult> consumer = result -> sendProfilingStoppedMessage(serverCommandSource, result);
/*  48 */     Consumer<Path> consumer2 = dumpDirectory -> saveReport(serverCommandSource, dumpDirectory, minecraftServer);
/*  49 */     minecraftServer.setupRecorder(consumer, consumer2);
/*  50 */     source.sendFeedback(() -> Text.translatable("commands.perf.started"), false);
/*  51 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeStop(ServerCommandSource source) throws CommandSyntaxException {
/*  56 */     MinecraftServer minecraftServer = source.getServer();
/*  57 */     if (!minecraftServer.isRecorderActive()) {
/*  58 */       throw NOT_RUNNING_EXCEPTION.create();
/*     */     }
/*  60 */     minecraftServer.stopRecorder();
/*  61 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void saveReport(ServerCommandSource source, Path tempProfilingDirectory, MinecraftServer server) {
/*  66 */     String string2, string = String.format(Locale.ROOT, "%s-%s-%s", new Object[] {
/*  67 */           Util.getFormattedCurrentTime(), server.getSaveProperties().getLevelName(), SharedConstants.getGameVersion().id()
/*     */         });
/*     */ 
/*     */     
/*     */     try {
/*  72 */       string2 = PathUtil.getNextUniqueName(RecordDumper.DEBUG_PROFILING_DIRECTORY, string, ".zip");
/*  73 */     } catch (IOException iOException) {
/*  74 */       source.sendError((Text)Text.translatable("commands.perf.reportFailed"));
/*  75 */       LOGGER.error("Failed to create report name", iOException);
/*     */       
/*     */       return;
/*     */     } 
/*  79 */     ZipCompressor zipCompressor = new ZipCompressor(RecordDumper.DEBUG_PROFILING_DIRECTORY.resolve(string2));
/*     */ 
/*     */     
/*  82 */     try { zipCompressor.write(Paths.get("system.txt", new String[0]), server.addSystemDetails(new SystemDetails()).collect());
/*  83 */       zipCompressor.copyAll(tempProfilingDirectory);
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
/*  94 */       zipCompressor.close(); } catch (Throwable throwable) { try { zipCompressor.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/*  97 */      try { FileUtils.forceDelete(tempProfilingDirectory.toFile()); }
/*  98 */     catch (IOException iOException)
/*  99 */     { LOGGER.warn("Failed to delete temporary profiling file {}", tempProfilingDirectory, iOException); }
/*     */ 
/*     */     
/* 102 */     source.sendFeedback(() -> Text.translatable("commands.perf.reportSaved", new Object[] { string }), false);
/*     */   }
/*     */   
/*     */   private static void sendProfilingStoppedMessage(ServerCommandSource source, ProfileResult result) {
/* 106 */     if (result == EmptyProfileResult.INSTANCE)
/* 107 */       return;  int i = result.getTickSpan();
/* 108 */     double d = result.getTimeSpan() / TimeHelper.SECOND_IN_NANOS;
/*     */     
/* 110 */     source.sendFeedback(() -> Text.translatable("commands.perf.stopped", new Object[] { String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(d) }), Integer.valueOf(i), String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(i / d) }) }), false);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\PerfCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */