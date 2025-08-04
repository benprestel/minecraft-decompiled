/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.EntitySelector;
/*     */ import net.minecraft.command.EntitySelectorReader;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityArgumentType
/*     */   implements ArgumentType<EntitySelector>
/*     */ {
/*     */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "Player", "0123", "@e", "@e[type=foo]", "dd12be42-52a9-4a91-a8a1-11c01849e498" });
/*     */   public static final SimpleCommandExceptionType TOO_MANY_ENTITIES_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.toomany"));
/*     */   public static final SimpleCommandExceptionType TOO_MANY_PLAYERS_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.player.toomany"));
/*     */   public static final SimpleCommandExceptionType PLAYER_SELECTOR_HAS_ENTITIES_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.player.entities"));
/*     */   public static final SimpleCommandExceptionType ENTITY_NOT_FOUND_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.notfound.entity"));
/*     */   public static final SimpleCommandExceptionType PLAYER_NOT_FOUND_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.notfound.player"));
/*     */   public static final SimpleCommandExceptionType NOT_ALLOWED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.selector.not_allowed"));
/*     */   final boolean singleTarget;
/*     */   final boolean playersOnly;
/*     */   
/*     */   protected EntityArgumentType(boolean singleTarget, boolean playersOnly) {
/*  47 */     this.singleTarget = singleTarget;
/*  48 */     this.playersOnly = playersOnly;
/*     */   }
/*     */   
/*     */   public static EntityArgumentType entity() {
/*  52 */     return new EntityArgumentType(true, false);
/*     */   }
/*     */   
/*     */   public static Entity getEntity(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  56 */     return ((EntitySelector)context.getArgument(name, EntitySelector.class)).getEntity((ServerCommandSource)context.getSource());
/*     */   }
/*     */   
/*     */   public static EntityArgumentType entities() {
/*  60 */     return new EntityArgumentType(false, false);
/*     */   }
/*     */   
/*     */   public static Collection<? extends Entity> getEntities(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  64 */     Collection<? extends Entity> collection = getOptionalEntities(context, name);
/*  65 */     if (collection.isEmpty()) {
/*  66 */       throw ENTITY_NOT_FOUND_EXCEPTION.create();
/*     */     }
/*  68 */     return collection;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Collection<? extends Entity> getOptionalEntities(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  73 */     return ((EntitySelector)context.getArgument(name, EntitySelector.class)).getEntities((ServerCommandSource)context.getSource());
/*     */   }
/*     */   
/*     */   public static Collection<ServerPlayerEntity> getOptionalPlayers(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  77 */     return ((EntitySelector)context.getArgument(name, EntitySelector.class)).getPlayers((ServerCommandSource)context.getSource());
/*     */   }
/*     */   
/*     */   public static EntityArgumentType player() {
/*  81 */     return new EntityArgumentType(true, true);
/*     */   }
/*     */   
/*     */   public static ServerPlayerEntity getPlayer(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  85 */     return ((EntitySelector)context.getArgument(name, EntitySelector.class)).getPlayer((ServerCommandSource)context.getSource());
/*     */   }
/*     */   
/*     */   public static EntityArgumentType players() {
/*  89 */     return new EntityArgumentType(false, true);
/*     */   }
/*     */   
/*     */   public static Collection<ServerPlayerEntity> getPlayers(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  93 */     List<ServerPlayerEntity> list = ((EntitySelector)context.getArgument(name, EntitySelector.class)).getPlayers((ServerCommandSource)context.getSource());
/*  94 */     if (list.isEmpty()) {
/*  95 */       throw PLAYER_NOT_FOUND_EXCEPTION.create();
/*     */     }
/*  97 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntitySelector parse(StringReader stringReader) throws CommandSyntaxException {
/* 102 */     return parse(stringReader, true);
/*     */   }
/*     */   
/*     */   public <S> EntitySelector parse(StringReader stringReader, S object) throws CommandSyntaxException {
/* 106 */     return parse(stringReader, EntitySelectorReader.shouldAllowAtSelectors(object));
/*     */   }
/*     */   
/*     */   private EntitySelector parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException {
/* 110 */     int i = 0;
/* 111 */     EntitySelectorReader entitySelectorReader = new EntitySelectorReader(reader, allowAtSelectors);
/* 112 */     EntitySelector entitySelector = entitySelectorReader.read();
/* 113 */     if (entitySelector.getLimit() > 1 && this.singleTarget) {
/* 114 */       if (this.playersOnly) {
/* 115 */         reader.setCursor(0);
/* 116 */         throw TOO_MANY_PLAYERS_EXCEPTION.createWithContext(reader);
/*     */       } 
/* 118 */       reader.setCursor(0);
/* 119 */       throw TOO_MANY_ENTITIES_EXCEPTION.createWithContext(reader);
/*     */     } 
/* 121 */     if (entitySelector.includesNonPlayers() && this.playersOnly && !entitySelector.isSenderOnly()) {
/* 122 */       reader.setCursor(0);
/* 123 */       throw PLAYER_SELECTOR_HAS_ENTITIES_EXCEPTION.createWithContext(reader);
/*     */     } 
/* 125 */     return entitySelector;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 131 */     Object object = context.getSource(); if (object instanceof CommandSource) { CommandSource commandSource = (CommandSource)object;
/* 132 */       StringReader stringReader = new StringReader(builder.getInput());
/* 133 */       stringReader.setCursor(builder.getStart());
/* 134 */       EntitySelectorReader entitySelectorReader = new EntitySelectorReader(stringReader, EntitySelectorReader.shouldAllowAtSelectors(commandSource));
/*     */       
/*     */       try {
/* 137 */         entitySelectorReader.read();
/* 138 */       } catch (CommandSyntaxException commandSyntaxException) {}
/*     */ 
/*     */       
/* 141 */       return entitySelectorReader.listSuggestions(builder, builder -> {
/*     */             Collection<String> collection = commandSource.getPlayerNames();
/*     */             Iterable<String> iterable = this.playersOnly ? collection : Iterables.concat(collection, commandSource.getEntitySuggestions());
/*     */             CommandSource.suggestMatching(iterable, builder);
/*     */           }); }
/*     */     
/* 147 */     return Suggestions.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/* 153 */     return EXAMPLES;
/*     */   }
/*     */   
/*     */   public static class Serializer implements ArgumentSerializer<EntityArgumentType, Serializer.Properties> {
/*     */     private static final byte SINGLE_FLAG = 1;
/*     */     private static final byte PLAYERS_ONLY_FLAG = 2;
/*     */     
/*     */     public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 161 */       int i = 0;
/* 162 */       if (properties.single) {
/* 163 */         i |= 0x1;
/*     */       }
/*     */       
/* 166 */       if (properties.playersOnly) {
/* 167 */         i |= 0x2;
/*     */       }
/*     */       
/* 170 */       packetByteBuf.writeByte(i);
/*     */     }
/*     */     
/*     */     public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 174 */       byte b = packetByteBuf.readByte();
/* 175 */       return new Properties(this, ((b & 0x1) != 0), ((b & 0x2) != 0));
/*     */     }
/*     */     
/*     */     public void writeJson(Properties properties, JsonObject jsonObject) {
/* 179 */       jsonObject.addProperty("amount", properties.single ? "single" : "multiple");
/* 180 */       jsonObject.addProperty("type", properties.playersOnly ? "players" : "entities");
/*     */     }
/*     */ 
/*     */     
/*     */     public final class Properties
/*     */       implements ArgumentSerializer.ArgumentTypeProperties<EntityArgumentType>
/*     */     {
/*     */       final boolean single;
/*     */       
/*     */       final boolean playersOnly;
/*     */       
/*     */       Properties(EntityArgumentType.Serializer serializer, boolean single, boolean playersOnly) {
/* 192 */         this.single = single;
/* 193 */         this.playersOnly = playersOnly;
/*     */       }
/*     */       
/*     */       public EntityArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 197 */         return new EntityArgumentType(this.single, this.playersOnly);
/*     */       }
/*     */       
/*     */       public ArgumentSerializer<EntityArgumentType, ?> getSerializer()
/*     */       {
/* 202 */         return this.field_37852; } } public Properties getArgumentTypeProperties(EntityArgumentType entityArgumentType) { return new Properties(this, entityArgumentType.singleTarget, entityArgumentType.playersOnly); } } public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<EntityArgumentType> { public ArgumentSerializer<EntityArgumentType, ?> getSerializer() { return this.field_37852; }
/*     */ 
/*     */     
/*     */     final boolean single;
/*     */     final boolean playersOnly;
/*     */     
/*     */     Properties(EntityArgumentType.Serializer serializer, boolean single, boolean playersOnly) {
/*     */       this.single = single;
/*     */       this.playersOnly = playersOnly;
/*     */     }
/*     */     
/*     */     public EntityArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/*     */       return new EntityArgumentType(this.single, this.playersOnly);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\EntityArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */