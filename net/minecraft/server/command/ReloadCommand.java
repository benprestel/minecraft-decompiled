/*    */ package net.minecraft.server.command;
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.resource.ResourcePackManager;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.world.SaveProperties;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class ReloadCommand {
/*    */   public static void tryReloadDataPacks(Collection<String> dataPacks, ServerCommandSource source) {
/* 17 */     source.getServer().reloadResources(dataPacks).exceptionally(throwable -> {
/*    */           LOGGER.warn("Failed to execute reload", throwable);
/*    */           serverCommandSource.sendError((Text)Text.translatable("commands.reload.failure"));
/*    */           return null;
/*    */         });
/*    */   }
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private static Collection<String> findNewDataPacks(ResourcePackManager dataPackManager, SaveProperties saveProperties, Collection<String> enabledDataPacks) {
/* 25 */     dataPackManager.scanPacks();
/* 26 */     Collection<String> collection = Lists.newArrayList(enabledDataPacks);
/* 27 */     Collection<String> collection2 = saveProperties.getDataConfiguration().dataPacks().getDisabled();
/*    */     
/* 29 */     for (String string : dataPackManager.getIds()) {
/* 30 */       if (!collection2.contains(string) && !collection.contains(string)) {
/* 31 */         collection.add(string);
/*    */       }
/*    */     } 
/*    */     
/* 35 */     return collection;
/*    */   }
/*    */   
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 39 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("reload").requires((Predicate)CommandManager.requirePermissionLevel(2))).executes(context -> {
/*    */             ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*    */             MinecraftServer minecraftServer = serverCommandSource.getServer();
/*    */             ResourcePackManager resourcePackManager = minecraftServer.getDataPackManager();
/*    */             SaveProperties saveProperties = minecraftServer.getSaveProperties();
/*    */             Collection<String> collection = resourcePackManager.getEnabledIds();
/*    */             Collection<String> collection2 = findNewDataPacks(resourcePackManager, saveProperties, collection);
/*    */             serverCommandSource.sendFeedback((), true);
/*    */             tryReloadDataPacks(collection2, serverCommandSource);
/*    */             return 0;
/*    */           }));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ReloadCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */