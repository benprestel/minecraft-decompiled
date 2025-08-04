/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class RegistryEntryPredicateArgumentType<T> implements ArgumentType<RegistryEntryPredicateArgumentType.EntryPredicate<T>> {
/*  35 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo:bar", "012", "#skeletons", "#minecraft:skeletons" }); private static final Dynamic2CommandExceptionType NOT_FOUND_EXCEPTION; private static final Dynamic3CommandExceptionType WRONG_TYPE_EXCEPTION; private final RegistryWrapper<T> registryWrapper; final RegistryKey<? extends Registry<T>> registryRef; static { NOT_FOUND_EXCEPTION = new Dynamic2CommandExceptionType((tag, type) -> Text.stringifiedTranslatable("argument.resource_tag.not_found", new Object[] { tag, type }));
/*     */ 
/*     */     
/*  38 */     WRONG_TYPE_EXCEPTION = new Dynamic3CommandExceptionType((tag, type, expectedType) -> Text.stringifiedTranslatable("argument.resource_tag.invalid_type", new Object[] { tag, type, expectedType })); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RegistryEntryPredicateArgumentType(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registryRef) {
/*  44 */     this.registryRef = registryRef;
/*  45 */     this.registryWrapper = (RegistryWrapper<T>)registryAccess.getOrThrow(registryRef);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> RegistryEntryPredicateArgumentType<T> registryEntryPredicate(CommandRegistryAccess registryRef, RegistryKey<? extends Registry<T>> registryAccess) {
/*  51 */     return new RegistryEntryPredicateArgumentType<>(registryRef, registryAccess);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> EntryPredicate<T> getRegistryEntryPredicate(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef) throws CommandSyntaxException {
/*  57 */     EntryPredicate<?> entryPredicate = (EntryPredicate)context.getArgument(name, EntryPredicate.class);
/*  58 */     Optional<EntryPredicate<T>> optional = entryPredicate.tryCast(registryRef);
/*  59 */     return optional.<Throwable>orElseThrow(() -> (CommandSyntaxException)entryPredicate.getEntry().map((), ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntryPredicate<T> parse(StringReader stringReader) throws CommandSyntaxException {
/*  69 */     if (stringReader.canRead() && stringReader.peek() == '#') {
/*  70 */       int i = stringReader.getCursor();
/*     */       
/*     */       try {
/*  73 */         stringReader.skip();
/*  74 */         Identifier identifier = Identifier.fromCommandInput(stringReader);
/*  75 */         TagKey<T> tagKey = TagKey.of(this.registryRef, identifier);
/*     */ 
/*     */         
/*  78 */         RegistryEntryList.Named<T> named = (RegistryEntryList.Named<T>)this.registryWrapper.getOptional(tagKey).orElseThrow(() -> NOT_FOUND_EXCEPTION.createWithContext((ImmutableStringReader)stringReader, identifier, this.registryRef.getValue()));
/*  79 */         return new TagBased<>(named);
/*  80 */       } catch (CommandSyntaxException commandSyntaxException) {
/*  81 */         stringReader.setCursor(i);
/*  82 */         throw commandSyntaxException;
/*     */       } 
/*     */     } 
/*  85 */     Identifier identifier2 = Identifier.fromCommandInput(stringReader);
/*  86 */     RegistryKey<T> registryKey = RegistryKey.of(this.registryRef, identifier2);
/*     */ 
/*     */     
/*  89 */     RegistryEntry.Reference<T> reference = (RegistryEntry.Reference<T>)this.registryWrapper.getOptional(registryKey).orElseThrow(() -> RegistryEntryReferenceArgumentType.NOT_FOUND_EXCEPTION.createWithContext((ImmutableStringReader)stringReader, identifier, this.registryRef.getValue()));
/*  90 */     return new EntryBased<>(reference);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/*  96 */     return CommandSource.listSuggestions(context, builder, this.registryRef, CommandSource.SuggestedIdType.ALL);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/* 101 */     return EXAMPLES;
/*     */   } private static final class EntryBased<T> extends Record implements EntryPredicate<T> { private final RegistryEntry.Reference<T> value;
/*     */     EntryBased(RegistryEntry.Reference<T> reference) {
/*     */       this.value = reference;
/*     */     }
/*     */     public Either<RegistryEntry.Reference<T>, RegistryEntryList.Named<T>> getEntry() {
/* 107 */       return Either.left(this.value);
/*     */     }
/*     */ 
/*     */     
/*     */     public <E> Optional<RegistryEntryPredicateArgumentType.EntryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) {
/* 112 */       return this.value.registryKey().isOf(registryRef) ? Optional.<RegistryEntryPredicateArgumentType.EntryPredicate<E>>of(this) : Optional.<RegistryEntryPredicateArgumentType.EntryPredicate<E>>empty();
/*     */     }
/*     */     
/*     */     public boolean test(RegistryEntry<T> registryEntry) {
/* 116 */       return registryEntry.equals(this.value);
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 121 */       return this.value.registryKey().getValue().toString();
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased<TT;>;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased<TT;>;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased<TT;>;
/*     */     }
/*     */     public RegistryEntry.Reference<T> value() {
/*     */       return this.value;
/*     */     } }
/*     */   public static class Serializer<T> implements ArgumentSerializer<RegistryEntryPredicateArgumentType<T>, Serializer<T>.Properties> { public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 136 */       packetByteBuf.writeRegistryKey(properties.registryRef);
/*     */     }
/*     */     
/*     */     public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 140 */       return new Properties(this, packetByteBuf.readRegistryRefKey());
/*     */     }
/*     */     
/*     */     public void writeJson(Properties properties, JsonObject jsonObject) {
/* 144 */       jsonObject.addProperty("registry", properties.registryRef.getValue().toString());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public final class Properties
/*     */       implements ArgumentSerializer.ArgumentTypeProperties<RegistryEntryPredicateArgumentType<T>>
/*     */     {
/*     */       final RegistryKey<? extends Registry<T>> registryRef;
/*     */ 
/*     */ 
/*     */       
/*     */       Properties(RegistryEntryPredicateArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/* 157 */         this.registryRef = registryRef;
/*     */       }
/*     */       
/*     */       public RegistryEntryPredicateArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/* 161 */         return new RegistryEntryPredicateArgumentType<>(commandRegistryAccess, this.registryRef);
/*     */       }
/*     */ 
/*     */       
/*     */       public ArgumentSerializer<RegistryEntryPredicateArgumentType<T>, ?> getSerializer() {
/* 166 */         return this.field_40422;
/*     */       }
/*     */     }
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
/*     */     public Properties getArgumentTypeProperties(RegistryEntryPredicateArgumentType<T> registryEntryPredicateArgumentType)
/*     */     {
/* 188 */       return new Properties(this, registryEntryPredicateArgumentType.registryRef); } } public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistryEntryPredicateArgumentType<T>> { final RegistryKey<? extends Registry<T>> registryRef; Properties(RegistryEntryPredicateArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) { this.registryRef = registryRef; } public RegistryEntryPredicateArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) { return new RegistryEntryPredicateArgumentType<>(commandRegistryAccess, this.registryRef); } public ArgumentSerializer<RegistryEntryPredicateArgumentType<T>, ?> getSerializer() { return this.field_40422; } } private static final class TagBased<T> extends Record implements EntryPredicate<T> { public String asString() { return "#" + String.valueOf(this.tag.getTag().id()); }
/*     */ 
/*     */     
/*     */     private final RegistryEntryList.Named<T> tag;
/*     */     
/*     */     TagBased(RegistryEntryList.Named<T> named) {
/*     */       this.tag = named;
/*     */     }
/*     */     
/*     */     public Either<RegistryEntry.Reference<T>, RegistryEntryList.Named<T>> getEntry() {
/*     */       return Either.right(this.tag);
/*     */     }
/*     */     
/*     */     public <E> Optional<RegistryEntryPredicateArgumentType.EntryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) {
/*     */       return this.tag.getTag().isOf(registryRef) ? Optional.<RegistryEntryPredicateArgumentType.EntryPredicate<E>>of(this) : Optional.<RegistryEntryPredicateArgumentType.EntryPredicate<E>>empty();
/*     */     }
/*     */     
/*     */     public boolean test(RegistryEntry<T> registryEntry) {
/*     */       return this.tag.contains(registryEntry);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$TagBased<TT;>;
/*     */     }
/*     */     
/*     */     public RegistryEntryList.Named<T> tag() {
/*     */       return this.tag;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface EntryPredicate<T> extends Predicate<RegistryEntry<T>> {
/*     */     Either<RegistryEntry.Reference<T>, RegistryEntryList.Named<T>> getEntry();
/*     */     
/*     */     <E> Optional<EntryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> param1RegistryKey);
/*     */     
/*     */     String asString();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryEntryPredicateArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */