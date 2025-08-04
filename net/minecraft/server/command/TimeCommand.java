/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class TimeCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 11 */     dispatcher.register(
/* 12 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("time")
/* 13 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 14 */         .then((
/* 15 */           (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("set")
/* 16 */           .then(CommandManager.literal("day").executes(context -> executeSet((ServerCommandSource)context.getSource(), 1000))))
/* 17 */           .then(CommandManager.literal("noon").executes(context -> executeSet((ServerCommandSource)context.getSource(), 6000))))
/* 18 */           .then(CommandManager.literal("night").executes(context -> executeSet((ServerCommandSource)context.getSource(), 13000))))
/* 19 */           .then(CommandManager.literal("midnight").executes(context -> executeSet((ServerCommandSource)context.getSource(), 18000))))
/* 20 */           .then(
/* 21 */             CommandManager.<T>argument("time", (ArgumentType<T>)TimeArgumentType.time())
/* 22 */             .executes(context -> executeSet((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "time"))))))
/*    */ 
/*    */         
/* 25 */         .then(
/* 26 */           CommandManager.literal("add")
/* 27 */           .then(
/* 28 */             CommandManager.<T>argument("time", (ArgumentType<T>)TimeArgumentType.time())
/* 29 */             .executes(context -> executeAdd((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "time"))))))
/*    */ 
/*    */         
/* 32 */         .then((
/* 33 */           (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("query")
/* 34 */           .then(CommandManager.literal("daytime").executes(context -> executeQuery((ServerCommandSource)context.getSource(), getDayTime(((ServerCommandSource)context.getSource()).getWorld())))))
/* 35 */           .then(
/* 36 */             CommandManager.literal("gametime").executes(context -> executeQuery((ServerCommandSource)context.getSource(), (int)(((ServerCommandSource)context.getSource()).getWorld().getTime() % 2147483647L)))))
/*    */           
/* 38 */           .then(
/* 39 */             CommandManager.literal("day")
/* 40 */             .executes(context -> executeQuery((ServerCommandSource)context.getSource(), (int)(((ServerCommandSource)context.getSource()).getWorld().getTimeOfDay() / 24000L % 2147483647L))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int getDayTime(ServerWorld world) {
/* 47 */     return (int)(world.getTimeOfDay() % 24000L);
/*    */   }
/*    */   
/*    */   private static int executeQuery(ServerCommandSource source, int time) {
/* 51 */     source.sendFeedback(() -> Text.translatable("commands.time.query", new Object[] { Integer.valueOf(i) }), false);
/* 52 */     return time;
/*    */   }
/*    */   
/*    */   public static int executeSet(ServerCommandSource source, int time) {
/* 56 */     for (ServerWorld serverWorld : source.getServer().getWorlds()) {
/* 57 */       serverWorld.setTimeOfDay(time);
/*    */     }
/*    */     
/* 60 */     source.getServer().sendTimeUpdatePackets();
/* 61 */     source.sendFeedback(() -> Text.translatable("commands.time.set", new Object[] { Integer.valueOf(i) }), true);
/* 62 */     return getDayTime(source.getWorld());
/*    */   }
/*    */   
/*    */   public static int executeAdd(ServerCommandSource source, int time) {
/* 66 */     for (ServerWorld serverWorld : source.getServer().getWorlds()) {
/* 67 */       serverWorld.setTimeOfDay(serverWorld.getTimeOfDay() + time);
/*    */     }
/*    */     
/* 70 */     source.getServer().sendTimeUpdatePackets();
/* 71 */     int i = getDayTime(source.getWorld());
/* 72 */     source.sendFeedback(() -> Text.translatable("commands.time.set", new Object[] { Integer.valueOf(i) }), true);
/* 73 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TimeCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */