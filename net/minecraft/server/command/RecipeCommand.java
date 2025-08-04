/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.RegistryKeyArgumentType;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class RecipeCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  20 */     dispatcher.register(
/*  21 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("recipe")
/*  22 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  23 */         .then(
/*  24 */           CommandManager.literal("give")
/*  25 */           .then((
/*  26 */             (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/*  27 */             .then(
/*  28 */               CommandManager.<T>argument("recipe", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.RECIPE))
/*     */ 
/*     */               
/*  31 */               .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Collections.singleton(RegistryKeyArgumentType.getRecipeEntry(context, "recipe"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  37 */             .then(
/*  38 */               CommandManager.literal("*")
/*     */ 
/*     */               
/*  41 */               .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), ((ServerCommandSource)context.getSource()).getServer().getRecipeManager().values()))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  47 */         .then(
/*  48 */           CommandManager.literal("take")
/*  49 */           .then((
/*  50 */             (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/*  51 */             .then(
/*  52 */               CommandManager.<T>argument("recipe", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.RECIPE))
/*     */ 
/*     */               
/*  55 */               .executes(context -> executeTake((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Collections.singleton(RegistryKeyArgumentType.getRecipeEntry(context, "recipe"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  61 */             .then(
/*  62 */               CommandManager.literal("*")
/*     */ 
/*     */               
/*  65 */               .executes(context -> executeTake((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), ((ServerCommandSource)context.getSource()).getServer().getRecipeManager().values()))))));
/*     */   }
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType GIVE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.recipe.give.failed"));
/*     */   
/*     */   private static final SimpleCommandExceptionType TAKE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.recipe.take.failed"));
/*     */ 
/*     */   
/*     */   private static int executeGive(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Collection<RecipeEntry<?>> recipes) throws CommandSyntaxException {
/*  75 */     int i = 0;
/*     */     
/*  77 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/*  78 */       i += serverPlayerEntity.unlockRecipes(recipes);
/*     */     }
/*     */     
/*  81 */     if (i == 0) {
/*  82 */       throw GIVE_FAILED_EXCEPTION.create();
/*     */     }
/*  84 */     if (targets.size() == 1) {
/*     */       
/*  86 */       source.sendFeedback(() -> Text.translatable("commands.recipe.give.success.single", new Object[] { Integer.valueOf(collection.size()), ((ServerPlayerEntity)collection2.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/*     */       
/*  89 */       source.sendFeedback(() -> Text.translatable("commands.recipe.give.success.multiple", new Object[] { Integer.valueOf(collection.size()), Integer.valueOf(collection2.size()) }), true);
/*     */     } 
/*     */     
/*  92 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeTake(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Collection<RecipeEntry<?>> recipes) throws CommandSyntaxException {
/*  97 */     int i = 0;
/*     */     
/*  99 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 100 */       i += serverPlayerEntity.lockRecipes(recipes);
/*     */     }
/*     */     
/* 103 */     if (i == 0) {
/* 104 */       throw TAKE_FAILED_EXCEPTION.create();
/*     */     }
/* 106 */     if (targets.size() == 1) {
/*     */       
/* 108 */       source.sendFeedback(() -> Text.translatable("commands.recipe.take.success.single", new Object[] { Integer.valueOf(collection.size()), ((ServerPlayerEntity)collection2.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/*     */       
/* 111 */       source.sendFeedback(() -> Text.translatable("commands.recipe.take.success.multiple", new Object[] { Integer.valueOf(collection.size()), Integer.valueOf(collection2.size()) }), true);
/*     */     } 
/*     */     
/* 114 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\RecipeCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */