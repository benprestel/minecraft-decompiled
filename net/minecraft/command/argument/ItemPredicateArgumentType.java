/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Decoder;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.component.ComponentPredicate;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ 
/*     */ public class ItemPredicateArgumentType extends ParserBackedArgumentType<ItemPredicateArgumentType.ItemStackPredicateArgument> {
/*  41 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "stick", "minecraft:stick", "#stick", "#stick{foo:'bar'}" }); static final DynamicCommandExceptionType INVALID_ITEM_ID_EXCEPTION; static final DynamicCommandExceptionType UNKNOWN_ITEM_TAG_EXCEPTION; static final DynamicCommandExceptionType UNKNOWN_ITEM_COMPONENT_EXCEPTION; static final Dynamic2CommandExceptionType MALFORMED_ITEM_COMPONENT_EXCEPTION; static final DynamicCommandExceptionType UNKNOWN_ITEM_PREDICATE_EXCEPTION; static final Dynamic2CommandExceptionType MALFORMED_ITEM_PREDICATE_EXCEPTION; static { INVALID_ITEM_ID_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("argument.item.id.invalid", new Object[] { id }));
/*     */ 
/*     */     
/*  44 */     UNKNOWN_ITEM_TAG_EXCEPTION = new DynamicCommandExceptionType(tag -> Text.stringifiedTranslatable("arguments.item.tag.unknown", new Object[] { tag }));
/*     */ 
/*     */     
/*  47 */     UNKNOWN_ITEM_COMPONENT_EXCEPTION = new DynamicCommandExceptionType(component -> Text.stringifiedTranslatable("arguments.item.component.unknown", new Object[] { component }));
/*     */ 
/*     */     
/*  50 */     MALFORMED_ITEM_COMPONENT_EXCEPTION = new Dynamic2CommandExceptionType((componentId, component) -> Text.stringifiedTranslatable("arguments.item.component.malformed", new Object[] { componentId, component }));
/*     */ 
/*     */     
/*  53 */     UNKNOWN_ITEM_PREDICATE_EXCEPTION = new DynamicCommandExceptionType(predicate -> Text.stringifiedTranslatable("arguments.item.predicate.unknown", new Object[] { predicate }));
/*     */ 
/*     */     
/*  56 */     MALFORMED_ITEM_PREDICATE_EXCEPTION = new Dynamic2CommandExceptionType((predicateId, predicate) -> Text.stringifiedTranslatable("arguments.item.predicate.malformed", new Object[] { predicateId, predicate })); } private static final Identifier COUNT_ID = Identifier.ofVanilla("count");
/*     */   
/*     */   static final Map<Identifier, ComponentCheck> SPECIAL_COMPONENT_CHECKS;
/*     */   static final Map<Identifier, SubPredicateCheck> SPECIAL_SUB_PREDICATE_CHECKS;
/*     */   
/*     */   static {
/*  62 */     SPECIAL_COMPONENT_CHECKS = (Map<Identifier, ComponentCheck>)Stream.<ComponentCheck>of(new ComponentCheck(COUNT_ID, stack -> true, NumberRange.IntRange.CODEC.map(range -> ()))).collect(Collectors.toUnmodifiableMap(ComponentCheck::id, check -> check));
/*     */ 
/*     */ 
/*     */     
/*  66 */     SPECIAL_SUB_PREDICATE_CHECKS = (Map<Identifier, SubPredicateCheck>)Stream.<SubPredicateCheck>of(new SubPredicateCheck(COUNT_ID, NumberRange.IntRange.CODEC.map(range -> ()))).collect(Collectors.toUnmodifiableMap(SubPredicateCheck::id, check -> check));
/*     */   }
/*     */   
/*  69 */   public ItemPredicateArgumentType(CommandRegistryAccess commandRegistryAccess) { super(ItemPredicateParsing.createParser(new Context((RegistryWrapper.WrapperLookup)commandRegistryAccess)).map(list -> {
/*     */             Objects.requireNonNull(Util.allOf(list));
/*     */             return Util.allOf(list)::test;
/*     */           })); } public static ItemPredicateArgumentType itemPredicate(CommandRegistryAccess commandRegistryAccess) {
/*  73 */     return new ItemPredicateArgumentType(commandRegistryAccess);
/*     */   }
/*     */   
/*     */   public static ItemStackPredicateArgument getItemStackPredicate(CommandContext<ServerCommandSource> context, String name) {
/*  77 */     return (ItemStackPredicateArgument)context.getArgument(name, ItemStackPredicateArgument.class);
/*     */   }
/*     */   
/*     */   private static final class ComponentCheck
/*     */     extends Record
/*     */   {
/*     */     private final Identifier id;
/*     */     final Predicate<ItemStack> presenceChecker;
/*     */     private final Decoder<? extends Predicate<ItemStack>> valueChecker;
/*     */     
/*     */     public static <T> ComponentCheck read(ImmutableStringReader reader, Identifier id, ComponentType<T> type) throws CommandSyntaxException {
/*  88 */       Codec<T> codec = type.getCodec();
/*  89 */       if (codec == null) {
/*  90 */         throw ItemPredicateArgumentType.UNKNOWN_ITEM_COMPONENT_EXCEPTION.createWithContext(reader, id);
/*     */       }
/*  92 */       return new ComponentCheck(id, stack -> stack.contains(componentType), codec.map(expected -> ()));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Predicate<ItemStack> createPredicate(ImmutableStringReader reader, Dynamic<?> value) throws CommandSyntaxException {
/* 100 */       DataResult<? extends Predicate<ItemStack>> dataResult = this.valueChecker.parse(value);
/*     */       
/* 102 */       return (Predicate<ItemStack>)dataResult.getOrThrow(error -> ItemPredicateArgumentType.MALFORMED_ITEM_COMPONENT_EXCEPTION.createWithContext(immutableStringReader, this.id.toString(), error));
/*     */     } ComponentCheck(Identifier identifier, Predicate<ItemStack> predicate, Decoder<? extends Predicate<ItemStack>> decoder) { this.id = identifier;
/*     */       this.presenceChecker = predicate;
/*     */       this.valueChecker = decoder; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/ItemPredicateArgumentType$ComponentCheck;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/ItemPredicateArgumentType$ComponentCheck; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/ItemPredicateArgumentType$ComponentCheck;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/ItemPredicateArgumentType$ComponentCheck; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/ItemPredicateArgumentType$ComponentCheck;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/ItemPredicateArgumentType$ComponentCheck;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public Identifier id() {
/*     */       return this.id;
/*     */     } public Predicate<ItemStack> presenceChecker() {
/*     */       return this.presenceChecker;
/*     */     }
/*     */     public Decoder<? extends Predicate<ItemStack>> valueChecker() {
/*     */       return this.valueChecker;
/*     */     } }
/*     */   private static class Context implements ItemPredicateParsing.Callbacks<Predicate<ItemStack>, ComponentCheck, SubPredicateCheck> { private final RegistryWrapper.WrapperLookup registries; private final RegistryWrapper.Impl<Item> itemRegistryWrapper; private final RegistryWrapper.Impl<ComponentType<?>> dataComponentTypeRegistryWrapper; private final RegistryWrapper.Impl<ComponentPredicate.Type<?>> itemSubPredicateTypeRegistryWrapper;
/*     */     Context(RegistryWrapper.WrapperLookup registries) {
/* 115 */       this.registries = registries;
/* 116 */       this.itemRegistryWrapper = registries.getOrThrow(RegistryKeys.ITEM);
/* 117 */       this.dataComponentTypeRegistryWrapper = registries.getOrThrow(RegistryKeys.DATA_COMPONENT_TYPE);
/* 118 */       this.itemSubPredicateTypeRegistryWrapper = registries.getOrThrow(RegistryKeys.DATA_COMPONENT_PREDICATE_TYPE);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Predicate<ItemStack> itemMatchPredicate(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException {
/* 124 */       RegistryEntry.Reference<Item> reference = (RegistryEntry.Reference<Item>)this.itemRegistryWrapper.getOptional(RegistryKey.of(RegistryKeys.ITEM, identifier)).orElseThrow(() -> ItemPredicateArgumentType.INVALID_ITEM_ID_EXCEPTION.createWithContext(immutableStringReader, identifier));
/* 125 */       return stack -> stack.itemMatches((RegistryEntry)reference);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Predicate<ItemStack> tagMatchPredicate(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException {
/* 131 */       RegistryEntryList<Item> registryEntryList = (RegistryEntryList<Item>)this.itemRegistryWrapper.getOptional(TagKey.of(RegistryKeys.ITEM, identifier)).orElseThrow(() -> ItemPredicateArgumentType.UNKNOWN_ITEM_TAG_EXCEPTION.createWithContext(immutableStringReader, identifier));
/* 132 */       return stack -> stack.isIn(registryEntryList);
/*     */     }
/*     */     
/*     */     public ItemPredicateArgumentType.ComponentCheck componentCheck(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException {
/* 136 */       ItemPredicateArgumentType.ComponentCheck componentCheck = ItemPredicateArgumentType.SPECIAL_COMPONENT_CHECKS.get(identifier);
/*     */       
/* 138 */       if (componentCheck != null) {
/* 139 */         return componentCheck;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 144 */       ComponentType<?> componentType = (ComponentType)this.dataComponentTypeRegistryWrapper.getOptional(RegistryKey.of(RegistryKeys.DATA_COMPONENT_TYPE, identifier)).map(RegistryEntry::value).orElseThrow(() -> ItemPredicateArgumentType.UNKNOWN_ITEM_COMPONENT_EXCEPTION.createWithContext(immutableStringReader, identifier));
/* 145 */       return ItemPredicateArgumentType.ComponentCheck.read(immutableStringReader, identifier, componentType);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Predicate<ItemStack> componentMatchPredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.ComponentCheck componentCheck, Dynamic<?> dynamic) throws CommandSyntaxException {
/* 152 */       return componentCheck.createPredicate(immutableStringReader, RegistryOps.withRegistry(dynamic, this.registries));
/*     */     }
/*     */     
/*     */     public Predicate<ItemStack> componentPresencePredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.ComponentCheck componentCheck) {
/* 156 */       return componentCheck.presenceChecker;
/*     */     }
/*     */     
/*     */     public ItemPredicateArgumentType.SubPredicateCheck subPredicateCheck(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException {
/* 160 */       ItemPredicateArgumentType.SubPredicateCheck subPredicateCheck = ItemPredicateArgumentType.SPECIAL_SUB_PREDICATE_CHECKS.get(identifier);
/*     */       
/* 162 */       if (subPredicateCheck != null)
/* 163 */         return subPredicateCheck; 
/* 164 */       return (ItemPredicateArgumentType.SubPredicateCheck)this.itemSubPredicateTypeRegistryWrapper.getOptional(RegistryKey.of(RegistryKeys.DATA_COMPONENT_PREDICATE_TYPE, identifier))
/*     */         
/* 166 */         .map(SubPredicateCheck::new)
/* 167 */         .orElseThrow(() -> ItemPredicateArgumentType.UNKNOWN_ITEM_PREDICATE_EXCEPTION.createWithContext(immutableStringReader, identifier));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Predicate<ItemStack> subPredicatePredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.SubPredicateCheck subPredicateCheck, Dynamic<?> dynamic) throws CommandSyntaxException {
/* 173 */       return subPredicateCheck.createPredicate(immutableStringReader, RegistryOps.withRegistry(dynamic, this.registries));
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<Identifier> streamItemIds() {
/* 178 */       return this.itemRegistryWrapper.streamKeys().map(RegistryKey::getValue);
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<Identifier> streamTags() {
/* 183 */       return this.itemRegistryWrapper.streamTagKeys().map(TagKey::id);
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<Identifier> streamComponentIds() {
/* 188 */       return Stream.concat(ItemPredicateArgumentType.SPECIAL_COMPONENT_CHECKS
/* 189 */           .keySet().stream(), this.dataComponentTypeRegistryWrapper
/*     */ 
/*     */ 
/*     */           
/* 193 */           .streamEntries().filter(entry -> !((ComponentType)entry.value()).shouldSkipSerialization()).map(entry -> entry.registryKey().getValue()));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Stream<Identifier> streamSubPredicateIds() {
/* 199 */       return Stream.concat(ItemPredicateArgumentType.SPECIAL_SUB_PREDICATE_CHECKS
/* 200 */           .keySet().stream(), this.itemSubPredicateTypeRegistryWrapper.streamKeys().map(RegistryKey::getValue));
/*     */     }
/*     */ 
/*     */     
/*     */     public Predicate<ItemStack> negate(Predicate<ItemStack> predicate) {
/* 205 */       return predicate.negate();
/*     */     }
/*     */     
/*     */     public Predicate<ItemStack> anyOf(List<Predicate<ItemStack>> list) {
/* 209 */       return Util.anyOf(list);
/*     */     } }
/*     */ 
/*     */   
/*     */   private static final class SubPredicateCheck extends Record
/*     */   {
/*     */     private final Identifier id;
/*     */     private final Decoder<? extends Predicate<ItemStack>> type;
/*     */     
/* 218 */     public SubPredicateCheck(RegistryEntry.Reference<ComponentPredicate.Type<?>> type) { this(type.registryKey().getValue(), ((ComponentPredicate.Type)type.value()).getPredicateCodec().map(predicate -> { Objects.requireNonNull(predicate); return predicate::test;
/*     */             })); }
/*     */     SubPredicateCheck(Identifier identifier, Decoder<? extends Predicate<ItemStack>> decoder) { this.id = identifier; this.type = decoder; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/ItemPredicateArgumentType$SubPredicateCheck;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/ItemPredicateArgumentType$SubPredicateCheck; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/ItemPredicateArgumentType$SubPredicateCheck;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 222 */       //   0	7	0	this	Lnet/minecraft/command/argument/ItemPredicateArgumentType$SubPredicateCheck; } public Predicate<ItemStack> createPredicate(ImmutableStringReader reader, Dynamic<?> value) throws CommandSyntaxException { DataResult<? extends Predicate<ItemStack>> dataResult = this.type.parse(value);
/*     */       
/* 224 */       return (Predicate<ItemStack>)dataResult.getOrThrow(error -> ItemPredicateArgumentType.MALFORMED_ITEM_PREDICATE_EXCEPTION.createWithContext(immutableStringReader, this.id.toString(), error)); } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/ItemPredicateArgumentType$SubPredicateCheck;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/ItemPredicateArgumentType$SubPredicateCheck;
/* 224 */       //   0	8	1	object	Ljava/lang/Object; } public Identifier id() { return this.id; } public Decoder<? extends Predicate<ItemStack>> type() { return this.type; } } public Collection<String> getExamples() { return EXAMPLES; }
/*     */ 
/*     */   
/*     */   public static interface ItemStackPredicateArgument extends Predicate<ItemStack> {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemPredicateArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */