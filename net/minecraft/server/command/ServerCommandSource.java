/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BinaryOperator;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.PermissionLevelSource;
/*     */ import net.minecraft.command.ReturnValueConsumer;
/*     */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.message.MessageType;
/*     */ import net.minecraft.network.message.SentMessage;
/*     */ import net.minecraft.network.message.SignedCommandArguments;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.function.Tracer;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.thread.FutureQueue;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServerCommandSource
/*     */   implements AbstractServerCommandSource<ServerCommandSource>, PermissionLevelSource, CommandSource
/*     */ {
/*     */   public static final SimpleCommandExceptionType REQUIRES_PLAYER_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("permissions.requires.player"));
/*     */   public static final SimpleCommandExceptionType REQUIRES_ENTITY_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("permissions.requires.entity"));
/*     */   private final CommandOutput output;
/*     */   private final Vec3d position;
/*     */   private final ServerWorld world;
/*     */   private final int level;
/*     */   private final String name;
/*     */   private final Text displayName;
/*     */   private final MinecraftServer server;
/*     */   private final boolean silent;
/*     */   @Nullable
/*     */   private final Entity entity;
/*     */   private final ReturnValueConsumer returnValueConsumer;
/*     */   private final EntityAnchorArgumentType.EntityAnchor entityAnchor;
/*     */   private final Vec2f rotation;
/*     */   private final SignedCommandArguments signedArguments;
/*     */   private final FutureQueue messageChainTaskQueue;
/*     */   
/*     */   public ServerCommandSource(CommandOutput output, Vec3d pos, Vec2f rot, ServerWorld world, int level, String name, Text displayName, MinecraftServer server, @Nullable Entity entity) {
/*  83 */     this(output, pos, rot, world, level, name, displayName, server, entity, false, ReturnValueConsumer.EMPTY, EntityAnchorArgumentType.EntityAnchor.FEET, SignedCommandArguments.EMPTY, FutureQueue.immediate((Executor)server));
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ServerCommandSource(CommandOutput output, Vec3d pos, Vec2f rot, ServerWorld world, int level, String name, Text displayName, MinecraftServer server, @Nullable Entity entity, boolean silent, ReturnValueConsumer resultStorer, EntityAnchorArgumentType.EntityAnchor entityAnchor, SignedCommandArguments signedArguments, FutureQueue messageChainTaskQueue) {
/* 116 */     this.output = output;
/* 117 */     this.position = pos;
/* 118 */     this.world = world;
/* 119 */     this.silent = silent;
/* 120 */     this.entity = entity;
/* 121 */     this.level = level;
/* 122 */     this.name = name;
/* 123 */     this.displayName = displayName;
/* 124 */     this.server = server;
/* 125 */     this.returnValueConsumer = resultStorer;
/* 126 */     this.entityAnchor = entityAnchor;
/* 127 */     this.rotation = rot;
/* 128 */     this.signedArguments = signedArguments;
/* 129 */     this.messageChainTaskQueue = messageChainTaskQueue;
/*     */   }
/*     */   
/*     */   public ServerCommandSource withOutput(CommandOutput output) {
/* 133 */     if (this.output == output) {
/* 134 */       return this;
/*     */     }
/* 136 */     return new ServerCommandSource(output, this.position, this.rotation, this.world, this.level, this.name, this.displayName, this.server, this.entity, this.silent, this.returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource withEntity(Entity entity) {
/* 154 */     if (this.entity == entity) {
/* 155 */       return this;
/*     */     }
/* 157 */     return new ServerCommandSource(this.output, this.position, this.rotation, this.world, this.level, entity.getName().getString(), entity.getDisplayName(), this.server, entity, this.silent, this.returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource withPosition(Vec3d position) {
/* 175 */     if (this.position.equals(position)) {
/* 176 */       return this;
/*     */     }
/* 178 */     return new ServerCommandSource(this.output, position, this.rotation, this.world, this.level, this.name, this.displayName, this.server, this.entity, this.silent, this.returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource withRotation(Vec2f rotation) {
/* 196 */     if (this.rotation.equals(rotation)) {
/* 197 */       return this;
/*     */     }
/* 199 */     return new ServerCommandSource(this.output, this.position, rotation, this.world, this.level, this.name, this.displayName, this.server, this.entity, this.silent, this.returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource withReturnValueConsumer(ReturnValueConsumer returnValueConsumer) {
/* 217 */     if (Objects.equals(this.returnValueConsumer, returnValueConsumer)) {
/* 218 */       return this;
/*     */     }
/* 220 */     return new ServerCommandSource(this.output, this.position, this.rotation, this.world, this.level, this.name, this.displayName, this.server, this.entity, this.silent, returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource mergeReturnValueConsumers(ReturnValueConsumer returnValueConsumer, BinaryOperator<ReturnValueConsumer> merger) {
/* 238 */     ReturnValueConsumer returnValueConsumer2 = merger.apply(this.returnValueConsumer, returnValueConsumer);
/* 239 */     return withReturnValueConsumer(returnValueConsumer2);
/*     */   }
/*     */   
/*     */   public ServerCommandSource withSilent() {
/* 243 */     if (this.silent || this.output.cannotBeSilenced())
/*     */     {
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
/* 260 */       return this; } 
/*     */     return new ServerCommandSource(this.output, this.position, this.rotation, this.world, this.level, this.name, this.displayName, this.server, this.entity, true, this.returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
/*     */   public ServerCommandSource withLevel(int level) {
/* 264 */     if (level == this.level) {
/* 265 */       return this;
/*     */     }
/* 267 */     return new ServerCommandSource(this.output, this.position, this.rotation, this.world, level, this.name, this.displayName, this.server, this.entity, this.silent, this.returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource withMaxLevel(int level) {
/* 285 */     if (level <= this.level) {
/* 286 */       return this;
/*     */     }
/* 288 */     return new ServerCommandSource(this.output, this.position, this.rotation, this.world, level, this.name, this.displayName, this.server, this.entity, this.silent, this.returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource withEntityAnchor(EntityAnchorArgumentType.EntityAnchor anchor) {
/* 306 */     if (anchor == this.entityAnchor) {
/* 307 */       return this;
/*     */     }
/* 309 */     return new ServerCommandSource(this.output, this.position, this.rotation, this.world, this.level, this.name, this.displayName, this.server, this.entity, this.silent, this.returnValueConsumer, anchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource withWorld(ServerWorld world) {
/* 327 */     if (world == this.world) {
/* 328 */       return this;
/*     */     }
/* 330 */     double d = DimensionType.getCoordinateScaleFactor(this.world.getDimension(), world.getDimension());
/* 331 */     Vec3d vec3d = new Vec3d(this.position.x * d, this.position.y, this.position.z * d);
/*     */     
/* 333 */     return new ServerCommandSource(this.output, vec3d, this.rotation, world, this.level, this.name, this.displayName, this.server, this.entity, this.silent, this.returnValueConsumer, this.entityAnchor, this.signedArguments, this.messageChainTaskQueue);
/*     */   }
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
/*     */   public ServerCommandSource withLookingAt(Entity entity, EntityAnchorArgumentType.EntityAnchor anchor) {
/* 352 */     return withLookingAt(anchor.positionAt(entity));
/*     */   }
/*     */   
/*     */   public ServerCommandSource withLookingAt(Vec3d position) {
/* 356 */     Vec3d vec3d = this.entityAnchor.positionAt(this);
/* 357 */     double d = position.x - vec3d.x;
/* 358 */     double e = position.y - vec3d.y;
/* 359 */     double f = position.z - vec3d.z;
/* 360 */     double g = Math.sqrt(d * d + f * f);
/* 361 */     float h = MathHelper.wrapDegrees((float)-(MathHelper.atan2(e, g) * 57.2957763671875D));
/* 362 */     float i = MathHelper.wrapDegrees((float)(MathHelper.atan2(f, d) * 57.2957763671875D) - 90.0F);
/* 363 */     return withRotation(new Vec2f(h, i));
/*     */   }
/*     */   
/*     */   public ServerCommandSource withSignedArguments(SignedCommandArguments signedArguments, FutureQueue messageChainTaskQueue) {
/* 367 */     if (signedArguments == this.signedArguments && messageChainTaskQueue == this.messageChainTaskQueue) {
/* 368 */       return this;
/*     */     }
/* 370 */     return new ServerCommandSource(this.output, this.position, this.rotation, this.world, this.level, this.name, this.displayName, this.server, this.entity, this.silent, this.returnValueConsumer, this.entityAnchor, signedArguments, messageChainTaskQueue);
/*     */   }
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
/*     */   public Text getDisplayName() {
/* 388 */     return this.displayName;
/*     */   }
/*     */   
/*     */   public String getName() {
/* 392 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasPermissionLevel(int level) {
/* 397 */     return (this.level >= level);
/*     */   }
/*     */   
/*     */   public Vec3d getPosition() {
/* 401 */     return this.position;
/*     */   }
/*     */   
/*     */   public ServerWorld getWorld() {
/* 405 */     return this.world;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity getEntity() {
/* 413 */     return this.entity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entity getEntityOrThrow() throws CommandSyntaxException {
/* 420 */     if (this.entity == null) {
/* 421 */       throw REQUIRES_ENTITY_EXCEPTION.create();
/*     */     }
/* 423 */     return this.entity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ServerPlayerEntity getPlayerOrThrow() throws CommandSyntaxException {
/* 433 */     Entity entity = this.entity; if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 434 */       return serverPlayerEntity; }
/*     */     
/* 436 */     throw REQUIRES_PLAYER_EXCEPTION.create();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ServerPlayerEntity getPlayer() {
/* 445 */     Entity entity = this.entity; ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; return (entity instanceof ServerPlayerEntity) ? serverPlayerEntity : null;
/*     */   }
/*     */   
/*     */   public boolean isExecutedByPlayer() {
/* 449 */     return this.entity instanceof ServerPlayerEntity;
/*     */   }
/*     */   
/*     */   public Vec2f getRotation() {
/* 453 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public MinecraftServer getServer() {
/* 457 */     return this.server;
/*     */   }
/*     */   
/*     */   public EntityAnchorArgumentType.EntityAnchor getEntityAnchor() {
/* 461 */     return this.entityAnchor;
/*     */   }
/*     */   
/*     */   public SignedCommandArguments getSignedArguments() {
/* 465 */     return this.signedArguments;
/*     */   }
/*     */   
/*     */   public FutureQueue getMessageChainTaskQueue() {
/* 469 */     return this.messageChainTaskQueue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldFilterText(ServerPlayerEntity recipient) {
/* 480 */     ServerPlayerEntity serverPlayerEntity = getPlayer();
/* 481 */     return (recipient == serverPlayerEntity) ? false : (((serverPlayerEntity != null && serverPlayerEntity.shouldFilterText()) || recipient.shouldFilterText()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendChatMessage(SentMessage message, boolean filterMaskEnabled, MessageType.Parameters params) {
/* 489 */     if (this.silent)
/* 490 */       return;  ServerPlayerEntity serverPlayerEntity = getPlayer();
/* 491 */     if (serverPlayerEntity != null) {
/* 492 */       serverPlayerEntity.sendChatMessage(message, filterMaskEnabled, params);
/*     */     } else {
/* 494 */       this.output.sendMessage(params.applyChatDecoration(message.content()));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendMessage(Text message) {
/* 504 */     if (this.silent)
/* 505 */       return;  ServerPlayerEntity serverPlayerEntity = getPlayer();
/* 506 */     if (serverPlayerEntity != null) {
/* 507 */       serverPlayerEntity.sendMessage(message);
/*     */     } else {
/* 509 */       this.output.sendMessage(message);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendFeedback(Supplier<Text> feedbackSupplier, boolean broadcastToOps) {
/* 515 */     boolean bl = (this.output.shouldReceiveFeedback() && !this.silent);
/* 516 */     boolean bl2 = (broadcastToOps && this.output.shouldBroadcastConsoleToOps() && !this.silent);
/* 517 */     if (!bl && !bl2)
/* 518 */       return;  Text text = feedbackSupplier.get();
/* 519 */     if (bl) {
/* 520 */       this.output.sendMessage(text);
/*     */     }
/*     */     
/* 523 */     if (bl2) {
/* 524 */       sendToOps(text);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void sendToOps(Text message) {
/* 530 */     MutableText mutableText = Text.translatable("chat.type.admin", new Object[] { getDisplayName(), message }).formatted(new Formatting[] { Formatting.GRAY, Formatting.ITALIC });
/* 531 */     if (this.server.getGameRules().getBoolean(GameRules.SEND_COMMAND_FEEDBACK)) {
/* 532 */       for (ServerPlayerEntity serverPlayerEntity : this.server.getPlayerManager().getPlayerList()) {
/* 533 */         if (serverPlayerEntity.getCommandOutput() != this.output && this.server.getPlayerManager().isOperator(serverPlayerEntity.getGameProfile())) {
/* 534 */           serverPlayerEntity.sendMessage((Text)mutableText);
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 539 */     if (this.output != this.server && this.server.getGameRules().getBoolean(GameRules.LOG_ADMIN_COMMANDS)) {
/* 540 */       this.server.sendMessage((Text)mutableText);
/*     */     }
/*     */   }
/*     */   
/*     */   public void sendError(Text message) {
/* 545 */     if (this.output.shouldTrackOutput() && !this.silent) {
/* 546 */       this.output.sendMessage((Text)Text.empty().append(message).formatted(Formatting.RED));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ReturnValueConsumer getReturnValueConsumer() {
/* 552 */     return this.returnValueConsumer;
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getPlayerNames() {
/* 557 */     return Lists.newArrayList((Object[])this.server.getPlayerNames());
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getTeamNames() {
/* 562 */     return this.server.getScoreboard().getTeamNames();
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<Identifier> getSoundIds() {
/* 567 */     return Registries.SOUND_EVENT.stream().map(SoundEvent::id);
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<Suggestions> getCompletions(CommandContext<?> context) {
/* 572 */     return Suggestions.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompletableFuture<Suggestions> listIdSuggestions(RegistryKey<? extends Registry<?>> registryRef, CommandSource.SuggestedIdType suggestedIdType, SuggestionsBuilder builder, CommandContext<?> context) {
/* 579 */     if (registryRef == RegistryKeys.RECIPE)
/* 580 */       return CommandSource.suggestIdentifiers(this.server.getRecipeManager().values().stream().map(recipe -> recipe.id().getValue()), builder); 
/* 581 */     if (registryRef == RegistryKeys.ADVANCEMENT) {
/* 582 */       Collection<AdvancementEntry> collection = this.server.getAdvancementLoader().getAdvancements();
/* 583 */       return CommandSource.suggestIdentifiers(collection.stream().map(AdvancementEntry::id), builder);
/*     */     } 
/* 585 */     return getRegistry(registryRef).<CompletableFuture<Suggestions>>map(registry -> {
/*     */           suggestIdentifiers(registry, suggestedIdType, suggestionsBuilder);
/*     */           return suggestionsBuilder.buildFuture();
/* 588 */         }).orElseGet(Suggestions::empty);
/*     */   }
/*     */ 
/*     */   
/*     */   private Optional<? extends RegistryWrapper<?>> getRegistry(RegistryKey<? extends Registry<?>> registryRef) {
/* 593 */     Optional<? extends Registry<?>> optional = getRegistryManager().getOptional(registryRef);
/* 594 */     return optional.isPresent() ? optional : this.server.getReloadableRegistries().createRegistryLookup().getOptional(registryRef);
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<RegistryKey<World>> getWorldKeys() {
/* 599 */     return this.server.getWorldRegistryKeys();
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicRegistryManager getRegistryManager() {
/* 604 */     return (DynamicRegistryManager)this.server.getRegistryManager();
/*     */   }
/*     */ 
/*     */   
/*     */   public FeatureSet getEnabledFeatures() {
/* 609 */     return this.world.getEnabledFeatures();
/*     */   }
/*     */ 
/*     */   
/*     */   public CommandDispatcher<ServerCommandSource> getDispatcher() {
/* 614 */     return getServer().getCommandFunctionManager().getDispatcher();
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleException(CommandExceptionType type, Message message, boolean silent, @Nullable Tracer tracer) {
/* 619 */     if (tracer != null) {
/* 620 */       tracer.traceError(message.getString());
/*     */     }
/*     */     
/* 623 */     if (!silent) {
/* 624 */       sendError(Texts.toText(message));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSilent() {
/* 630 */     return this.silent;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ServerCommandSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */