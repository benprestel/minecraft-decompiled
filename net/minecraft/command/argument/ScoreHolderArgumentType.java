/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionProvider;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.EntitySelector;
/*     */ import net.minecraft.command.EntitySelectorReader;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.scoreboard.ScoreHolder;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScoreHolderArgumentType
/*     */   implements ArgumentType<ScoreHolderArgumentType.ScoreHolders>
/*     */ {
/*     */   public static final SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER;
/*     */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "Player", "0123", "*", "@e" });
/*     */   private static final SimpleCommandExceptionType EMPTY_SCORE_HOLDER_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.scoreHolder.empty"));
/*     */   final boolean multiple;
/*     */   
/*     */   public ScoreHolderArgumentType(boolean multiple) {
/*  49 */     this.multiple = multiple;
/*     */   }
/*     */   
/*     */   public static ScoreHolder getScoreHolder(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  53 */     return getScoreHolders(context, name).iterator().next();
/*     */   }
/*     */   
/*     */   public static Collection<ScoreHolder> getScoreHolders(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  57 */     return getScoreHolders(context, name, Collections::emptyList);
/*     */   }
/*     */   
/*     */   public static Collection<ScoreHolder> getScoreboardScoreHolders(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  61 */     Objects.requireNonNull(((ServerCommandSource)context.getSource()).getServer().getScoreboard()); return getScoreHolders(context, name, ((ServerCommandSource)context.getSource()).getServer().getScoreboard()::getKnownScoreHolders);
/*     */   }
/*     */   
/*     */   public static Collection<ScoreHolder> getScoreHolders(CommandContext<ServerCommandSource> context, String name, Supplier<Collection<ScoreHolder>> players) throws CommandSyntaxException {
/*  65 */     Collection<ScoreHolder> collection = ((ScoreHolders)context.getArgument(name, ScoreHolders.class)).getNames((ServerCommandSource)context.getSource(), players);
/*     */     
/*  67 */     if (collection.isEmpty()) {
/*  68 */       throw EntityArgumentType.ENTITY_NOT_FOUND_EXCEPTION.create();
/*     */     }
/*  70 */     return collection;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ScoreHolderArgumentType scoreHolder() {
/*  75 */     return new ScoreHolderArgumentType(false);
/*     */   }
/*     */   
/*     */   public static ScoreHolderArgumentType scoreHolders() {
/*  79 */     return new ScoreHolderArgumentType(true);
/*     */   }
/*     */   
/*     */   public ScoreHolders parse(StringReader stringReader) throws CommandSyntaxException {
/*  83 */     return parse(stringReader, true);
/*     */   }
/*     */   
/*     */   public <S> ScoreHolders parse(StringReader stringReader, S object) throws CommandSyntaxException {
/*  87 */     return parse(stringReader, EntitySelectorReader.shouldAllowAtSelectors(object));
/*     */   }
/*     */   
/*     */   private ScoreHolders parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException {
/*  91 */     if (reader.canRead() && reader.peek() == '@') {
/*  92 */       EntitySelectorReader entitySelectorReader = new EntitySelectorReader(reader, allowAtSelectors);
/*  93 */       EntitySelector entitySelector = entitySelectorReader.read();
/*  94 */       if (!this.multiple && entitySelector.getLimit() > 1) {
/*  95 */         throw EntityArgumentType.TOO_MANY_ENTITIES_EXCEPTION.createWithContext(reader);
/*     */       }
/*  97 */       return new SelectorScoreHolders(entitySelector);
/*     */     } 
/*     */     
/* 100 */     int i = reader.getCursor();
/*     */     
/* 102 */     while (reader.canRead() && reader.peek() != ' ') {
/* 103 */       reader.skip();
/*     */     }
/*     */     
/* 106 */     String string = reader.getString().substring(i, reader.getCursor());
/* 107 */     if (string.equals("*")) {
/* 108 */       return (source, players) -> {
/*     */           Collection<ScoreHolder> collection = players.get();
/*     */           
/*     */           if (collection.isEmpty()) {
/*     */             throw EMPTY_SCORE_HOLDER_EXCEPTION.create();
/*     */           }
/*     */           return collection;
/*     */         };
/*     */     }
/* 117 */     List<ScoreHolder> list = List.of(ScoreHolder.fromName(string));
/* 118 */     if (string.startsWith("#")) {
/* 119 */       return (source, players) -> list;
/*     */     }
/*     */     try {
/* 122 */       UUID uUID = UUID.fromString(string);
/* 123 */       return (source, holders) -> {
/*     */           Entity entity;
/*     */           
/*     */           MinecraftServer minecraftServer = source.getServer();
/*     */           
/*     */           ScoreHolder scoreHolder = null;
/*     */           
/*     */           List<ScoreHolder> list2 = null;
/*     */           
/*     */           for (ServerWorld serverWorld : minecraftServer.getWorlds()) {
/*     */             Entity entity1 = serverWorld.getEntity(uUID);
/*     */             
/*     */             if (entity1 != null) {
/*     */               if (scoreHolder == null) {
/*     */                 entity = entity1;
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */               if (list2 == null) {
/*     */                 list2 = new ArrayList<>();
/*     */                 list2.add(entity);
/*     */               } 
/*     */               list2.add(entity1);
/*     */             } 
/*     */           } 
/*     */           return (list2 != null) ? list2 : ((entity != null) ? List.of(entity) : list);
/*     */         };
/* 150 */     } catch (IllegalArgumentException illegalArgumentException) {
/* 151 */       return (source, holders) -> {
/*     */           MinecraftServer minecraftServer = source.getServer();
/*     */           ServerPlayerEntity serverPlayerEntity = minecraftServer.getPlayerManager().getPlayer(string);
/*     */           return (serverPlayerEntity != null) ? List.of(serverPlayerEntity) : list;
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/* 164 */     return EXAMPLES;
/*     */   } static { SUGGESTION_PROVIDER = ((context, builder) -> {
/*     */         StringReader stringReader = new StringReader(builder.getInput());
/*     */         stringReader.setCursor(builder.getStart());
/*     */         EntitySelectorReader entitySelectorReader = new EntitySelectorReader(stringReader, EntitySelectorReader.shouldAllowAtSelectors(context.getSource()));
/*     */         try {
/*     */           entitySelectorReader.read();
/*     */         } catch (CommandSyntaxException commandSyntaxException) {}
/*     */         return (SuggestionProvider)entitySelectorReader.listSuggestions(builder, ());
/*     */       }); } @FunctionalInterface
/*     */   public static interface ScoreHolders {
/*     */     Collection<ScoreHolder> getNames(ServerCommandSource param1ServerCommandSource, Supplier<Collection<ScoreHolder>> param1Supplier) throws CommandSyntaxException; } public static class SelectorScoreHolders implements ScoreHolders { public SelectorScoreHolders(EntitySelector selector) {
/* 176 */       this.selector = selector;
/*     */     }
/*     */     private final EntitySelector selector;
/*     */     
/*     */     public Collection<ScoreHolder> getNames(ServerCommandSource serverCommandSource, Supplier<Collection<ScoreHolder>> supplier) throws CommandSyntaxException {
/* 181 */       List<? extends Entity> list = this.selector.getEntities(serverCommandSource);
/* 182 */       if (list.isEmpty()) {
/* 183 */         throw EntityArgumentType.ENTITY_NOT_FOUND_EXCEPTION.create();
/*     */       }
/* 185 */       return (Collection)List.copyOf(list);
/*     */     } }
/*     */ 
/*     */   
/*     */   public static class Serializer
/*     */     implements ArgumentSerializer<ScoreHolderArgumentType, Serializer.Properties> {
/*     */     private static final byte MULTIPLE_FLAG = 1;
/*     */     
/*     */     public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 194 */       int i = 0;
/* 195 */       if (properties.multiple) {
/* 196 */         i |= 0x1;
/*     */       }
/*     */       
/* 199 */       packetByteBuf.writeByte(i);
/*     */     }
/*     */     
/*     */     public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 203 */       byte b = packetByteBuf.readByte();
/* 204 */       boolean bl = ((b & 0x1) != 0);
/* 205 */       return new Properties(this, bl);
/*     */     }
/*     */     
/*     */     public void writeJson(Properties properties, JsonObject jsonObject) {
/* 209 */       jsonObject.addProperty("amount", properties.multiple ? "multiple" : "single");
/*     */     }
/*     */ 
/*     */     
/*     */     public final class Properties
/*     */       implements ArgumentSerializer.ArgumentTypeProperties<ScoreHolderArgumentType>
/*     */     {
/*     */       final boolean multiple;
/*     */ 
/*     */       
/*     */       Properties(ScoreHolderArgumentType.Serializer serializer, boolean multiple) {
/* 220 */         this.multiple = multiple;
/*     */       }
/*     */       
/*     */       public ScoreHolderArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 224 */         return new ScoreHolderArgumentType(this.multiple);
/*     */       }
/*     */       
/*     */       public ArgumentSerializer<ScoreHolderArgumentType, ?> getSerializer()
/*     */       {
/* 229 */         return this.field_37931; } } public Properties getArgumentTypeProperties(ScoreHolderArgumentType scoreHolderArgumentType) { return new Properties(this, scoreHolderArgumentType.multiple); } } public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<ScoreHolderArgumentType> { final boolean multiple; public ArgumentSerializer<ScoreHolderArgumentType, ?> getSerializer() { return this.field_37931; }
/*     */ 
/*     */     
/*     */     Properties(ScoreHolderArgumentType.Serializer serializer, boolean multiple) {
/*     */       this.multiple = multiple;
/*     */     }
/*     */     
/*     */     public ScoreHolderArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/*     */       return new ScoreHolderArgumentType(this.multiple);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ScoreHolderArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */