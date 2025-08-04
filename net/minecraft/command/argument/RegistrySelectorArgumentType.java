/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.apache.commons.io.FilenameUtils;
/*     */ 
/*     */ public class RegistrySelectorArgumentType<T>
/*     */   implements ArgumentType<Collection<RegistryEntry.Reference<T>>> {
/*  30 */   private static final Collection<String> EXAMPLES = List.of("minecraft:*", "*:asset", "*"); public static final Dynamic2CommandExceptionType NOT_FOUND_EXCEPTION; static { NOT_FOUND_EXCEPTION = new Dynamic2CommandExceptionType((selector, registryRef) -> Text.stringifiedTranslatable("argument.resource_selector.not_found", new Object[] { selector, registryRef })); }
/*     */   
/*     */   final RegistryKey<? extends Registry<T>> registryRef;
/*     */   private final RegistryWrapper<T> registry;
/*     */   
/*     */   RegistrySelectorArgumentType(CommandRegistryAccess registries, RegistryKey<? extends Registry<T>> registryRef) {
/*  36 */     this.registryRef = registryRef;
/*  37 */     this.registry = (RegistryWrapper<T>)registries.getOrThrow(registryRef);
/*     */   }
/*     */   
/*     */   public Collection<RegistryEntry.Reference<T>> parse(StringReader stringReader) throws CommandSyntaxException {
/*  41 */     String string = addNamespace(read(stringReader));
/*  42 */     List<RegistryEntry.Reference<T>> list = this.registry.streamEntries().filter(entry -> matches(string, entry.registryKey().getValue())).toList();
/*  43 */     if (list.isEmpty()) {
/*  44 */       throw NOT_FOUND_EXCEPTION.createWithContext(stringReader, string, this.registryRef.getValue());
/*     */     }
/*  46 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> Collection<RegistryEntry.Reference<T>> select(StringReader reader, RegistryWrapper<T> registry) {
/*  51 */     String string = addNamespace(read(reader));
/*  52 */     return registry.streamEntries().filter(entry -> matches(string, entry.registryKey().getValue())).toList();
/*     */   }
/*     */   
/*     */   private static String read(StringReader reader) {
/*  56 */     int i = reader.getCursor();
/*     */     
/*  58 */     while (reader.canRead() && isSelectorChar(reader.peek())) {
/*  59 */       reader.skip();
/*     */     }
/*     */     
/*  62 */     return reader.getString().substring(i, reader.getCursor());
/*     */   }
/*     */   
/*     */   private static boolean isSelectorChar(char c) {
/*  66 */     return (Identifier.isCharValid(c) || c == '*' || c == '?');
/*     */   }
/*     */   
/*     */   private static String addNamespace(String path) {
/*  70 */     if (!path.contains(":")) return "minecraft:" + path;  return path;
/*     */   }
/*     */   
/*     */   private static boolean matches(String selector, Identifier id) {
/*  74 */     return FilenameUtils.wildcardMatch(id.toString(), selector);
/*     */   }
/*     */   
/*     */   public static <T> RegistrySelectorArgumentType<T> selector(CommandRegistryAccess registries, RegistryKey<? extends Registry<T>> registryRef) {
/*  78 */     return new RegistrySelectorArgumentType<>(registries, registryRef);
/*     */   }
/*     */   
/*     */   public static <T> Collection<RegistryEntry.Reference<T>> getEntries(CommandContext<ServerCommandSource> context, String name) {
/*  82 */     return (Collection<RegistryEntry.Reference<T>>)context.getArgument(name, Collection.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/*  87 */     return CommandSource.listSuggestions(context, builder, this.registryRef, CommandSource.SuggestedIdType.ELEMENTS);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/*  92 */     return EXAMPLES;
/*     */   }
/*     */   
/*     */   public static class Serializer<T> implements ArgumentSerializer<RegistrySelectorArgumentType<T>, Serializer<T>.Properties> {
/*     */     public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/*  97 */       packetByteBuf.writeRegistryKey(properties.registryRef);
/*     */     }
/*     */     
/*     */     public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 101 */       return new Properties(this, packetByteBuf.readRegistryRefKey());
/*     */     }
/*     */     
/*     */     public void writeJson(Properties properties, JsonObject jsonObject) {
/* 105 */       jsonObject.addProperty("registry", properties.registryRef.getValue().toString());
/*     */     }
/*     */ 
/*     */     
/*     */     public final class Properties
/*     */       implements ArgumentSerializer.ArgumentTypeProperties<RegistrySelectorArgumentType<T>>
/*     */     {
/*     */       final RegistryKey<? extends Registry<T>> registryRef;
/*     */ 
/*     */       
/*     */       Properties(RegistrySelectorArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/* 116 */         this.registryRef = registryRef;
/*     */       }
/*     */       
/*     */       public RegistrySelectorArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/* 120 */         return new RegistrySelectorArgumentType<>(commandRegistryAccess, this.registryRef);
/*     */       }
/*     */       
/*     */       public ArgumentSerializer<RegistrySelectorArgumentType<T>, ?> getSerializer()
/*     */       {
/* 125 */         return this.field_56064; } } public Properties getArgumentTypeProperties(RegistrySelectorArgumentType<T> registrySelectorArgumentType) { return new Properties(this, registrySelectorArgumentType.registryRef); } } public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistrySelectorArgumentType<T>> { public ArgumentSerializer<RegistrySelectorArgumentType<T>, ?> getSerializer() { return this.field_56064; }
/*     */ 
/*     */     
/*     */     final RegistryKey<? extends Registry<T>> registryRef;
/*     */     
/*     */     Properties(RegistrySelectorArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/*     */       this.registryRef = registryRef;
/*     */     }
/*     */     
/*     */     public RegistrySelectorArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/*     */       return new RegistrySelectorArgumentType<>(commandRegistryAccess, this.registryRef);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistrySelectorArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */