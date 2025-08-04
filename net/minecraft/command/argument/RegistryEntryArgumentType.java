/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.dialog.type.Dialog;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.LootFunctionTypes;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.SnbtParsing;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.packrat.AnyIdParsingRule;
/*     */ import net.minecraft.util.packrat.PackratParser;
/*     */ import net.minecraft.util.packrat.ParseResults;
/*     */ import net.minecraft.util.packrat.ParsingRuleEntry;
/*     */ import net.minecraft.util.packrat.ParsingRules;
/*     */ import net.minecraft.util.packrat.Symbol;
/*     */ import net.minecraft.util.packrat.Term;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RegistryEntryArgumentType<T> implements ArgumentType<RegistryEntry<T>> {
/*  47 */   private static final Collection<String> EXAMPLES = List.of("foo", "foo:bar", "012", "{}", "true"); public static final DynamicCommandExceptionType FAILED_TO_PARSE_EXCEPTION; public static final Dynamic2CommandExceptionType NO_SUCH_ELEMENT_EXCEPTION; static { FAILED_TO_PARSE_EXCEPTION = new DynamicCommandExceptionType(argument -> Text.stringifiedTranslatable("argument.resource_or_id.failed_to_parse", new Object[] { argument }));
/*     */ 
/*     */     
/*  50 */     NO_SUCH_ELEMENT_EXCEPTION = new Dynamic2CommandExceptionType((key, registryRef) -> Text.stringifiedTranslatable("argument.resource_or_id.no_such_element", new Object[] { key, registryRef })); } public static final DynamicOps<NbtElement> OPS = (DynamicOps<NbtElement>)NbtOps.INSTANCE;
/*     */   
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   
/*     */   private final Optional<? extends RegistryWrapper.Impl<T>> registry;
/*     */   private final Codec<T> entryCodec;
/*     */   private final PackratParser<EntryParser<T, NbtElement>> parser;
/*     */   private final RegistryKey<? extends Registry<T>> registryRef;
/*     */   
/*     */   protected RegistryEntryArgumentType(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registry, Codec<T> entryCodec) {
/*  60 */     this.registries = (RegistryWrapper.WrapperLookup)registryAccess;
/*  61 */     this.registry = registryAccess.getOptional(registry);
/*  62 */     this.registryRef = registry;
/*  63 */     this.entryCodec = entryCodec;
/*  64 */     this.parser = createParser(registry, OPS);
/*     */   }
/*     */   
/*     */   public static <T, O> PackratParser<EntryParser<T, O>> createParser(RegistryKey<? extends Registry<T>> key, DynamicOps<O> ops) {
/*  68 */     PackratParser<O> packratParser = SnbtParsing.createParser(ops);
/*  69 */     ParsingRules<StringReader> parsingRules = new ParsingRules();
/*  70 */     Symbol<EntryParser<T, O>> symbol = Symbol.of("result");
/*  71 */     Symbol<Identifier> symbol2 = Symbol.of("id");
/*  72 */     Symbol<O> symbol3 = Symbol.of("value");
/*  73 */     parsingRules.set(symbol2, AnyIdParsingRule.INSTANCE);
/*  74 */     parsingRules.set(symbol3, packratParser.top().getRule());
/*  75 */     ParsingRuleEntry<StringReader, EntryParser<T, O>> parsingRuleEntry = parsingRules.set(symbol, 
/*  76 */         Term.anyOf(new Term[] { parsingRules.term(symbol2), parsingRules.term(symbol3) }, ), results -> {
/*     */           Identifier identifier = (Identifier)results.get(symbol);
/*     */           
/*     */           if (identifier != null) {
/*     */             return new ReferenceParser<>(RegistryKey.of(registryKey, identifier));
/*     */           }
/*     */           
/*     */           O object = (O)results.getOrThrow(symbol2);
/*     */           return new DirectParser<>(object);
/*     */         });
/*  86 */     return new PackratParser(parsingRules, parsingRuleEntry);
/*     */   }
/*     */   
/*     */   public static LootTableArgumentType lootTable(CommandRegistryAccess registryAccess) {
/*  90 */     return new LootTableArgumentType(registryAccess);
/*     */   }
/*     */   
/*     */   public static RegistryEntry<LootTable> getLootTable(CommandContext<ServerCommandSource> context, String argument) throws CommandSyntaxException {
/*  94 */     return getArgument(context, argument);
/*     */   }
/*     */   
/*     */   public static LootFunctionArgumentType lootFunction(CommandRegistryAccess registryAccess) {
/*  98 */     return new LootFunctionArgumentType(registryAccess);
/*     */   }
/*     */   
/*     */   public static RegistryEntry<LootFunction> getLootFunction(CommandContext<ServerCommandSource> context, String argument) {
/* 102 */     return getArgument(context, argument);
/*     */   }
/*     */   
/*     */   public static LootConditionArgumentType lootCondition(CommandRegistryAccess registryAccess) {
/* 106 */     return new LootConditionArgumentType(registryAccess);
/*     */   }
/*     */   
/*     */   public static RegistryEntry<LootCondition> getLootCondition(CommandContext<ServerCommandSource> context, String argument) {
/* 110 */     return getArgument(context, argument);
/*     */   }
/*     */   
/*     */   public static DialogArgumentType dialog(CommandRegistryAccess registryAccess) {
/* 114 */     return new DialogArgumentType(registryAccess);
/*     */   }
/*     */   
/*     */   public static RegistryEntry<Dialog> getDialog(CommandContext<ServerCommandSource> context, String argument) {
/* 118 */     return getArgument(context, argument);
/*     */   }
/*     */   
/*     */   private static <T> RegistryEntry<T> getArgument(CommandContext<ServerCommandSource> context, String argument) {
/* 122 */     return (RegistryEntry<T>)context.getArgument(argument, RegistryEntry.class);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public RegistryEntry<T> parse(StringReader stringReader) throws CommandSyntaxException {
/* 127 */     return parse(stringReader, this.parser, OPS);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private <O> RegistryEntry<T> parse(StringReader reader, PackratParser<EntryParser<T, O>> parser, DynamicOps<O> ops) throws CommandSyntaxException {
/* 132 */     EntryParser<T, O> entryParser = (EntryParser<T, O>)parser.parse(reader);
/* 133 */     return this.registry.isEmpty() ? null : entryParser.parse((ImmutableStringReader)reader, this.registries, ops, this.entryCodec, this.registry.get());
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder suggestionsBuilder) {
/* 138 */     return CommandSource.listSuggestions(context, suggestionsBuilder, this.registryRef, CommandSource.SuggestedIdType.ELEMENTS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class DialogArgumentType
/*     */     extends RegistryEntryArgumentType<Dialog>
/*     */   {
/*     */     protected DialogArgumentType(CommandRegistryAccess registryAccess) {
/* 148 */       super(registryAccess, RegistryKeys.DIALOG, Dialog.CODEC);
/*     */     } } public static final class DirectParser<T, O> extends Record implements EntryParser<T, O> { private final O value; public DirectParser(O object) {
/*     */       this.value = object;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser<TT;TO;>;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser<TT;TO;>;
/*     */     }
/*     */     public RegistryEntry<T> parse(ImmutableStringReader reader, RegistryWrapper.WrapperLookup registries, DynamicOps<O> ops, Codec<T> codec, RegistryWrapper.Impl<T> registryAccess) throws CommandSyntaxException {
/* 157 */       return RegistryEntry.of(codec.parse((DynamicOps)registries.getOps(ops), this.value)
/* 158 */           .getOrThrow(error -> RegistryEntryArgumentType.FAILED_TO_PARSE_EXCEPTION.createWithContext(immutableStringReader, error)));
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser<TT;TO;>;
/*     */     }
/*     */     
/*     */     public O value() {
/*     */       return this.value;
/*     */     } }
/*     */   
/*     */   public static class LootConditionArgumentType extends RegistryEntryArgumentType<LootCondition> {
/*     */     protected LootConditionArgumentType(CommandRegistryAccess registryAccess) {
/* 171 */       super(registryAccess, RegistryKeys.PREDICATE, LootCondition.CODEC);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class LootFunctionArgumentType extends RegistryEntryArgumentType<LootFunction> {
/*     */     protected LootFunctionArgumentType(CommandRegistryAccess registryAccess) {
/* 177 */       super(registryAccess, RegistryKeys.ITEM_MODIFIER, LootFunctionTypes.CODEC);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class LootTableArgumentType extends RegistryEntryArgumentType<LootTable> {
/*     */     protected LootTableArgumentType(CommandRegistryAccess registryAccess) {
/* 183 */       super(registryAccess, RegistryKeys.LOOT_TABLE, LootTable.CODEC);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples()
/*     */   {
/* 193 */     return EXAMPLES; } public static final class ReferenceParser<T, O> extends Record implements EntryParser<T, O> { private final RegistryKey<T> key; public RegistryEntry<T> parse(ImmutableStringReader reader, RegistryWrapper.WrapperLookup registries, DynamicOps<O> ops, Codec<T> codec, RegistryWrapper.Impl<T> registryAccess) throws CommandSyntaxException { return (RegistryEntry<T>)registryAccess.getOptional(this.key).orElseThrow(() -> RegistryEntryArgumentType.NO_SUCH_ELEMENT_EXCEPTION.createWithContext(immutableStringReader, this.key.getValue(), this.key.getRegistry())); }
/*     */ 
/*     */     
/*     */     public ReferenceParser(RegistryKey<T> registryKey) {
/*     */       this.key = registryKey;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser<TT;TO;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser<TT;TO;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$ReferenceParser<TT;TO;>;
/*     */     }
/*     */     
/*     */     public RegistryKey<T> key() {
/*     */       return this.key;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface EntryParser<T, O> {
/*     */     RegistryEntry<T> parse(ImmutableStringReader param1ImmutableStringReader, RegistryWrapper.WrapperLookup param1WrapperLookup, DynamicOps<O> param1DynamicOps, Codec<T> param1Codec, RegistryWrapper.Impl<T> param1Impl) throws CommandSyntaxException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryEntryArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */