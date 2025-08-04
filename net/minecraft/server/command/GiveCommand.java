/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.ItemStackArgument;
/*     */ import net.minecraft.command.argument.ItemStackArgumentType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class GiveCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/*  22 */     dispatcher.register(
/*  23 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("give")
/*  24 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  25 */         .then(
/*  26 */           CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/*  27 */           .then((
/*  28 */             (RequiredArgumentBuilder)CommandManager.<T>argument("item", (ArgumentType<T>)ItemStackArgumentType.itemStack(commandRegistryAccess))
/*     */ 
/*     */             
/*  31 */             .executes(context -> execute((ServerCommandSource)context.getSource(), ItemStackArgumentType.getItemStackArgument(context, "item"), EntityArgumentType.getPlayers(context, "targets"), 1)))
/*     */ 
/*     */             
/*  34 */             .then(
/*  35 */               CommandManager.<T>argument("count", (ArgumentType<T>)IntegerArgumentType.integer(1))
/*     */ 
/*     */               
/*  38 */               .executes(context -> execute((ServerCommandSource)context.getSource(), ItemStackArgumentType.getItemStackArgument(context, "item"), EntityArgumentType.getPlayers(context, "targets"), IntegerArgumentType.getInteger(context, "count")))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int MAX_STACKS = 100;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, ItemStackArgument item, Collection<ServerPlayerEntity> targets, int count) throws CommandSyntaxException {
/*  51 */     ItemStack itemStack = item.createStack(1, false);
/*  52 */     int i = itemStack.getMaxCount();
/*  53 */     int j = i * 100;
/*  54 */     if (count > j) {
/*  55 */       source.sendError((Text)Text.translatable("commands.give.failed.toomanyitems", new Object[] { Integer.valueOf(j), itemStack.toHoverableText() }));
/*  56 */       return 0;
/*     */     } 
/*  58 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/*  59 */       int k = count;
/*     */       
/*  61 */       while (k > 0) {
/*  62 */         int l = Math.min(i, k);
/*  63 */         k -= l;
/*  64 */         ItemStack itemStack2 = item.createStack(l, false);
/*  65 */         boolean bl = serverPlayerEntity.getInventory().insertStack(itemStack2);
/*  66 */         if (!bl || !itemStack2.isEmpty()) {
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  85 */           ItemEntity itemEntity1 = serverPlayerEntity.dropItem(itemStack2, false);
/*  86 */           if (itemEntity1 != null) {
/*  87 */             itemEntity1.resetPickupDelay();
/*  88 */             itemEntity1.setOwner(serverPlayerEntity.getUuid());
/*     */           }  continue;
/*     */         }  ItemEntity itemEntity = serverPlayerEntity.dropItem(itemStack, false); if (itemEntity != null)
/*     */           itemEntity.setDespawnImmediately();  serverPlayerEntity.getWorld().playSound(null, serverPlayerEntity.getX(), serverPlayerEntity.getY(), serverPlayerEntity.getZ(), SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.PLAYERS, 0.2F, ((serverPlayerEntity.getRandom().nextFloat() - serverPlayerEntity.getRandom().nextFloat()) * 0.7F + 1.0F) * 2.0F); serverPlayerEntity.currentScreenHandler.sendContentUpdates();
/*     */       } 
/*     */     } 
/*  94 */     if (targets.size() == 1) {
/*     */ 
/*     */       
/*  97 */       source.sendFeedback(() -> Text.translatable("commands.give.success.single", new Object[] { Integer.valueOf(i), itemStack.toHoverableText(), ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 102 */       source.sendFeedback(() -> Text.translatable("commands.give.success.single", new Object[] { Integer.valueOf(i), itemStack.toHoverableText(), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 105 */     return targets.size();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\GiveCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */