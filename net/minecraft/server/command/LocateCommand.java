/*     */ package net.minecraft.server.command;
/*     */ import com.google.common.base.Stopwatch;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.time.Duration;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.RegistryEntryPredicateArgumentType;
/*     */ import net.minecraft.command.argument.RegistryPredicateArgumentType;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.ClickEvent;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.poi.PointOfInterestType;
/*     */ 
/*     */ public class LocateCommand {
/*  36 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final DynamicCommandExceptionType STRUCTURE_NOT_FOUND_EXCEPTION; private static final DynamicCommandExceptionType STRUCTURE_INVALID_EXCEPTION; private static final DynamicCommandExceptionType BIOME_NOT_FOUND_EXCEPTION; private static final DynamicCommandExceptionType POI_NOT_FOUND_EXCEPTION; static { STRUCTURE_NOT_FOUND_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("commands.locate.structure.not_found", new Object[] { id }));
/*     */ 
/*     */     
/*  39 */     STRUCTURE_INVALID_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("commands.locate.structure.invalid", new Object[] { id }));
/*     */ 
/*     */     
/*  42 */     BIOME_NOT_FOUND_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("commands.locate.biome.not_found", new Object[] { id }));
/*     */ 
/*     */     
/*  45 */     POI_NOT_FOUND_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("commands.locate.poi.not_found", new Object[] { id })); }
/*     */   
/*     */   private static final int LOCATE_STRUCTURE_RADIUS = 100;
/*     */   private static final int LOCATE_BIOME_RADIUS = 6400;
/*     */   private static final int LOCATE_BIOME_HORIZONTAL_BLOCK_CHECK_INTERVAL = 32;
/*     */   private static final int LOCATE_BIOME_VERTICAL_BLOCK_CHECK_INTERVAL = 64;
/*     */   private static final int LOCATE_POI_RADIUS = 256;
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  54 */     dispatcher.register(
/*  55 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("locate")
/*  56 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  57 */         .then(
/*  58 */           CommandManager.literal("structure")
/*  59 */           .then(
/*  60 */             CommandManager.<T>argument("structure", (ArgumentType<T>)RegistryPredicateArgumentType.registryPredicate(RegistryKeys.STRUCTURE))
/*     */ 
/*     */             
/*  63 */             .executes(context -> executeLocateStructure((ServerCommandSource)context.getSource(), RegistryPredicateArgumentType.getPredicate(context, "structure", RegistryKeys.STRUCTURE, STRUCTURE_INVALID_EXCEPTION))))))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  68 */         .then(
/*  69 */           CommandManager.literal("biome")
/*  70 */           .then(
/*  71 */             CommandManager.<T>argument("biome", (ArgumentType<T>)RegistryEntryPredicateArgumentType.registryEntryPredicate(registryAccess, RegistryKeys.BIOME))
/*     */             
/*  73 */             .executes(context -> executeLocateBiome((ServerCommandSource)context.getSource(), RegistryEntryPredicateArgumentType.getRegistryEntryPredicate(context, "biome", RegistryKeys.BIOME))))))
/*     */ 
/*     */ 
/*     */         
/*  77 */         .then(
/*  78 */           CommandManager.literal("poi")
/*  79 */           .then(
/*  80 */             CommandManager.<T>argument("poi", (ArgumentType<T>)RegistryEntryPredicateArgumentType.registryEntryPredicate(registryAccess, RegistryKeys.POINT_OF_INTEREST_TYPE))
/*     */ 
/*     */             
/*  83 */             .executes(context -> executeLocatePoi((ServerCommandSource)context.getSource(), RegistryEntryPredicateArgumentType.getRegistryEntryPredicate(context, "poi", RegistryKeys.POINT_OF_INTEREST_TYPE))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<? extends RegistryEntryList.ListBacked<Structure>> getStructureListForPredicate(RegistryPredicateArgumentType.RegistryPredicate<Structure> predicate, Registry<Structure> structureRegistry) {
/*  94 */     Objects.requireNonNull(structureRegistry); return (Optional<? extends RegistryEntryList.ListBacked<Structure>>)predicate.getKey().map(key -> registry.getOptional(key).map(()), structureRegistry::getOptional);
/*     */   }
/*     */   
/*     */   private static int executeLocateStructure(ServerCommandSource source, RegistryPredicateArgumentType.RegistryPredicate<Structure> predicate) throws CommandSyntaxException {
/*  98 */     Registry<Structure> registry = source.getWorld().getRegistryManager().getOrThrow(RegistryKeys.STRUCTURE);
/*     */     
/* 100 */     RegistryEntryList<Structure> registryEntryList = (RegistryEntryList<Structure>)getStructureListForPredicate(predicate, registry).<Throwable>orElseThrow(() -> STRUCTURE_INVALID_EXCEPTION.create(registryPredicate.asString()));
/* 101 */     BlockPos blockPos = BlockPos.ofFloored((Position)source.getPosition());
/* 102 */     ServerWorld serverWorld = source.getWorld();
/* 103 */     Stopwatch stopwatch = Stopwatch.createStarted(Util.TICKER);
/* 104 */     Pair<BlockPos, RegistryEntry<Structure>> pair = serverWorld.getChunkManager().getChunkGenerator().locateStructure(serverWorld, registryEntryList, blockPos, 100, false);
/*     */ 
/*     */     
/* 107 */     stopwatch.stop();
/* 108 */     if (pair == null) {
/* 109 */       throw STRUCTURE_NOT_FOUND_EXCEPTION.create(predicate.asString());
/*     */     }
/* 111 */     return sendCoordinates(source, predicate, blockPos, pair, "commands.locate.structure.success", false, stopwatch.elapsed());
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeLocateBiome(ServerCommandSource source, RegistryEntryPredicateArgumentType.EntryPredicate<Biome> predicate) throws CommandSyntaxException {
/* 116 */     BlockPos blockPos = BlockPos.ofFloored((Position)source.getPosition());
/* 117 */     Stopwatch stopwatch = Stopwatch.createStarted(Util.TICKER);
/* 118 */     Pair<BlockPos, RegistryEntry<Biome>> pair = source.getWorld().locateBiome((Predicate)predicate, blockPos, 6400, 32, 64);
/* 119 */     stopwatch.stop();
/* 120 */     if (pair == null) {
/* 121 */       throw BIOME_NOT_FOUND_EXCEPTION.create(predicate.asString());
/*     */     }
/* 123 */     return sendCoordinates(source, predicate, blockPos, pair, "commands.locate.biome.success", true, stopwatch.elapsed());
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeLocatePoi(ServerCommandSource source, RegistryEntryPredicateArgumentType.EntryPredicate<PointOfInterestType> predicate) throws CommandSyntaxException {
/* 128 */     BlockPos blockPos = BlockPos.ofFloored((Position)source.getPosition());
/* 129 */     ServerWorld serverWorld = source.getWorld();
/* 130 */     Stopwatch stopwatch = Stopwatch.createStarted(Util.TICKER);
/* 131 */     Optional<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> optional = serverWorld.getPointOfInterestStorage().getNearestTypeAndPosition((Predicate)predicate, blockPos, 256, PointOfInterestStorage.OccupationStatus.ANY);
/*     */     
/* 133 */     stopwatch.stop();
/* 134 */     if (optional.isEmpty()) {
/* 135 */       throw POI_NOT_FOUND_EXCEPTION.create(predicate.asString());
/*     */     }
/* 137 */     return sendCoordinates(source, predicate, blockPos, ((Pair)optional.get()).swap(), "commands.locate.poi.success", false, stopwatch.elapsed());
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
/*     */   public static int sendCoordinates(ServerCommandSource source, RegistryEntryPredicateArgumentType.EntryPredicate<?> predicate, BlockPos currentPos, Pair<BlockPos, ? extends RegistryEntry<?>> result, String successMessage, boolean includeY, Duration timeTaken) {
/* 150 */     String string = (String)predicate.getEntry().map(entry -> entryPredicate.asString(), tag -> entryPredicate.asString() + " (" + entryPredicate.asString() + ")");
/* 151 */     return sendCoordinates(source, currentPos, result, successMessage, includeY, string, timeTaken);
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
/*     */   public static int sendCoordinates(ServerCommandSource source, RegistryPredicateArgumentType.RegistryPredicate<?> structure, BlockPos currentPos, Pair<BlockPos, ? extends RegistryEntry<?>> result, String successMessage, boolean includeY, Duration timeTaken) {
/* 163 */     String string = (String)structure.getKey().map(key -> key.getValue().toString(), key -> "#" + String.valueOf(key.id()) + " (" + ((RegistryEntry)pair.getSecond()).getIdAsString() + ")");
/* 164 */     return sendCoordinates(source, currentPos, result, successMessage, includeY, string, timeTaken);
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
/*     */   private static int sendCoordinates(ServerCommandSource source, BlockPos currentPos, Pair<BlockPos, ? extends RegistryEntry<?>> result, String successMessage, boolean includeY, String entryString, Duration timeTaken) {
/* 176 */     BlockPos blockPos = (BlockPos)result.getFirst();
/*     */ 
/*     */     
/* 179 */     int i = includeY ? MathHelper.floor(MathHelper.sqrt((float)currentPos.getSquaredDistance((Vec3i)blockPos))) : MathHelper.floor(getDistance(currentPos.getX(), currentPos.getZ(), blockPos.getX(), blockPos.getZ()));
/* 180 */     String string = includeY ? String.valueOf(blockPos.getY()) : "~";
/*     */ 
/*     */     
/* 183 */     MutableText mutableText = Texts.bracketed((Text)Text.translatable("chat.coordinates", new Object[] { Integer.valueOf(blockPos.getX()), string, Integer.valueOf(blockPos.getZ()) })).styled(style -> style.withColor(Formatting.GREEN).withClickEvent((ClickEvent)new ClickEvent.SuggestCommand("/tp @s " + blockPos.getX() + " " + string + " " + blockPos.getZ())).withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.translatable("chat.coordinates.tooltip"))));
/*     */ 
/*     */ 
/*     */     
/* 187 */     source.sendFeedback(() -> Text.translatable(string, new Object[] { string2, text, Integer.valueOf(i) }), false);
/* 188 */     LOGGER.info("Locating element " + entryString + " took " + timeTaken.toMillis() + " ms");
/* 189 */     return i;
/*     */   }
/*     */   
/*     */   private static float getDistance(int x1, int y1, int x2, int y2) {
/* 193 */     int i = x2 - x1;
/* 194 */     int j = y2 - y1;
/* 195 */     return MathHelper.sqrt((i * i + j * j));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\LocateCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */