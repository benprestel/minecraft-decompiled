/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.CommandFunctionArgumentType;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.function.CommandFunction;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.timer.FunctionTagTimerCallback;
/*     */ import net.minecraft.world.timer.Timer;
/*     */ import net.minecraft.world.timer.TimerCallback;
/*     */ 
/*     */ public class ScheduleCommand {
/*  29 */   private static final SimpleCommandExceptionType SAME_TICK_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.schedule.same_tick")); private static final DynamicCommandExceptionType CLEARED_FAILURE_EXCEPTION; private static final SimpleCommandExceptionType MACRO_EXCEPTION = new SimpleCommandExceptionType((Message)Text.stringifiedTranslatable("commands.schedule.macro", new Object[0])); private static final SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER; static { CLEARED_FAILURE_EXCEPTION = new DynamicCommandExceptionType(eventName -> Text.stringifiedTranslatable("commands.schedule.cleared.failure", new Object[] { eventName })); }
/*     */ 
/*     */   
/*     */   static {
/*  33 */     SUGGESTION_PROVIDER = ((context, builder) -> CommandSource.suggestMatching(((ServerCommandSource)context.getSource()).getServer().getSaveProperties().getMainWorldProperties().getScheduledEvents().getEventNames(), builder));
/*     */   }
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  37 */     dispatcher.register(
/*  38 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("schedule")
/*  39 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  40 */         .then(
/*  41 */           CommandManager.literal("function")
/*  42 */           .then(
/*  43 */             CommandManager.<T>argument("function", (ArgumentType<T>)CommandFunctionArgumentType.commandFunction())
/*  44 */             .suggests(FunctionCommand.SUGGESTION_PROVIDER)
/*  45 */             .then((
/*  46 */               (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("time", (ArgumentType<T>)TimeArgumentType.time())
/*     */ 
/*     */               
/*  49 */               .executes(context -> execute((ServerCommandSource)context.getSource(), CommandFunctionArgumentType.getFunctionOrTag(context, "function"), IntegerArgumentType.getInteger(context, "time"), true)))
/*     */ 
/*     */               
/*  52 */               .then(
/*  53 */                 CommandManager.literal("append")
/*     */ 
/*     */                 
/*  56 */                 .executes(context -> execute((ServerCommandSource)context.getSource(), CommandFunctionArgumentType.getFunctionOrTag(context, "function"), IntegerArgumentType.getInteger(context, "time"), false))))
/*     */ 
/*     */ 
/*     */               
/*  60 */               .then(
/*  61 */                 CommandManager.literal("replace")
/*     */ 
/*     */                 
/*  64 */                 .executes(context -> execute((ServerCommandSource)context.getSource(), CommandFunctionArgumentType.getFunctionOrTag(context, "function"), IntegerArgumentType.getInteger(context, "time"), true)))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  71 */         .then(
/*  72 */           CommandManager.literal("clear")
/*  73 */           .then(
/*  74 */             CommandManager.<T>argument("function", (ArgumentType<T>)StringArgumentType.greedyString())
/*  75 */             .suggests(SUGGESTION_PROVIDER)
/*  76 */             .executes(context -> clearEvent((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "function"))))));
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
/*     */   private static int execute(ServerCommandSource source, Pair<Identifier, Either<CommandFunction<ServerCommandSource>, Collection<CommandFunction<ServerCommandSource>>>> function, int time, boolean replace) throws CommandSyntaxException {
/*  88 */     if (time == 0) {
/*  89 */       throw SAME_TICK_EXCEPTION.create();
/*     */     }
/*  91 */     long l = source.getWorld().getTime() + time;
/*  92 */     Identifier identifier = (Identifier)function.getFirst();
/*  93 */     Timer<MinecraftServer> timer = source.getServer().getSaveProperties().getMainWorldProperties().getScheduledEvents();
/*  94 */     Optional<CommandFunction<ServerCommandSource>> optional = ((Either)function.getSecond()).left();
/*  95 */     if (optional.isPresent()) {
/*  96 */       if (optional.get() instanceof net.minecraft.server.function.Macro) {
/*  97 */         throw MACRO_EXCEPTION.create();
/*     */       }
/*     */       
/* 100 */       String string = identifier.toString();
/* 101 */       if (replace) {
/* 102 */         timer.remove(string);
/*     */       }
/*     */       
/* 105 */       timer.setEvent(string, l, (TimerCallback)new FunctionTimerCallback(identifier));
/* 106 */       source.sendFeedback(() -> Text.translatable("commands.schedule.created.function", new Object[] { Text.of(identifier), Integer.valueOf(i), Long.valueOf(l) }), true);
/*     */     } else {
/* 108 */       String string = "#" + String.valueOf(identifier);
/* 109 */       if (replace) {
/* 110 */         timer.remove(string);
/*     */       }
/*     */       
/* 113 */       timer.setEvent(string, l, (TimerCallback)new FunctionTagTimerCallback(identifier));
/* 114 */       source.sendFeedback(() -> Text.translatable("commands.schedule.created.tag", new Object[] { Text.of(identifier), Integer.valueOf(i), Long.valueOf(l) }), true);
/*     */     } 
/*     */     
/* 117 */     return Math.floorMod(l, 2147483647);
/*     */   }
/*     */ 
/*     */   
/*     */   private static int clearEvent(ServerCommandSource source, String eventName) throws CommandSyntaxException {
/* 122 */     int i = source.getServer().getSaveProperties().getMainWorldProperties().getScheduledEvents().remove(eventName);
/* 123 */     if (i == 0) {
/* 124 */       throw CLEARED_FAILURE_EXCEPTION.create(eventName);
/*     */     }
/* 126 */     source.sendFeedback(() -> Text.translatable("commands.schedule.cleared.success", new Object[] { Integer.valueOf(i), string }), true);
/* 127 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ScheduleCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */