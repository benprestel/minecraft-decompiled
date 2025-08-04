/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.GameVersion;
/*    */ import net.minecraft.resource.ResourceType;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class VersionCommand {
/*    */   private static final Text HEADER_TEXT = (Text)Text.translatable("commands.version.header");
/*    */   
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, boolean dedicated) {
/* 16 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("version").requires((Predicate)CommandManager.requirePermissionLevel(dedicated ? 2 : 0))).executes(context -> {
/*    */             ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*    */             serverCommandSource.sendMessage(HEADER_TEXT);
/*    */             Objects.requireNonNull(serverCommandSource);
/*    */             acceptInfo(serverCommandSource::sendMessage);
/*    */             return 1;
/*    */           }));
/*    */   } private static final Text STABLE_YES_TEXT = (Text)Text.translatable("commands.version.stable.yes"); private static final Text STABLE_NO_TEXT = (Text)Text.translatable("commands.version.stable.no");
/*    */   public static void acceptInfo(Consumer<Text> sender) {
/* 25 */     GameVersion gameVersion = SharedConstants.getGameVersion();
/* 26 */     sender.accept(Text.translatable("commands.version.id", new Object[] { gameVersion.id() }));
/* 27 */     sender.accept(Text.translatable("commands.version.name", new Object[] { gameVersion.name() }));
/* 28 */     sender.accept(Text.translatable("commands.version.data", new Object[] { Integer.valueOf(gameVersion.dataVersion().id()) }));
/* 29 */     sender.accept(Text.translatable("commands.version.series", new Object[] { gameVersion.dataVersion().series() }));
/* 30 */     sender.accept(Text.translatable("commands.version.protocol", new Object[] { Integer.valueOf(gameVersion.protocolVersion()), "0x" + Integer.toHexString(gameVersion.protocolVersion()) }));
/* 31 */     sender.accept(Text.translatable("commands.version.build_time", new Object[] { Text.of(gameVersion.buildTime()) }));
/* 32 */     sender.accept(Text.translatable("commands.version.pack.resource", new Object[] { Integer.valueOf(gameVersion.packVersion(ResourceType.CLIENT_RESOURCES)) }));
/* 33 */     sender.accept(Text.translatable("commands.version.pack.data", new Object[] { Integer.valueOf(gameVersion.packVersion(ResourceType.SERVER_DATA)) }));
/* 34 */     sender.accept(gameVersion.stable() ? STABLE_YES_TEXT : STABLE_NO_TEXT);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\VersionCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */