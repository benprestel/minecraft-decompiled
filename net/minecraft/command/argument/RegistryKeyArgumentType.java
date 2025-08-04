/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.ServerRecipeManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ 
/*     */ public class RegistryKeyArgumentType<T>
/*     */   implements ArgumentType<RegistryKey<T>> {
/*  38 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo:bar", "012" }); private static final DynamicCommandExceptionType INVALID_FEATURE_EXCEPTION; private static final DynamicCommandExceptionType INVALID_STRUCTURE_EXCEPTION; private static final DynamicCommandExceptionType INVALID_JIGSAW_EXCEPTION; static { INVALID_FEATURE_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("commands.place.feature.invalid", new Object[] { id }));
/*     */ 
/*     */     
/*  41 */     INVALID_STRUCTURE_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("commands.place.structure.invalid", new Object[] { id }));
/*     */ 
/*     */     
/*  44 */     INVALID_JIGSAW_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("commands.place.jigsaw.invalid", new Object[] { id }));
/*     */ 
/*     */     
/*  47 */     RECIPE_NOT_FOUND_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("recipe.notFound", new Object[] { id }));
/*     */ 
/*     */     
/*  50 */     ADVANCEMENT_NOT_FOUND_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("advancement.advancementNotFound", new Object[] { id })); }
/*     */   
/*     */   private static final DynamicCommandExceptionType RECIPE_NOT_FOUND_EXCEPTION; private static final DynamicCommandExceptionType ADVANCEMENT_NOT_FOUND_EXCEPTION; final RegistryKey<? extends Registry<T>> registryRef;
/*     */   
/*     */   public RegistryKeyArgumentType(RegistryKey<? extends Registry<T>> registryRef) {
/*  55 */     this.registryRef = registryRef;
/*     */   }
/*     */   
/*     */   public static <T> RegistryKeyArgumentType<T> registryKey(RegistryKey<? extends Registry<T>> registryRef) {
/*  59 */     return new RegistryKeyArgumentType<>(registryRef);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> RegistryKey<T> getKey(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef, DynamicCommandExceptionType invalidException) throws CommandSyntaxException {
/*  65 */     RegistryKey<?> registryKey = (RegistryKey)context.getArgument(name, RegistryKey.class);
/*  66 */     Optional<RegistryKey<T>> optional = registryKey.tryCast(registryRef);
/*  67 */     return optional.<Throwable>orElseThrow(() -> dynamicCommandExceptionType.create(registryKey.getValue()));
/*     */   }
/*     */   
/*     */   private static <T> Registry<T> getRegistry(CommandContext<ServerCommandSource> context, RegistryKey<? extends Registry<T>> registryRef) {
/*  71 */     return ((ServerCommandSource)context.getSource()).getServer().getRegistryManager().getOrThrow(registryRef);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> RegistryEntry.Reference<T> getRegistryEntry(CommandContext<ServerCommandSource> context, String name, RegistryKey<Registry<T>> registryRef, DynamicCommandExceptionType invalidException) throws CommandSyntaxException {
/*  77 */     RegistryKey<T> registryKey = getKey(context, name, registryRef, invalidException);
/*     */ 
/*     */     
/*  80 */     return (RegistryEntry.Reference<T>)getRegistry(context, registryRef).getOptional(registryKey).orElseThrow(() -> dynamicCommandExceptionType.create(registryKey.getValue()));
/*     */   }
/*     */   
/*     */   public static RegistryEntry.Reference<ConfiguredFeature<?, ?>> getConfiguredFeatureEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  84 */     return getRegistryEntry(context, name, RegistryKeys.CONFIGURED_FEATURE, INVALID_FEATURE_EXCEPTION);
/*     */   }
/*     */   
/*     */   public static RegistryEntry.Reference<Structure> getStructureEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  88 */     return getRegistryEntry(context, name, RegistryKeys.STRUCTURE, INVALID_STRUCTURE_EXCEPTION);
/*     */   }
/*     */   
/*     */   public static RegistryEntry.Reference<StructurePool> getStructurePoolEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  92 */     return getRegistryEntry(context, name, RegistryKeys.TEMPLATE_POOL, INVALID_JIGSAW_EXCEPTION);
/*     */   }
/*     */   
/*     */   public static RecipeEntry<?> getRecipeEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  96 */     ServerRecipeManager serverRecipeManager = ((ServerCommandSource)context.getSource()).getServer().getRecipeManager();
/*  97 */     RegistryKey<Recipe<?>> registryKey = getKey(context, name, RegistryKeys.RECIPE, RECIPE_NOT_FOUND_EXCEPTION);
/*  98 */     return (RecipeEntry)serverRecipeManager.get(registryKey).orElseThrow(() -> RECIPE_NOT_FOUND_EXCEPTION.create(registryKey.getValue()));
/*     */   }
/*     */   
/*     */   public static AdvancementEntry getAdvancementEntry(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 102 */     RegistryKey<Advancement> registryKey = getKey(context, name, RegistryKeys.ADVANCEMENT, ADVANCEMENT_NOT_FOUND_EXCEPTION);
/* 103 */     AdvancementEntry advancementEntry = ((ServerCommandSource)context.getSource()).getServer().getAdvancementLoader().get(registryKey.getValue());
/* 104 */     if (advancementEntry == null) {
/* 105 */       throw ADVANCEMENT_NOT_FOUND_EXCEPTION.create(registryKey.getValue());
/*     */     }
/* 107 */     return advancementEntry;
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryKey<T> parse(StringReader stringReader) throws CommandSyntaxException {
/* 112 */     Identifier identifier = Identifier.fromCommandInput(stringReader);
/* 113 */     return RegistryKey.of(this.registryRef, identifier);
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 118 */     return CommandSource.listSuggestions(context, builder, this.registryRef, CommandSource.SuggestedIdType.ELEMENTS);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/* 123 */     return EXAMPLES;
/*     */   }
/*     */   
/*     */   public static class Serializer<T> implements ArgumentSerializer<RegistryKeyArgumentType<T>, Serializer<T>.Properties> {
/*     */     public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 128 */       packetByteBuf.writeRegistryKey(properties.registryRef);
/*     */     }
/*     */     
/*     */     public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 132 */       return new Properties(this, packetByteBuf.readRegistryRefKey());
/*     */     }
/*     */     
/*     */     public void writeJson(Properties properties, JsonObject jsonObject) {
/* 136 */       jsonObject.addProperty("registry", properties.registryRef.getValue().toString());
/*     */     }
/*     */ 
/*     */     
/*     */     public final class Properties
/*     */       implements ArgumentSerializer.ArgumentTypeProperties<RegistryKeyArgumentType<T>>
/*     */     {
/*     */       final RegistryKey<? extends Registry<T>> registryRef;
/*     */ 
/*     */       
/*     */       Properties(RegistryKeyArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/* 147 */         this.registryRef = registryRef;
/*     */       }
/*     */       
/*     */       public RegistryKeyArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/* 151 */         return new RegistryKeyArgumentType<>(this.registryRef);
/*     */       }
/*     */       
/*     */       public ArgumentSerializer<RegistryKeyArgumentType<T>, ?> getSerializer()
/*     */       {
/* 156 */         return this.field_37916; } } public Properties getArgumentTypeProperties(RegistryKeyArgumentType<T> registryKeyArgumentType) { return new Properties(this, registryKeyArgumentType.registryRef); } } public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<RegistryKeyArgumentType<T>> { final RegistryKey<? extends Registry<T>> registryRef; public ArgumentSerializer<RegistryKeyArgumentType<T>, ?> getSerializer() { return this.field_37916; }
/*     */ 
/*     */     
/*     */     Properties(RegistryKeyArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/*     */       this.registryRef = registryRef;
/*     */     }
/*     */     
/*     */     public RegistryKeyArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/*     */       return new RegistryKeyArgumentType<>(this.registryRef);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryKeyArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */