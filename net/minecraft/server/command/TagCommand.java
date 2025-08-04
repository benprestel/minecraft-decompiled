/*     */ package net.minecraft.server.command;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.Set;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ 
/*     */ public class TagCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  21 */     dispatcher.register(
/*  22 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("tag")
/*  23 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  24 */         .then((
/*  25 */           (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/*  26 */           .then(
/*  27 */             CommandManager.literal("add")
/*  28 */             .then(
/*  29 */               CommandManager.<T>argument("name", (ArgumentType<T>)StringArgumentType.word())
/*     */               
/*  31 */               .executes(context -> executeAdd((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), StringArgumentType.getString(context, "name"))))))
/*     */ 
/*     */ 
/*     */           
/*  35 */           .then(
/*  36 */             CommandManager.literal("remove")
/*  37 */             .then(
/*  38 */               CommandManager.<T>argument("name", (ArgumentType<T>)StringArgumentType.word())
/*  39 */               .suggests((context, builder) -> CommandSource.suggestMatching(getTags(EntityArgumentType.getEntities(context, "targets")), builder))
/*     */               
/*  41 */               .executes(context -> executeRemove((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), StringArgumentType.getString(context, "name"))))))
/*     */ 
/*     */ 
/*     */           
/*  45 */           .then(CommandManager.literal("list").executes(context -> executeList((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"))))));
/*     */   }
/*     */   private static final SimpleCommandExceptionType ADD_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.tag.add.failed"));
/*     */   private static final SimpleCommandExceptionType REMOVE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.tag.remove.failed"));
/*     */   
/*     */   private static Collection<String> getTags(Collection<? extends Entity> entities) {
/*  51 */     Set<String> set = Sets.newHashSet();
/*     */     
/*  53 */     for (Entity entity : entities) {
/*  54 */       set.addAll(entity.getCommandTags());
/*     */     }
/*     */     
/*  57 */     return set;
/*     */   }
/*     */   
/*     */   private static int executeAdd(ServerCommandSource source, Collection<? extends Entity> targets, String tag) throws CommandSyntaxException {
/*  61 */     int i = 0;
/*     */     
/*  63 */     for (Entity entity : targets) {
/*  64 */       if (entity.addCommandTag(tag)) {
/*  65 */         i++;
/*     */       }
/*     */     } 
/*     */     
/*  69 */     if (i == 0) {
/*  70 */       throw ADD_FAILED_EXCEPTION.create();
/*     */     }
/*  72 */     if (targets.size() == 1) {
/*  73 */       source.sendFeedback(() -> Text.translatable("commands.tag.add.success.single", new Object[] { string, ((Entity)collection.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/*  75 */       source.sendFeedback(() -> Text.translatable("commands.tag.add.success.multiple", new Object[] { string, Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/*  78 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeRemove(ServerCommandSource source, Collection<? extends Entity> targets, String tag) throws CommandSyntaxException {
/*  83 */     int i = 0;
/*     */     
/*  85 */     for (Entity entity : targets) {
/*  86 */       if (entity.removeCommandTag(tag)) {
/*  87 */         i++;
/*     */       }
/*     */     } 
/*     */     
/*  91 */     if (i == 0) {
/*  92 */       throw REMOVE_FAILED_EXCEPTION.create();
/*     */     }
/*  94 */     if (targets.size() == 1) {
/*  95 */       source.sendFeedback(() -> Text.translatable("commands.tag.remove.success.single", new Object[] { string, ((Entity)collection.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/*  97 */       source.sendFeedback(() -> Text.translatable("commands.tag.remove.success.multiple", new Object[] { string, Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 100 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeList(ServerCommandSource source, Collection<? extends Entity> targets) {
/* 105 */     Set<String> set = Sets.newHashSet();
/*     */     
/* 107 */     for (Entity entity : targets) {
/* 108 */       set.addAll(entity.getCommandTags());
/*     */     }
/*     */     
/* 111 */     if (targets.size() == 1) {
/* 112 */       Entity entity2 = targets.iterator().next();
/* 113 */       if (set.isEmpty()) {
/* 114 */         source.sendFeedback(() -> Text.translatable("commands.tag.list.single.empty", new Object[] { entity.getDisplayName() }), false);
/*     */       } else {
/* 116 */         source.sendFeedback(() -> Text.translatable("commands.tag.list.single.success", new Object[] { entity.getDisplayName(), Integer.valueOf(set.size()), Texts.joinOrdered(set) }), false);
/*     */       } 
/* 118 */     } else if (set.isEmpty()) {
/* 119 */       source.sendFeedback(() -> Text.translatable("commands.tag.list.multiple.empty", new Object[] { Integer.valueOf(collection.size()) }), false);
/*     */     } else {
/* 121 */       source.sendFeedback(() -> Text.translatable("commands.tag.list.multiple.success", new Object[] { Integer.valueOf(collection.size()), Integer.valueOf(set.size()), Texts.joinOrdered(set) }), false);
/*     */     } 
/*     */     
/* 124 */     return set.size();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TagCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */