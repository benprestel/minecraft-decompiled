/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.command.argument.TimeArgumentType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public class WeatherCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 14 */     dispatcher.register(
/* 15 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("weather")
/* 16 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 17 */         .then((
/* 18 */           (LiteralArgumentBuilder)CommandManager.literal("clear")
/* 19 */           .executes(context -> executeClear((ServerCommandSource)context.getSource(), -1)))
/* 20 */           .then(
/* 21 */             CommandManager.<T>argument("duration", (ArgumentType<T>)TimeArgumentType.time(1))
/* 22 */             .executes(context -> executeClear((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "duration"))))))
/*    */ 
/*    */         
/* 25 */         .then((
/* 26 */           (LiteralArgumentBuilder)CommandManager.literal("rain")
/* 27 */           .executes(context -> executeRain((ServerCommandSource)context.getSource(), -1)))
/* 28 */           .then(
/* 29 */             CommandManager.<T>argument("duration", (ArgumentType<T>)TimeArgumentType.time(1))
/* 30 */             .executes(context -> executeRain((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "duration"))))))
/*    */ 
/*    */         
/* 33 */         .then((
/* 34 */           (LiteralArgumentBuilder)CommandManager.literal("thunder")
/* 35 */           .executes(context -> executeThunder((ServerCommandSource)context.getSource(), -1)))
/* 36 */           .then(
/* 37 */             CommandManager.<T>argument("duration", (ArgumentType<T>)TimeArgumentType.time(1))
/* 38 */             .executes(context -> executeThunder((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "duration"))))));
/*    */   }
/*    */ 
/*    */   
/*    */   private static final int DEFAULT_DURATION = -1;
/*    */   
/*    */   private static int processDuration(ServerCommandSource source, int duration, IntProvider provider) {
/* 45 */     return (duration == -1) ? provider.get(source.getServer().getOverworld().getRandom()) : duration;
/*    */   }
/*    */   
/*    */   private static int executeClear(ServerCommandSource source, int duration) {
/* 49 */     source.getServer().getOverworld().setWeather(processDuration(source, duration, ServerWorld.CLEAR_WEATHER_DURATION_PROVIDER), 0, false, false);
/* 50 */     source.sendFeedback(() -> Text.translatable("commands.weather.set.clear"), true);
/* 51 */     return duration;
/*    */   }
/*    */   
/*    */   private static int executeRain(ServerCommandSource source, int duration) {
/* 55 */     source.getServer().getOverworld().setWeather(0, processDuration(source, duration, ServerWorld.RAIN_WEATHER_DURATION_PROVIDER), true, false);
/* 56 */     source.sendFeedback(() -> Text.translatable("commands.weather.set.rain"), true);
/* 57 */     return duration;
/*    */   }
/*    */   
/*    */   private static int executeThunder(ServerCommandSource source, int duration) {
/* 61 */     source.getServer().getOverworld().setWeather(0, processDuration(source, duration, ServerWorld.THUNDER_WEATHER_DURATION_PROVIDER), true, true);
/* 62 */     source.sendFeedback(() -> Text.translatable("commands.weather.set.thunder"), true);
/* 63 */     return duration;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\WeatherCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */