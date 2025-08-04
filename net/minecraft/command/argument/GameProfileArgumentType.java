/*     */ package net.minecraft.command.argument;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.EntitySelector;
/*     */ import net.minecraft.command.EntitySelectorReader;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class GameProfileArgumentType implements ArgumentType<GameProfileArgumentType.GameProfileArgument> {
/*     */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "Player", "0123", "dd12be42-52a9-4a91-a8a1-11c01849e498", "@e" });
/*     */   public static final SimpleCommandExceptionType UNKNOWN_PLAYER_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.player.unknown"));
/*     */   
/*     */   public static Collection<GameProfile> getProfileArgument(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  30 */     return ((GameProfileArgument)context.getArgument(name, GameProfileArgument.class)).getNames((ServerCommandSource)context.getSource());
/*     */   }
/*     */ 
/*     */   
/*     */   public static GameProfileArgumentType gameProfile() {
/*  35 */     return new GameProfileArgumentType();
/*     */   }
/*     */   
/*     */   public <S> GameProfileArgument parse(StringReader stringReader, S object) throws CommandSyntaxException {
/*  39 */     return parse(stringReader, EntitySelectorReader.shouldAllowAtSelectors(object));
/*     */   }
/*     */   
/*     */   public GameProfileArgument parse(StringReader stringReader) throws CommandSyntaxException {
/*  43 */     return parse(stringReader, true);
/*     */   }
/*     */   
/*     */   private static GameProfileArgument parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException {
/*  47 */     if (reader.canRead() && reader.peek() == '@') {
/*  48 */       EntitySelectorReader entitySelectorReader = new EntitySelectorReader(reader, allowAtSelectors);
/*  49 */       EntitySelector entitySelector = entitySelectorReader.read();
/*  50 */       if (entitySelector.includesNonPlayers()) {
/*  51 */         throw EntityArgumentType.PLAYER_SELECTOR_HAS_ENTITIES_EXCEPTION.createWithContext(reader);
/*     */       }
/*  53 */       return new SelectorBacked(entitySelector);
/*     */     } 
/*     */     
/*  56 */     int i = reader.getCursor();
/*     */     
/*  58 */     while (reader.canRead() && reader.peek() != ' ') {
/*  59 */       reader.skip();
/*     */     }
/*     */     
/*  62 */     String string = reader.getString().substring(i, reader.getCursor());
/*  63 */     return source -> {
/*     */         Optional<GameProfile> optional = source.getServer().getUserCache().findByName(string);
/*     */         Objects.requireNonNull(UNKNOWN_PLAYER_EXCEPTION);
/*     */         return Collections.singleton(optional.<Throwable>orElseThrow(UNKNOWN_PLAYER_EXCEPTION::create));
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/*  72 */     Object object = context.getSource(); if (object instanceof CommandSource) { CommandSource commandSource = (CommandSource)object;
/*  73 */       StringReader stringReader = new StringReader(builder.getInput());
/*  74 */       stringReader.setCursor(builder.getStart());
/*  75 */       EntitySelectorReader entitySelectorReader = new EntitySelectorReader(stringReader, EntitySelectorReader.shouldAllowAtSelectors(commandSource));
/*     */       
/*     */       try {
/*  78 */         entitySelectorReader.read();
/*  79 */       } catch (CommandSyntaxException commandSyntaxException) {}
/*     */ 
/*     */       
/*  82 */       return entitySelectorReader.listSuggestions(builder, builder -> CommandSource.suggestMatching(commandSource.getPlayerNames(), builder)); }
/*     */     
/*  84 */     return Suggestions.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface GameProfileArgument
/*     */   {
/*     */     Collection<GameProfile> getNames(ServerCommandSource param1ServerCommandSource) throws CommandSyntaxException;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class SelectorBacked
/*     */     implements GameProfileArgument
/*     */   {
/*     */     private final EntitySelector selector;
/*     */ 
/*     */     
/*     */     public SelectorBacked(EntitySelector selector) {
/* 102 */       this.selector = selector;
/*     */     }
/*     */ 
/*     */     
/*     */     public Collection<GameProfile> getNames(ServerCommandSource serverCommandSource) throws CommandSyntaxException {
/* 107 */       List<ServerPlayerEntity> list = this.selector.getPlayers(serverCommandSource);
/* 108 */       if (list.isEmpty()) {
/* 109 */         throw EntityArgumentType.PLAYER_NOT_FOUND_EXCEPTION.create();
/*     */       }
/* 111 */       List<GameProfile> list2 = Lists.newArrayList();
/*     */       
/* 113 */       for (ServerPlayerEntity serverPlayerEntity : list) {
/* 114 */         list2.add(serverPlayerEntity.getGameProfile());
/*     */       }
/*     */       
/* 117 */       return list2; } } public Collection<String> getExamples() { return EXAMPLES; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\GameProfileArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */