/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.BlockPosArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryPredicateArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.biome.source.BiomeSupplier;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ 
/*     */ public class FillBiomeCommand {
/*  36 */   public static final SimpleCommandExceptionType UNLOADED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos.unloaded")); private static final Dynamic2CommandExceptionType TOO_BIG_EXCEPTION; static { TOO_BIG_EXCEPTION = new Dynamic2CommandExceptionType((maximum, specified) -> Text.stringifiedTranslatable("commands.fillbiome.toobig", new Object[] { maximum, specified })); }
/*     */ 
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/*  40 */     dispatcher.register(
/*  41 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("fillbiome")
/*  42 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  43 */         .then(
/*  44 */           CommandManager.<T>argument("from", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  45 */           .then(
/*  46 */             CommandManager.<T>argument("to", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  47 */             .then((
/*  48 */               (RequiredArgumentBuilder)CommandManager.<T>argument("biome", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(commandRegistryAccess, RegistryKeys.BIOME))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  55 */               .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "from"), BlockPosArgumentType.getLoadedBlockPos(context, "to"), RegistryEntryReferenceArgumentType.getRegistryEntry(context, "biome", RegistryKeys.BIOME), ())))
/*     */ 
/*     */               
/*  58 */               .then(CommandManager.literal("replace")
/*     */                 
/*  60 */                 .then(
/*  61 */                   CommandManager.<T>argument("filter", (ArgumentType<T>)RegistryEntryPredicateArgumentType.registryEntryPredicate(commandRegistryAccess, RegistryKeys.BIOME))
/*     */ 
/*     */                   
/*  64 */                   .executes(context -> {
/*     */                       Objects.requireNonNull(RegistryEntryPredicateArgumentType.getRegistryEntryPredicate(context, "filter", RegistryKeys.BIOME));
/*     */                       return execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "from"), BlockPosArgumentType.getLoadedBlockPos(context, "to"), RegistryEntryReferenceArgumentType.getRegistryEntry(context, "biome", RegistryKeys.BIOME), RegistryEntryPredicateArgumentType.getRegistryEntryPredicate(context, "filter", RegistryKeys.BIOME)::test);
/*     */                     })))))));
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
/*     */   private static int convertCoordinate(int coordinate) {
/*  80 */     return BiomeCoords.toBlock(BiomeCoords.fromBlock(coordinate));
/*     */   }
/*     */   
/*     */   private static BlockPos convertPos(BlockPos pos) {
/*  84 */     return new BlockPos(convertCoordinate(pos.getX()), convertCoordinate(pos.getY()), convertCoordinate(pos.getZ()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static BiomeSupplier createBiomeSupplier(MutableInt counter, Chunk chunk, BlockBox box, RegistryEntry<Biome> biome, Predicate<RegistryEntry<Biome>> filter) {
/*  90 */     return (x, y, z, noise) -> {
/*     */         int i = BiomeCoords.toBlock(x);
/*     */         int j = BiomeCoords.toBlock(y);
/*     */         int k = BiomeCoords.toBlock(z);
/*     */         RegistryEntry<Biome> registryEntry2 = chunk.getBiomeForNoiseGen(x, y, z);
/*     */         if (blockBox.contains(i, j, k) && predicate.test(registryEntry2)) {
/*     */           mutableInt.increment();
/*     */           return registryEntry;
/*     */         } 
/*     */         return registryEntry2;
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public static Either<Integer, CommandSyntaxException> fillBiome(ServerWorld world, BlockPos from, BlockPos to, RegistryEntry<Biome> biome) {
/* 105 */     return fillBiome(world, from, to, biome, biomex -> true, feedbackSupplier -> {
/*     */         
/*     */         });
/*     */   }
/*     */   
/*     */   public static Either<Integer, CommandSyntaxException> fillBiome(ServerWorld world, BlockPos from, BlockPos to, RegistryEntry<Biome> biome, Predicate<RegistryEntry<Biome>> filter, Consumer<Supplier<Text>> feedbackConsumer) {
/* 111 */     BlockPos blockPos = convertPos(from);
/* 112 */     BlockPos blockPos2 = convertPos(to);
/* 113 */     BlockBox blockBox = BlockBox.create((Vec3i)blockPos, (Vec3i)blockPos2);
/* 114 */     int i = blockBox.getBlockCountX() * blockBox.getBlockCountY() * blockBox.getBlockCountZ();
/* 115 */     int j = world.getGameRules().getInt(GameRules.COMMAND_MODIFICATION_BLOCK_LIMIT);
/* 116 */     if (i > j) {
/* 117 */       return Either.right(TOO_BIG_EXCEPTION.create(Integer.valueOf(j), Integer.valueOf(i)));
/*     */     }
/* 119 */     List<Chunk> list = new ArrayList<>();
/*     */     
/* 121 */     for (int k = ChunkSectionPos.getSectionCoord(blockBox.getMinZ()); k <= ChunkSectionPos.getSectionCoord(blockBox.getMaxZ()); k++) {
/* 122 */       for (int l = ChunkSectionPos.getSectionCoord(blockBox.getMinX()); l <= ChunkSectionPos.getSectionCoord(blockBox.getMaxX()); l++) {
/* 123 */         Chunk chunk = world.getChunk(l, k, ChunkStatus.FULL, false);
/* 124 */         if (chunk == null) {
/* 125 */           return Either.right(UNLOADED_EXCEPTION.create());
/*     */         }
/*     */         
/* 128 */         list.add(chunk);
/*     */       } 
/*     */     } 
/*     */     
/* 132 */     MutableInt mutableInt = new MutableInt(0);
/*     */     
/* 134 */     for (Chunk chunk : list) {
/* 135 */       chunk.populateBiomes(createBiomeSupplier(mutableInt, chunk, blockBox, biome, filter), world.getChunkManager().getNoiseConfig().getMultiNoiseSampler());
/* 136 */       chunk.markNeedsSaving();
/*     */     } 
/*     */     
/* 139 */     (world.getChunkManager()).chunkLoadingManager.sendChunkBiomePackets(list);
/*     */ 
/*     */     
/* 142 */     feedbackConsumer.accept(() -> Text.translatable("commands.fillbiome.success.count", new Object[] { mutableInt.getValue(), Integer.valueOf(blockBox.getMinX()), Integer.valueOf(blockBox.getMinY()), Integer.valueOf(blockBox.getMinZ()), Integer.valueOf(blockBox.getMaxX()), Integer.valueOf(blockBox.getMaxY()), Integer.valueOf(blockBox.getMaxZ()) }));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 152 */     return Either.left(mutableInt.getValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, BlockPos from, BlockPos to, RegistryEntry.Reference<Biome> biome, Predicate<RegistryEntry<Biome>> filter) throws CommandSyntaxException {
/* 160 */     Either<Integer, CommandSyntaxException> either = fillBiome(source.getWorld(), from, to, (RegistryEntry<Biome>)biome, filter, feedbackSupplier -> serverCommandSource.sendFeedback(feedbackSupplier, true));
/*     */     
/* 162 */     Optional<CommandSyntaxException> optional = either.right();
/* 163 */     if (optional.isPresent()) {
/* 164 */       throw (CommandSyntaxException)optional.get();
/*     */     }
/* 166 */     return ((Integer)either.left().get()).intValue();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\FillBiomeCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */