/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import java.util.Collection;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.ItemPredicateArgumentType;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class ClearCommand {
/*    */   private static final DynamicCommandExceptionType FAILED_SINGLE_EXCEPTION;
/*    */   
/*    */   static {
/* 19 */     FAILED_SINGLE_EXCEPTION = new DynamicCommandExceptionType(playerName -> Text.stringifiedTranslatable("clear.failed.single", new Object[] { playerName }));
/*    */ 
/*    */     
/* 22 */     FAILED_MULTIPLE_EXCEPTION = new DynamicCommandExceptionType(playerCount -> Text.stringifiedTranslatable("clear.failed.multiple", new Object[] { playerCount }));
/*    */   }
/*    */   private static final DynamicCommandExceptionType FAILED_MULTIPLE_EXCEPTION;
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/* 26 */     dispatcher.register(
/* 27 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("clear")
/* 28 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 29 */         .executes(context -> execute((ServerCommandSource)context.getSource(), Collections.singleton(((ServerCommandSource)context.getSource()).getPlayerOrThrow()), ())))
/* 30 */         .then((
/* 31 */           (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/* 32 */           .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), ())))
/* 33 */           .then((
/* 34 */             (RequiredArgumentBuilder)CommandManager.<T>argument("item", (ArgumentType<T>)ItemPredicateArgumentType.itemPredicate(commandRegistryAccess))
/*    */ 
/*    */             
/* 37 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), (Predicate<ItemStack>)ItemPredicateArgumentType.getItemStackPredicate(context, "item"))))
/*    */ 
/*    */             
/* 40 */             .then(
/* 41 */               CommandManager.<T>argument("maxCount", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*    */ 
/*    */               
/* 44 */               .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), (Predicate<ItemStack>)ItemPredicateArgumentType.getItemStackPredicate(context, "item"), IntegerArgumentType.getInteger(context, "maxCount")))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int execute(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Predicate<ItemStack> item) throws CommandSyntaxException {
/* 57 */     return execute(source, targets, item, -1);
/*    */   }
/*    */   
/*    */   private static int execute(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Predicate<ItemStack> item, int maxCount) throws CommandSyntaxException {
/* 61 */     int i = 0;
/*    */     
/* 63 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 64 */       i += serverPlayerEntity.getInventory().remove(item, maxCount, (Inventory)serverPlayerEntity.playerScreenHandler.getCraftingInput());
/* 65 */       serverPlayerEntity.currentScreenHandler.sendContentUpdates();
/* 66 */       serverPlayerEntity.playerScreenHandler.onContentChanged((Inventory)serverPlayerEntity.getInventory());
/*    */     } 
/*    */     
/* 69 */     if (i == 0) {
/* 70 */       if (targets.size() == 1) {
/* 71 */         throw FAILED_SINGLE_EXCEPTION.create(((ServerPlayerEntity)targets.iterator().next()).getName());
/*    */       }
/* 73 */       throw FAILED_MULTIPLE_EXCEPTION.create(Integer.valueOf(targets.size()));
/*    */     } 
/*    */     
/* 76 */     int j = i;
/* 77 */     if (maxCount == 0) {
/* 78 */       if (targets.size() == 1) {
/* 79 */         source.sendFeedback(() -> Text.translatable("commands.clear.test.single", new Object[] { Integer.valueOf(i), ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*    */       } else {
/* 81 */         source.sendFeedback(() -> Text.translatable("commands.clear.test.multiple", new Object[] { Integer.valueOf(i), Integer.valueOf(collection.size()) }), true);
/*    */       } 
/* 83 */     } else if (targets.size() == 1) {
/* 84 */       source.sendFeedback(() -> Text.translatable("commands.clear.success.single", new Object[] { Integer.valueOf(i), ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*    */     } else {
/* 86 */       source.sendFeedback(() -> Text.translatable("commands.clear.success.multiple", new Object[] { Integer.valueOf(i), Integer.valueOf(collection.size()) }), true);
/*    */     } 
/*    */     
/* 89 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ClearCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */