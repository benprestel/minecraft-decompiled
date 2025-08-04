/*     */ package net.minecraft.command.argument;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class RegistryPredicateArgumentType<T> implements ArgumentType<RegistryPredicateArgumentType.RegistryPredicate<T>> {
/*     */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo:bar", "012", "#skeletons", "#minecraft:skeletons" });
/*     */   final RegistryKey<? extends Registry<T>> registryRef;
/*     */   
/*     */   public RegistryPredicateArgumentType(RegistryKey<? extends Registry<T>> registryRef) {
/*  33 */     this.registryRef = registryRef;
/*     */   }
/*     */   
/*     */   public static <T> RegistryPredicateArgumentType<T> registryPredicate(RegistryKey<? extends Registry<T>> registryRef) {
/*  37 */     return new RegistryPredicateArgumentType<>(registryRef);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> RegistryPredicate<T> getPredicate(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef, DynamicCommandExceptionType invalidException) throws CommandSyntaxException {
/*  43 */     RegistryPredicate<?> registryPredicate = (RegistryPredicate)context.getArgument(name, RegistryPredicate.class);
/*  44 */     Optional<RegistryPredicate<T>> optional = registryPredicate.tryCast(registryRef);
/*  45 */     return optional.<Throwable>orElseThrow(() -> dynamicCommandExceptionType.create(registryPredicate));
/*     */   }
/*     */   
/*     */   public RegistryPredicate<T> parse(StringReader stringReader) throws CommandSyntaxException {
/*  49 */     if (stringReader.canRead() && stringReader.peek() == '#') {
/*  50 */       int i = stringReader.getCursor();
/*     */       
/*     */       try {
/*  53 */         stringReader.skip();
/*  54 */         Identifier identifier = Identifier.fromCommandInput(stringReader);
/*  55 */         return new TagBased<>(TagKey.of(this.registryRef, identifier));
/*  56 */       } catch (CommandSyntaxException commandSyntaxException) {
/*  57 */         stringReader.setCursor(i);
/*  58 */         throw commandSyntaxException;
/*     */       } 
/*     */     } 
/*  61 */     Identifier identifier2 = Identifier.fromCommandInput(stringReader);
/*  62 */     return new RegistryKeyBased<>(RegistryKey.of(this.registryRef, identifier2));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/*  68 */     return CommandSource.listSuggestions(context, builder, this.registryRef, CommandSource.SuggestedIdType.ALL);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/*  73 */     return EXAMPLES;
/*     */   } private static final class RegistryKeyBased<T> extends Record implements RegistryPredicate<T> { private final RegistryKey<T> key;
/*     */     RegistryKeyBased(RegistryKey<T> registryKey) {
/*     */       this.key = registryKey;
/*     */     }
/*     */     public Either<RegistryKey<T>, TagKey<T>> getKey() {
/*  79 */       return Either.left(this.key);
/*     */     }
/*     */ 
/*     */     
/*     */     public <E> Optional<RegistryPredicateArgumentType.RegistryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) {
/*  84 */       return this.key.tryCast(registryRef).map(RegistryKeyBased::new);
/*     */     }
/*     */     
/*     */     public boolean test(RegistryEntry<T> registryEntry) {
/*  88 */       return registryEntry.matchesKey(this.key);
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/*  93 */       return this.key.getValue().toString();
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased<TT;>;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased<TT;>;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased<TT;>;
/*     */     }
/*     */     public RegistryKey<T> key() {
/*     */       return this.key;
/*     */     } }
/*     */   public static class Serializer<T> implements ArgumentSerializer<RegistryPredicateArgumentType<T>, Serializer<T>.Properties> { public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 107 */       packetByteBuf.writeRegistryKey(properties.registryRef);
/*     */     }
/*     */     
/*     */     public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 111 */       return new Properties(this, packetByteBuf.readRegistryRefKey());
/*     */     }
/*     */     
/*     */     public void writeJson(Properties properties, JsonObject jsonObject) {
/* 115 */       jsonObject.addProperty("registry", properties.registryRef.getValue().toString());
/*     */     }
/*     */ 
/*     */     
/*     */     public final class Properties
/*     */       implements ArgumentSerializer.ArgumentTypeProperties<RegistryPredicateArgumentType<T>>
/*     */     {
/*     */       final RegistryKey<? extends Registry<T>> registryRef;
/*     */ 
/*     */       
/*     */       Properties(RegistryPredicateArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/* 126 */         this.registryRef = registryRef;
/*     */       }
/*     */       
/*     */       public RegistryPredicateArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/* 130 */         return new RegistryPredicateArgumentType<>(this.registryRef);
/*     */       }
/*     */ 
/*     */       
/*     */       public ArgumentSerializer<RegistryPredicateArgumentType<T>, ?> getSerializer() {
/* 135 */         return this.field_37928;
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
/*     */     public Properties getArgumentTypeProperties(RegistryPredicateArgumentType<T> registryPredicateArgumentType)
/*     */     {
/* 157 */       return new Properties(this, registryPredicateArgumentType.registryRef); } } public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistryPredicateArgumentType<T>> { final RegistryKey<? extends Registry<T>> registryRef; Properties(RegistryPredicateArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) { this.registryRef = registryRef; } public RegistryPredicateArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) { return new RegistryPredicateArgumentType<>(this.registryRef); } public ArgumentSerializer<RegistryPredicateArgumentType<T>, ?> getSerializer() { return this.field_37928; } } private static final class TagBased<T> extends Record implements RegistryPredicate<T> { public String asString() { return "#" + String.valueOf(this.key.id()); }
/*     */ 
/*     */     
/*     */     private final TagKey<T> key;
/*     */     
/*     */     TagBased(TagKey<T> tagKey) {
/*     */       this.key = tagKey;
/*     */     }
/*     */     
/*     */     public Either<RegistryKey<T>, TagKey<T>> getKey() {
/*     */       return Either.right(this.key);
/*     */     }
/*     */     
/*     */     public <E> Optional<RegistryPredicateArgumentType.RegistryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) {
/*     */       return this.key.tryCast(registryRef).map(TagBased::new);
/*     */     }
/*     */     
/*     */     public boolean test(RegistryEntry<T> registryEntry) {
/*     */       return registryEntry.isIn(this.key);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$TagBased<TT;>;
/*     */     }
/*     */     
/*     */     public TagKey<T> key() {
/*     */       return this.key;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface RegistryPredicate<T> extends Predicate<RegistryEntry<T>> {
/*     */     Either<RegistryKey<T>, TagKey<T>> getKey();
/*     */     
/*     */     <E> Optional<RegistryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> param1RegistryKey);
/*     */     
/*     */     String asString();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryPredicateArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */