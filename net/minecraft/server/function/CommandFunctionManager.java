/*     */ package net.minecraft.server.function;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.command.CommandExecutionContext;
/*     */ import net.minecraft.command.ReturnValueConsumer;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.AbstractServerCommandSource;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import org.slf4j.Logger;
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
/*     */ public class CommandFunctionManager
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Identifier TICK_TAG_ID = Identifier.ofVanilla("tick");
/*     */   private static final Identifier LOAD_TAG_ID = Identifier.ofVanilla("load");
/*     */   private final MinecraftServer server;
/*     */   private List<CommandFunction<ServerCommandSource>> tickFunctions;
/*     */   private boolean justLoaded;
/*     */   private FunctionLoader loader;
/*     */   
/*     */   public CommandFunctionManager(MinecraftServer server, FunctionLoader loader) {
/*  46 */     this.tickFunctions = (List<CommandFunction<ServerCommandSource>>)ImmutableList.of(); this.server = server;
/*  47 */     this.loader = loader;
/*  48 */     load(loader);
/*     */   }
/*     */   
/*     */   public CommandDispatcher<ServerCommandSource> getDispatcher() {
/*  52 */     return this.server.getCommandManager().getDispatcher();
/*     */   }
/*     */   
/*     */   public void tick() {
/*  56 */     if (!this.server.getTickManager().shouldTick())
/*  57 */       return;  if (this.justLoaded) {
/*  58 */       this.justLoaded = false;
/*  59 */       Collection<CommandFunction<ServerCommandSource>> collection = this.loader.getTagOrEmpty(LOAD_TAG_ID);
/*  60 */       executeAll(collection, LOAD_TAG_ID);
/*     */     } 
/*     */     
/*  63 */     executeAll(this.tickFunctions, TICK_TAG_ID);
/*     */   }
/*     */ 
/*     */   
/*     */   private void executeAll(Collection<CommandFunction<ServerCommandSource>> functions, Identifier label) {
/*  68 */     Objects.requireNonNull(label); Profilers.get().push(label::toString);
/*     */     
/*  70 */     for (CommandFunction<ServerCommandSource> commandFunction : functions) {
/*  71 */       execute(commandFunction, getScheduledCommandSource());
/*     */     }
/*     */     
/*  74 */     Profilers.get().pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(CommandFunction<ServerCommandSource> function, ServerCommandSource source) {
/*  83 */     Profiler profiler = Profilers.get();
/*  84 */     profiler.push(() -> "function " + String.valueOf(commandFunction.id()));
/*     */ 
/*     */     
/*  87 */     try { Procedure<ServerCommandSource> procedure = function.withMacroReplaced(null, getDispatcher());
/*  88 */       CommandManager.callWithContext(source, context -> CommandExecutionContext.enqueueProcedureCall(context, procedure, (AbstractServerCommandSource)serverCommandSource, ReturnValueConsumer.EMPTY)); }
/*  89 */     catch (MacroException macroException) {  }
/*  90 */     catch (Exception exception)
/*  91 */     { LOGGER.warn("Failed to execute function {}", function.id(), exception); }
/*     */     finally
/*  93 */     { profiler.pop(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFunctions(FunctionLoader loader) {
/* 103 */     this.loader = loader;
/* 104 */     load(loader);
/*     */   }
/*     */   
/*     */   private void load(FunctionLoader loader) {
/* 108 */     this.tickFunctions = List.copyOf(loader.getTagOrEmpty(TICK_TAG_ID));
/* 109 */     this.justLoaded = true;
/*     */   }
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
/*     */   public ServerCommandSource getScheduledCommandSource() {
/* 123 */     return this.server.getCommandSource().withLevel(2).withSilent();
/*     */   }
/*     */   
/*     */   public Optional<CommandFunction<ServerCommandSource>> getFunction(Identifier id) {
/* 127 */     return this.loader.get(id);
/*     */   }
/*     */   
/*     */   public List<CommandFunction<ServerCommandSource>> getTag(Identifier id) {
/* 131 */     return this.loader.getTagOrEmpty(id);
/*     */   }
/*     */   
/*     */   public Iterable<Identifier> getAllFunctions() {
/* 135 */     return this.loader.getFunctions().keySet();
/*     */   }
/*     */   
/*     */   public Iterable<Identifier> getFunctionTags() {
/* 139 */     return this.loader.getTags();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\CommandFunctionManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */