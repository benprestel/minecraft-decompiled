/*     */ package net.minecraft.server.command;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.stream.JsonWriter;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionProvider;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.IOException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.TextArgumentType;
/*     */ import net.minecraft.resource.ResourcePackManager;
/*     */ import net.minecraft.resource.ResourcePackProfile;
/*     */ import net.minecraft.resource.ResourcePackSource;
/*     */ import net.minecraft.resource.ResourceType;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.resource.metadata.PackResourceMetadata;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.WorldSavePath;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DatapackCommand {
/*  49 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final DynamicCommandExceptionType UNKNOWN_DATAPACK_EXCEPTION; private static final DynamicCommandExceptionType ALREADY_ENABLED_EXCEPTION; private static final DynamicCommandExceptionType ALREADY_DISABLED_EXCEPTION; static { UNKNOWN_DATAPACK_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.datapack.unknown", new Object[] { name }));
/*     */ 
/*     */     
/*  52 */     ALREADY_ENABLED_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.datapack.enable.failed", new Object[] { name }));
/*     */ 
/*     */     
/*  55 */     ALREADY_DISABLED_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.datapack.disable.failed", new Object[] { name }));
/*     */ 
/*     */     
/*  58 */     CANNOT_DISABLE_FEATURE_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.datapack.disable.failed.feature", new Object[] { name }));
/*     */ 
/*     */     
/*  61 */     NO_FLAGS_EXCEPTION = new Dynamic2CommandExceptionType((name, flags) -> Text.stringifiedTranslatable("commands.datapack.enable.failed.no_flags", new Object[] { name, flags }));
/*     */ 
/*     */     
/*  64 */     INVALID_NAME_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.datapack.create.invalid_name", new Object[] { name }));
/*     */ 
/*     */     
/*  67 */     INVALID_FULL_NAME_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.datapack.create.invalid_full_name", new Object[] { name }));
/*     */ 
/*     */     
/*  70 */     ALREADY_EXISTS_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.datapack.create.already_exists", new Object[] { name }));
/*     */ 
/*     */     
/*  73 */     METADATA_ENCODE_FAILURE_EXCEPTION = new Dynamic2CommandExceptionType((name, message) -> Text.stringifiedTranslatable("commands.datapack.create.metadata_encode_failure", new Object[] { name, message }));
/*     */ 
/*     */     
/*  76 */     IO_FAILURE_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.datapack.create.io_failure", new Object[] { name }));
/*     */ 
/*     */     
/*  79 */     ENABLED_CONTAINERS_SUGGESTION_PROVIDER = ((context, builder) -> CommandSource.suggestMatching(((ServerCommandSource)context.getSource()).getServer().getDataPackManager().getEnabledIds().stream().map(StringArgumentType::escapeIfRequired), builder)); DISABLED_CONTAINERS_SUGGESTION_PROVIDER = ((context, builder) -> {
/*     */         ResourcePackManager resourcePackManager = ((ServerCommandSource)context.getSource()).getServer().getDataPackManager();
/*     */         Collection<String> collection = resourcePackManager.getEnabledIds();
/*     */         FeatureSet featureSet = ((ServerCommandSource)context.getSource()).getEnabledFeatures();
/*     */         return CommandSource.suggestMatching(resourcePackManager.getProfiles().stream().filter(()).map(ResourcePackProfile::getId).filter(()).map(StringArgumentType::escapeIfRequired), builder);
/*     */       }); }
/*     */   
/*     */   private static final DynamicCommandExceptionType CANNOT_DISABLE_FEATURE_EXCEPTION;
/*     */   private static final Dynamic2CommandExceptionType NO_FLAGS_EXCEPTION;
/*     */   private static final DynamicCommandExceptionType INVALID_NAME_EXCEPTION;
/*     */   private static final DynamicCommandExceptionType INVALID_FULL_NAME_EXCEPTION;
/*     */   private static final DynamicCommandExceptionType ALREADY_EXISTS_EXCEPTION;
/*     */   private static final Dynamic2CommandExceptionType METADATA_ENCODE_FAILURE_EXCEPTION;
/*     */   private static final DynamicCommandExceptionType IO_FAILURE_EXCEPTION;
/*     */   private static final SuggestionProvider<ServerCommandSource> ENABLED_CONTAINERS_SUGGESTION_PROVIDER;
/*     */   private static final SuggestionProvider<ServerCommandSource> DISABLED_CONTAINERS_SUGGESTION_PROVIDER;
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  97 */     dispatcher.register(
/*  98 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("datapack")
/*  99 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 100 */         .then(
/* 101 */           CommandManager.literal("enable")
/* 102 */           .then((
/* 103 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("name", (ArgumentType<T>)StringArgumentType.string())
/* 104 */             .suggests(DISABLED_CONTAINERS_SUGGESTION_PROVIDER)
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 109 */             .executes(context -> executeEnable((ServerCommandSource)context.getSource(), getPackContainer(context, "name", true), ())))
/*     */ 
/*     */             
/* 112 */             .then(
/* 113 */               CommandManager.literal("after")
/* 114 */               .then(
/* 115 */                 CommandManager.<T>argument("existing", (ArgumentType<T>)StringArgumentType.string())
/* 116 */                 .suggests(ENABLED_CONTAINERS_SUGGESTION_PROVIDER)
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 121 */                 .executes(context -> executeEnable((ServerCommandSource)context.getSource(), getPackContainer(context, "name", true), ())))))
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 126 */             .then(
/* 127 */               CommandManager.literal("before")
/* 128 */               .then(
/* 129 */                 CommandManager.<T>argument("existing", (ArgumentType<T>)StringArgumentType.string())
/* 130 */                 .suggests(ENABLED_CONTAINERS_SUGGESTION_PROVIDER)
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 135 */                 .executes(context -> executeEnable((ServerCommandSource)context.getSource(), getPackContainer(context, "name", true), ())))))
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 140 */             .then(CommandManager.literal("last").executes(context -> executeEnable((ServerCommandSource)context.getSource(), getPackContainer(context, "name", true), List::add))))
/* 141 */             .then(
/* 142 */               CommandManager.literal("first")
/* 143 */               .executes(context -> executeEnable((ServerCommandSource)context.getSource(), getPackContainer(context, "name", true), ()))))))
/*     */ 
/*     */ 
/*     */         
/* 147 */         .then(
/* 148 */           CommandManager.literal("disable")
/* 149 */           .then(
/* 150 */             CommandManager.<T>argument("name", (ArgumentType<T>)StringArgumentType.string())
/* 151 */             .suggests(ENABLED_CONTAINERS_SUGGESTION_PROVIDER)
/* 152 */             .executes(context -> executeDisable((ServerCommandSource)context.getSource(), getPackContainer(context, "name", false))))))
/*     */ 
/*     */         
/* 155 */         .then((
/* 156 */           (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("list")
/* 157 */           .executes(context -> executeList((ServerCommandSource)context.getSource())))
/* 158 */           .then(CommandManager.literal("available").executes(context -> executeListAvailable((ServerCommandSource)context.getSource()))))
/* 159 */           .then(CommandManager.literal("enabled").executes(context -> executeListEnabled((ServerCommandSource)context.getSource())))))
/*     */         
/* 161 */         .then((
/* 162 */           (LiteralArgumentBuilder)CommandManager.literal("create")
/* 163 */           .requires((Predicate)CommandManager.requirePermissionLevel(4)))
/* 164 */           .then(
/* 165 */             CommandManager.<T>argument("id", (ArgumentType<T>)StringArgumentType.string())
/* 166 */             .then(
/* 167 */               CommandManager.<T>argument("description", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */               
/* 170 */               .executes(context -> executeCreate((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "id"), TextArgumentType.parseTextArgument(context, "description")))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeCreate(ServerCommandSource source, String id, Text description) throws CommandSyntaxException {
/* 180 */     Path path = source.getServer().getSavePath(WorldSavePath.DATAPACKS);
/* 181 */     if (!PathUtil.isFileNameValid(id))
/* 182 */       throw INVALID_NAME_EXCEPTION.create(id); 
/* 183 */     if (!PathUtil.isNotReservedWindowsName(id)) {
/* 184 */       throw INVALID_FULL_NAME_EXCEPTION.create(id);
/*     */     }
/* 186 */     Path path2 = path.resolve(id);
/* 187 */     if (Files.exists(path2, new java.nio.file.LinkOption[0])) {
/* 188 */       throw ALREADY_EXISTS_EXCEPTION.create(id);
/*     */     }
/*     */     
/* 191 */     PackResourceMetadata packResourceMetadata = new PackResourceMetadata(description, SharedConstants.getGameVersion().packVersion(ResourceType.SERVER_DATA), Optional.empty());
/*     */     
/* 193 */     DataResult<JsonElement> dataResult = PackResourceMetadata.CODEC.encodeStart((DynamicOps)JsonOps.INSTANCE, packResourceMetadata);
/* 194 */     Optional<DataResult.Error<JsonElement>> optional = dataResult.error();
/* 195 */     if (optional.isPresent()) {
/* 196 */       throw METADATA_ENCODE_FAILURE_EXCEPTION.create(id, ((DataResult.Error)optional.get()).message());
/*     */     }
/* 198 */     JsonObject jsonObject = new JsonObject();
/* 199 */     jsonObject.add(PackResourceMetadata.SERIALIZER.name(), (JsonElement)dataResult.getOrThrow());
/*     */     
/*     */     try {
/* 202 */       Files.createDirectory(path2, (FileAttribute<?>[])new FileAttribute[0]);
/* 203 */       Files.createDirectory(path2.resolve(ResourceType.SERVER_DATA.getDirectory()), (FileAttribute<?>[])new FileAttribute[0]);
/* 204 */       BufferedWriter bufferedWriter = Files.newBufferedWriter(path2.resolve("pack.mcmeta"), StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */       
/* 207 */       try { JsonWriter jsonWriter = new JsonWriter(bufferedWriter);
/*     */ 
/*     */         
/* 210 */         try { jsonWriter.setSerializeNulls(false);
/* 211 */           jsonWriter.setIndent("  ");
/* 212 */           JsonHelper.writeSorted(jsonWriter, (JsonElement)jsonObject, null);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 236 */           jsonWriter.close(); } catch (Throwable throwable) { try { jsonWriter.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  if (bufferedWriter != null) bufferedWriter.close();  } catch (Throwable throwable) { if (bufferedWriter != null)
/*     */           try { bufferedWriter.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/*     */     
/* 239 */     } catch (IOException iOException) {
/* 240 */       LOGGER.warn("Failed to create pack at {}", path.toAbsolutePath(), iOException);
/* 241 */       throw IO_FAILURE_EXCEPTION.create(id);
/*     */     } 
/*     */     
/* 244 */     source.sendFeedback(() -> Text.translatable("commands.datapack.create.success", new Object[] { string }), true);
/* 245 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeEnable(ServerCommandSource source, ResourcePackProfile container, PackAdder packAdder) throws CommandSyntaxException {
/* 252 */     ResourcePackManager resourcePackManager = source.getServer().getDataPackManager();
/* 253 */     List<ResourcePackProfile> list = Lists.newArrayList(resourcePackManager.getEnabledProfiles());
/* 254 */     packAdder.apply(list, container);
/* 255 */     source.sendFeedback(() -> Text.translatable("commands.datapack.modify.enable", new Object[] { resourcePackProfile.getInformationText(true) }), true);
/* 256 */     ReloadCommand.tryReloadDataPacks((Collection<String>)list.stream().map(ResourcePackProfile::getId).collect(Collectors.toList()), source);
/* 257 */     return list.size();
/*     */   }
/*     */   
/*     */   private static int executeDisable(ServerCommandSource source, ResourcePackProfile container) {
/* 261 */     ResourcePackManager resourcePackManager = source.getServer().getDataPackManager();
/* 262 */     List<ResourcePackProfile> list = Lists.newArrayList(resourcePackManager.getEnabledProfiles());
/* 263 */     list.remove(container);
/* 264 */     source.sendFeedback(() -> Text.translatable("commands.datapack.modify.disable", new Object[] { resourcePackProfile.getInformationText(true) }), true);
/* 265 */     ReloadCommand.tryReloadDataPacks((Collection<String>)list.stream().map(ResourcePackProfile::getId).collect(Collectors.toList()), source);
/* 266 */     return list.size();
/*     */   }
/*     */   
/*     */   private static int executeList(ServerCommandSource source) {
/* 270 */     return executeListEnabled(source) + executeListAvailable(source);
/*     */   }
/*     */   
/*     */   private static int executeListAvailable(ServerCommandSource source) {
/* 274 */     ResourcePackManager resourcePackManager = source.getServer().getDataPackManager();
/* 275 */     resourcePackManager.scanPacks();
/* 276 */     Collection<ResourcePackProfile> collection = resourcePackManager.getEnabledProfiles();
/* 277 */     Collection<ResourcePackProfile> collection2 = resourcePackManager.getProfiles();
/* 278 */     FeatureSet featureSet = source.getEnabledFeatures();
/*     */     
/* 280 */     List<ResourcePackProfile> list = collection2.stream().filter(profile -> (!collection.contains(profile) && profile.getRequestedFeatures().isSubsetOf(featureSet))).toList();
/*     */     
/* 282 */     if (list.isEmpty()) {
/* 283 */       source.sendFeedback(() -> Text.translatable("commands.datapack.list.available.none"), false);
/*     */     } else {
/*     */       
/* 286 */       source.sendFeedback(() -> Text.translatable("commands.datapack.list.available.success", new Object[] { Integer.valueOf(list.size()), Texts.join(list, ()) }), false);
/*     */     } 
/*     */ 
/*     */     
/* 290 */     return list.size();
/*     */   }
/*     */   
/*     */   private static int executeListEnabled(ServerCommandSource source) {
/* 294 */     ResourcePackManager resourcePackManager = source.getServer().getDataPackManager();
/* 295 */     resourcePackManager.scanPacks();
/* 296 */     Collection<? extends ResourcePackProfile> collection = resourcePackManager.getEnabledProfiles();
/* 297 */     if (collection.isEmpty()) {
/* 298 */       source.sendFeedback(() -> Text.translatable("commands.datapack.list.enabled.none"), false);
/*     */     } else {
/*     */       
/* 301 */       source.sendFeedback(() -> Text.translatable("commands.datapack.list.enabled.success", new Object[] { Integer.valueOf(collection.size()), Texts.join(collection, ()) }), false);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 306 */     return collection.size();
/*     */   }
/*     */   
/*     */   private static ResourcePackProfile getPackContainer(CommandContext<ServerCommandSource> context, String name, boolean enable) throws CommandSyntaxException {
/* 310 */     String string = StringArgumentType.getString(context, name);
/* 311 */     ResourcePackManager resourcePackManager = ((ServerCommandSource)context.getSource()).getServer().getDataPackManager();
/* 312 */     ResourcePackProfile resourcePackProfile = resourcePackManager.getProfile(string);
/* 313 */     if (resourcePackProfile == null) {
/* 314 */       throw UNKNOWN_DATAPACK_EXCEPTION.create(string);
/*     */     }
/* 316 */     boolean bl = resourcePackManager.getEnabledProfiles().contains(resourcePackProfile);
/* 317 */     if (enable && bl)
/* 318 */       throw ALREADY_ENABLED_EXCEPTION.create(string); 
/* 319 */     if (!enable && !bl) {
/* 320 */       throw ALREADY_DISABLED_EXCEPTION.create(string);
/*     */     }
/* 322 */     FeatureSet featureSet = ((ServerCommandSource)context.getSource()).getEnabledFeatures();
/* 323 */     FeatureSet featureSet2 = resourcePackProfile.getRequestedFeatures();
/* 324 */     if (!enable && !featureSet2.isEmpty() && resourcePackProfile.getSource() == ResourcePackSource.FEATURE)
/* 325 */       throw CANNOT_DISABLE_FEATURE_EXCEPTION.create(string); 
/* 326 */     if (!featureSet2.isSubsetOf(featureSet)) {
/* 327 */       throw NO_FLAGS_EXCEPTION.create(string, FeatureFlags.printMissingFlags(featureSet, featureSet2));
/*     */     }
/* 329 */     return resourcePackProfile;
/*     */   }
/*     */   
/*     */   private static interface PackAdder {
/*     */     void apply(List<ResourcePackProfile> param1List, ResourcePackProfile param1ResourcePackProfile) throws CommandSyntaxException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DatapackCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */