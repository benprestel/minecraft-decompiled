/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.TestInstanceBlockEntity;
/*     */ import net.minecraft.command.ArgumentGetter;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.IdentifierArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
/*     */ import net.minecraft.command.argument.RegistrySelectorArgumentType;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.test.BatchListener;
/*     */ import net.minecraft.test.Batches;
/*     */ import net.minecraft.test.GameTestBatch;
/*     */ import net.minecraft.test.GameTestState;
/*     */ import net.minecraft.test.RuntimeTestInstances;
/*     */ import net.minecraft.test.TestAttemptConfig;
/*     */ import net.minecraft.test.TestInstance;
/*     */ import net.minecraft.test.TestInstanceBlockFinder;
/*     */ import net.minecraft.test.TestInstanceFinder;
/*     */ import net.minecraft.test.TestInstanceUtil;
/*     */ import net.minecraft.test.TestListener;
/*     */ import net.minecraft.test.TestManager;
/*     */ import net.minecraft.test.TestRunContext;
/*     */ import net.minecraft.test.TestSet;
/*     */ import net.minecraft.test.TestStructurePlacer;
/*     */ import net.minecraft.text.ClickEvent;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TestCommand
/*     */ {
/*     */   public static final int field_33180 = 15;
/*     */   public static final int field_33181 = 200;
/*     */   public static final int field_53735 = 10;
/*     */   public static final int field_53736 = 100;
/*     */   private static final int field_33178 = 200;
/*     */   private static final int field_33179 = 1024;
/*     */   private static final int field_33182 = 3;
/*     */   private static final int field_33183 = 10000;
/*     */   private static final int field_33184 = 5;
/*     */   private static final int field_33185 = 5;
/*     */   private static final int field_33186 = 5;
/* 100 */   private static final SimpleCommandExceptionType NO_TESTS_TO_CLEAR_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.test.clear.error.no_tests")); private static final SimpleCommandExceptionType NO_TESTS_TO_RESET_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.test.reset.error.no_tests")); private static final SimpleCommandExceptionType TEST_INSTANCE_NOT_FOUND_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.test.error.test_instance_not_found")); private static final SimpleCommandExceptionType EXPORT_STRUCTURES_NOT_FOUND_EXCEPTION = new SimpleCommandExceptionType((Message)Text.literal("Could not find any structures to export")); private static final SimpleCommandExceptionType NO_TEST_INSTANCES_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.test.error.no_test_instances")); private static final Dynamic3CommandExceptionType NO_TEST_CONTAINING_POS_EXCEPTION; private static final DynamicCommandExceptionType TOO_LARGE_EXCEPTION; static { NO_TEST_CONTAINING_POS_EXCEPTION = new Dynamic3CommandExceptionType((x, y, z) -> Text.stringifiedTranslatable("commands.test.error.no_test_containing_pos", new Object[] { x, y, z }));
/*     */ 
/*     */     
/* 103 */     TOO_LARGE_EXCEPTION = new DynamicCommandExceptionType(maxSize -> Text.stringifiedTranslatable("commands.test.error.too_large", new Object[] { maxSize })); }
/*     */ 
/*     */   
/*     */   private static int reset(TestFinder finder) throws CommandSyntaxException {
/* 107 */     stop();
/* 108 */     int i = stream(finder.getCommandSource(), TestAttemptConfig.once(), finder).map(state -> Integer.valueOf(reset(testFinder.getCommandSource(), state))).toList().size();
/* 109 */     if (i == 0) {
/* 110 */       throw NO_TESTS_TO_CLEAR_EXCEPTION.create();
/*     */     }
/* 112 */     finder.getCommandSource().sendFeedback(() -> Text.translatable("commands.test.reset.success", new Object[] { Integer.valueOf(i) }), true);
/* 113 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int clear(TestFinder finder) throws CommandSyntaxException {
/* 118 */     stop();
/* 119 */     ServerCommandSource serverCommandSource = finder.getCommandSource();
/* 120 */     ServerWorld serverWorld = serverCommandSource.getWorld();
/* 121 */     TestRunContext.clearDebugMarkers(serverWorld);
/*     */ 
/*     */ 
/*     */     
/* 125 */     List<BlockBox> list = finder.findTestPos().flatMap(pos -> serverWorld.getBlockEntity(pos, BlockEntityType.TEST_INSTANCE_BLOCK).stream()).map(TestInstanceBlockEntity::getBlockBox).toList();
/* 126 */     list.forEach(box -> TestInstanceUtil.clearArea(box, serverWorld));
/* 127 */     if (list.isEmpty()) {
/* 128 */       throw NO_TESTS_TO_CLEAR_EXCEPTION.create();
/*     */     }
/* 130 */     serverCommandSource.sendFeedback(() -> Text.translatable("commands.test.clear.success", new Object[] { Integer.valueOf(list.size()) }), true);
/* 131 */     return list.size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static int export(TestFinder finder) throws CommandSyntaxException {
/* 136 */     ServerCommandSource serverCommandSource = finder.getCommandSource();
/* 137 */     ServerWorld serverWorld = serverCommandSource.getWorld();
/* 138 */     int i = 0;
/* 139 */     boolean bl = true;
/*     */     
/* 141 */     for (Iterator<BlockPos> iterator = finder.findTestPos().iterator(); iterator.hasNext(); ) {
/* 142 */       BlockPos blockPos = iterator.next();
/* 143 */       BlockEntity blockEntity = serverWorld.getBlockEntity(blockPos); if (blockEntity instanceof TestInstanceBlockEntity) { TestInstanceBlockEntity testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */         
/* 147 */         Objects.requireNonNull(serverCommandSource); if (!testInstanceBlockEntity.export(serverCommandSource::sendMessage))
/* 148 */           bl = false;  i++; }
/*     */       
/*     */       throw TEST_INSTANCE_NOT_FOUND_EXCEPTION.create();
/*     */     } 
/* 152 */     if (i == 0) {
/* 153 */       throw EXPORT_STRUCTURES_NOT_FOUND_EXCEPTION.create();
/*     */     }
/* 155 */     String string = "Exported " + i + " structures";
/* 156 */     finder.getCommandSource().sendFeedback(() -> Text.literal(string), true);
/* 157 */     return bl ? 0 : 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int start(TestFinder finder) {
/* 162 */     stop();
/* 163 */     ServerCommandSource serverCommandSource = finder.getCommandSource();
/* 164 */     ServerWorld serverWorld = serverCommandSource.getWorld();
/* 165 */     BlockPos blockPos = getStructurePos(serverCommandSource);
/*     */ 
/*     */ 
/*     */     
/* 169 */     Collection<GameTestState> collection = Stream.<GameTestState>concat(stream(serverCommandSource, TestAttemptConfig.once(), finder), stream(serverCommandSource, TestAttemptConfig.once(), finder, 0)).toList();
/* 170 */     TestRunContext.clearDebugMarkers(serverWorld);
/* 171 */     RuntimeTestInstances.clear();
/* 172 */     Collection<GameTestBatch> collection2 = new ArrayList<>();
/*     */     
/* 174 */     for (GameTestState gameTestState : collection) {
/* 175 */       for (BlockRotation blockRotation : BlockRotation.values()) {
/* 176 */         Collection<GameTestState> collection3 = new ArrayList<>();
/*     */         
/* 178 */         for (int i = 0; i < 100; i++) {
/* 179 */           GameTestState gameTestState2 = new GameTestState(gameTestState.getInstanceEntry(), blockRotation, serverWorld, new TestAttemptConfig(1, true));
/* 180 */           gameTestState2.setTestBlockPos(gameTestState.getPos());
/* 181 */           collection3.add(gameTestState2);
/*     */         } 
/*     */         
/* 184 */         GameTestBatch gameTestBatch = Batches.create(collection3, gameTestState.getInstance().getEnvironment(), blockRotation.ordinal());
/* 185 */         collection2.add(gameTestBatch);
/*     */       } 
/*     */     } 
/*     */     
/* 189 */     TestStructurePlacer testStructurePlacer = new TestStructurePlacer(blockPos, 10, true);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 195 */     TestRunContext testRunContext = TestRunContext.Builder.of(collection2, serverWorld).batcher(Batches.batcher(100)).initialSpawner((TestRunContext.TestStructureSpawner)testStructurePlacer).reuseSpawner(testStructurePlacer).stopAfterFailure(true).build();
/* 196 */     return start(serverCommandSource, testRunContext);
/*     */   }
/*     */   
/*     */   private static int start(TestFinder finder, TestAttemptConfig config, int rotationSteps, int testsPerRow) {
/* 200 */     stop();
/* 201 */     ServerCommandSource serverCommandSource = finder.getCommandSource();
/* 202 */     ServerWorld serverWorld = serverCommandSource.getWorld();
/* 203 */     BlockPos blockPos = getStructurePos(serverCommandSource);
/*     */     
/* 205 */     Collection<GameTestState> collection = Stream.<GameTestState>concat(stream(serverCommandSource, config, finder), stream(serverCommandSource, config, finder, rotationSteps)).toList();
/* 206 */     if (collection.isEmpty()) {
/* 207 */       serverCommandSource.sendFeedback(() -> Text.translatable("commands.test.no_tests"), false);
/* 208 */       return 0;
/*     */     } 
/* 210 */     TestRunContext.clearDebugMarkers(serverWorld);
/* 211 */     RuntimeTestInstances.clear();
/* 212 */     serverCommandSource.sendFeedback(() -> Text.translatable("commands.test.run.running", new Object[] { Integer.valueOf(collection.size()) }), false);
/*     */ 
/*     */     
/* 215 */     TestRunContext testRunContext = TestRunContext.Builder.ofStates(collection, serverWorld).initialSpawner((TestRunContext.TestStructureSpawner)new TestStructurePlacer(blockPos, testsPerRow, false)).build();
/* 216 */     return start(serverCommandSource, testRunContext);
/*     */   }
/*     */ 
/*     */   
/*     */   private static int locate(TestFinder finder) throws CommandSyntaxException {
/* 221 */     finder.getCommandSource().sendMessage((Text)Text.translatable("commands.test.locate.started"));
/* 222 */     MutableInt mutableInt = new MutableInt(0);
/* 223 */     BlockPos blockPos = BlockPos.ofFloored((Position)finder.getCommandSource().getPosition());
/* 224 */     finder.findTestPos().forEach(pos -> {
/*     */           TestInstanceBlockEntity testInstanceBlockEntity;
/*     */           
/*     */           BlockEntity blockEntity = testFinder.getCommandSource().getWorld().getBlockEntity(pos);
/*     */           
/*     */           if (blockEntity instanceof TestInstanceBlockEntity) {
/*     */             testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity;
/*     */           } else {
/*     */             return;
/*     */           } 
/*     */           
/*     */           Direction direction = testInstanceBlockEntity.getRotation().rotate(Direction.NORTH);
/*     */           BlockPos blockPos2 = testInstanceBlockEntity.getPos().offset(direction, 2);
/*     */           int i = (int)direction.getOpposite().getPositiveHorizontalDegrees();
/*     */           String string = String.format(Locale.ROOT, "/tp @s %d %d %d %d 0", new Object[] { Integer.valueOf(blockPos2.getX()), Integer.valueOf(blockPos2.getY()), Integer.valueOf(blockPos2.getZ()), Integer.valueOf(i) });
/*     */           int j = blockPos.getX() - pos.getX();
/*     */           int k = blockPos.getZ() - pos.getZ();
/*     */           int l = MathHelper.floor(MathHelper.sqrt((j * j + k * k)));
/*     */           MutableText mutableText = Texts.bracketed((Text)Text.translatable("chat.coordinates", new Object[] { Integer.valueOf(pos.getX()), Integer.valueOf(pos.getY()), Integer.valueOf(pos.getZ()) })).styled(());
/*     */           testFinder.getCommandSource().sendFeedback((), false);
/*     */           mutableInt.increment();
/*     */         });
/* 246 */     int i = mutableInt.intValue();
/* 247 */     if (i == 0) {
/* 248 */       throw NO_TEST_INSTANCES_EXCEPTION.create();
/*     */     }
/* 250 */     finder.getCommandSource().sendFeedback(() -> Text.translatable("commands.test.locate.done", new Object[] { Integer.valueOf(i) }), true);
/* 251 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> testAttemptConfig(ArgumentBuilder<ServerCommandSource, ?> builder, ArgumentGetter<CommandContext<ServerCommandSource>, TestFinder> finderGetter, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> extraConfigAdder) {
/* 260 */     return builder.executes(context -> start((TestFinder)argumentGetter.apply(context), TestAttemptConfig.once(), 0, 8))
/* 261 */       .then(((RequiredArgumentBuilder)CommandManager.<T>argument("numberOfTimes", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*     */         
/* 263 */         .executes(context -> start((TestFinder)argumentGetter.apply(context), new TestAttemptConfig(IntegerArgumentType.getInteger(context, "numberOfTimes"), false), 0, 8)))
/* 264 */         .then(extraConfigAdder
/* 265 */           .apply(CommandManager.<T>argument("untilFailed", (ArgumentType<T>)BoolArgumentType.bool())
/*     */ 
/*     */ 
/*     */             
/* 269 */             .executes(context -> start((TestFinder)argumentGetter.apply(context), new TestAttemptConfig(IntegerArgumentType.getInteger(context, "numberOfTimes"), BoolArgumentType.getBool(context, "untilFailed")), 0, 8)))));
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
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> testAttemptConfig(ArgumentBuilder<ServerCommandSource, ?> builder, ArgumentGetter<CommandContext<ServerCommandSource>, TestFinder> finderGetter) {
/* 283 */     return testAttemptConfig(builder, finderGetter, extraConfigAdder -> extraConfigAdder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> testAttemptAndPlacementConfig(ArgumentBuilder<ServerCommandSource, ?> builder, ArgumentGetter<CommandContext<ServerCommandSource>, TestFinder> finderGetter) {
/* 290 */     return testAttemptConfig(builder, finderGetter, builder2 -> builder2.then(((RequiredArgumentBuilder)CommandManager.<T>argument("rotationSteps", (ArgumentType<T>)IntegerArgumentType.integer()).executes(())).then(CommandManager.<T>argument("testsPerRow", (ArgumentType<T>)IntegerArgumentType.integer()).executes(()))));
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
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/* 320 */     ArgumentBuilder<ServerCommandSource, ?> argumentBuilder = testAttemptAndPlacementConfig((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("onlyRequiredTests", (ArgumentType<?>)BoolArgumentType.bool()), context -> TestFinder.builder().failed(context, BoolArgumentType.getBool(context, "onlyRequiredTests")));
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 355 */     Objects.requireNonNull(TestFinder.builder());
/* 356 */     Objects.requireNonNull(TestFinder.builder());
/* 357 */     Objects.requireNonNull(TestFinder.builder());
/* 358 */     Objects.requireNonNull(TestFinder.builder());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 395 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = (LiteralArgumentBuilder<ServerCommandSource>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("test").requires((Predicate)CommandManager.requirePermissionLevel(2))).then(CommandManager.literal("run").then(testAttemptAndPlacementConfig((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("tests", (ArgumentType<?>)RegistrySelectorArgumentType.selector(registryAccess, RegistryKeys.TEST_INSTANCE)), context -> TestFinder.builder().selector(context, RegistrySelectorArgumentType.getEntries(context, "tests")))))).then(CommandManager.literal("runmultiple").then(((RequiredArgumentBuilder)CommandManager.<T>argument("tests", (ArgumentType<T>)RegistrySelectorArgumentType.selector(registryAccess, RegistryKeys.TEST_INSTANCE)).executes(context -> start(TestFinder.builder().selector(context, RegistrySelectorArgumentType.getEntries(context, "tests")), TestAttemptConfig.once(), 0, 8))).then(CommandManager.<T>argument("amount", (ArgumentType<T>)IntegerArgumentType.integer()).executes(context -> start(TestFinder.builder().repeat(IntegerArgumentType.getInteger(context, "amount")).selector(context, RegistrySelectorArgumentType.getEntries(context, "tests")), TestAttemptConfig.once(), 0, 8)))))).then(testAttemptConfig((ArgumentBuilder)CommandManager.literal("runthese"), TestFinder.builder()::allStructures))).then(testAttemptConfig((ArgumentBuilder)CommandManager.literal("runclosest"), TestFinder.builder()::nearest))).then(testAttemptConfig((ArgumentBuilder)CommandManager.literal("runthat"), TestFinder.builder()::targeted))).then(testAttemptAndPlacementConfig(CommandManager.literal("runfailed").then(argumentBuilder), TestFinder.builder()::failed))).then(CommandManager.literal("verify").then(CommandManager.<T>argument("tests", (ArgumentType<T>)RegistrySelectorArgumentType.selector(registryAccess, RegistryKeys.TEST_INSTANCE)).executes(context -> start(TestFinder.builder().selector(context, RegistrySelectorArgumentType.getEntries(context, "tests"))))))).then(CommandManager.literal("locate").then(CommandManager.<T>argument("tests", (ArgumentType<T>)RegistrySelectorArgumentType.selector(registryAccess, RegistryKeys.TEST_INSTANCE)).executes(context -> locate(TestFinder.builder().selector(context, RegistrySelectorArgumentType.getEntries(context, "tests"))))))).then(CommandManager.literal("resetclosest").executes(context -> reset(TestFinder.builder().nearest(context))))).then(CommandManager.literal("resetthese").executes(context -> reset(TestFinder.builder().allStructures(context))))).then(CommandManager.literal("resetthat").executes(context -> reset(TestFinder.builder().targeted(context))))).then(CommandManager.literal("clearthat").executes(context -> clear(TestFinder.builder().targeted(context))))).then(CommandManager.literal("clearthese").executes(context -> clear(TestFinder.builder().allStructures(context))))).then(((LiteralArgumentBuilder)CommandManager.literal("clearall").executes(context -> clear(TestFinder.builder().surface(context, 200)))).then(CommandManager.<T>argument("radius", (ArgumentType<T>)IntegerArgumentType.integer()).executes(context -> clear(TestFinder.builder().surface(context, MathHelper.clamp(IntegerArgumentType.getInteger(context, "radius"), 0, 1024))))))).then(CommandManager.literal("stop").executes(context -> stop()))).then(((LiteralArgumentBuilder)CommandManager.literal("pos").executes(context -> executePos((ServerCommandSource)context.getSource(), "pos"))).then(CommandManager.<T>argument("var", (ArgumentType<T>)StringArgumentType.word()).executes(context -> executePos((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "var")))))).then(
/* 396 */         CommandManager.literal("create")
/* 397 */         .then((
/* 398 */           (RequiredArgumentBuilder)CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/* 399 */           .suggests(TestCommand::suggestTestFunctions)
/* 400 */           .executes(context -> executeCreate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "id"), 5, 5, 5)))
/* 401 */           .then((
/* 402 */             (RequiredArgumentBuilder)CommandManager.<T>argument("width", (ArgumentType<T>)IntegerArgumentType.integer())
/*     */ 
/*     */             
/* 405 */             .executes(context -> executeCreate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "id"), IntegerArgumentType.getInteger(context, "width"), IntegerArgumentType.getInteger(context, "width"), IntegerArgumentType.getInteger(context, "width"))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 412 */             .then(
/* 413 */               CommandManager.<T>argument("height", (ArgumentType<T>)IntegerArgumentType.integer())
/* 414 */               .then(
/* 415 */                 CommandManager.<T>argument("depth", (ArgumentType<T>)IntegerArgumentType.integer())
/*     */ 
/*     */                 
/* 418 */                 .executes(context -> executeCreate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "id"), IntegerArgumentType.getInteger(context, "width"), IntegerArgumentType.getInteger(context, "height"), IntegerArgumentType.getInteger(context, "depth"))))))));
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
/* 430 */     if (SharedConstants.isDevelopment)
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
/* 442 */       literalArgumentBuilder = (LiteralArgumentBuilder<ServerCommandSource>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)literalArgumentBuilder.then(CommandManager.literal("export").then(CommandManager.<T>argument("test", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(registryAccess, RegistryKeys.TEST_INSTANCE)).executes(context -> executeExport((ServerCommandSource)context.getSource(), (RegistryEntry<TestInstance>)RegistryEntryReferenceArgumentType.getRegistryEntry(context, "test", RegistryKeys.TEST_INSTANCE)))))).then(CommandManager.literal("exportclosest").executes(context -> export(TestFinder.builder().nearest(context))))).then(CommandManager.literal("exportthese").executes(context -> export(TestFinder.builder().allStructures(context))))).then(CommandManager.literal("exportthat").executes(context -> export(TestFinder.builder().targeted(context))));
/*     */     }
/*     */     
/* 445 */     dispatcher.register(literalArgumentBuilder);
/*     */   }
/*     */   
/*     */   public static CompletableFuture<Suggestions> suggestTestFunctions(CommandContext<ServerCommandSource> context, SuggestionsBuilder builder) {
/* 449 */     Stream<String> stream = ((ServerCommandSource)context.getSource()).getRegistryManager().getOrThrow(RegistryKeys.TEST_FUNCTION).streamEntries().map(RegistryEntry::getIdAsString);
/* 450 */     return CommandSource.suggestMatching(stream, builder);
/*     */   }
/*     */   
/*     */   private static int reset(ServerCommandSource source, GameTestState state) {
/* 454 */     TestInstanceBlockEntity testInstanceBlockEntity = state.getTestInstanceBlockEntity();
/* 455 */     Objects.requireNonNull(source); testInstanceBlockEntity.reset(source::sendMessage);
/* 456 */     return 1;
/*     */   }
/*     */   
/*     */   private static Stream<GameTestState> stream(ServerCommandSource source, TestAttemptConfig config, TestInstanceBlockFinder finder) {
/* 460 */     return finder.findTestPos().map(pos -> find(pos, serverCommandSource, testAttemptConfig)).flatMap(Optional::stream);
/*     */   }
/*     */   
/*     */   private static Stream<GameTestState> stream(ServerCommandSource source, TestAttemptConfig config, TestInstanceFinder finder, int rotationSteps) {
/* 464 */     return finder.findTests()
/* 465 */       .filter(instance -> checkStructure(serverCommandSource, ((TestInstance)instance.value()).getStructure()))
/* 466 */       .map(instance -> new GameTestState(instance, TestInstanceUtil.getRotation(i), serverCommandSource.getWorld(), testAttemptConfig));
/*     */   }
/*     */   
/*     */   private static Optional<GameTestState> find(BlockPos pos, ServerCommandSource source, TestAttemptConfig config) { TestInstanceBlockEntity testInstanceBlockEntity;
/* 470 */     ServerWorld serverWorld = source.getWorld();
/* 471 */     BlockEntity blockEntity = serverWorld.getBlockEntity(pos); if (blockEntity instanceof TestInstanceBlockEntity) { testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */       
/* 484 */       source.sendError((Text)Text.translatable("commands.test.error.test_instance_not_found.position", new Object[] { Integer.valueOf(pos.getX()), Integer.valueOf(pos.getY()), Integer.valueOf(pos.getZ()) }));
/* 485 */       return Optional.empty(); }
/*     */      Objects.requireNonNull(source.getRegistryManager().getOrThrow(RegistryKeys.TEST_INSTANCE)); Optional<RegistryEntry.Reference<TestInstance>> optional = testInstanceBlockEntity.getTestKey().flatMap(source.getRegistryManager().getOrThrow(RegistryKeys.TEST_INSTANCE)::getOptional); if (optional.isEmpty()) {
/*     */       source.sendError((Text)Text.translatable("commands.test.error.non_existant_test", new Object[] { testInstanceBlockEntity.getTestName() })); return Optional.empty();
/*     */     }  RegistryEntry.Reference<TestInstance> reference = optional.get(); GameTestState gameTestState = new GameTestState(reference, testInstanceBlockEntity.getRotation(), serverWorld, config);
/*     */     gameTestState.setTestBlockPos(pos);
/* 490 */     return !checkStructure(source, gameTestState.getStructure()) ? Optional.empty() : Optional.of(gameTestState); } private static int executeCreate(ServerCommandSource source, Identifier id, int x, int y, int z) throws CommandSyntaxException { if (x > 48 || y > 48 || z > 48)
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
/* 502 */       throw TOO_LARGE_EXCEPTION.create(Integer.valueOf(48)); }  ServerWorld serverWorld = source.getWorld(); BlockPos blockPos = getStructurePos(source); TestInstanceBlockEntity testInstanceBlockEntity = TestInstanceUtil.createTestInstanceBlockEntity(id, blockPos, new Vec3i(x, y, z), BlockRotation.NONE, serverWorld); BlockPos blockPos2 = testInstanceBlockEntity.getStructurePos();
/*     */     BlockPos blockPos3 = blockPos2.add(x - 1, 0, z - 1);
/*     */     BlockPos.stream(blockPos2, blockPos3).forEach(pos -> serverWorld.setBlockState(pos, Blocks.BEDROCK.getDefaultState()));
/*     */     source.sendFeedback(() -> Text.translatable("commands.test.create.success", new Object[] { testInstanceBlockEntity.getTestName() }), true);
/*     */     return 1; } private static int executePos(ServerCommandSource source, String variableName) throws CommandSyntaxException { TestInstanceBlockEntity testInstanceBlockEntity;
/* 507 */     BlockHitResult blockHitResult = (BlockHitResult)source.getPlayerOrThrow().raycast(10.0D, 1.0F, false);
/* 508 */     BlockPos blockPos = blockHitResult.getBlockPos();
/* 509 */     ServerWorld serverWorld = source.getWorld();
/* 510 */     Optional<BlockPos> optional = TestInstanceUtil.findContainingTestInstanceBlock(blockPos, 15, serverWorld);
/* 511 */     if (optional.isEmpty()) {
/* 512 */       optional = TestInstanceUtil.findContainingTestInstanceBlock(blockPos, 200, serverWorld);
/*     */     }
/*     */     
/* 515 */     if (optional.isEmpty())
/* 516 */       throw NO_TEST_CONTAINING_POS_EXCEPTION.create(Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ())); 
/* 517 */     BlockEntity blockEntity = serverWorld.getBlockEntity(optional.get()); if (blockEntity instanceof TestInstanceBlockEntity) { testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 534 */       throw TEST_INSTANCE_NOT_FOUND_EXCEPTION.create(); }
/*     */      BlockPos blockPos2 = testInstanceBlockEntity.getStructurePos(); BlockPos blockPos3 = blockPos.subtract((Vec3i)blockPos2); String string = "" + blockPos3.getX() + ", " + blockPos3.getX() + ", " + blockPos3.getY(); String string2 = testInstanceBlockEntity.getTestName().getString();
/*     */     MutableText mutableText = Text.translatable("commands.test.coordinates", new Object[] { Integer.valueOf(blockPos3.getX()), Integer.valueOf(blockPos3.getY()), Integer.valueOf(blockPos3.getZ()) }).setStyle(Style.EMPTY.withBold(Boolean.valueOf(true)).withColor(Formatting.GREEN).withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.translatable("commands.test.coordinates.copy"))).withClickEvent((ClickEvent)new ClickEvent.CopyToClipboard("final BlockPos " + variableName + " = new BlockPos(" + string + ");")));
/*     */     source.sendFeedback(() -> Text.translatable("commands.test.relative_position", new Object[] { string, text }), false);
/*     */     DebugInfoSender.addGameTestMarker(serverWorld, new BlockPos((Vec3i)blockPos), string, -2147418368, 10000);
/* 539 */     return 1; } private static int stop() { TestManager.INSTANCE.clear();
/* 540 */     return 1; }
/*     */ 
/*     */   
/*     */   public static int start(ServerCommandSource source, TestRunContext context) {
/* 544 */     context.addBatchListener(new ReportingBatchListener(source));
/* 545 */     TestSet testSet = new TestSet(context.getStates());
/* 546 */     testSet.addListener(new Listener(source, testSet));
/* 547 */     testSet.addListener(state -> RuntimeTestInstances.add(state.getInstanceEntry()));
/* 548 */     context.start();
/* 549 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeExport(ServerCommandSource source, RegistryEntry<TestInstance> instance) {
/* 553 */     Objects.requireNonNull(source); return !TestInstanceBlockEntity.exportData(source.getWorld(), ((TestInstance)instance.value()).getStructure(), source::sendMessage) ? 0 : 1;
/*     */   }
/*     */   
/*     */   private static boolean checkStructure(ServerCommandSource source, Identifier templateId) {
/* 557 */     if (source.getWorld().getStructureTemplateManager().getTemplate(templateId).isEmpty()) {
/* 558 */       source.sendError((Text)Text.translatable("commands.test.error.structure_not_found", new Object[] { Text.of(templateId) }));
/* 559 */       return false;
/*     */     } 
/* 561 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private static BlockPos getStructurePos(ServerCommandSource source) {
/* 566 */     BlockPos blockPos = BlockPos.ofFloored((Position)source.getPosition());
/* 567 */     int i = source.getWorld().getTopPosition(Heightmap.Type.WORLD_SURFACE, blockPos).getY();
/* 568 */     return new BlockPos(blockPos.getX(), i, blockPos.getZ() + 3);
/*     */   }
/*     */   
/*     */   public static final class Listener extends Record implements TestListener {
/*     */     private final ServerCommandSource source;
/*     */     private final TestSet tests;
/*     */     
/*     */     public void onStarted(GameTestState test) {}
/*     */     
/*     */     public void onPassed(GameTestState test, TestRunContext context) {
/* 578 */       onFinished();
/*     */     }
/*     */ 
/*     */     
/*     */     public void onFailed(GameTestState test, TestRunContext context) {
/* 583 */       onFinished();
/*     */     }
/*     */ 
/*     */     
/*     */     public void onRetry(GameTestState lastState, GameTestState nextState, TestRunContext context) {
/* 588 */       this.tests.add(nextState); }
/*     */     public Listener(ServerCommandSource serverCommandSource, TestSet tests) { this.source = serverCommandSource;
/*     */       this.tests = tests; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/TestCommand$Listener;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/TestCommand$Listener; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/TestCommand$Listener;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 592 */       //   0	7	0	this	Lnet/minecraft/server/command/TestCommand$Listener; } private void onFinished() { if (this.tests.isDone()) {
/* 593 */         this.source.sendFeedback(() -> Text.translatable("commands.test.summary", new Object[] { Integer.valueOf(this.tests.getTestCount()) }).formatted(Formatting.WHITE), true);
/* 594 */         if (this.tests.failed()) {
/* 595 */           this.source.sendError((Text)Text.translatable("commands.test.summary.failed", new Object[] { Integer.valueOf(this.tests.getFailedRequiredTestCount()) }));
/*     */         } else {
/* 597 */           this.source.sendFeedback(() -> Text.translatable("commands.test.summary.all_required_passed").formatted(Formatting.GREEN), true);
/*     */         } 
/*     */         
/* 600 */         if (this.tests.hasFailedOptionalTests())
/* 601 */           this.source.sendMessage((Text)Text.translatable("commands.test.summary.optional_failed", new Object[] { Integer.valueOf(this.tests.getFailedOptionalTestCount()) })); 
/*     */       }  }
/*     */      public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/TestCommand$Listener;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/command/TestCommand$Listener;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public ServerCommandSource source() {
/*     */       return this.source;
/*     */     } public TestSet tests() {
/*     */       return this.tests;
/*     */     } } private static final class ReportingBatchListener extends Record implements BatchListener { public void onStarted(GameTestBatch batch) {
/* 610 */       this.source.sendFeedback(() -> Text.translatable("commands.test.batch.starting", new Object[] { gameTestBatch.environment().getIdAsString(), Integer.valueOf(gameTestBatch.index()) }), true);
/*     */     }
/*     */     
/*     */     private final ServerCommandSource source;
/*     */     
/*     */     public void onFinished(GameTestBatch batch) {}
/*     */     
/*     */     ReportingBatchListener(ServerCommandSource serverCommandSource) {
/*     */       this.source = serverCommandSource;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/TestCommand$ReportingBatchListener;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/TestCommand$ReportingBatchListener;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/TestCommand$ReportingBatchListener;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/TestCommand$ReportingBatchListener;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/TestCommand$ReportingBatchListener;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/command/TestCommand$ReportingBatchListener;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public ServerCommandSource source() {
/*     */       return this.source;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TestCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */