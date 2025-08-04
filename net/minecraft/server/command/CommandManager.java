/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.ParseResults;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContextBuilder;
/*     */ import com.mojang.brigadier.context.ContextChain;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.suggestion.SuggestionProvider;
/*     */ import com.mojang.brigadier.tree.ArgumentCommandNode;
/*     */ import com.mojang.brigadier.tree.CommandNode;
/*     */ import com.mojang.brigadier.tree.RootCommandNode;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.UnaryOperator;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.command.CommandExecutionContext;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.PermissionLevelPredicate;
/*     */ import net.minecraft.command.PermissionLevelSource;
/*     */ import net.minecraft.command.ReturnValueConsumer;
/*     */ import net.minecraft.command.argument.ArgumentTypes;
/*     */ import net.minecraft.command.suggestion.SuggestionProviders;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.CommandTreeS2CPacket;
/*     */ import net.minecraft.registry.BuiltinRegistries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.entry.RegistryEntryOwner;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.dedicated.command.BanCommand;
/*     */ import net.minecraft.server.dedicated.command.BanIpCommand;
/*     */ import net.minecraft.server.dedicated.command.BanListCommand;
/*     */ import net.minecraft.server.dedicated.command.DeOpCommand;
/*     */ import net.minecraft.server.dedicated.command.OpCommand;
/*     */ import net.minecraft.server.dedicated.command.PardonCommand;
/*     */ import net.minecraft.server.dedicated.command.PardonIpCommand;
/*     */ import net.minecraft.server.dedicated.command.PerfCommand;
/*     */ import net.minecraft.server.dedicated.command.SaveAllCommand;
/*     */ import net.minecraft.server.dedicated.command.SaveOffCommand;
/*     */ import net.minecraft.server.dedicated.command.SaveOnCommand;
/*     */ import net.minecraft.server.dedicated.command.StopCommand;
/*     */ import net.minecraft.server.dedicated.command.TransferCommand;
/*     */ import net.minecraft.server.dedicated.command.WhitelistCommand;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.ClickEvent;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.util.profiling.jfr.FlightProfiler;
/*     */ import net.minecraft.world.GameRules;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class CommandManager {
/*     */   public static final String field_60859 = "/";
/*     */   private static final ThreadLocal<CommandExecutionContext<ServerCommandSource>> CURRENT_CONTEXT = new ThreadLocal<>();
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final int field_31837 = 0;
/*     */   public static final int field_31838 = 1;
/*     */   public static final int field_31839 = 2;
/*     */   public static final int field_31840 = 3;
/*     */   public static final int field_31841 = 4;
/*     */   
/*     */   private static final CommandTreeS2CPacket.CommandNodeInspector<ServerCommandSource> INSPECTOR = new CommandTreeS2CPacket.CommandNodeInspector<ServerCommandSource>() {
/*     */       @Nullable
/*     */       public Identifier getSuggestionProviderId(ArgumentCommandNode<ServerCommandSource, ?> node) {
/*  91 */         SuggestionProvider<ServerCommandSource> suggestionProvider = node.getCustomSuggestions();
/*  92 */         return (suggestionProvider != null) ? SuggestionProviders.computeId(suggestionProvider) : null;
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean isExecutable(CommandNode<ServerCommandSource> node) {
/*  97 */         return (node.getCommand() != null);
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean hasRequiredLevel(CommandNode<ServerCommandSource> node) {
/* 102 */         Predicate predicate = node.getRequirement(); if (predicate instanceof PermissionLevelPredicate) { PermissionLevelPredicate<?> permissionLevelPredicate = (PermissionLevelPredicate)predicate; if (permissionLevelPredicate.requiredLevel() > 0); }  return false;
/*     */       }
/*     */     };
/*     */   private final CommandDispatcher<ServerCommandSource> dispatcher;
/*     */   
/*     */   public CommandManager(RegistrationEnvironment environment, CommandRegistryAccess commandRegistryAccess) {
/* 108 */     this.dispatcher = new CommandDispatcher(); AdvancementCommand.register(this.dispatcher);
/* 109 */     AttributeCommand.register(this.dispatcher, commandRegistryAccess);
/* 110 */     ExecuteCommand.register(this.dispatcher, commandRegistryAccess);
/* 111 */     BossBarCommand.register(this.dispatcher, commandRegistryAccess);
/* 112 */     ClearCommand.register(this.dispatcher, commandRegistryAccess);
/* 113 */     CloneCommand.register(this.dispatcher, commandRegistryAccess);
/* 114 */     DamageCommand.register(this.dispatcher, commandRegistryAccess);
/* 115 */     DataCommand.register(this.dispatcher);
/* 116 */     DatapackCommand.register(this.dispatcher, commandRegistryAccess);
/* 117 */     DebugCommand.register(this.dispatcher);
/* 118 */     DefaultGameModeCommand.register(this.dispatcher);
/* 119 */     DialogCommand.register(this.dispatcher, commandRegistryAccess);
/* 120 */     DifficultyCommand.register(this.dispatcher);
/* 121 */     EffectCommand.register(this.dispatcher, commandRegistryAccess);
/* 122 */     MeCommand.register(this.dispatcher);
/* 123 */     EnchantCommand.register(this.dispatcher, commandRegistryAccess);
/* 124 */     ExperienceCommand.register(this.dispatcher);
/* 125 */     FillCommand.register(this.dispatcher, commandRegistryAccess);
/* 126 */     FillBiomeCommand.register(this.dispatcher, commandRegistryAccess);
/* 127 */     ForceLoadCommand.register(this.dispatcher);
/* 128 */     FunctionCommand.register(this.dispatcher);
/* 129 */     GameModeCommand.register(this.dispatcher);
/* 130 */     GameRuleCommand.register(this.dispatcher, commandRegistryAccess);
/* 131 */     GiveCommand.register(this.dispatcher, commandRegistryAccess);
/* 132 */     HelpCommand.register(this.dispatcher);
/* 133 */     ItemCommand.register(this.dispatcher, commandRegistryAccess);
/* 134 */     KickCommand.register(this.dispatcher);
/* 135 */     KillCommand.register(this.dispatcher);
/* 136 */     ListCommand.register(this.dispatcher);
/* 137 */     LocateCommand.register(this.dispatcher, commandRegistryAccess);
/* 138 */     LootCommand.register(this.dispatcher, commandRegistryAccess);
/* 139 */     MessageCommand.register(this.dispatcher);
/* 140 */     ParticleCommand.register(this.dispatcher, commandRegistryAccess);
/* 141 */     PlaceCommand.register(this.dispatcher);
/* 142 */     PlaySoundCommand.register(this.dispatcher);
/* 143 */     RandomCommand.register(this.dispatcher);
/* 144 */     ReloadCommand.register(this.dispatcher);
/* 145 */     RecipeCommand.register(this.dispatcher);
/* 146 */     ReturnCommand.register(this.dispatcher);
/* 147 */     RideCommand.register(this.dispatcher);
/* 148 */     RotateCommand.register(this.dispatcher);
/* 149 */     SayCommand.register(this.dispatcher);
/* 150 */     ScheduleCommand.register(this.dispatcher);
/* 151 */     ScoreboardCommand.register(this.dispatcher, commandRegistryAccess);
/* 152 */     SeedCommand.register(this.dispatcher, (environment != RegistrationEnvironment.INTEGRATED));
/* 153 */     VersionCommand.register(this.dispatcher, (environment != RegistrationEnvironment.INTEGRATED));
/* 154 */     SetBlockCommand.register(this.dispatcher, commandRegistryAccess);
/* 155 */     SpawnPointCommand.register(this.dispatcher);
/* 156 */     SetWorldSpawnCommand.register(this.dispatcher);
/* 157 */     SpectateCommand.register(this.dispatcher);
/* 158 */     SpreadPlayersCommand.register(this.dispatcher);
/* 159 */     StopSoundCommand.register(this.dispatcher);
/* 160 */     SummonCommand.register(this.dispatcher, commandRegistryAccess);
/* 161 */     TagCommand.register(this.dispatcher);
/* 162 */     TeamCommand.register(this.dispatcher, commandRegistryAccess);
/* 163 */     TeamMsgCommand.register(this.dispatcher);
/* 164 */     TeleportCommand.register(this.dispatcher);
/* 165 */     TellRawCommand.register(this.dispatcher, commandRegistryAccess);
/* 166 */     TestCommand.register(this.dispatcher, commandRegistryAccess);
/* 167 */     TickCommand.register(this.dispatcher);
/* 168 */     TimeCommand.register(this.dispatcher);
/* 169 */     TitleCommand.register(this.dispatcher, commandRegistryAccess);
/* 170 */     TriggerCommand.register(this.dispatcher);
/* 171 */     WaypointCommand.register(this.dispatcher, commandRegistryAccess);
/* 172 */     WeatherCommand.register(this.dispatcher);
/* 173 */     WorldBorderCommand.register(this.dispatcher);
/* 174 */     if (FlightProfiler.INSTANCE.isAvailable()) {
/* 175 */       JfrCommand.register(this.dispatcher);
/*     */     }
/*     */     
/* 178 */     if (SharedConstants.isDevelopment) {
/* 179 */       RaidCommand.register(this.dispatcher, commandRegistryAccess);
/* 180 */       DebugPathCommand.register(this.dispatcher);
/* 181 */       DebugMobSpawningCommand.register(this.dispatcher);
/* 182 */       WardenSpawnTrackerCommand.register(this.dispatcher);
/* 183 */       SpawnArmorTrimsCommand.register(this.dispatcher);
/* 184 */       ServerPackCommand.register(this.dispatcher);
/* 185 */       if (environment.dedicated) {
/* 186 */         DebugConfigCommand.register(this.dispatcher, commandRegistryAccess);
/*     */       }
/*     */     } 
/*     */     
/* 190 */     if (environment.dedicated) {
/* 191 */       BanIpCommand.register(this.dispatcher);
/* 192 */       BanListCommand.register(this.dispatcher);
/* 193 */       BanCommand.register(this.dispatcher);
/* 194 */       DeOpCommand.register(this.dispatcher);
/* 195 */       OpCommand.register(this.dispatcher);
/* 196 */       PardonCommand.register(this.dispatcher);
/* 197 */       PardonIpCommand.register(this.dispatcher);
/* 198 */       PerfCommand.register(this.dispatcher);
/* 199 */       SaveAllCommand.register(this.dispatcher);
/* 200 */       SaveOffCommand.register(this.dispatcher);
/* 201 */       SaveOnCommand.register(this.dispatcher);
/* 202 */       SetIdleTimeoutCommand.register(this.dispatcher);
/* 203 */       StopCommand.register(this.dispatcher);
/* 204 */       TransferCommand.register(this.dispatcher);
/* 205 */       WhitelistCommand.register(this.dispatcher);
/*     */     } 
/*     */     
/* 208 */     if (environment.integrated) {
/* 209 */       PublishCommand.register(this.dispatcher);
/*     */     }
/*     */     
/* 212 */     this.dispatcher.setConsumer(AbstractServerCommandSource.asResultConsumer());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <S> ParseResults<S> withCommandSource(ParseResults<S> parseResults, UnaryOperator<S> sourceMapper) {
/* 220 */     CommandContextBuilder<S> commandContextBuilder = parseResults.getContext();
/* 221 */     CommandContextBuilder<S> commandContextBuilder2 = commandContextBuilder.withSource(sourceMapper.apply((S)commandContextBuilder.getSource()));
/* 222 */     return new ParseResults(commandContextBuilder2, parseResults.getReader(), parseResults.getExceptions());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void executeWithPrefix(ServerCommandSource source, String command) {
/* 230 */     command = stripLeadingSlash(command);
/* 231 */     execute(this.dispatcher.parse(command, source), command);
/*     */   }
/*     */   
/*     */   public static String stripLeadingSlash(String command) {
/* 235 */     return command.startsWith("/") ? command.substring(1) : command;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(ParseResults<ServerCommandSource> parseResults, String command) {
/* 244 */     ServerCommandSource serverCommandSource = (ServerCommandSource)parseResults.getContext().getSource();
/* 245 */     Profilers.get().push(() -> "/" + string);
/* 246 */     ContextChain<ServerCommandSource> contextChain = checkCommand(parseResults, command, serverCommandSource);
/*     */ 
/*     */     
/* 249 */     try { if (contextChain != null)
/*     */       {
/* 251 */         callWithContext(serverCommandSource, context -> CommandExecutionContext.enqueueCommand(context, string, contextChain, serverCommandSource, ReturnValueConsumer.EMPTY));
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
/*     */       }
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
/*     */        }
/*     */     
/* 276 */     catch (Exception exception) { MutableText mutableText = Text.literal((exception.getMessage() == null) ? exception.getClass().getName() : exception.getMessage()); if (LOGGER.isDebugEnabled()) { LOGGER.error("Command exception: /{}", command, exception); StackTraceElement[] stackTraceElements = exception.getStackTrace(); for (int i = 0; i < Math.min(stackTraceElements.length, 3); i++) mutableText.append("\n\n").append(stackTraceElements[i].getMethodName()).append("\n ").append(stackTraceElements[i].getFileName()).append(":").append(String.valueOf(stackTraceElements[i].getLineNumber()));  }  serverCommandSource.sendError((Text)Text.translatable("command.failed").styled(style -> style.withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)mutableText)))); if (SharedConstants.isDevelopment) { serverCommandSource.sendError((Text)Text.literal(Util.getInnermostMessage(exception))); LOGGER.error("'/{}' threw an exception", command, exception); }  } finally { Profilers.get().pop(); }
/*     */   
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static ContextChain<ServerCommandSource> checkCommand(ParseResults<ServerCommandSource> parseResults, String command, ServerCommandSource source) {
/*     */     try {
/* 283 */       throwException(parseResults);
/* 284 */       return (ContextChain<ServerCommandSource>)ContextChain.tryFlatten(parseResults.getContext().build(command))
/* 285 */         .orElseThrow(() -> CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand().createWithContext(parseResults.getReader()));
/* 286 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 287 */       source.sendError(Texts.toText(commandSyntaxException.getRawMessage()));
/* 288 */       if (commandSyntaxException.getInput() != null && commandSyntaxException.getCursor() >= 0) {
/* 289 */         int i = Math.min(commandSyntaxException.getInput().length(), commandSyntaxException.getCursor());
/* 290 */         MutableText mutableText = Text.empty().formatted(Formatting.GRAY).styled(style -> style.withClickEvent((ClickEvent)new ClickEvent.SuggestCommand("/" + string)));
/* 291 */         if (i > 10) {
/* 292 */           mutableText.append(ScreenTexts.ELLIPSIS);
/*     */         }
/*     */         
/* 295 */         mutableText.append(commandSyntaxException.getInput().substring(Math.max(0, i - 10), i));
/* 296 */         if (i < commandSyntaxException.getInput().length()) {
/* 297 */           MutableText mutableText1 = Text.literal(commandSyntaxException.getInput().substring(i)).formatted(new Formatting[] { Formatting.RED, Formatting.UNDERLINE });
/* 298 */           mutableText.append((Text)mutableText1);
/*     */         } 
/*     */         
/* 301 */         mutableText.append((Text)Text.translatable("command.context.here").formatted(new Formatting[] { Formatting.RED, Formatting.ITALIC }));
/* 302 */         source.sendError((Text)mutableText);
/*     */       } 
/*     */       
/* 305 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void callWithContext(ServerCommandSource commandSource, Consumer<CommandExecutionContext<ServerCommandSource>> callback) {
/* 310 */     MinecraftServer minecraftServer = commandSource.getServer();
/* 311 */     CommandExecutionContext<ServerCommandSource> commandExecutionContext = CURRENT_CONTEXT.get();
/* 312 */     boolean bl = (commandExecutionContext == null);
/* 313 */     if (bl) {
/* 314 */       int i = Math.max(1, minecraftServer.getGameRules().getInt(GameRules.MAX_COMMAND_CHAIN_LENGTH));
/* 315 */       int j = minecraftServer.getGameRules().getInt(GameRules.MAX_COMMAND_FORK_COUNT);
/*     */       
/* 317 */       try { CommandExecutionContext<ServerCommandSource> commandExecutionContext2 = new CommandExecutionContext(i, j, Profilers.get()); 
/* 318 */         try { CURRENT_CONTEXT.set(commandExecutionContext2);
/* 319 */           callback.accept(commandExecutionContext2);
/* 320 */           commandExecutionContext2.run(); commandExecutionContext2.close(); } catch (Throwable throwable) { try { commandExecutionContext2.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/*     */          }
/* 322 */       finally { CURRENT_CONTEXT.set(null); }
/*     */     
/*     */     } else {
/* 325 */       callback.accept(commandExecutionContext);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void sendCommandTree(ServerPlayerEntity player) {
/* 330 */     Map<CommandNode<ServerCommandSource>, CommandNode<ServerCommandSource>> map = new HashMap<>();
/* 331 */     RootCommandNode<ServerCommandSource> rootCommandNode = new RootCommandNode();
/* 332 */     map.put(this.dispatcher.getRoot(), rootCommandNode);
/* 333 */     deepCopyNodes((CommandNode<ServerCommandSource>)this.dispatcher.getRoot(), (CommandNode<ServerCommandSource>)rootCommandNode, player.getCommandSource(), map);
/* 334 */     player.networkHandler.sendPacket((Packet)new CommandTreeS2CPacket(rootCommandNode, INSPECTOR));
/*     */   }
/*     */   
/*     */   private static <S> void deepCopyNodes(CommandNode<S> root, CommandNode<S> newRoot, S source, Map<CommandNode<S>, CommandNode<S>> nodes) {
/* 338 */     for (CommandNode<S> commandNode : (Iterable<CommandNode<S>>)root.getChildren()) {
/* 339 */       if (commandNode.canUse(source)) {
/* 340 */         ArgumentBuilder<S, ?> argumentBuilder = commandNode.createBuilder();
/* 341 */         if (argumentBuilder.getRedirect() != null) {
/* 342 */           argumentBuilder.redirect(nodes.get(argumentBuilder.getRedirect()));
/*     */         }
/*     */         
/* 345 */         CommandNode<S> commandNode2 = argumentBuilder.build();
/* 346 */         nodes.put(commandNode, commandNode2);
/* 347 */         newRoot.addChild(commandNode2);
/* 348 */         if (!commandNode.getChildren().isEmpty()) {
/* 349 */           deepCopyNodes(commandNode, commandNode2, source, nodes);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static LiteralArgumentBuilder<ServerCommandSource> literal(String literal) {
/* 356 */     return LiteralArgumentBuilder.literal(literal);
/*     */   }
/*     */   
/*     */   public static <T> RequiredArgumentBuilder<ServerCommandSource, T> argument(String name, ArgumentType<T> type) {
/* 360 */     return RequiredArgumentBuilder.argument(name, type);
/*     */   }
/*     */   
/*     */   public static Predicate<String> getCommandValidator(CommandParser parser) {
/* 364 */     return string -> {
/*     */         try {
/*     */           commandParser.parse(new StringReader(string));
/*     */           return true;
/* 368 */         } catch (CommandSyntaxException commandSyntaxException) {
/*     */           return false;
/*     */         } 
/*     */       };
/*     */   }
/*     */   
/*     */   public CommandDispatcher<ServerCommandSource> getDispatcher() {
/* 375 */     return this.dispatcher;
/*     */   }
/*     */   
/*     */   public static <S> void throwException(ParseResults<S> parse) throws CommandSyntaxException {
/* 379 */     CommandSyntaxException commandSyntaxException = getException(parse);
/* 380 */     if (commandSyntaxException != null) {
/* 381 */       throw commandSyntaxException;
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static <S> CommandSyntaxException getException(ParseResults<S> parse) {
/* 387 */     if (!parse.getReader().canRead())
/* 388 */       return null; 
/* 389 */     if (parse.getExceptions().size() == 1) {
/* 390 */       return parse.getExceptions().values().iterator().next();
/*     */     }
/* 392 */     if (parse.getContext().getRange().isEmpty())
/* 393 */       return CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand().createWithContext(parse.getReader()); 
/* 394 */     return CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext(parse.getReader());
/*     */   }
/*     */ 
/*     */   
/*     */   public static CommandRegistryAccess createRegistryAccess(RegistryWrapper.WrapperLookup registries) {
/* 399 */     return new CommandRegistryAccess(registries)
/*     */       {
/*     */         public FeatureSet getEnabledFeatures() {
/* 402 */           return FeatureFlags.FEATURE_MANAGER.getFeatureSet();
/*     */         }
/*     */ 
/*     */         
/*     */         public Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() {
/* 407 */           return this.field_40921.streamAllRegistryKeys();
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> Optional<RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 412 */           return this.field_40921.getOptional(registryRef).map(this::createTagCreatingLookup);
/*     */         }
/*     */         
/*     */         private <T> RegistryWrapper.Impl.Delegating<T> createTagCreatingLookup(RegistryWrapper.Impl<T> original) {
/* 416 */           return new RegistryWrapper.Impl.Delegating<T>(this, original)
/*     */             {
/*     */               public RegistryWrapper.Impl<T> getBase() {
/* 419 */                 return this.field_40922;
/*     */               }
/*     */ 
/*     */               
/*     */               public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) {
/* 424 */                 return Optional.of(getOrThrow(tag));
/*     */               }
/*     */ 
/*     */               
/*     */               public RegistryEntryList.Named<T> getOrThrow(TagKey<T> tag) {
/* 429 */                 Optional<RegistryEntryList.Named<T>> optional = getBase().getOptional(tag);
/* 430 */                 return optional.orElseGet(() -> RegistryEntryList.of((RegistryEntryOwner)getBase(), tagKey));
/*     */               }
/*     */             };
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static void checkMissing() {
/* 438 */     CommandRegistryAccess commandRegistryAccess = createRegistryAccess(BuiltinRegistries.createWrapperLookup());
/* 439 */     CommandDispatcher<ServerCommandSource> commandDispatcher = (new CommandManager(RegistrationEnvironment.ALL, commandRegistryAccess)).getDispatcher();
/*     */     
/* 441 */     RootCommandNode<ServerCommandSource> rootCommandNode = commandDispatcher.getRoot();
/* 442 */     commandDispatcher.findAmbiguities((parent, child, sibling, inputs) -> LOGGER.warn("Ambiguity between arguments {} and {} with inputs: {}", new Object[] { commandDispatcher.getPath(child), commandDispatcher.getPath(sibling), inputs }));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 447 */     Set<ArgumentType<?>> set = ArgumentHelper.collectUsedArgumentTypes((CommandNode)rootCommandNode);
/* 448 */     Set<ArgumentType<?>> set2 = (Set<ArgumentType<?>>)set.stream().filter(type -> !ArgumentTypes.has(type.getClass())).collect(Collectors.toSet());
/* 449 */     if (!set2.isEmpty()) {
/* 450 */       LOGGER.warn("Missing type registration for following arguments:\n {}", set2.stream().map(type -> "\t" + String.valueOf(type)).collect(Collectors.joining(",\n")));
/* 451 */       throw new IllegalStateException("Unregistered argument types");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum RegistrationEnvironment
/*     */   {
/*     */     ALL(true, true),
/*     */     DEDICATED(false, true),
/*     */     INTEGRATED(true, false);
/*     */ 
/*     */ 
/*     */     
/*     */     public final boolean integrated;
/*     */ 
/*     */ 
/*     */     
/*     */     public final boolean dedicated;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     RegistrationEnvironment(boolean integrated, boolean dedicated) {
/* 476 */       this.integrated = integrated;
/* 477 */       this.dedicated = dedicated; } } public static <T extends PermissionLevelSource> PermissionLevelPredicate<T> requirePermissionLevel(int requiredLevel) {
/* 478 */     return (PermissionLevelPredicate<T>)new PermissionLevelSource.PermissionLevelSourcePredicate(requiredLevel);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface CommandParser {
/*     */     void parse(StringReader param1StringReader) throws CommandSyntaxException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\CommandManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */