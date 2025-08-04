/*     */ package net.minecraft.server.command;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.BlockPosArgumentType;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.ItemSlotArgumentType;
/*     */ import net.minecraft.command.argument.ItemStackArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public class LootCommand {
/*     */   private static final DynamicCommandExceptionType NO_HELD_ITEMS_EXCEPTION;
/*     */   
/*     */   static {
/*  44 */     NO_HELD_ITEMS_EXCEPTION = new DynamicCommandExceptionType(entityName -> Text.stringifiedTranslatable("commands.drop.no_held_items", new Object[] { entityName }));
/*     */ 
/*     */     
/*  47 */     NO_LOOT_TABLE_ENTITY_EXCEPTION = new DynamicCommandExceptionType(entityName -> Text.stringifiedTranslatable("commands.drop.no_loot_table.entity", new Object[] { entityName }));
/*     */ 
/*     */     
/*  50 */     NO_LOOT_TABLE_BLOCK_EXCEPTION = new DynamicCommandExceptionType(blockName -> Text.stringifiedTranslatable("commands.drop.no_loot_table.block", new Object[] { blockName }));
/*     */   }
/*     */   private static final DynamicCommandExceptionType NO_LOOT_TABLE_ENTITY_EXCEPTION; private static final DynamicCommandExceptionType NO_LOOT_TABLE_BLOCK_EXCEPTION;
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/*  54 */     dispatcher.register(
/*  55 */         addTargetArguments(
/*  56 */           (LiteralArgumentBuilder)CommandManager.literal("loot").requires((Predicate)CommandManager.requirePermissionLevel(2)), (builder, constructor) -> builder.then(CommandManager.literal("fish").then(CommandManager.<T>argument("loot_table", (ArgumentType<T>)RegistryEntryArgumentType.lootTable(commandRegistryAccess)).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos()).executes(())).then(CommandManager.<T>argument("tool", (ArgumentType<T>)ItemStackArgumentType.itemStack(commandRegistryAccess)).executes(()))).then(CommandManager.literal("mainhand").executes(()))).then(CommandManager.literal("offhand").executes(()))))).then(CommandManager.literal("loot").then(CommandManager.<T>argument("loot_table", (ArgumentType<T>)RegistryEntryArgumentType.lootTable(commandRegistryAccess)).executes(()))).then(CommandManager.literal("kill").then(CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.entity()).executes(()))).then(CommandManager.literal("mine").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos()).executes(())).then(CommandManager.<T>argument("tool", (ArgumentType<T>)ItemStackArgumentType.itemStack(commandRegistryAccess)).executes(()))).then(CommandManager.literal("mainhand").executes(()))).then(CommandManager.literal("offhand").executes(()))))));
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
/*     */   private static <T extends ArgumentBuilder<ServerCommandSource, T>> T addTargetArguments(T rootArgument, SourceConstructor sourceConstructor) {
/* 164 */     return (T)rootArgument.then((
/* 165 */         (LiteralArgumentBuilder)CommandManager.literal("replace")
/* 166 */         .then(CommandManager.literal("entity")
/*     */           
/* 168 */           .then(
/* 169 */             CommandManager.<T>argument("entities", (ArgumentType<T>)EntityArgumentType.entities())
/* 170 */             .then(sourceConstructor
/*     */               
/* 172 */               .construct((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("slot", (ArgumentType<?>)ItemSlotArgumentType.itemSlot()), (context, stacks, messageSender) -> executeReplace(EntityArgumentType.getEntities(context, "entities"), ItemSlotArgumentType.getItemSlot(context, "slot"), stacks.size(), stacks, messageSender))
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 177 */               .then(sourceConstructor
/*     */                 
/* 179 */                 .construct((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("count", (ArgumentType<?>)IntegerArgumentType.integer(0)), (context, stacks, messageSender) -> executeReplace(EntityArgumentType.getEntities(context, "entities"), ItemSlotArgumentType.getItemSlot(context, "slot"), IntegerArgumentType.getInteger(context, "count"), stacks, messageSender)))))))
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
/* 192 */         .then(CommandManager.literal("block")
/*     */           
/* 194 */           .then(
/* 195 */             CommandManager.<T>argument("targetPos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/* 196 */             .then(sourceConstructor
/*     */               
/* 198 */               .construct((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("slot", (ArgumentType<?>)ItemSlotArgumentType.itemSlot()), (context, stacks, messageSender) -> executeBlock((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "targetPos"), ItemSlotArgumentType.getItemSlot(context, "slot"), stacks.size(), stacks, messageSender))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 208 */               .then(sourceConstructor
/*     */                 
/* 210 */                 .construct((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("count", (ArgumentType<?>)IntegerArgumentType.integer(0)), (context, stacks, messageSender) -> executeBlock((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "targetPos"), IntegerArgumentType.getInteger(context, "slot"), IntegerArgumentType.getInteger(context, "count"), stacks, messageSender)))))))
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
/* 225 */       .then(
/* 226 */         CommandManager.literal("insert")
/* 227 */         .then(sourceConstructor
/*     */           
/* 229 */           .construct((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("targetPos", (ArgumentType<?>)BlockPosArgumentType.blockPos()), (context, stacks, messageSender) -> executeInsert((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "targetPos"), stacks, messageSender))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 236 */       .then(
/* 237 */         CommandManager.literal("give")
/* 238 */         .then(sourceConstructor
/*     */           
/* 240 */           .construct((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("players", (ArgumentType<?>)EntityArgumentType.players()), (context, stacks, messageSender) -> executeGive(EntityArgumentType.getPlayers(context, "players"), stacks, messageSender))))
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 245 */       .then(
/* 246 */         CommandManager.literal("spawn")
/* 247 */         .then(sourceConstructor
/*     */           
/* 249 */           .construct((ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("targetPos", (ArgumentType<?>)Vec3ArgumentType.vec3()), (context, stacks, messageSender) -> executeSpawn((ServerCommandSource)context.getSource(), Vec3ArgumentType.getVec3(context, "targetPos"), stacks, messageSender))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Inventory getBlockInventory(ServerCommandSource source, BlockPos pos) throws CommandSyntaxException {
/* 257 */     BlockEntity blockEntity = source.getWorld().getBlockEntity(pos);
/* 258 */     if (!(blockEntity instanceof Inventory)) {
/* 259 */       throw ItemCommand.NOT_A_CONTAINER_TARGET_EXCEPTION.create(Integer.valueOf(pos.getX()), Integer.valueOf(pos.getY()), Integer.valueOf(pos.getZ()));
/*     */     }
/* 261 */     return (Inventory)blockEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeInsert(ServerCommandSource source, BlockPos targetPos, List<ItemStack> stacks, FeedbackMessage messageSender) throws CommandSyntaxException {
/* 266 */     Inventory inventory = getBlockInventory(source, targetPos);
/* 267 */     List<ItemStack> list = Lists.newArrayListWithCapacity(stacks.size());
/*     */     
/* 269 */     for (ItemStack itemStack : stacks) {
/* 270 */       if (insert(inventory, itemStack.copy())) {
/* 271 */         inventory.markDirty();
/* 272 */         list.add(itemStack);
/*     */       } 
/*     */     } 
/*     */     
/* 276 */     messageSender.accept(list);
/* 277 */     return list.size();
/*     */   }
/*     */   
/*     */   private static boolean insert(Inventory inventory, ItemStack stack) {
/* 281 */     boolean bl = false;
/*     */     
/* 283 */     for (int i = 0; i < inventory.size() && !stack.isEmpty(); i++) {
/* 284 */       ItemStack itemStack = inventory.getStack(i);
/* 285 */       if (inventory.isValid(i, stack)) {
/* 286 */         if (itemStack.isEmpty()) {
/* 287 */           inventory.setStack(i, stack);
/* 288 */           bl = true;
/*     */           
/*     */           break;
/*     */         } 
/* 292 */         if (itemsMatch(itemStack, stack)) {
/* 293 */           int j = stack.getMaxCount() - itemStack.getCount();
/* 294 */           int k = Math.min(stack.getCount(), j);
/* 295 */           stack.decrement(k);
/* 296 */           itemStack.increment(k);
/* 297 */           bl = true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 302 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeBlock(ServerCommandSource source, BlockPos targetPos, int slot, int stackCount, List<ItemStack> stacks, FeedbackMessage messageSender) throws CommandSyntaxException
/*     */   {
/* 308 */     Inventory inventory = getBlockInventory(source, targetPos);
/* 309 */     int i = inventory.size();
/* 310 */     if (slot < 0 || slot >= i)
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
/* 325 */       throw ItemCommand.NO_SUCH_SLOT_TARGET_EXCEPTION.create(Integer.valueOf(slot)); }  List<ItemStack> list = Lists.newArrayListWithCapacity(stacks.size()); for (int j = 0; j < stackCount; j++) {
/*     */       int k = slot + j; ItemStack itemStack = (j < stacks.size()) ? stacks.get(j) : ItemStack.EMPTY; if (inventory.isValid(k, itemStack)) {
/*     */         inventory.setStack(k, itemStack); list.add(itemStack);
/*     */       } 
/*     */     }  messageSender.accept(list);
/* 330 */     return list.size(); } private static boolean itemsMatch(ItemStack first, ItemStack second) { return (first.getCount() <= first.getMaxCount() && ItemStack.areItemsAndComponentsEqual(first, second)); }
/*     */ 
/*     */   
/*     */   private static int executeGive(Collection<ServerPlayerEntity> players, List<ItemStack> stacks, FeedbackMessage messageSender) throws CommandSyntaxException {
/* 334 */     List<ItemStack> list = Lists.newArrayListWithCapacity(stacks.size());
/*     */     
/* 336 */     for (ItemStack itemStack : stacks) {
/* 337 */       for (ServerPlayerEntity serverPlayerEntity : players) {
/* 338 */         if (serverPlayerEntity.getInventory().insertStack(itemStack.copy())) {
/* 339 */           list.add(itemStack);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 344 */     messageSender.accept(list);
/* 345 */     return list.size();
/*     */   }
/*     */   
/*     */   private static void replace(Entity entity, List<ItemStack> stacks, int slot, int stackCount, List<ItemStack> addedStacks) {
/* 349 */     for (int i = 0; i < stackCount; i++) {
/* 350 */       ItemStack itemStack = (i < stacks.size()) ? stacks.get(i) : ItemStack.EMPTY;
/* 351 */       StackReference stackReference = entity.getStackReference(slot + i);
/* 352 */       if (stackReference != StackReference.EMPTY && stackReference.set(itemStack.copy())) {
/* 353 */         addedStacks.add(itemStack);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeReplace(Collection<? extends Entity> targets, int slot, int stackCount, List<ItemStack> stacks, FeedbackMessage messageSender) throws CommandSyntaxException {
/* 361 */     List<ItemStack> list = Lists.newArrayListWithCapacity(stacks.size());
/*     */     
/* 363 */     for (Entity entity : targets) {
/* 364 */       if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 365 */         replace(entity, stacks, slot, stackCount, list);
/* 366 */         serverPlayerEntity.currentScreenHandler.sendContentUpdates(); continue; }
/*     */       
/* 368 */       replace(entity, stacks, slot, stackCount, list);
/*     */     } 
/*     */ 
/*     */     
/* 372 */     messageSender.accept(list);
/* 373 */     return list.size();
/*     */   }
/*     */   
/*     */   private static int executeSpawn(ServerCommandSource source, Vec3d pos, List<ItemStack> stacks, FeedbackMessage messageSender) throws CommandSyntaxException {
/* 377 */     ServerWorld serverWorld = source.getWorld();
/* 378 */     stacks.forEach(stack -> {
/*     */           ItemEntity itemEntity = new ItemEntity((World)serverWorld, vec3d.x, vec3d.y, vec3d.z, stack.copy());
/*     */           itemEntity.setToDefaultPickupDelay();
/*     */           serverWorld.spawnEntity((Entity)itemEntity);
/*     */         });
/* 383 */     messageSender.accept(stacks);
/* 384 */     return stacks.size();
/*     */   }
/*     */   
/*     */   private static void sendDroppedFeedback(ServerCommandSource source, List<ItemStack> stacks) {
/* 388 */     if (stacks.size() == 1) {
/* 389 */       ItemStack itemStack = stacks.get(0);
/* 390 */       source.sendFeedback(() -> Text.translatable("commands.drop.success.single", new Object[] { Integer.valueOf(itemStack.getCount()), itemStack.toHoverableText() }), false);
/*     */     } else {
/* 392 */       source.sendFeedback(() -> Text.translatable("commands.drop.success.multiple", new Object[] { Integer.valueOf(list.size()) }), false);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendDroppedFeedback(ServerCommandSource source, List<ItemStack> stacks, RegistryKey<LootTable> lootTable) {
/* 397 */     if (stacks.size() == 1) {
/* 398 */       ItemStack itemStack = stacks.get(0);
/*     */       
/* 400 */       source.sendFeedback(() -> Text.translatable("commands.drop.success.single_with_table", new Object[] { Integer.valueOf(itemStack.getCount()), itemStack.toHoverableText(), Text.of(registryKey.getValue()) }), false);
/*     */     } else {
/*     */       
/* 403 */       source.sendFeedback(() -> Text.translatable("commands.drop.success.multiple_with_table", new Object[] { Integer.valueOf(list.size()), Text.of(registryKey.getValue()) }), false);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static ItemStack getHeldItem(ServerCommandSource source, EquipmentSlot slot) throws CommandSyntaxException {
/* 408 */     Entity entity = source.getEntityOrThrow();
/* 409 */     if (entity instanceof LivingEntity) {
/* 410 */       return ((LivingEntity)entity).getEquippedStack(slot);
/*     */     }
/* 412 */     throw NO_HELD_ITEMS_EXCEPTION.create(entity.getDisplayName());
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeMine(CommandContext<ServerCommandSource> context, BlockPos pos, ItemStack stack, Target constructor) throws CommandSyntaxException {
/* 417 */     ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/* 418 */     ServerWorld serverWorld = serverCommandSource.getWorld();
/* 419 */     BlockState blockState = serverWorld.getBlockState(pos);
/* 420 */     BlockEntity blockEntity = serverWorld.getBlockEntity(pos);
/* 421 */     Optional<RegistryKey<LootTable>> optional = blockState.getBlock().getLootTableKey();
/* 422 */     if (optional.isEmpty()) {
/* 423 */       throw NO_LOOT_TABLE_BLOCK_EXCEPTION.create(blockState.getBlock().getName());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 430 */     LootWorldContext.Builder builder = (new LootWorldContext.Builder(serverWorld)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).add(LootContextParameters.BLOCK_STATE, blockState).addOptional(LootContextParameters.BLOCK_ENTITY, blockEntity).addOptional(LootContextParameters.THIS_ENTITY, serverCommandSource.getEntity()).add(LootContextParameters.TOOL, stack);
/* 431 */     List<ItemStack> list = blockState.getDroppedStacks(builder);
/* 432 */     return constructor.accept(context, list, stacks -> sendDroppedFeedback(serverCommandSource, stacks, optional.get()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeKill(CommandContext<ServerCommandSource> context, Entity entity, Target constructor) throws CommandSyntaxException {
/* 437 */     Optional<RegistryKey<LootTable>> optional = entity.getLootTableKey();
/* 438 */     if (optional.isEmpty()) {
/* 439 */       throw NO_LOOT_TABLE_ENTITY_EXCEPTION.create(entity.getDisplayName());
/*     */     }
/* 441 */     ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/* 442 */     LootWorldContext.Builder builder = new LootWorldContext.Builder(serverCommandSource.getWorld());
/* 443 */     Entity entity2 = serverCommandSource.getEntity();
/* 444 */     if (entity2 instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity2;
/* 445 */       builder.add(LootContextParameters.LAST_DAMAGE_PLAYER, playerEntity); }
/*     */ 
/*     */     
/* 448 */     builder.add(LootContextParameters.DAMAGE_SOURCE, entity.getDamageSources().magic());
/* 449 */     builder.addOptional(LootContextParameters.DIRECT_ATTACKING_ENTITY, entity2);
/* 450 */     builder.addOptional(LootContextParameters.ATTACKING_ENTITY, entity2);
/* 451 */     builder.add(LootContextParameters.THIS_ENTITY, entity);
/* 452 */     builder.add(LootContextParameters.ORIGIN, serverCommandSource.getPosition());
/* 453 */     LootWorldContext lootWorldContext = builder.build(LootContextTypes.ENTITY);
/* 454 */     LootTable lootTable = serverCommandSource.getServer().getReloadableRegistries().getLootTable(optional.get());
/* 455 */     ObjectArrayList objectArrayList = lootTable.generateLoot(lootWorldContext);
/* 456 */     return constructor.accept(context, (List<ItemStack>)objectArrayList, stacks -> sendDroppedFeedback(serverCommandSource, stacks, optional.get()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeLoot(CommandContext<ServerCommandSource> context, RegistryEntry<LootTable> lootTable, Target constructor) throws CommandSyntaxException {
/* 461 */     ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*     */ 
/*     */ 
/*     */     
/* 465 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(serverCommandSource.getWorld())).addOptional(LootContextParameters.THIS_ENTITY, serverCommandSource.getEntity()).add(LootContextParameters.ORIGIN, serverCommandSource.getPosition()).build(LootContextTypes.CHEST);
/* 466 */     return getFeedbackMessageSingle(context, lootTable, lootWorldContext, constructor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeFish(CommandContext<ServerCommandSource> context, RegistryEntry<LootTable> lootTable, BlockPos pos, ItemStack stack, Target constructor) throws CommandSyntaxException {
/* 472 */     ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 477 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(serverCommandSource.getWorld())).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).add(LootContextParameters.TOOL, stack).addOptional(LootContextParameters.THIS_ENTITY, serverCommandSource.getEntity()).build(LootContextTypes.FISHING);
/* 478 */     return getFeedbackMessageSingle(context, lootTable, lootWorldContext, constructor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getFeedbackMessageSingle(CommandContext<ServerCommandSource> context, RegistryEntry<LootTable> lootTable, LootWorldContext lootContextParameters, Target constructor) throws CommandSyntaxException {
/* 484 */     ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/* 485 */     ObjectArrayList objectArrayList = ((LootTable)lootTable.value()).generateLoot(lootContextParameters);
/* 486 */     return constructor.accept(context, (List<ItemStack>)objectArrayList, stacks -> sendDroppedFeedback(serverCommandSource, stacks));
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface SourceConstructor {
/*     */     ArgumentBuilder<ServerCommandSource, ?> construct(ArgumentBuilder<ServerCommandSource, ?> param1ArgumentBuilder, LootCommand.Target param1Target);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Target {
/*     */     int accept(CommandContext<ServerCommandSource> param1CommandContext, List<ItemStack> param1List, LootCommand.FeedbackMessage param1FeedbackMessage) throws CommandSyntaxException;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface FeedbackMessage {
/*     */     void accept(List<ItemStack> param1List) throws CommandSyntaxException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\LootCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */