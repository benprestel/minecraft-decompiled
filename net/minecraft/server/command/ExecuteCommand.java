/*      */ package net.minecraft.server.command;
/*      */ import com.google.common.annotations.VisibleForTesting;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.mojang.brigadier.Command;
/*      */ import com.mojang.brigadier.CommandDispatcher;
/*      */ import com.mojang.brigadier.Message;
/*      */ import com.mojang.brigadier.RedirectModifier;
/*      */ import com.mojang.brigadier.arguments.ArgumentType;
/*      */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*      */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*      */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*      */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*      */ import com.mojang.brigadier.context.CommandContext;
/*      */ import com.mojang.brigadier.context.ContextChain;
/*      */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*      */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*      */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*      */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*      */ import com.mojang.brigadier.tree.CommandNode;
/*      */ import com.mojang.brigadier.tree.LiteralCommandNode;
/*      */ import it.unimi.dsi.fastutil.ints.IntList;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collection;
/*      */ import java.util.Collections;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.OptionalInt;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.IntFunction;
/*      */ import java.util.function.IntPredicate;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.pattern.CachedBlockPosition;
/*      */ import net.minecraft.command.ArgumentGetter;
/*      */ import net.minecraft.command.CommandAction;
/*      */ import net.minecraft.command.CommandFunctionAction;
/*      */ import net.minecraft.command.CommandRegistryAccess;
/*      */ import net.minecraft.command.DataCommandObject;
/*      */ import net.minecraft.command.ExecutionControl;
/*      */ import net.minecraft.command.ExecutionFlags;
/*      */ import net.minecraft.command.FallthroughCommandAction;
/*      */ import net.minecraft.command.Forkable;
/*      */ import net.minecraft.command.IsolatedCommandAction;
/*      */ import net.minecraft.command.ReturnValueConsumer;
/*      */ import net.minecraft.command.SingleCommandAction;
/*      */ import net.minecraft.command.argument.BlockPosArgumentType;
/*      */ import net.minecraft.command.argument.BlockPredicateArgumentType;
/*      */ import net.minecraft.command.argument.CommandFunctionArgumentType;
/*      */ import net.minecraft.command.argument.DimensionArgumentType;
/*      */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*      */ import net.minecraft.command.argument.EntityArgumentType;
/*      */ import net.minecraft.command.argument.HeightmapArgumentType;
/*      */ import net.minecraft.command.argument.IdentifierArgumentType;
/*      */ import net.minecraft.command.argument.ItemPredicateArgumentType;
/*      */ import net.minecraft.command.argument.NbtPathArgumentType;
/*      */ import net.minecraft.command.argument.NumberRangeArgumentType;
/*      */ import net.minecraft.command.argument.RegistryEntryArgumentType;
/*      */ import net.minecraft.command.argument.RegistryEntryPredicateArgumentType;
/*      */ import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
/*      */ import net.minecraft.command.argument.RotationArgumentType;
/*      */ import net.minecraft.command.argument.ScoreHolderArgumentType;
/*      */ import net.minecraft.command.argument.ScoreboardObjectiveArgumentType;
/*      */ import net.minecraft.command.argument.SlotRangeArgumentType;
/*      */ import net.minecraft.command.argument.SwizzleArgumentType;
/*      */ import net.minecraft.command.argument.Vec3ArgumentType;
/*      */ import net.minecraft.command.suggestion.SuggestionProviders;
/*      */ import net.minecraft.entity.Attackable;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.Leashable;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.Ownable;
/*      */ import net.minecraft.entity.Tameable;
/*      */ import net.minecraft.entity.Targeter;
/*      */ import net.minecraft.entity.boss.CommandBossBar;
/*      */ import net.minecraft.inventory.Inventory;
/*      */ import net.minecraft.inventory.SlotRange;
/*      */ import net.minecraft.inventory.StackReference;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.loot.condition.LootCondition;
/*      */ import net.minecraft.loot.context.LootContext;
/*      */ import net.minecraft.loot.context.LootContextParameters;
/*      */ import net.minecraft.loot.context.LootContextTypes;
/*      */ import net.minecraft.loot.context.LootWorldContext;
/*      */ import net.minecraft.nbt.NbtByte;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.nbt.NbtDouble;
/*      */ import net.minecraft.nbt.NbtElement;
/*      */ import net.minecraft.nbt.NbtInt;
/*      */ import net.minecraft.predicate.NumberRange;
/*      */ import net.minecraft.registry.DynamicRegistryManager;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.scoreboard.ReadableScoreboardScore;
/*      */ import net.minecraft.scoreboard.ScoreAccess;
/*      */ import net.minecraft.scoreboard.ScoreHolder;
/*      */ import net.minecraft.scoreboard.Scoreboard;
/*      */ import net.minecraft.scoreboard.ScoreboardObjective;
/*      */ import net.minecraft.scoreboard.ServerScoreboard;
/*      */ import net.minecraft.server.function.CommandFunction;
/*      */ import net.minecraft.server.function.MacroException;
/*      */ import net.minecraft.server.function.Procedure;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.storage.NbtWriteView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.util.ErrorReporter;
/*      */ import net.minecraft.util.math.BlockBox;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.ChunkSectionPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.chunk.WorldChunk;
/*      */ 
/*      */ public class ExecuteCommand {
/*  124 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final int MAX_BLOCKS = 32768; private static final Dynamic2CommandExceptionType BLOCKS_TOOBIG_EXCEPTION; private static final SimpleCommandExceptionType CONDITIONAL_FAIL_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.execute.conditional.fail")); private static final DynamicCommandExceptionType CONDITIONAL_FAIL_COUNT_EXCEPTION; @VisibleForTesting public static final Dynamic2CommandExceptionType INSTANTIATION_FAILURE_EXCEPTION; static { BLOCKS_TOOBIG_EXCEPTION = new Dynamic2CommandExceptionType((maxCount, count) -> Text.stringifiedTranslatable("commands.execute.blocks.toobig", new Object[] { maxCount, count })); }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/*  130 */     CONDITIONAL_FAIL_COUNT_EXCEPTION = new DynamicCommandExceptionType(count -> Text.stringifiedTranslatable("commands.execute.conditional.fail_count", new Object[] { count }));
/*      */ 
/*      */ 
/*      */     
/*  134 */     INSTANTIATION_FAILURE_EXCEPTION = new Dynamic2CommandExceptionType((function, message) -> Text.stringifiedTranslatable("commands.execute.function.instantiationFailure", new Object[] { function, message }));
/*      */   }
/*      */   
/*      */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/*  138 */     LiteralCommandNode<ServerCommandSource> literalCommandNode = dispatcher.register((LiteralArgumentBuilder)CommandManager.literal("execute")
/*  139 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)));
/*      */     
/*  141 */     dispatcher.register(
/*  142 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("execute")
/*  143 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  144 */         .then(CommandManager.literal("run").redirect((CommandNode)dispatcher.getRoot())))
/*  145 */         .then(addConditionArguments((CommandNode<ServerCommandSource>)literalCommandNode, CommandManager.literal("if"), true, commandRegistryAccess)))
/*  146 */         .then(addConditionArguments((CommandNode<ServerCommandSource>)literalCommandNode, CommandManager.literal("unless"), false, commandRegistryAccess)))
/*  147 */         .then(CommandManager.literal("as").then(CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities()).fork((CommandNode)literalCommandNode, context -> {
/*      */                 List<ServerCommandSource> list = Lists.newArrayList();
/*      */ 
/*      */                 
/*      */                 for (Entity entity : EntityArgumentType.getOptionalEntities(context, "targets")) {
/*      */                   list.add(((ServerCommandSource)context.getSource()).withEntity(entity));
/*      */                 }
/*      */                 
/*      */                 return list;
/*  156 */               })))).then(CommandManager.literal("at").then(CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities()).fork((CommandNode)literalCommandNode, context -> {
/*      */                 List<ServerCommandSource> list = Lists.newArrayList();
/*      */ 
/*      */                 
/*      */                 for (Entity entity : EntityArgumentType.getOptionalEntities(context, "targets")) {
/*      */                   list.add(((ServerCommandSource)context.getSource()).withWorld((ServerWorld)entity.getWorld()).withPosition(entity.getPos()).withRotation(entity.getRotationClient()));
/*      */                 }
/*      */                 
/*      */                 return list;
/*  165 */               })))).then((
/*  166 */           (LiteralArgumentBuilder)CommandManager.literal("store")
/*  167 */           .then(addStoreArguments(literalCommandNode, CommandManager.literal("result"), true)))
/*  168 */           .then(addStoreArguments(literalCommandNode, CommandManager.literal("success"), false))))
/*      */         
/*  170 */         .then((
/*  171 */           (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("positioned")
/*  172 */           .then(
/*  173 */             CommandManager.<T>argument("pos", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*      */ 
/*      */             
/*  176 */             .redirect((CommandNode)literalCommandNode, context -> ((ServerCommandSource)context.getSource()).withPosition(Vec3ArgumentType.getVec3(context, "pos")).withEntityAnchor(EntityAnchorArgumentType.EntityAnchor.FEET))))
/*      */ 
/*      */           
/*  179 */           .then(CommandManager.literal("as").then(CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities()).fork((CommandNode)literalCommandNode, context -> {
/*      */                   List<ServerCommandSource> list = Lists.newArrayList();
/*      */ 
/*      */                   
/*      */                   for (Entity entity : EntityArgumentType.getOptionalEntities(context, "targets")) {
/*      */                     list.add(((ServerCommandSource)context.getSource()).withPosition(entity.getPos()));
/*      */                   }
/*      */                   
/*      */                   return list;
/*  188 */                 })))).then(
/*  189 */             CommandManager.literal("over").then(CommandManager.<T>argument("heightmap", (ArgumentType<T>)HeightmapArgumentType.heightmap()).redirect((CommandNode)literalCommandNode, context -> {
/*      */                   Vec3d vec3d = ((ServerCommandSource)context.getSource()).getPosition();
/*      */                   
/*      */                   ServerWorld serverWorld = ((ServerCommandSource)context.getSource()).getWorld();
/*      */                   
/*      */                   double d = vec3d.getX();
/*      */                   
/*      */                   double e = vec3d.getZ();
/*      */                   
/*      */                   if (!serverWorld.isChunkLoaded(ChunkSectionPos.getSectionCoordFloored(d), ChunkSectionPos.getSectionCoordFloored(e))) {
/*      */                     throw BlockPosArgumentType.UNLOADED_EXCEPTION.create();
/*      */                   }
/*      */                   int i = serverWorld.getTopY(HeightmapArgumentType.getHeightmap(context, "heightmap"), MathHelper.floor(d), MathHelper.floor(e));
/*      */                   return ((ServerCommandSource)context.getSource()).withPosition(new Vec3d(d, i, e));
/*  203 */                 }))))).then((
/*  204 */           (LiteralArgumentBuilder)CommandManager.literal("rotated")
/*  205 */           .then(
/*  206 */             CommandManager.<T>argument("rot", (ArgumentType<T>)RotationArgumentType.rotation())
/*      */             
/*  208 */             .redirect((CommandNode)literalCommandNode, context -> ((ServerCommandSource)context.getSource()).withRotation(RotationArgumentType.getRotation(context, "rot").getRotation((ServerCommandSource)context.getSource())))))
/*      */ 
/*      */           
/*  211 */           .then(CommandManager.literal("as").then(CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities()).fork((CommandNode)literalCommandNode, context -> {
/*      */                   List<ServerCommandSource> list = Lists.newArrayList();
/*      */ 
/*      */                   
/*      */                   for (Entity entity : EntityArgumentType.getOptionalEntities(context, "targets")) {
/*      */                     list.add(((ServerCommandSource)context.getSource()).withRotation(entity.getRotationClient()));
/*      */                   }
/*      */ 
/*      */                   
/*      */                   return list;
/*  221 */                 }))))).then((
/*  222 */           (LiteralArgumentBuilder)CommandManager.literal("facing")
/*  223 */           .then(
/*  224 */             CommandManager.literal("entity")
/*  225 */             .then(
/*  226 */               CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/*  227 */               .then(CommandManager.<T>argument("anchor", (ArgumentType<T>)EntityAnchorArgumentType.entityAnchor()).fork((CommandNode)literalCommandNode, context -> {
/*      */                     List<ServerCommandSource> list = Lists.newArrayList();
/*      */ 
/*      */                     
/*      */                     EntityAnchorArgumentType.EntityAnchor entityAnchor = EntityAnchorArgumentType.getEntityAnchor(context, "anchor");
/*      */ 
/*      */                     
/*      */                     for (Entity entity : EntityArgumentType.getOptionalEntities(context, "targets")) {
/*      */                       list.add(((ServerCommandSource)context.getSource()).withLookingAt(entity, entityAnchor));
/*      */                     }
/*      */                     
/*      */                     return list;
/*  239 */                   }))))).then(
/*  240 */             CommandManager.<T>argument("pos", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*  241 */             .redirect((CommandNode)literalCommandNode, context -> ((ServerCommandSource)context.getSource()).withLookingAt(Vec3ArgumentType.getVec3(context, "pos"))))))
/*      */ 
/*      */         
/*  244 */         .then(
/*  245 */           CommandManager.literal("align")
/*  246 */           .then(
/*  247 */             CommandManager.<T>argument("axes", (ArgumentType<T>)SwizzleArgumentType.swizzle())
/*      */ 
/*      */             
/*  250 */             .redirect((CommandNode)literalCommandNode, context -> ((ServerCommandSource)context.getSource()).withPosition(((ServerCommandSource)context.getSource()).getPosition().floorAlongAxes(SwizzleArgumentType.getSwizzle(context, "axes")))))))
/*      */ 
/*      */ 
/*      */         
/*  254 */         .then(
/*  255 */           CommandManager.literal("anchored")
/*  256 */           .then(
/*  257 */             CommandManager.<T>argument("anchor", (ArgumentType<T>)EntityAnchorArgumentType.entityAnchor())
/*  258 */             .redirect((CommandNode)literalCommandNode, context -> ((ServerCommandSource)context.getSource()).withEntityAnchor(EntityAnchorArgumentType.getEntityAnchor(context, "anchor"))))))
/*      */ 
/*      */         
/*  261 */         .then(
/*  262 */           CommandManager.literal("in")
/*  263 */           .then(
/*  264 */             CommandManager.<T>argument("dimension", (ArgumentType<T>)DimensionArgumentType.dimension())
/*  265 */             .redirect((CommandNode)literalCommandNode, context -> ((ServerCommandSource)context.getSource()).withWorld(DimensionArgumentType.getDimensionArgument(context, "dimension"))))))
/*      */ 
/*      */         
/*  268 */         .then(
/*  269 */           CommandManager.literal("summon")
/*  270 */           .then(
/*  271 */             CommandManager.<T>argument("entity", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(commandRegistryAccess, RegistryKeys.ENTITY_TYPE))
/*  272 */             .suggests(SuggestionProviders.cast(SuggestionProviders.SUMMONABLE_ENTITIES))
/*  273 */             .redirect((CommandNode)literalCommandNode, context -> summon((ServerCommandSource)context.getSource(), RegistryEntryReferenceArgumentType.getSummonableEntityType(context, "entity"))))))
/*      */ 
/*      */         
/*  276 */         .then((ArgumentBuilder)addOnArguments((CommandNode<ServerCommandSource>)literalCommandNode, CommandManager.literal("on"))));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static ArgumentBuilder<ServerCommandSource, ?> addStoreArguments(LiteralCommandNode<ServerCommandSource> node, LiteralArgumentBuilder<ServerCommandSource> builder, boolean requestResult) {
/*  283 */     builder.then(
/*  284 */         CommandManager.literal("score")
/*  285 */         .then(
/*  286 */           CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/*  287 */           .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/*  288 */           .then(
/*  289 */             CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/*      */ 
/*      */ 
/*      */             
/*  293 */             .redirect((CommandNode)node, context -> executeStoreScore((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"), ScoreboardObjectiveArgumentType.getObjective(context, "objective"), bl)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  302 */     builder.then(
/*  303 */         CommandManager.literal("bossbar")
/*  304 */         .then((
/*  305 */           (RequiredArgumentBuilder)CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*  306 */           .suggests(BossBarCommand.SUGGESTION_PROVIDER)
/*  307 */           .then(
/*  308 */             CommandManager.literal("value")
/*  309 */             .redirect((CommandNode)node, context -> executeStoreBossbar((ServerCommandSource)context.getSource(), BossBarCommand.getBossBar(context), true, bl))))
/*      */           
/*  311 */           .then(
/*  312 */             CommandManager.literal("max")
/*  313 */             .redirect((CommandNode)node, context -> executeStoreBossbar((ServerCommandSource)context.getSource(), BossBarCommand.getBossBar(context), false, bl)))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  318 */     for (Iterator<DataCommand.ObjectType> iterator = DataCommand.TARGET_OBJECT_TYPES.iterator(); iterator.hasNext(); ) { DataCommand.ObjectType objectType = iterator.next();
/*      */ 
/*      */       
/*  321 */       objectType.addArgumentsToBuilder((ArgumentBuilder)builder, builderx -> builderx.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("path", (ArgumentType<T>)NbtPathArgumentType.nbtPath()).then(CommandManager.literal("int").then(CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg()).redirect((CommandNode)literalCommandNode, ())))).then(CommandManager.literal("float").then(CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg()).redirect((CommandNode)literalCommandNode, ())))).then(CommandManager.literal("short").then(CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg()).redirect((CommandNode)literalCommandNode, ())))).then(CommandManager.literal("long").then(CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg()).redirect((CommandNode)literalCommandNode, ())))).then(CommandManager.literal("double").then(CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg()).redirect((CommandNode)literalCommandNode, ())))).then(CommandManager.literal("byte").then(CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg()).redirect((CommandNode)literalCommandNode, ()))))); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  423 */     return (ArgumentBuilder)builder;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static ServerCommandSource executeStoreScore(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, boolean requestResult) {
/*  429 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*  430 */     return source.mergeReturnValueConsumers((successful, returnValue) -> { for (ScoreHolder scoreHolder : collection) { ScoreAccess scoreAccess = scoreboard.getOrCreateScore(scoreHolder, scoreboardObjective); int i = bl ? returnValue : (successful ? 1 : 0); scoreAccess.setScore(i); }  }ReturnValueConsumer::chain);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static ServerCommandSource executeStoreBossbar(ServerCommandSource source, CommandBossBar bossBar, boolean storeInValue, boolean requestResult) {
/*  440 */     return source.mergeReturnValueConsumers((successful, returnValue) -> { int i = bl ? returnValue : (successful ? 1 : 0); if (bl2) { commandBossBar.setValue(i); } else { commandBossBar.setMaxValue(i); }  }ReturnValueConsumer::chain);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static ServerCommandSource executeStoreData(ServerCommandSource source, DataCommandObject object, NbtPathArgumentType.NbtPath path, IntFunction<NbtElement> nbtSetter, boolean requestResult) {
/*  453 */     return source.mergeReturnValueConsumers((successful, returnValue) -> {
/*      */           try {
/*      */             NbtCompound nbtCompound = dataCommandObject.getNbt();
/*      */             int i = bl ? returnValue : (successful ? 1 : 0);
/*      */             nbtPath.put((NbtElement)nbtCompound, intFunction.apply(i));
/*      */             dataCommandObject.setNbt(nbtCompound);
/*  459 */           } catch (CommandSyntaxException commandSyntaxException) {}
/*      */         }ReturnValueConsumer::chain);
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean isLoaded(ServerWorld world, BlockPos pos) {
/*  465 */     ChunkPos chunkPos = new ChunkPos(pos);
/*  466 */     WorldChunk worldChunk = world.getChunkManager().getWorldChunk(chunkPos.x, chunkPos.z);
/*  467 */     return (worldChunk != null) ? ((worldChunk.getLevelType() == ChunkLevelType.ENTITY_TICKING && world.isChunkLoaded(chunkPos.toLong()))) : false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static ArgumentBuilder<ServerCommandSource, ?> addConditionArguments(CommandNode<ServerCommandSource> root, LiteralArgumentBuilder<ServerCommandSource> argumentBuilder, boolean positive, CommandRegistryAccess commandRegistryAccess) {
/*  476 */     ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)argumentBuilder.then(
/*  477 */         CommandManager.literal("block")
/*  478 */         .then(
/*  479 */           CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  480 */           .then(
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  485 */             addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("block", (ArgumentType<?>)BlockPredicateArgumentType.blockPredicate(commandRegistryAccess)), positive, context -> BlockPredicateArgumentType.getBlockPredicate(context, "block").test(new CachedBlockPosition((WorldView)((ServerCommandSource)context.getSource()).getWorld(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), true)))))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  491 */       .then(
/*  492 */         CommandManager.literal("biome")
/*  493 */         .then(
/*  494 */           CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  495 */           .then(
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  500 */             addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("biome", (ArgumentType<?>)RegistryEntryPredicateArgumentType.registryEntryPredicate(commandRegistryAccess, RegistryKeys.BIOME)), positive, context -> RegistryEntryPredicateArgumentType.getRegistryEntryPredicate(context, "biome", RegistryKeys.BIOME).test(((ServerCommandSource)context.getSource()).getWorld().getBiome(BlockPosArgumentType.getLoadedBlockPos(context, "pos"))))))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  506 */       .then(
/*  507 */         CommandManager.literal("loaded")
/*  508 */         .then(
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  513 */           addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("pos", (ArgumentType<?>)BlockPosArgumentType.blockPos()), positive, context -> isLoaded(((ServerCommandSource)context.getSource()).getWorld(), BlockPosArgumentType.getBlockPos(context, "pos"))))))
/*      */ 
/*      */ 
/*      */       
/*  517 */       .then(
/*  518 */         CommandManager.literal("dimension")
/*  519 */         .then(
/*      */ 
/*      */           
/*  522 */           addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("dimension", (ArgumentType<?>)DimensionArgumentType.dimension()), positive, context -> (DimensionArgumentType.getDimensionArgument(context, "dimension") == ((ServerCommandSource)context.getSource()).getWorld())))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  528 */       .then(
/*  529 */         CommandManager.literal("score")
/*  530 */         .then(
/*  531 */           CommandManager.<T>argument("target", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolder())
/*  532 */           .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/*  533 */           .then((
/*  534 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("targetObjective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/*  535 */             .then(
/*  536 */               CommandManager.literal("=")
/*  537 */               .then(
/*  538 */                 CommandManager.<T>argument("source", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolder())
/*  539 */                 .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/*  540 */                 .then(
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  545 */                   addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("sourceObjective", (ArgumentType<?>)ScoreboardObjectiveArgumentType.scoreboardObjective()), positive, context -> testScoreCondition(context, ()))))))
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  550 */             .then(
/*  551 */               CommandManager.literal("<")
/*  552 */               .then(
/*  553 */                 CommandManager.<T>argument("source", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolder())
/*  554 */                 .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/*  555 */                 .then(
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  560 */                   addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("sourceObjective", (ArgumentType<?>)ScoreboardObjectiveArgumentType.scoreboardObjective()), positive, context -> testScoreCondition(context, ()))))))
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  565 */             .then(
/*  566 */               CommandManager.literal("<=")
/*  567 */               .then(
/*  568 */                 CommandManager.<T>argument("source", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolder())
/*  569 */                 .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/*  570 */                 .then(
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  575 */                   addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("sourceObjective", (ArgumentType<?>)ScoreboardObjectiveArgumentType.scoreboardObjective()), positive, context -> testScoreCondition(context, ()))))))
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  580 */             .then(
/*  581 */               CommandManager.literal(">")
/*  582 */               .then(
/*  583 */                 CommandManager.<T>argument("source", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolder())
/*  584 */                 .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/*  585 */                 .then(
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  590 */                   addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("sourceObjective", (ArgumentType<?>)ScoreboardObjectiveArgumentType.scoreboardObjective()), positive, context -> testScoreCondition(context, ()))))))
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  595 */             .then(
/*  596 */               CommandManager.literal(">=")
/*  597 */               .then(
/*  598 */                 CommandManager.<T>argument("source", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolder())
/*  599 */                 .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/*  600 */                 .then(
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  605 */                   addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("sourceObjective", (ArgumentType<?>)ScoreboardObjectiveArgumentType.scoreboardObjective()), positive, context -> testScoreCondition(context, ()))))))
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  610 */             .then(
/*  611 */               CommandManager.literal("matches")
/*  612 */               .then(
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  617 */                 addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("range", (ArgumentType<?>)NumberRangeArgumentType.intRange()), positive, context -> testScoreMatch(context, NumberRangeArgumentType.IntRangeArgumentType.getRangeArgument(context, "range")))))))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  624 */       .then(
/*  625 */         CommandManager.literal("blocks")
/*  626 */         .then(
/*  627 */           CommandManager.<T>argument("start", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  628 */           .then(
/*  629 */             CommandManager.<T>argument("end", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  630 */             .then((
/*  631 */               (RequiredArgumentBuilder)CommandManager.<T>argument("destination", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  632 */               .then(addBlocksConditionLogic(root, (ArgumentBuilder)CommandManager.literal("all"), positive, false)))
/*  633 */               .then(addBlocksConditionLogic(root, (ArgumentBuilder)CommandManager.literal("masked"), positive, true)))))))
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  638 */       .then(
/*  639 */         CommandManager.literal("entity")
/*  640 */         .then((
/*  641 */           (RequiredArgumentBuilder)CommandManager.<T>argument("entities", (ArgumentType<T>)EntityArgumentType.entities())
/*  642 */           .fork(root, context -> getSourceOrEmptyForConditionFork(context, bl, !EntityArgumentType.getOptionalEntities(context, "entities").isEmpty())))
/*  643 */           .executes(getExistsConditionExecute(positive, context -> EntityArgumentType.getOptionalEntities(context, "entities").size())))))
/*      */ 
/*      */       
/*  646 */       .then(
/*  647 */         CommandManager.literal("predicate")
/*  648 */         .then(
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  653 */           addConditionLogic(root, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("predicate", (ArgumentType<?>)RegistryEntryArgumentType.lootCondition(commandRegistryAccess)), positive, context -> testLootCondition((ServerCommandSource)context.getSource(), RegistryEntryArgumentType.getLootCondition(context, "predicate"))))))
/*      */ 
/*      */ 
/*      */       
/*  657 */       .then(
/*  658 */         CommandManager.literal("function")
/*  659 */         .then(
/*  660 */           CommandManager.<T>argument("name", (ArgumentType<T>)CommandFunctionArgumentType.commandFunction())
/*  661 */           .suggests(FunctionCommand.SUGGESTION_PROVIDER)
/*  662 */           .fork(root, (RedirectModifier)new IfUnlessRedirector(positive)))))
/*      */ 
/*      */       
/*  665 */       .then((
/*  666 */         (LiteralArgumentBuilder)CommandManager.literal("items")
/*  667 */         .then(
/*  668 */           CommandManager.literal("entity")
/*  669 */           .then(
/*  670 */             CommandManager.<T>argument("entities", (ArgumentType<T>)EntityArgumentType.entities())
/*  671 */             .then(
/*  672 */               CommandManager.<T>argument("slots", (ArgumentType<T>)SlotRangeArgumentType.slotRange())
/*  673 */               .then((
/*  674 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("item_predicate", (ArgumentType<T>)ItemPredicateArgumentType.itemPredicate(commandRegistryAccess))
/*      */ 
/*      */ 
/*      */                 
/*  678 */                 .fork(root, context -> getSourceOrEmptyForConditionFork(context, bl, (countMatchingItems(EntityArgumentType.getEntities(context, "entities"), SlotRangeArgumentType.getSlotRange(context, "slots"), (Predicate<ItemStack>)ItemPredicateArgumentType.getItemStackPredicate(context, "item_predicate")) > 0))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  692 */                 .executes(getExistsConditionExecute(positive, context -> countMatchingItems(EntityArgumentType.getEntities(context, "entities"), SlotRangeArgumentType.getSlotRange(context, "slots"), (Predicate<ItemStack>)ItemPredicateArgumentType.getItemStackPredicate(context, "item_predicate")))))))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  702 */         .then(
/*  703 */           CommandManager.literal("block")
/*  704 */           .then(
/*  705 */             CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  706 */             .then(
/*  707 */               CommandManager.<T>argument("slots", (ArgumentType<T>)SlotRangeArgumentType.slotRange())
/*  708 */               .then((
/*  709 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("item_predicate", (ArgumentType<T>)ItemPredicateArgumentType.itemPredicate(commandRegistryAccess))
/*      */ 
/*      */ 
/*      */                 
/*  713 */                 .fork(root, context -> getSourceOrEmptyForConditionFork(context, bl, (countMatchingItems((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), SlotRangeArgumentType.getSlotRange(context, "slots"), (Predicate<ItemStack>)ItemPredicateArgumentType.getItemStackPredicate(context, "item_predicate")) > 0))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  728 */                 .executes(getExistsConditionExecute(positive, context -> countMatchingItems((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), SlotRangeArgumentType.getSlotRange(context, "slots"), (Predicate<ItemStack>)ItemPredicateArgumentType.getItemStackPredicate(context, "item_predicate")))))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  741 */     for (DataCommand.ObjectType objectType : DataCommand.SOURCE_OBJECT_TYPES) {
/*  742 */       argumentBuilder.then(objectType
/*      */ 
/*      */           
/*  745 */           .addArgumentsToBuilder((ArgumentBuilder)CommandManager.literal("data"), builder -> builder.then(((RequiredArgumentBuilder)CommandManager.<T>argument("path", (ArgumentType<T>)NbtPathArgumentType.nbtPath()).fork(commandNode, ())).executes(getExistsConditionExecute(bl, ())))));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  761 */     return (ArgumentBuilder)argumentBuilder;
/*      */   }
/*      */   
/*      */   private static int countMatchingItems(Iterable<? extends Entity> entities, SlotRange slotRange, Predicate<ItemStack> predicate) {
/*  765 */     int i = 0;
/*      */     
/*  767 */     for (Entity entity : entities) {
/*  768 */       IntList intList = slotRange.getSlotIds();
/*      */       
/*  770 */       for (int j = 0; j < intList.size(); j++) {
/*  771 */         int k = intList.getInt(j);
/*  772 */         StackReference stackReference = entity.getStackReference(k);
/*  773 */         ItemStack itemStack = stackReference.get();
/*  774 */         if (predicate.test(itemStack)) {
/*  775 */           i += itemStack.getCount();
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  780 */     return i;
/*      */   }
/*      */   
/*      */   private static int countMatchingItems(ServerCommandSource source, BlockPos pos, SlotRange slotRange, Predicate<ItemStack> predicate) throws CommandSyntaxException {
/*  784 */     int i = 0;
/*  785 */     Inventory inventory = ItemCommand.getInventoryAtPos(source, pos, ItemCommand.NOT_A_CONTAINER_SOURCE_EXCEPTION);
/*  786 */     int j = inventory.size();
/*  787 */     IntList intList = slotRange.getSlotIds();
/*      */     
/*  789 */     for (int k = 0; k < intList.size(); k++) {
/*  790 */       int l = intList.getInt(k);
/*  791 */       if (l >= 0 && l < j) {
/*  792 */         ItemStack itemStack = inventory.getStack(l);
/*  793 */         if (predicate.test(itemStack)) {
/*  794 */           i += itemStack.getCount();
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  799 */     return i;
/*      */   }
/*      */   
/*      */   private static Command<ServerCommandSource> getExistsConditionExecute(boolean positive, ExistsCondition condition) {
/*  803 */     return positive ? (context -> {
/*      */         int i = existsCondition.test(context);
/*      */         if (i > 0) {
/*      */           ((ServerCommandSource)context.getSource()).sendFeedback((), false);
/*      */           return i;
/*      */         } 
/*      */         throw CONDITIONAL_FAIL_EXCEPTION.create();
/*      */       }) : (context -> {
/*      */         int i = existsCondition.test(context);
/*      */         if (i == 0) {
/*      */           ((ServerCommandSource)context.getSource()).sendFeedback((), false);
/*      */           return 1;
/*      */         } 
/*      */         throw CONDITIONAL_FAIL_COUNT_EXCEPTION.create(Integer.valueOf(i));
/*      */       });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static int countPathMatches(DataCommandObject object, NbtPathArgumentType.NbtPath path) throws CommandSyntaxException {
/*  823 */     return path.count((NbtElement)object.getNbt());
/*      */   }
/*      */   
/*      */   private static boolean testScoreCondition(CommandContext<ServerCommandSource> context, ScoreComparisonPredicate predicate) throws CommandSyntaxException {
/*  827 */     ScoreHolder scoreHolder = ScoreHolderArgumentType.getScoreHolder(context, "target");
/*  828 */     ScoreboardObjective scoreboardObjective = ScoreboardObjectiveArgumentType.getObjective(context, "targetObjective");
/*  829 */     ScoreHolder scoreHolder2 = ScoreHolderArgumentType.getScoreHolder(context, "source");
/*  830 */     ScoreboardObjective scoreboardObjective2 = ScoreboardObjectiveArgumentType.getObjective(context, "sourceObjective");
/*  831 */     ServerScoreboard serverScoreboard = ((ServerCommandSource)context.getSource()).getServer().getScoreboard();
/*  832 */     ReadableScoreboardScore readableScoreboardScore = serverScoreboard.getScore(scoreHolder, scoreboardObjective);
/*  833 */     ReadableScoreboardScore readableScoreboardScore2 = serverScoreboard.getScore(scoreHolder2, scoreboardObjective2);
/*  834 */     if (readableScoreboardScore == null || readableScoreboardScore2 == null)
/*      */     {
/*  836 */       return false; } 
/*      */     return predicate.test(readableScoreboardScore.getScore(), readableScoreboardScore2.getScore());
/*      */   }
/*      */   private static boolean testScoreMatch(CommandContext<ServerCommandSource> context, NumberRange.IntRange range) throws CommandSyntaxException {
/*  840 */     ScoreHolder scoreHolder = ScoreHolderArgumentType.getScoreHolder(context, "target");
/*  841 */     ScoreboardObjective scoreboardObjective = ScoreboardObjectiveArgumentType.getObjective(context, "targetObjective");
/*  842 */     ServerScoreboard serverScoreboard = ((ServerCommandSource)context.getSource()).getServer().getScoreboard();
/*  843 */     ReadableScoreboardScore readableScoreboardScore = serverScoreboard.getScore(scoreHolder, scoreboardObjective);
/*  844 */     return (readableScoreboardScore == null) ? false : range.test(readableScoreboardScore.getScore());
/*      */   }
/*      */   
/*      */   private static boolean testLootCondition(ServerCommandSource source, RegistryEntry<LootCondition> lootCondition) {
/*  848 */     ServerWorld serverWorld = source.getWorld();
/*      */ 
/*      */ 
/*      */     
/*  852 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(serverWorld)).add(LootContextParameters.ORIGIN, source.getPosition()).addOptional(LootContextParameters.THIS_ENTITY, source.getEntity()).build(LootContextTypes.COMMAND);
/*  853 */     LootContext lootContext = (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/*  854 */     lootContext.markActive(LootContext.predicate((LootCondition)lootCondition.value()));
/*  855 */     return ((LootCondition)lootCondition.value()).test(lootContext);
/*      */   }
/*      */   
/*      */   private static Collection<ServerCommandSource> getSourceOrEmptyForConditionFork(CommandContext<ServerCommandSource> context, boolean positive, boolean value) {
/*  859 */     return (Collection<ServerCommandSource>)((value == positive) ? Collections.singleton((ServerCommandSource)context.getSource()) : Collections.emptyList());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static ArgumentBuilder<ServerCommandSource, ?> addConditionLogic(CommandNode<ServerCommandSource> root, ArgumentBuilder<ServerCommandSource, ?> builder, boolean positive, Condition condition) {
/*  865 */     return builder.fork(root, context -> getSourceOrEmptyForConditionFork(context, bl, condition.test(context))).executes(context -> {
/*      */           if (bl == condition.test(context)) {
/*      */             ((ServerCommandSource)context.getSource()).sendFeedback((), false);
/*      */             return 1;
/*      */           } 
/*      */           throw CONDITIONAL_FAIL_EXCEPTION.create();
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static ArgumentBuilder<ServerCommandSource, ?> addBlocksConditionLogic(CommandNode<ServerCommandSource> root, ArgumentBuilder<ServerCommandSource, ?> builder, boolean positive, boolean masked) {
/*  878 */     return builder.fork(root, context -> getSourceOrEmptyForConditionFork(context, bl, testBlocksCondition(context, bl2).isPresent()))
/*  879 */       .executes(positive ? (context -> executePositiveBlockCondition(context, bl)) : (context -> executeNegativeBlockCondition(context, bl)));
/*      */   }
/*      */   
/*      */   private static int executePositiveBlockCondition(CommandContext<ServerCommandSource> context, boolean masked) throws CommandSyntaxException {
/*  883 */     OptionalInt optionalInt = testBlocksCondition(context, masked);
/*  884 */     if (optionalInt.isPresent()) {
/*  885 */       ((ServerCommandSource)context.getSource()).sendFeedback(() -> Text.translatable("commands.execute.conditional.pass_count", new Object[] { Integer.valueOf(optionalInt.getAsInt()) }), false);
/*  886 */       return optionalInt.getAsInt();
/*      */     } 
/*  888 */     throw CONDITIONAL_FAIL_EXCEPTION.create();
/*      */   }
/*      */ 
/*      */   
/*      */   private static int executeNegativeBlockCondition(CommandContext<ServerCommandSource> context, boolean masked) throws CommandSyntaxException {
/*  893 */     OptionalInt optionalInt = testBlocksCondition(context, masked);
/*  894 */     if (optionalInt.isPresent()) {
/*  895 */       throw CONDITIONAL_FAIL_COUNT_EXCEPTION.create(Integer.valueOf(optionalInt.getAsInt()));
/*      */     }
/*  897 */     ((ServerCommandSource)context.getSource()).sendFeedback(() -> Text.translatable("commands.execute.conditional.pass"), false);
/*  898 */     return 1;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static OptionalInt testBlocksCondition(CommandContext<ServerCommandSource> context, boolean masked) throws CommandSyntaxException {
/*  904 */     return testBlocksCondition(((ServerCommandSource)context.getSource()).getWorld(), BlockPosArgumentType.getLoadedBlockPos(context, "start"), BlockPosArgumentType.getLoadedBlockPos(context, "end"), BlockPosArgumentType.getLoadedBlockPos(context, "destination"), masked);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static OptionalInt testBlocksCondition(ServerWorld world, BlockPos start, BlockPos end, BlockPos destination, boolean masked) throws CommandSyntaxException {
/*  913 */     BlockBox blockBox = BlockBox.create((Vec3i)start, (Vec3i)end);
/*  914 */     BlockBox blockBox2 = BlockBox.create((Vec3i)destination, (Vec3i)destination.add(blockBox.getDimensions()));
/*  915 */     BlockPos blockPos = new BlockPos(blockBox2.getMinX() - blockBox.getMinX(), blockBox2.getMinY() - blockBox.getMinY(), blockBox2.getMinZ() - blockBox.getMinZ());
/*  916 */     int i = blockBox.getBlockCountX() * blockBox.getBlockCountY() * blockBox.getBlockCountZ();
/*  917 */     if (i > 32768) {
/*  918 */       throw BLOCKS_TOOBIG_EXCEPTION.create(Integer.valueOf(32768), Integer.valueOf(i));
/*      */     }
/*  920 */     int j = 0;
/*  921 */     DynamicRegistryManager dynamicRegistryManager = world.getRegistryManager();
/*      */     
/*  923 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(LOGGER); 
/*  924 */     try { for (int k = blockBox.getMinZ(); k <= blockBox.getMaxZ(); k++)
/*  925 */       { for (int l = blockBox.getMinY(); l <= blockBox.getMaxY(); l++)
/*  926 */         { for (int m = blockBox.getMinX(); m <= blockBox.getMaxX(); m++)
/*  927 */           { BlockPos blockPos2 = new BlockPos(m, l, k);
/*  928 */             BlockPos blockPos3 = blockPos2.add((Vec3i)blockPos);
/*  929 */             BlockState blockState = world.getBlockState(blockPos2);
/*  930 */             if (!masked || !blockState.isOf(Blocks.AIR))
/*  931 */             { if (blockState != world.getBlockState(blockPos3))
/*  932 */               { OptionalInt optionalInt = OptionalInt.empty();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  968 */                 logging.close(); return optionalInt; }  BlockEntity blockEntity = world.getBlockEntity(blockPos2); BlockEntity blockEntity2 = world.getBlockEntity(blockPos3); if (blockEntity != null) { if (blockEntity2 == null) { OptionalInt optionalInt = OptionalInt.empty(); logging.close(); return optionalInt; }  if (blockEntity2.getType() != blockEntity.getType()) { OptionalInt optionalInt = OptionalInt.empty(); logging.close(); return optionalInt; }  if (!blockEntity.getComponents().equals(blockEntity2.getComponents())) { OptionalInt optionalInt = OptionalInt.empty(); logging.close(); return optionalInt; }  NbtWriteView nbtWriteView = NbtWriteView.create(logging.makeChild(blockEntity.getReporterContext()), (RegistryWrapper.WrapperLookup)dynamicRegistryManager); blockEntity.writeComponentlessData((WriteView)nbtWriteView); NbtCompound nbtCompound = nbtWriteView.getNbt(); NbtWriteView nbtWriteView2 = NbtWriteView.create(logging.makeChild(blockEntity2.getReporterContext()), (RegistryWrapper.WrapperLookup)dynamicRegistryManager); blockEntity2.writeComponentlessData((WriteView)nbtWriteView2); NbtCompound nbtCompound2 = nbtWriteView2.getNbt(); if (!nbtCompound.equals(nbtCompound2)) { OptionalInt optionalInt = OptionalInt.empty(); logging.close(); return optionalInt; }  }  j++; }  }  }  }  logging.close(); } catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  return OptionalInt.of(j);
/*      */   }
/*      */ 
/*      */   
/*      */   private static RedirectModifier<ServerCommandSource> createEntityModifier(Function<Entity, Optional<Entity>> function) {
/*  973 */     return context -> {
/*      */         ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*      */         Entity entity = serverCommandSource.getEntity();
/*      */         return (entity == null) ? List.of() : ((Optional)function.apply(entity)).filter(()).map(()).orElse(List.of());
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static RedirectModifier<ServerCommandSource> createMultiEntityModifier(Function<Entity, Stream<Entity>> function) {
/*  986 */     return context -> {
/*      */         ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*      */         Entity entity = serverCommandSource.getEntity();
/*      */         if (entity == null)
/*      */           return List.of(); 
/*      */         Objects.requireNonNull(serverCommandSource);
/*      */         return ((Stream)function.apply(entity)).filter(()).map(serverCommandSource::withEntity).toList();
/*      */       };
/*      */   }
/*      */   private static LiteralArgumentBuilder<ServerCommandSource> addOnArguments(CommandNode<ServerCommandSource> node, LiteralArgumentBuilder<ServerCommandSource> builder) {
/*  996 */     return (LiteralArgumentBuilder<ServerCommandSource>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)builder.then(
/*  997 */         CommandManager.literal("owner")
/*  998 */         .fork(node, createEntityModifier(entity -> {
/*      */               Tameable tameable = (Tameable)entity; return (entity instanceof Tameable) ? Optional.<LivingEntity>ofNullable(tameable.getOwner()) : Optional.empty();
/* 1000 */             })))).then(
/* 1001 */         CommandManager.literal("leasher")
/* 1002 */         .fork(node, createEntityModifier(entity -> {
/*      */               Leashable leashable = (Leashable)entity; return (entity instanceof Leashable) ? Optional.<Entity>ofNullable(leashable.getLeashHolder()) : Optional.empty();
/* 1004 */             })))).then(
/* 1005 */         CommandManager.literal("target")
/* 1006 */         .fork(node, createEntityModifier(entity -> {
/*      */               Targeter targeter = (Targeter)entity; return (entity instanceof Targeter) ? Optional.<LivingEntity>ofNullable(targeter.getTarget()) : Optional.empty();
/* 1008 */             })))).then(
/* 1009 */         CommandManager.literal("attacker")
/* 1010 */         .fork(node, createEntityModifier(entity -> {
/*      */               Attackable attackable = (Attackable)entity; return (entity instanceof Attackable) ? Optional.<LivingEntity>ofNullable(attackable.getLastAttacker()) : Optional.empty();
/* 1012 */             })))).then(CommandManager.literal("vehicle").fork(node, createEntityModifier(entity -> Optional.ofNullable(entity.getVehicle())))))
/* 1013 */       .then(CommandManager.literal("controller").fork(node, createEntityModifier(entity -> Optional.ofNullable(entity.getControllingPassenger())))))
/* 1014 */       .then(
/* 1015 */         CommandManager.literal("origin")
/* 1016 */         .fork(node, createEntityModifier(entity -> {
/*      */               Ownable ownable = (Ownable)entity; return (entity instanceof Ownable) ? Optional.<Entity>ofNullable(ownable.getOwner()) : Optional.empty();
/* 1018 */             })))).then(CommandManager.literal("passengers").fork(node, createMultiEntityModifier(entity -> entity.getPassengerList().stream())));
/*      */   }
/*      */   
/*      */   private static ServerCommandSource summon(ServerCommandSource source, RegistryEntry.Reference<EntityType<?>> entityType) throws CommandSyntaxException {
/* 1022 */     Entity entity = SummonCommand.summon(source, entityType, source.getPosition(), new NbtCompound(), true);
/* 1023 */     return source.withEntity(entity);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends AbstractServerCommandSource<T>> void enqueueExecutions(T baseSource, List<T> sources, Function<T, T> functionSourceGetter, IntPredicate predicate, ContextChain<T> contextChain, @Nullable NbtCompound args, ExecutionControl<T> control, ArgumentGetter<CommandContext<T>, Collection<CommandFunction<T>>> functionNamesGetter, ExecutionFlags flags) {
/*      */     Collection<CommandFunction<T>> collection;
/* 1037 */     List<T> list = new ArrayList<>(sources.size());
/*      */ 
/*      */     
/*      */     try {
/* 1041 */       collection = (Collection<CommandFunction<T>>)functionNamesGetter.apply(contextChain.getTopContext().copyFor(baseSource));
/* 1042 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 1043 */       baseSource.handleException(commandSyntaxException, flags.isSilent(), control.getTracer());
/*      */       
/*      */       return;
/*      */     } 
/* 1047 */     int i = collection.size();
/* 1048 */     if (i == 0)
/* 1049 */       return;  List<Procedure<T>> list2 = new ArrayList<>(i);
/*      */     
/*      */     try {
/* 1052 */       for (CommandFunction<T> commandFunction : collection) {
/*      */         try {
/* 1054 */           list2.add(commandFunction.withMacroReplaced(args, baseSource.getDispatcher()));
/* 1055 */         } catch (MacroException macroException) {
/* 1056 */           throw INSTANTIATION_FAILURE_EXCEPTION.create(commandFunction.id(), macroException.getMessage());
/*      */         } 
/*      */       } 
/* 1059 */     } catch (CommandSyntaxException commandSyntaxException2) {
/* 1060 */       baseSource.handleException(commandSyntaxException2, flags.isSilent(), control.getTracer());
/*      */     } 
/*      */     
/* 1063 */     for (AbstractServerCommandSource<T> abstractServerCommandSource : sources) {
/* 1064 */       AbstractServerCommandSource abstractServerCommandSource1 = (AbstractServerCommandSource)functionSourceGetter.apply(abstractServerCommandSource.withDummyReturnValueConsumer());
/* 1065 */       ReturnValueConsumer returnValueConsumer = (successful, returnValue) -> {
/*      */           if (intPredicate.test(returnValue)) {
/*      */             list.add(abstractServerCommandSource);
/*      */           }
/*      */         };
/* 1070 */       control.enqueueAction((CommandAction)new IsolatedCommandAction(newControl -> { for (Procedure<T> procedure : (Iterable<Procedure<T>>)list) newControl.enqueueAction((new CommandFunctionAction(procedure, newControl.getFrame().returnValueConsumer(), true)).bind(abstractServerCommandSource));  newControl.enqueueAction(FallthroughCommandAction.getInstance()); }returnValueConsumer));
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1079 */     ContextChain<T> contextChain2 = contextChain.nextStage();
/* 1080 */     String string = contextChain.getTopContext().getInput();
/* 1081 */     control.enqueueAction((CommandAction)new SingleCommandAction.MultiSource(string, contextChain2, flags, (AbstractServerCommandSource)baseSource, list));
/*      */   }
/*      */   
/*      */   @FunctionalInterface
/*      */   private static interface Condition {
/*      */     boolean test(CommandContext<ServerCommandSource> param1CommandContext) throws CommandSyntaxException;
/*      */   }
/*      */   
/*      */   @FunctionalInterface
/*      */   private static interface ExistsCondition {
/*      */     int test(CommandContext<ServerCommandSource> param1CommandContext) throws CommandSyntaxException;
/*      */   }
/*      */   
/*      */   private static class IfUnlessRedirector
/*      */     implements Forkable.RedirectModifier<ServerCommandSource> {
/*      */     private final IntPredicate predicate;
/*      */     
/*      */     IfUnlessRedirector(boolean success) {
/* 1099 */       this.predicate = success ? (result -> (result != 0)) : (result -> (result == 0));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void execute(ServerCommandSource serverCommandSource, List<ServerCommandSource> list, ContextChain<ServerCommandSource> contextChain, ExecutionFlags executionFlags, ExecutionControl<ServerCommandSource> executionControl) {
/* 1110 */       ExecuteCommand.enqueueExecutions(serverCommandSource, list, FunctionCommand::createFunctionCommandSource, this.predicate, contextChain, null, executionControl, context -> CommandFunctionArgumentType.getFunctions(context, "name"), executionFlags);
/*      */     }
/*      */   }
/*      */   
/*      */   @FunctionalInterface
/*      */   private static interface ScoreComparisonPredicate {
/*      */     boolean test(int param1Int1, int param1Int2);
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ExecuteCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */