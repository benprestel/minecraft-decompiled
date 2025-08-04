/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import net.minecraft.command.argument.ColumnPosArgumentType;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ColumnPos;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class ForceLoadCommand {
/*     */   private static final int MAX_CHUNKS = 256;
/*     */   private static final Dynamic2CommandExceptionType TOO_BIG_EXCEPTION;
/*     */   private static final Dynamic2CommandExceptionType QUERY_FAILURE_EXCEPTION;
/*     */   
/*  22 */   static { TOO_BIG_EXCEPTION = new Dynamic2CommandExceptionType((maxCount, count) -> Text.stringifiedTranslatable("commands.forceload.toobig", new Object[] { maxCount, count }));
/*     */ 
/*     */     
/*  25 */     QUERY_FAILURE_EXCEPTION = new Dynamic2CommandExceptionType((chunkPos, registryKey) -> Text.stringifiedTranslatable("commands.forceload.query.failure", new Object[] { chunkPos, registryKey })); } private static final SimpleCommandExceptionType ADDED_FAILURE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.forceload.added.failure")), REMOVED_FAILURE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.forceload.removed.failure"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  33 */     dispatcher.register(
/*  34 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("forceload")
/*  35 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  36 */         .then(
/*  37 */           CommandManager.literal("add")
/*  38 */           .then((
/*  39 */             (RequiredArgumentBuilder)CommandManager.<T>argument("from", (ArgumentType<T>)ColumnPosArgumentType.columnPos())
/*     */ 
/*     */             
/*  42 */             .executes(context -> executeChange((ServerCommandSource)context.getSource(), ColumnPosArgumentType.getColumnPos(context, "from"), ColumnPosArgumentType.getColumnPos(context, "from"), true)))
/*     */ 
/*     */             
/*  45 */             .then(
/*  46 */               CommandManager.<T>argument("to", (ArgumentType<T>)ColumnPosArgumentType.columnPos())
/*     */ 
/*     */               
/*  49 */               .executes(context -> executeChange((ServerCommandSource)context.getSource(), ColumnPosArgumentType.getColumnPos(context, "from"), ColumnPosArgumentType.getColumnPos(context, "to"), true))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  55 */         .then((
/*  56 */           (LiteralArgumentBuilder)CommandManager.literal("remove")
/*  57 */           .then((
/*  58 */             (RequiredArgumentBuilder)CommandManager.<T>argument("from", (ArgumentType<T>)ColumnPosArgumentType.columnPos())
/*     */ 
/*     */             
/*  61 */             .executes(context -> executeChange((ServerCommandSource)context.getSource(), ColumnPosArgumentType.getColumnPos(context, "from"), ColumnPosArgumentType.getColumnPos(context, "from"), false)))
/*     */ 
/*     */             
/*  64 */             .then(
/*  65 */               CommandManager.<T>argument("to", (ArgumentType<T>)ColumnPosArgumentType.columnPos())
/*     */ 
/*     */               
/*  68 */               .executes(context -> executeChange((ServerCommandSource)context.getSource(), ColumnPosArgumentType.getColumnPos(context, "from"), ColumnPosArgumentType.getColumnPos(context, "to"), false)))))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  73 */           .then(CommandManager.literal("all").executes(context -> executeRemoveAll((ServerCommandSource)context.getSource())))))
/*     */         
/*  75 */         .then((
/*  76 */           (LiteralArgumentBuilder)CommandManager.literal("query")
/*  77 */           .executes(context -> executeQuery((ServerCommandSource)context.getSource())))
/*  78 */           .then(
/*  79 */             CommandManager.<T>argument("pos", (ArgumentType<T>)ColumnPosArgumentType.columnPos())
/*  80 */             .executes(context -> executeQuery((ServerCommandSource)context.getSource(), ColumnPosArgumentType.getColumnPos(context, "pos"))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeQuery(ServerCommandSource source, ColumnPos pos) throws CommandSyntaxException {
/*  87 */     ChunkPos chunkPos = pos.toChunkPos();
/*  88 */     ServerWorld serverWorld = source.getWorld();
/*  89 */     RegistryKey<World> registryKey = serverWorld.getRegistryKey();
/*  90 */     boolean bl = serverWorld.getForcedChunks().contains(chunkPos.toLong());
/*  91 */     if (bl) {
/*  92 */       source.sendFeedback(() -> Text.translatable("commands.forceload.query.success", new Object[] { Text.of(chunkPos), Text.of(registryKey.getValue()) }), false);
/*  93 */       return 1;
/*     */     } 
/*  95 */     throw QUERY_FAILURE_EXCEPTION.create(chunkPos, registryKey.getValue());
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeQuery(ServerCommandSource source) {
/* 100 */     ServerWorld serverWorld = source.getWorld();
/* 101 */     RegistryKey<World> registryKey = serverWorld.getRegistryKey();
/* 102 */     LongSet longSet = serverWorld.getForcedChunks();
/* 103 */     int i = longSet.size();
/* 104 */     if (i > 0) {
/* 105 */       String string = Joiner.on(", ").join(longSet.stream().sorted().map(ChunkPos::new).map(ChunkPos::toString).iterator());
/* 106 */       if (i == 1) {
/* 107 */         source.sendFeedback(() -> Text.translatable("commands.forceload.list.single", new Object[] { Text.of(registryKey.getValue()), string }), false);
/*     */       } else {
/* 109 */         source.sendFeedback(() -> Text.translatable("commands.forceload.list.multiple", new Object[] { Integer.valueOf(i), Text.of(registryKey.getValue()), string }), false);
/*     */       } 
/*     */     } else {
/* 112 */       source.sendError((Text)Text.translatable("commands.forceload.added.none", new Object[] { Text.of(registryKey.getValue()) }));
/*     */     } 
/*     */     
/* 115 */     return i;
/*     */   }
/*     */   
/*     */   private static int executeRemoveAll(ServerCommandSource source) {
/* 119 */     ServerWorld serverWorld = source.getWorld();
/* 120 */     RegistryKey<World> registryKey = serverWorld.getRegistryKey();
/* 121 */     LongSet longSet = serverWorld.getForcedChunks();
/* 122 */     longSet.forEach(chunkPos -> serverWorld.setChunkForced(ChunkPos.getPackedX(chunkPos), ChunkPos.getPackedZ(chunkPos), false));
/* 123 */     source.sendFeedback(() -> Text.translatable("commands.forceload.removed.all", new Object[] { Text.of(registryKey.getValue()) }), true);
/* 124 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeChange(ServerCommandSource source, ColumnPos from, ColumnPos to, boolean forceLoaded) throws CommandSyntaxException {
/* 128 */     int i = Math.min(from.x(), to.x());
/* 129 */     int j = Math.min(from.z(), to.z());
/* 130 */     int k = Math.max(from.x(), to.x());
/* 131 */     int l = Math.max(from.z(), to.z());
/* 132 */     if (i < -30000000 || j < -30000000 || k >= 30000000 || l >= 30000000)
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
/* 183 */       throw BlockPosArgumentType.OUT_OF_WORLD_EXCEPTION.create(); }  int m = ChunkSectionPos.getSectionCoord(i); int n = ChunkSectionPos.getSectionCoord(j); int o = ChunkSectionPos.getSectionCoord(k); int p = ChunkSectionPos.getSectionCoord(l); long q = ((o - m) + 1L) * ((p - n) + 1L); if (q > 256L) throw TOO_BIG_EXCEPTION.create(Integer.valueOf(256), Long.valueOf(q));  ServerWorld serverWorld = source.getWorld(); RegistryKey<World> registryKey = serverWorld.getRegistryKey(); ChunkPos chunkPos = null; int r = 0; for (int s = m; s <= o; s++) { for (int i1 = n; i1 <= p; i1++) { boolean bl = serverWorld.setChunkForced(s, i1, forceLoaded); if (bl) { r++; if (chunkPos == null) chunkPos = new ChunkPos(s, i1);  }  }  }  ChunkPos chunkPos2 = chunkPos; int t = r; if (t == 0) throw (forceLoaded ? ADDED_FAILURE_EXCEPTION : REMOVED_FAILURE_EXCEPTION).create();  if (t == 1) { source.sendFeedback(() -> Text.translatable("commands.forceload." + (bl ? "added" : "removed") + ".single", new Object[] { Text.of(chunkPos), Text.of(registryKey.getValue()) }), true); } else { ChunkPos chunkPos3 = new ChunkPos(m, n); ChunkPos chunkPos4 = new ChunkPos(o, p); source.sendFeedback(() -> Text.translatable("commands.forceload." + (bl ? "added" : "removed") + ".multiple", new Object[] { Integer.valueOf(i), Text.of(registryKey.getValue()), Text.of(chunkPos), Text.of(chunkPos2) }), true); }  return t;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ForceLoadCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */