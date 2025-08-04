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
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ 
/*     */ public class RegistryEntryReferenceArgumentType<T> implements ArgumentType<RegistryEntry.Reference<T>> {
/*  38 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo:bar", "012" }); private static final DynamicCommandExceptionType NOT_SUMMONABLE_EXCEPTION; public static final Dynamic2CommandExceptionType NOT_FOUND_EXCEPTION; static { NOT_SUMMONABLE_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("entity.not_summonable", new Object[] { id }));
/*     */ 
/*     */     
/*  41 */     NOT_FOUND_EXCEPTION = new Dynamic2CommandExceptionType((element, type) -> Text.stringifiedTranslatable("argument.resource.not_found", new Object[] { element, type }));
/*     */ 
/*     */     
/*  44 */     INVALID_TYPE_EXCEPTION = new Dynamic3CommandExceptionType((element, type, expectedType) -> Text.stringifiedTranslatable("argument.resource.invalid_type", new Object[] { element, type, expectedType })); }
/*     */   
/*     */   public static final Dynamic3CommandExceptionType INVALID_TYPE_EXCEPTION; final RegistryKey<? extends Registry<T>> registryRef;
/*     */   private final RegistryWrapper<T> registryWrapper;
/*     */   
/*     */   public RegistryEntryReferenceArgumentType(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registryRef) {
/*  50 */     this.registryRef = registryRef;
/*  51 */     this.registryWrapper = (RegistryWrapper<T>)registryAccess.getOrThrow(registryRef);
/*     */   }
/*     */   
/*     */   public static <T> RegistryEntryReferenceArgumentType<T> registryEntry(CommandRegistryAccess registryAccess, RegistryKey<? extends Registry<T>> registryRef) {
/*  55 */     return new RegistryEntryReferenceArgumentType<>(registryAccess, registryRef);
/*     */   }
/*     */   
/*     */   public static <T> RegistryEntry.Reference<T> getRegistryEntry(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef) throws CommandSyntaxException {
/*  59 */     RegistryEntry.Reference<T> reference = (RegistryEntry.Reference<T>)context.getArgument(name, RegistryEntry.Reference.class);
/*  60 */     RegistryKey<?> registryKey = reference.registryKey();
/*  61 */     if (registryKey.isOf(registryRef)) {
/*  62 */       return reference;
/*     */     }
/*  64 */     throw INVALID_TYPE_EXCEPTION.create(registryKey.getValue(), registryKey.getRegistry(), registryRef.getValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public static RegistryEntry.Reference<EntityAttribute> getEntityAttribute(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  69 */     return getRegistryEntry(context, name, RegistryKeys.ATTRIBUTE);
/*     */   }
/*     */   
/*     */   public static RegistryEntry.Reference<ConfiguredFeature<?, ?>> getConfiguredFeature(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  73 */     return getRegistryEntry(context, name, RegistryKeys.CONFIGURED_FEATURE);
/*     */   }
/*     */   
/*     */   public static RegistryEntry.Reference<Structure> getStructure(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  77 */     return getRegistryEntry(context, name, RegistryKeys.STRUCTURE);
/*     */   }
/*     */   
/*     */   public static RegistryEntry.Reference<EntityType<?>> getEntityType(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  81 */     return getRegistryEntry(context, name, RegistryKeys.ENTITY_TYPE);
/*     */   }
/*     */   
/*     */   public static RegistryEntry.Reference<EntityType<?>> getSummonableEntityType(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  85 */     RegistryEntry.Reference<EntityType<?>> reference = getRegistryEntry(context, name, RegistryKeys.ENTITY_TYPE);
/*  86 */     if (!((EntityType)reference.value()).isSummonable()) {
/*  87 */       throw NOT_SUMMONABLE_EXCEPTION.create(reference.registryKey().getValue().toString());
/*     */     }
/*  89 */     return reference;
/*     */   }
/*     */ 
/*     */   
/*     */   public static RegistryEntry.Reference<StatusEffect> getStatusEffect(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  94 */     return getRegistryEntry(context, name, RegistryKeys.STATUS_EFFECT);
/*     */   }
/*     */   
/*     */   public static RegistryEntry.Reference<Enchantment> getEnchantment(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  98 */     return getRegistryEntry(context, name, RegistryKeys.ENCHANTMENT);
/*     */   }
/*     */   
/*     */   public RegistryEntry.Reference<T> parse(StringReader stringReader) throws CommandSyntaxException {
/* 102 */     Identifier identifier = Identifier.fromCommandInput(stringReader);
/* 103 */     RegistryKey<T> registryKey = RegistryKey.of(this.registryRef, identifier);
/*     */ 
/*     */     
/* 106 */     return (RegistryEntry.Reference<T>)this.registryWrapper.getOptional(registryKey).orElseThrow(() -> NOT_FOUND_EXCEPTION.createWithContext((ImmutableStringReader)stringReader, identifier, this.registryRef.getValue()));
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 111 */     return CommandSource.listSuggestions(context, builder, this.registryRef, CommandSource.SuggestedIdType.ELEMENTS);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/* 116 */     return EXAMPLES;
/*     */   }
/*     */   
/*     */   public static class Serializer<T>
/*     */     implements ArgumentSerializer<RegistryEntryReferenceArgumentType<T>, Serializer<T>.Properties> {
/*     */     public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 122 */       packetByteBuf.writeRegistryKey(properties.registryRef);
/*     */     }
/*     */     
/*     */     public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 126 */       return new Properties(this, packetByteBuf.readRegistryRefKey());
/*     */     }
/*     */     
/*     */     public void writeJson(Properties properties, JsonObject jsonObject) {
/* 130 */       jsonObject.addProperty("registry", properties.registryRef.getValue().toString());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public final class Properties
/*     */       implements ArgumentSerializer.ArgumentTypeProperties<RegistryEntryReferenceArgumentType<T>>
/*     */     {
/*     */       final RegistryKey<? extends Registry<T>> registryRef;
/*     */ 
/*     */ 
/*     */       
/*     */       Properties(RegistryEntryReferenceArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/* 143 */         this.registryRef = registryRef;
/*     */       }
/*     */       
/*     */       public RegistryEntryReferenceArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/* 147 */         return new RegistryEntryReferenceArgumentType<>(commandRegistryAccess, this.registryRef);
/*     */       }
/*     */       
/*     */       public ArgumentSerializer<RegistryEntryReferenceArgumentType<T>, ?> getSerializer()
/*     */       {
/* 152 */         return this.field_40407; } } public Properties getArgumentTypeProperties(RegistryEntryReferenceArgumentType<T> registryEntryReferenceArgumentType) { return new Properties(this, registryEntryReferenceArgumentType.registryRef); } } public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistryEntryReferenceArgumentType<T>> { public ArgumentSerializer<RegistryEntryReferenceArgumentType<T>, ?> getSerializer() { return this.field_40407; }
/*     */ 
/*     */     
/*     */     final RegistryKey<? extends Registry<T>> registryRef;
/*     */     
/*     */     Properties(RegistryEntryReferenceArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/*     */       this.registryRef = registryRef;
/*     */     }
/*     */     
/*     */     public RegistryEntryReferenceArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/*     */       return new RegistryEntryReferenceArgumentType<>(commandRegistryAccess, this.registryRef);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryEntryReferenceArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */