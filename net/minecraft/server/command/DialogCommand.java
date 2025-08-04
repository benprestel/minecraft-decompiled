/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.RegistryEntryArgumentType;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class DialogCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/* 16 */     dispatcher.register(
/* 17 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("dialog")
/* 18 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 19 */         .then(
/* 20 */           CommandManager.literal("show")
/* 21 */           .then(
/* 22 */             CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/* 23 */             .then(
/* 24 */               CommandManager.<T>argument("dialog", (ArgumentType<T>)RegistryEntryArgumentType.dialog(registryAccess))
/*    */ 
/*    */               
/* 27 */               .executes(context -> executeShow((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), RegistryEntryArgumentType.getDialog(context, "dialog")))))))
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 33 */         .then(
/* 34 */           CommandManager.literal("clear")
/* 35 */           .then(
/* 36 */             CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/* 37 */             .executes(context -> executeClear((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int executeShow(ServerCommandSource source, Collection<ServerPlayerEntity> players, RegistryEntry<Dialog> dialog) {
/* 44 */     for (ServerPlayerEntity serverPlayerEntity : players) {
/* 45 */       serverPlayerEntity.openDialog(dialog);
/*    */     }
/*    */     
/* 48 */     if (players.size() == 1) {
/* 49 */       source.sendFeedback(() -> Text.translatable("commands.dialog.show.single", new Object[] { ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*    */     } else {
/* 51 */       source.sendFeedback(() -> Text.translatable("commands.dialog.show.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*    */     } 
/*    */     
/* 54 */     return players.size();
/*    */   }
/*    */   
/*    */   private static int executeClear(ServerCommandSource source, Collection<ServerPlayerEntity> players) {
/* 58 */     for (ServerPlayerEntity serverPlayerEntity : players) {
/* 59 */       serverPlayerEntity.networkHandler.sendPacket((Packet)ClearDialogS2CPacket.INSTANCE);
/*    */     }
/*    */     
/* 62 */     if (players.size() == 1) {
/* 63 */       source.sendFeedback(() -> Text.translatable("commands.dialog.clear.single", new Object[] { ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*    */     } else {
/* 65 */       source.sendFeedback(() -> Text.translatable("commands.dialog.clear.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*    */     } 
/*    */     
/* 68 */     return players.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DialogCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */