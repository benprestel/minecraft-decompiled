/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.command.argument.ColorArgumentType;
/*     */ import net.minecraft.command.argument.HexColorArgumentType;
/*     */ import net.minecraft.command.argument.IdentifierArgumentType;
/*     */ import net.minecraft.command.argument.WaypointArgument;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.ClickEvent;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.world.waypoint.ServerWaypoint;
/*     */ import net.minecraft.world.waypoint.Waypoint;
/*     */ import net.minecraft.world.waypoint.WaypointStyle;
/*     */ import net.minecraft.world.waypoint.WaypointStyles;
/*     */ 
/*     */ public class WaypointCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  31 */     dispatcher.register(
/*  32 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("waypoint")
/*  33 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  34 */         .then(CommandManager.literal("list").executes(context -> executeList((ServerCommandSource)context.getSource()))))
/*  35 */         .then(
/*  36 */           CommandManager.literal("modify")
/*  37 */           .then((
/*  38 */             (RequiredArgumentBuilder)CommandManager.<T>argument("waypoint", (ArgumentType<T>)EntityArgumentType.entity())
/*  39 */             .then((
/*  40 */               (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("color")
/*  41 */               .then(
/*  42 */                 CommandManager.<T>argument("color", (ArgumentType<T>)ColorArgumentType.color())
/*     */                 
/*  44 */                 .executes(context -> executeColor((ServerCommandSource)context.getSource(), WaypointArgument.getWaypoint(context, "waypoint"), ColorArgumentType.getColor(context, "color")))))
/*     */ 
/*     */               
/*  47 */               .then(
/*     */                 
/*  49 */                 CommandManager.literal("hex").then(
/*  50 */                   CommandManager.<T>argument("color", (ArgumentType<T>)HexColorArgumentType.hexColor())
/*     */ 
/*     */                   
/*  53 */                   .executes(context -> executeColor((ServerCommandSource)context.getSource(), WaypointArgument.getWaypoint(context, "waypoint"), HexColorArgumentType.getArgbColor(context, "color"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  58 */               .then(CommandManager.literal("reset").executes(context -> executeReset((ServerCommandSource)context.getSource(), WaypointArgument.getWaypoint(context, "waypoint"))))))
/*     */             
/*  60 */             .then((
/*  61 */               (LiteralArgumentBuilder)CommandManager.literal("style")
/*  62 */               .then(
/*  63 */                 CommandManager.literal("reset")
/*  64 */                 .executes(context -> executeStyle((ServerCommandSource)context.getSource(), WaypointArgument.getWaypoint(context, "waypoint"), WaypointStyles.DEFAULT))))
/*     */               
/*  66 */               .then(
/*  67 */                 CommandManager.literal("set")
/*  68 */                 .then(
/*  69 */                   CommandManager.<T>argument("style", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*     */ 
/*     */                   
/*  72 */                   .executes(context -> executeStyle((ServerCommandSource)context.getSource(), WaypointArgument.getWaypoint(context, "waypoint"), RegistryKey.of(WaypointStyles.REGISTRY, IdentifierArgumentType.getIdentifier(context, "style"))))))))));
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
/*     */   private static int executeStyle(ServerCommandSource source, ServerWaypoint waypoint, RegistryKey<WaypointStyle> style) {
/*  86 */     updateWaypointConfig(source, waypoint, config -> config.style = registryKey);
/*  87 */     source.sendFeedback(() -> Text.translatable("commands.waypoint.modify.style"), false);
/*  88 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeColor(ServerCommandSource source, ServerWaypoint waypoint, Formatting color) {
/*  92 */     updateWaypointConfig(source, waypoint, config -> config.color = Optional.of(formatting.getColorValue()));
/*  93 */     source.sendFeedback(() -> Text.translatable("commands.waypoint.modify.color", new Object[] { Text.literal(formatting.getName()).formatted(formatting) }), false);
/*  94 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeColor(ServerCommandSource source, ServerWaypoint waypoint, Integer color) {
/*  98 */     updateWaypointConfig(source, waypoint, config -> config.color = Optional.of(integer));
/*     */     
/* 100 */     source.sendFeedback(() -> Text.translatable("commands.waypoint.modify.color", new Object[] { Text.literal(String.format("%06X", new Object[] { Integer.valueOf(ColorHelper.withAlpha(0, integer.intValue())) })).withColor(integer.intValue()) }), false);
/*     */     
/* 102 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeReset(ServerCommandSource source, ServerWaypoint waypoint) {
/* 106 */     updateWaypointConfig(source, waypoint, config -> config.color = Optional.empty());
/* 107 */     source.sendFeedback(() -> Text.translatable("commands.waypoint.modify.color.reset"), false);
/* 108 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeList(ServerCommandSource source) {
/* 112 */     ServerWorld serverWorld = source.getWorld();
/* 113 */     Set<ServerWaypoint> set = serverWorld.getWaypointHandler().getWaypoints();
/* 114 */     String string = serverWorld.getRegistryKey().getValue().toString();
/* 115 */     if (set.isEmpty()) {
/* 116 */       source.sendFeedback(() -> Text.translatable("commands.waypoint.list.empty", new Object[] { string }), false);
/* 117 */       return 0;
/*     */     } 
/* 119 */     Text text = Texts.join(set.stream().map(waypoint -> {
/*     */             if (waypoint instanceof LivingEntity) {
/*     */               LivingEntity livingEntity = (LivingEntity)waypoint;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               BlockPos blockPos = livingEntity.getBlockPos();
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               return livingEntity.getStyledDisplayName().copy().styled(());
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             return Text.literal(waypoint.toString());
/* 139 */           }).toList(), Function.identity());
/*     */ 
/*     */     
/* 142 */     source.sendFeedback(() -> Text.translatable("commands.waypoint.list.success", new Object[] { Integer.valueOf(set.size()), string, text }), false);
/* 143 */     return set.size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static void updateWaypointConfig(ServerCommandSource source, ServerWaypoint waypoint, Consumer<Waypoint.Config> configConsumer) {
/* 148 */     ServerWorld serverWorld = source.getWorld();
/* 149 */     serverWorld.getWaypointHandler().onUntrack(waypoint);
/* 150 */     configConsumer.accept(waypoint.getWaypointConfig());
/* 151 */     serverWorld.getWaypointHandler().onTrack(waypoint);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\WaypointCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */