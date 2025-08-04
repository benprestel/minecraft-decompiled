/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.nio.file.Path;
/*    */ import net.minecraft.text.ClickEvent;
/*    */ import net.minecraft.text.HoverEvent;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.profiling.jfr.FlightProfiler;
/*    */ import net.minecraft.util.profiling.jfr.InstanceType;
/*    */ 
/*    */ public class JfrCommand {
/* 20 */   private static final SimpleCommandExceptionType JFR_START_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.jfr.start.failed")); private static final DynamicCommandExceptionType JFR_DUMP_FAILED_EXCEPTION; static { JFR_DUMP_FAILED_EXCEPTION = new DynamicCommandExceptionType(message -> Text.stringifiedTranslatable("commands.jfr.dump.failed", new Object[] { message })); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 27 */     dispatcher.register(
/* 28 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("jfr")
/* 29 */         .requires((Predicate)CommandManager.requirePermissionLevel(4)))
/* 30 */         .then(CommandManager.literal("start").executes(context -> executeStart((ServerCommandSource)context.getSource()))))
/* 31 */         .then(CommandManager.literal("stop").executes(context -> executeStop((ServerCommandSource)context.getSource()))));
/*    */   }
/*    */ 
/*    */   
/*    */   private static int executeStart(ServerCommandSource source) throws CommandSyntaxException {
/* 36 */     InstanceType instanceType = InstanceType.get(source.getServer());
/* 37 */     if (!FlightProfiler.INSTANCE.start(instanceType)) {
/* 38 */       throw JFR_START_FAILED_EXCEPTION.create();
/*    */     }
/* 40 */     source.sendFeedback(() -> Text.translatable("commands.jfr.started"), false);
/* 41 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   private static int executeStop(ServerCommandSource source) throws CommandSyntaxException {
/*    */     try {
/* 47 */       Path path = Paths.get(".", new String[0]).relativize(FlightProfiler.INSTANCE.stop().normalize());
/* 48 */       Path path2 = (!source.getServer().isRemote() || SharedConstants.isDevelopment) ? path.toAbsolutePath() : path;
/*    */ 
/*    */ 
/*    */       
/* 52 */       MutableText mutableText = Text.literal(path.toString()).formatted(Formatting.UNDERLINE).styled(style -> style.withClickEvent((ClickEvent)new ClickEvent.CopyToClipboard(path.toString())).withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.translatable("chat.copy.click"))));
/*    */ 
/*    */       
/* 55 */       source.sendFeedback(() -> Text.translatable("commands.jfr.stopped", new Object[] { text }), false);
/* 56 */       return 1;
/* 57 */     } catch (Throwable throwable) {
/* 58 */       throw JFR_DUMP_FAILED_EXCEPTION.create(throwable.getMessage());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\JfrCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */