/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*     */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.Locale;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.argument.Vec2ArgumentType;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.world.border.WorldBorder;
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
/*     */ public class WorldBorderCommand
/*     */ {
/*     */   private static final SimpleCommandExceptionType CENTER_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.center.failed"));
/*     */   private static final SimpleCommandExceptionType SET_FAILED_NO_CHANGE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.set.failed.nochange"));
/*     */   private static final SimpleCommandExceptionType SET_FAILED_SMALL_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.set.failed.small"));
/*     */   private static final SimpleCommandExceptionType SET_FAILED_BIG_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.set.failed.big", new Object[] { Double.valueOf(5.9999968E7D) }));
/*     */   private static final SimpleCommandExceptionType SET_FAILED_FAR_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.set.failed.far", new Object[] { Double.valueOf(2.9999984E7D) }));
/*     */   private static final SimpleCommandExceptionType WARNING_TIME_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.warning.time.failed"));
/*     */   private static final SimpleCommandExceptionType WARNING_DISTANCE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.warning.distance.failed"));
/*     */   private static final SimpleCommandExceptionType DAMAGE_BUFFER_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.damage.buffer.failed"));
/*     */   private static final SimpleCommandExceptionType DAMAGE_AMOUNT_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.worldborder.damage.amount.failed"));
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  46 */     dispatcher.register(
/*  47 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("worldborder")
/*  48 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  49 */         .then(
/*  50 */           CommandManager.literal("add")
/*  51 */           .then((
/*  52 */             (RequiredArgumentBuilder)CommandManager.<T>argument("distance", (ArgumentType<T>)DoubleArgumentType.doubleArg(-5.9999968E7D, 5.9999968E7D))
/*     */ 
/*     */             
/*  55 */             .executes(context -> executeSet((ServerCommandSource)context.getSource(), ((ServerCommandSource)context.getSource()).getWorld().getWorldBorder().getSize() + DoubleArgumentType.getDouble(context, "distance"), 0L)))
/*     */ 
/*     */             
/*  58 */             .then(
/*  59 */               CommandManager.<T>argument("time", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*     */ 
/*     */               
/*  62 */               .executes(context -> executeSet((ServerCommandSource)context.getSource(), ((ServerCommandSource)context.getSource()).getWorld().getWorldBorder().getSize() + DoubleArgumentType.getDouble(context, "distance"), ((ServerCommandSource)context.getSource()).getWorld().getWorldBorder().getSizeLerpTime() + IntegerArgumentType.getInteger(context, "time") * 1000L))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  70 */         .then(
/*  71 */           CommandManager.literal("set")
/*  72 */           .then((
/*  73 */             (RequiredArgumentBuilder)CommandManager.<T>argument("distance", (ArgumentType<T>)DoubleArgumentType.doubleArg(-5.9999968E7D, 5.9999968E7D))
/*  74 */             .executes(context -> executeSet((ServerCommandSource)context.getSource(), DoubleArgumentType.getDouble(context, "distance"), 0L)))
/*  75 */             .then(
/*  76 */               CommandManager.<T>argument("time", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*     */ 
/*     */               
/*  79 */               .executes(context -> executeSet((ServerCommandSource)context.getSource(), DoubleArgumentType.getDouble(context, "distance"), IntegerArgumentType.getInteger(context, "time") * 1000L))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  85 */         .then(
/*  86 */           CommandManager.literal("center")
/*  87 */           .then(
/*  88 */             CommandManager.<T>argument("pos", (ArgumentType<T>)Vec2ArgumentType.vec2())
/*  89 */             .executes(context -> executeCenter((ServerCommandSource)context.getSource(), Vec2ArgumentType.getVec2(context, "pos"))))))
/*     */ 
/*     */         
/*  92 */         .then((
/*  93 */           (LiteralArgumentBuilder)CommandManager.literal("damage")
/*  94 */           .then(
/*  95 */             CommandManager.literal("amount")
/*  96 */             .then(
/*  97 */               CommandManager.<T>argument("damagePerBlock", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F))
/*  98 */               .executes(context -> executeDamage((ServerCommandSource)context.getSource(), FloatArgumentType.getFloat(context, "damagePerBlock"))))))
/*     */ 
/*     */           
/* 101 */           .then(
/* 102 */             CommandManager.literal("buffer")
/* 103 */             .then(
/* 104 */               CommandManager.<T>argument("distance", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F))
/* 105 */               .executes(context -> executeBuffer((ServerCommandSource)context.getSource(), FloatArgumentType.getFloat(context, "distance")))))))
/*     */ 
/*     */ 
/*     */         
/* 109 */         .then(CommandManager.literal("get").executes(context -> executeGet((ServerCommandSource)context.getSource()))))
/* 110 */         .then((
/* 111 */           (LiteralArgumentBuilder)CommandManager.literal("warning")
/* 112 */           .then(
/* 113 */             CommandManager.literal("distance")
/* 114 */             .then(
/* 115 */               CommandManager.<T>argument("distance", (ArgumentType<T>)IntegerArgumentType.integer(0))
/* 116 */               .executes(context -> executeWarningDistance((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "distance"))))))
/*     */ 
/*     */           
/* 119 */           .then(
/* 120 */             CommandManager.literal("time")
/* 121 */             .then(
/* 122 */               CommandManager.<T>argument("time", (ArgumentType<T>)IntegerArgumentType.integer(0))
/* 123 */               .executes(context -> executeWarningTime((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "time")))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeBuffer(ServerCommandSource source, float distance) throws CommandSyntaxException {
/* 131 */     WorldBorder worldBorder = source.getServer().getOverworld().getWorldBorder();
/* 132 */     if (worldBorder.getSafeZone() == distance) {
/* 133 */       throw DAMAGE_BUFFER_FAILED_EXCEPTION.create();
/*     */     }
/* 135 */     worldBorder.setSafeZone(distance);
/* 136 */     source.sendFeedback(() -> Text.translatable("commands.worldborder.damage.buffer.success", new Object[] { String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(f) }) }), true);
/* 137 */     return (int)distance;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeDamage(ServerCommandSource source, float damagePerBlock) throws CommandSyntaxException {
/* 142 */     WorldBorder worldBorder = source.getServer().getOverworld().getWorldBorder();
/* 143 */     if (worldBorder.getDamagePerBlock() == damagePerBlock) {
/* 144 */       throw DAMAGE_AMOUNT_FAILED_EXCEPTION.create();
/*     */     }
/* 146 */     worldBorder.setDamagePerBlock(damagePerBlock);
/* 147 */     source.sendFeedback(() -> Text.translatable("commands.worldborder.damage.amount.success", new Object[] { String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(f) }) }), true);
/* 148 */     return (int)damagePerBlock;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeWarningTime(ServerCommandSource source, int time) throws CommandSyntaxException {
/* 153 */     WorldBorder worldBorder = source.getServer().getOverworld().getWorldBorder();
/* 154 */     if (worldBorder.getWarningTime() == time) {
/* 155 */       throw WARNING_TIME_FAILED_EXCEPTION.create();
/*     */     }
/* 157 */     worldBorder.setWarningTime(time);
/* 158 */     source.sendFeedback(() -> Text.translatable("commands.worldborder.warning.time.success", new Object[] { Integer.valueOf(i) }), true);
/* 159 */     return time;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeWarningDistance(ServerCommandSource source, int distance) throws CommandSyntaxException {
/* 164 */     WorldBorder worldBorder = source.getServer().getOverworld().getWorldBorder();
/* 165 */     if (worldBorder.getWarningBlocks() == distance) {
/* 166 */       throw WARNING_DISTANCE_FAILED_EXCEPTION.create();
/*     */     }
/* 168 */     worldBorder.setWarningBlocks(distance);
/* 169 */     source.sendFeedback(() -> Text.translatable("commands.worldborder.warning.distance.success", new Object[] { Integer.valueOf(i) }), true);
/* 170 */     return distance;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeGet(ServerCommandSource source) {
/* 175 */     double d = source.getServer().getOverworld().getWorldBorder().getSize();
/* 176 */     source.sendFeedback(() -> Text.translatable("commands.worldborder.get", new Object[] { String.format(Locale.ROOT, "%.0f", new Object[] { Double.valueOf(d) }) }), false);
/* 177 */     return MathHelper.floor(d + 0.5D);
/*     */   }
/*     */   
/*     */   private static int executeCenter(ServerCommandSource source, Vec2f pos) throws CommandSyntaxException {
/* 181 */     WorldBorder worldBorder = source.getServer().getOverworld().getWorldBorder();
/* 182 */     if (worldBorder.getCenterX() == pos.x && worldBorder.getCenterZ() == pos.y)
/* 183 */       throw CENTER_FAILED_EXCEPTION.create(); 
/* 184 */     if (Math.abs(pos.x) > 2.9999984E7D || Math.abs(pos.y) > 2.9999984E7D)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 191 */       throw SET_FAILED_FAR_EXCEPTION.create(); } 
/*     */     worldBorder.setCenter(pos.x, pos.y);
/*     */     source.sendFeedback(() -> Text.translatable("commands.worldborder.center.success", new Object[] { String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(vec2f.x) }), String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(vec2f.y) }) }), true);
/*     */     return 0;
/*     */   } private static int executeSet(ServerCommandSource source, double distance, long time) throws CommandSyntaxException {
/* 196 */     WorldBorder worldBorder = source.getServer().getOverworld().getWorldBorder();
/* 197 */     double d = worldBorder.getSize();
/* 198 */     if (d == distance)
/* 199 */       throw SET_FAILED_NO_CHANGE_EXCEPTION.create(); 
/* 200 */     if (distance < 1.0D)
/* 201 */       throw SET_FAILED_SMALL_EXCEPTION.create(); 
/* 202 */     if (distance > 5.9999968E7D) {
/* 203 */       throw SET_FAILED_BIG_EXCEPTION.create();
/*     */     }
/* 205 */     if (time > 0L) {
/* 206 */       worldBorder.interpolateSize(d, distance, time);
/* 207 */       if (distance > d) {
/*     */         
/* 209 */         source.sendFeedback(() -> Text.translatable("commands.worldborder.set.grow", new Object[] { String.format(Locale.ROOT, "%.1f", new Object[] { Double.valueOf(d) }), Long.toString(l / 1000L) }), true);
/*     */       }
/*     */       else {
/*     */         
/* 213 */         source.sendFeedback(() -> Text.translatable("commands.worldborder.set.shrink", new Object[] { String.format(Locale.ROOT, "%.1f", new Object[] { Double.valueOf(d) }), Long.toString(l / 1000L) }), true);
/*     */       } 
/*     */     } else {
/*     */       
/* 217 */       worldBorder.setSize(distance);
/* 218 */       source.sendFeedback(() -> Text.translatable("commands.worldborder.set.immediate", new Object[] { String.format(Locale.ROOT, "%.1f", new Object[] { Double.valueOf(d) }) }), true);
/*     */     } 
/*     */     
/* 221 */     return (int)(distance - d);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\WorldBorderCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */