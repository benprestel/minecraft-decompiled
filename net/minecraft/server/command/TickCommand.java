/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Locale;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.server.ServerTickManager;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class TickCommand {
/*     */   private static final float MAX_TICK_RATE = 10000.0F;
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  19 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("tick")
/*     */         
/*  21 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/*  22 */         .then(CommandManager.literal("query").executes(context -> executeQuery((ServerCommandSource)context.getSource()))))
/*  23 */         .then(CommandManager.literal("rate")
/*     */           
/*  25 */           .then(CommandManager.<T>argument("rate", (ArgumentType<T>)FloatArgumentType.floatArg(1.0F, 10000.0F))
/*     */             
/*  27 */             .suggests((context, suggestionsBuilder) -> CommandSource.suggestMatching(new String[] { DEFAULT_TICK_RATE_STRING
/*  28 */                 }, suggestionsBuilder)).executes(context -> executeRate((ServerCommandSource)context.getSource(), FloatArgumentType.getFloat(context, "rate"))))))
/*     */ 
/*     */         
/*  31 */         .then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("step")
/*     */           
/*  33 */           .executes(context -> executeStep((ServerCommandSource)context.getSource(), 1)))
/*  34 */           .then(CommandManager.literal("stop").executes(context -> executeStopStep((ServerCommandSource)context.getSource()))))
/*  35 */           .then(CommandManager.<T>argument("time", (ArgumentType<T>)TimeArgumentType.time(1))
/*     */             
/*  37 */             .suggests((context, suggestionsBuilder) -> CommandSource.suggestMatching(new String[] { "1t", "1s"
/*  38 */                 }, suggestionsBuilder)).executes(context -> executeStep((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "time"))))))
/*     */ 
/*     */         
/*  41 */         .then(((LiteralArgumentBuilder)CommandManager.literal("sprint")
/*     */           
/*  43 */           .then(CommandManager.literal("stop").executes(context -> executeStopSprint((ServerCommandSource)context.getSource()))))
/*  44 */           .then(CommandManager.<T>argument("time", (ArgumentType<T>)TimeArgumentType.time(1))
/*     */             
/*  46 */             .suggests((context, suggestionsBuilder) -> CommandSource.suggestMatching(new String[] { "60s", "1d", "3d"
/*  47 */                 }, suggestionsBuilder)).executes(context -> executeSprint((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "time"))))))
/*     */ 
/*     */         
/*  50 */         .then(CommandManager.literal("unfreeze").executes(context -> executeFreeze((ServerCommandSource)context.getSource(), false))))
/*  51 */         .then(CommandManager.literal("freeze").executes(context -> executeFreeze((ServerCommandSource)context.getSource(), true))));
/*     */   }
/*     */   private static final String DEFAULT_TICK_RATE_STRING = String.valueOf(20);
/*     */   
/*     */   private static String format(long nanos) {
/*  56 */     return String.format(Locale.ROOT, "%.1f", new Object[] { Float.valueOf((float)nanos / (float)TimeHelper.MILLI_IN_NANOS) });
/*     */   }
/*     */   
/*     */   private static int executeRate(ServerCommandSource source, float rate) {
/*  60 */     ServerTickManager serverTickManager = source.getServer().getTickManager();
/*  61 */     serverTickManager.setTickRate(rate);
/*  62 */     String string = String.format(Locale.ROOT, "%.1f", new Object[] { Float.valueOf(rate) });
/*  63 */     source.sendFeedback(() -> Text.translatable("commands.tick.rate.success", new Object[] { string }), true);
/*  64 */     return (int)rate;
/*     */   }
/*     */   
/*     */   private static int executeQuery(ServerCommandSource source) {
/*  68 */     ServerTickManager serverTickManager = source.getServer().getTickManager();
/*  69 */     String string = format(source.getServer().getAverageNanosPerTick());
/*  70 */     float f = serverTickManager.getTickRate();
/*  71 */     String string2 = String.format(Locale.ROOT, "%.1f", new Object[] { Float.valueOf(f) });
/*  72 */     if (serverTickManager.isSprinting()) {
/*  73 */       source.sendFeedback(() -> Text.translatable("commands.tick.status.sprinting"), false);
/*  74 */       source.sendFeedback(() -> Text.translatable("commands.tick.query.rate.sprinting", new Object[] { string, string2 }), false);
/*     */     } else {
/*  76 */       if (serverTickManager.isFrozen()) {
/*  77 */         source.sendFeedback(() -> Text.translatable("commands.tick.status.frozen"), false);
/*  78 */       } else if (serverTickManager.getNanosPerTick() < source.getServer().getAverageNanosPerTick()) {
/*  79 */         source.sendFeedback(() -> Text.translatable("commands.tick.status.lagging"), false);
/*     */       } else {
/*  81 */         source.sendFeedback(() -> Text.translatable("commands.tick.status.running"), false);
/*     */       } 
/*     */       
/*  84 */       String string3 = format(serverTickManager.getNanosPerTick());
/*  85 */       source.sendFeedback(() -> Text.translatable("commands.tick.query.rate.running", new Object[] { string, string2, string3 }), false);
/*     */     } 
/*     */     
/*  88 */     long[] ls = Arrays.copyOf(source.getServer().getTickTimes(), (source.getServer().getTickTimes()).length);
/*  89 */     Arrays.sort(ls);
/*  90 */     String string4 = format(ls[ls.length / 2]);
/*  91 */     String string5 = format(ls[(int)(ls.length * 0.95D)]);
/*  92 */     String string6 = format(ls[(int)(ls.length * 0.99D)]);
/*  93 */     source.sendFeedback(() -> Text.translatable("commands.tick.query.percentiles", new Object[] { string, string2, string3, Integer.valueOf(ls.length) }), false);
/*  94 */     return (int)f;
/*     */   }
/*     */   
/*     */   private static int executeSprint(ServerCommandSource source, int ticks) {
/*  98 */     boolean bl = source.getServer().getTickManager().startSprint(ticks);
/*  99 */     if (bl) {
/* 100 */       source.sendFeedback(() -> Text.translatable("commands.tick.sprint.stop.success"), true);
/*     */     }
/*     */     
/* 103 */     source.sendFeedback(() -> Text.translatable("commands.tick.status.sprinting"), true);
/* 104 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeFreeze(ServerCommandSource source, boolean frozen) {
/* 108 */     ServerTickManager serverTickManager = source.getServer().getTickManager();
/* 109 */     if (frozen) {
/* 110 */       if (serverTickManager.isSprinting()) {
/* 111 */         serverTickManager.stopSprinting();
/*     */       }
/*     */       
/* 114 */       if (serverTickManager.isStepping()) {
/* 115 */         serverTickManager.stopStepping();
/*     */       }
/*     */     } 
/*     */     
/* 119 */     serverTickManager.setFrozen(frozen);
/* 120 */     if (frozen) {
/* 121 */       source.sendFeedback(() -> Text.translatable("commands.tick.status.frozen"), true);
/*     */     } else {
/* 123 */       source.sendFeedback(() -> Text.translatable("commands.tick.status.running"), true);
/*     */     } 
/*     */     
/* 126 */     return frozen ? 1 : 0;
/*     */   }
/*     */   
/*     */   private static int executeStep(ServerCommandSource source, int steps) {
/* 130 */     ServerTickManager serverTickManager = source.getServer().getTickManager();
/* 131 */     boolean bl = serverTickManager.step(steps);
/* 132 */     if (bl) {
/* 133 */       source.sendFeedback(() -> Text.translatable("commands.tick.step.success", new Object[] { Integer.valueOf(i) }), true);
/*     */     } else {
/* 135 */       source.sendError((Text)Text.translatable("commands.tick.step.fail"));
/*     */     } 
/*     */     
/* 138 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeStopStep(ServerCommandSource source) {
/* 142 */     ServerTickManager serverTickManager = source.getServer().getTickManager();
/* 143 */     boolean bl = serverTickManager.stopStepping();
/* 144 */     if (bl) {
/* 145 */       source.sendFeedback(() -> Text.translatable("commands.tick.step.stop.success"), true);
/* 146 */       return 1;
/*     */     } 
/* 148 */     source.sendError((Text)Text.translatable("commands.tick.step.stop.fail"));
/* 149 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeStopSprint(ServerCommandSource source) {
/* 154 */     ServerTickManager serverTickManager = source.getServer().getTickManager();
/* 155 */     boolean bl = serverTickManager.stopSprinting();
/* 156 */     if (bl) {
/* 157 */       source.sendFeedback(() -> Text.translatable("commands.tick.sprint.stop.success"), true);
/* 158 */       return 1;
/*     */     } 
/* 160 */     source.sendError((Text)Text.translatable("commands.tick.sprint.stop.fail"));
/* 161 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TickCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */