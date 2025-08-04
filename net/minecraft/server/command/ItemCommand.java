/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.BlockPosArgumentType;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.ItemSlotArgumentType;
/*     */ import net.minecraft.command.argument.ItemStackArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ 
/*     */ public class ItemCommand {
/*     */   static final Dynamic3CommandExceptionType NOT_A_CONTAINER_TARGET_EXCEPTION;
/*     */   static final Dynamic3CommandExceptionType NOT_A_CONTAINER_SOURCE_EXCEPTION;
/*     */   static final DynamicCommandExceptionType NO_SUCH_SLOT_TARGET_EXCEPTION;
/*     */   
/*     */   static {
/*  40 */     NOT_A_CONTAINER_TARGET_EXCEPTION = new Dynamic3CommandExceptionType((x, y, z) -> Text.stringifiedTranslatable("commands.item.target.not_a_container", new Object[] { x, y, z }));
/*     */ 
/*     */     
/*  43 */     NOT_A_CONTAINER_SOURCE_EXCEPTION = new Dynamic3CommandExceptionType((x, y, z) -> Text.stringifiedTranslatable("commands.item.source.not_a_container", new Object[] { x, y, z }));
/*     */ 
/*     */     
/*  46 */     NO_SUCH_SLOT_TARGET_EXCEPTION = new DynamicCommandExceptionType(slot -> Text.stringifiedTranslatable("commands.item.target.no_such_slot", new Object[] { slot }));
/*     */ 
/*     */     
/*  49 */     NO_SUCH_SLOT_SOURCE_EXCEPTION = new DynamicCommandExceptionType(slot -> Text.stringifiedTranslatable("commands.item.source.no_such_slot", new Object[] { slot }));
/*     */ 
/*     */     
/*  52 */     NO_CHANGES_EXCEPTION = new DynamicCommandExceptionType(slot -> Text.stringifiedTranslatable("commands.item.target.no_changes", new Object[] { slot }));
/*     */ 
/*     */     
/*  55 */     KNOWN_ITEM_EXCEPTION = new Dynamic2CommandExceptionType((itemName, slot) -> Text.stringifiedTranslatable("commands.item.target.no_changed.known_item", new Object[] { itemName, slot }));
/*     */   }
/*     */   private static final DynamicCommandExceptionType NO_SUCH_SLOT_SOURCE_EXCEPTION; private static final DynamicCommandExceptionType NO_CHANGES_EXCEPTION; private static final Dynamic2CommandExceptionType KNOWN_ITEM_EXCEPTION;
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/*  59 */     dispatcher.register(
/*  60 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("item")
/*  61 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  62 */         .then((
/*  63 */           (LiteralArgumentBuilder)CommandManager.literal("replace")
/*  64 */           .then(
/*  65 */             CommandManager.literal("block")
/*  66 */             .then(
/*  67 */               CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  68 */               .then((
/*  69 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("slot", (ArgumentType<T>)ItemSlotArgumentType.itemSlot())
/*  70 */                 .then(
/*  71 */                   CommandManager.literal("with")
/*  72 */                   .then((
/*  73 */                     (RequiredArgumentBuilder)CommandManager.<T>argument("item", (ArgumentType<T>)ItemStackArgumentType.itemStack(commandRegistryAccess))
/*     */ 
/*     */                     
/*  76 */                     .executes(context -> executeBlockReplace((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), ItemSlotArgumentType.getItemSlot(context, "slot"), ItemStackArgumentType.getItemStackArgument(context, "item").createStack(1, false))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/*  82 */                     .then(
/*  83 */                       CommandManager.<T>argument("count", (ArgumentType<T>)IntegerArgumentType.integer(1, 99))
/*     */ 
/*     */                       
/*  86 */                       .executes(context -> executeBlockReplace((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), ItemSlotArgumentType.getItemSlot(context, "slot"), ItemStackArgumentType.getItemStackArgument(context, "item").createStack(IntegerArgumentType.getInteger(context, "count"), true)))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  95 */                 .then((
/*  96 */                   (LiteralArgumentBuilder)CommandManager.literal("from")
/*  97 */                   .then(
/*  98 */                     CommandManager.literal("block")
/*  99 */                     .then(
/* 100 */                       CommandManager.<T>argument("source", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/* 101 */                       .then((
/* 102 */                         (RequiredArgumentBuilder)CommandManager.<T>argument("sourceSlot", (ArgumentType<T>)ItemSlotArgumentType.itemSlot())
/*     */ 
/*     */                         
/* 105 */                         .executes(context -> executeBlockCopyBlock((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "source"), ItemSlotArgumentType.getItemSlot(context, "sourceSlot"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), ItemSlotArgumentType.getItemSlot(context, "slot"))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/* 112 */                         .then(
/* 113 */                           CommandManager.<T>argument("modifier", (ArgumentType<T>)RegistryEntryArgumentType.lootFunction(commandRegistryAccess))
/*     */ 
/*     */                           
/* 116 */                           .executes(context -> executeBlockCopyBlock((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "source"), ItemSlotArgumentType.getItemSlot(context, "sourceSlot"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), ItemSlotArgumentType.getItemSlot(context, "slot"), RegistryEntryArgumentType.getLootFunction(context, "modifier"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 128 */                   .then(
/* 129 */                     CommandManager.literal("entity")
/* 130 */                     .then(
/* 131 */                       CommandManager.<T>argument("source", (ArgumentType<T>)EntityArgumentType.entity())
/* 132 */                       .then((
/* 133 */                         (RequiredArgumentBuilder)CommandManager.<T>argument("sourceSlot", (ArgumentType<T>)ItemSlotArgumentType.itemSlot())
/*     */ 
/*     */                         
/* 136 */                         .executes(context -> executeBlockCopyEntity((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "source"), ItemSlotArgumentType.getItemSlot(context, "sourceSlot"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), ItemSlotArgumentType.getItemSlot(context, "slot"))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/* 143 */                         .then(
/* 144 */                           CommandManager.<T>argument("modifier", (ArgumentType<T>)RegistryEntryArgumentType.lootFunction(commandRegistryAccess))
/*     */ 
/*     */                           
/* 147 */                           .executes(context -> executeBlockCopyEntity((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "source"), ItemSlotArgumentType.getItemSlot(context, "sourceSlot"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), ItemSlotArgumentType.getItemSlot(context, "slot"), RegistryEntryArgumentType.getLootFunction(context, "modifier"))))))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 163 */           .then(
/* 164 */             CommandManager.literal("entity")
/* 165 */             .then(
/* 166 */               CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/* 167 */               .then((
/* 168 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("slot", (ArgumentType<T>)ItemSlotArgumentType.itemSlot())
/* 169 */                 .then(
/* 170 */                   CommandManager.literal("with")
/* 171 */                   .then((
/* 172 */                     (RequiredArgumentBuilder)CommandManager.<T>argument("item", (ArgumentType<T>)ItemStackArgumentType.itemStack(commandRegistryAccess))
/*     */ 
/*     */                     
/* 175 */                     .executes(context -> executeEntityReplace((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), ItemSlotArgumentType.getItemSlot(context, "slot"), ItemStackArgumentType.getItemStackArgument(context, "item").createStack(1, false))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 181 */                     .then(
/* 182 */                       CommandManager.<T>argument("count", (ArgumentType<T>)IntegerArgumentType.integer(1, 99))
/*     */ 
/*     */                       
/* 185 */                       .executes(context -> executeEntityReplace((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), ItemSlotArgumentType.getItemSlot(context, "slot"), ItemStackArgumentType.getItemStackArgument(context, "item").createStack(IntegerArgumentType.getInteger(context, "count"), true)))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 194 */                 .then((
/* 195 */                   (LiteralArgumentBuilder)CommandManager.literal("from")
/* 196 */                   .then(
/* 197 */                     CommandManager.literal("block")
/* 198 */                     .then(
/* 199 */                       CommandManager.<T>argument("source", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/* 200 */                       .then((
/* 201 */                         (RequiredArgumentBuilder)CommandManager.<T>argument("sourceSlot", (ArgumentType<T>)ItemSlotArgumentType.itemSlot())
/*     */ 
/*     */                         
/* 204 */                         .executes(context -> executeEntityCopyBlock((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "source"), ItemSlotArgumentType.getItemSlot(context, "sourceSlot"), EntityArgumentType.getEntities(context, "targets"), ItemSlotArgumentType.getItemSlot(context, "slot"))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/* 211 */                         .then(
/* 212 */                           CommandManager.<T>argument("modifier", (ArgumentType<T>)RegistryEntryArgumentType.lootFunction(commandRegistryAccess))
/*     */ 
/*     */                           
/* 215 */                           .executes(context -> executeEntityCopyBlock((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "source"), ItemSlotArgumentType.getItemSlot(context, "sourceSlot"), EntityArgumentType.getEntities(context, "targets"), ItemSlotArgumentType.getItemSlot(context, "slot"), RegistryEntryArgumentType.getLootFunction(context, "modifier"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 227 */                   .then(
/* 228 */                     CommandManager.literal("entity")
/* 229 */                     .then(
/* 230 */                       CommandManager.<T>argument("source", (ArgumentType<T>)EntityArgumentType.entity())
/* 231 */                       .then((
/* 232 */                         (RequiredArgumentBuilder)CommandManager.<T>argument("sourceSlot", (ArgumentType<T>)ItemSlotArgumentType.itemSlot())
/*     */ 
/*     */                         
/* 235 */                         .executes(context -> executeEntityCopyEntity((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "source"), ItemSlotArgumentType.getItemSlot(context, "sourceSlot"), EntityArgumentType.getEntities(context, "targets"), ItemSlotArgumentType.getItemSlot(context, "slot"))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/* 242 */                         .then(
/* 243 */                           CommandManager.<T>argument("modifier", (ArgumentType<T>)RegistryEntryArgumentType.lootFunction(commandRegistryAccess))
/*     */ 
/*     */                           
/* 246 */                           .executes(context -> executeEntityCopyEntity((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "source"), ItemSlotArgumentType.getItemSlot(context, "sourceSlot"), EntityArgumentType.getEntities(context, "targets"), ItemSlotArgumentType.getItemSlot(context, "slot"), RegistryEntryArgumentType.getLootFunction(context, "modifier")))))))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 263 */         .then((
/* 264 */           (LiteralArgumentBuilder)CommandManager.literal("modify")
/* 265 */           .then(
/* 266 */             CommandManager.literal("block")
/* 267 */             .then(
/* 268 */               CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/* 269 */               .then(
/* 270 */                 CommandManager.<T>argument("slot", (ArgumentType<T>)ItemSlotArgumentType.itemSlot())
/* 271 */                 .then(
/* 272 */                   CommandManager.<T>argument("modifier", (ArgumentType<T>)RegistryEntryArgumentType.lootFunction(commandRegistryAccess))
/*     */ 
/*     */                   
/* 275 */                   .executes(context -> executeBlockModify((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), ItemSlotArgumentType.getItemSlot(context, "slot"), RegistryEntryArgumentType.getLootFunction(context, "modifier"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 285 */           .then(
/* 286 */             CommandManager.literal("entity")
/* 287 */             .then(
/* 288 */               CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/* 289 */               .then(
/* 290 */                 CommandManager.<T>argument("slot", (ArgumentType<T>)ItemSlotArgumentType.itemSlot())
/* 291 */                 .then(
/* 292 */                   CommandManager.<T>argument("modifier", (ArgumentType<T>)RegistryEntryArgumentType.lootFunction(commandRegistryAccess))
/*     */ 
/*     */                   
/* 295 */                   .executes(context -> executeEntityModify((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), ItemSlotArgumentType.getItemSlot(context, "slot"), RegistryEntryArgumentType.getLootFunction(context, "modifier")))))))));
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
/*     */   private static int executeBlockModify(ServerCommandSource source, BlockPos pos, int slot, RegistryEntry<LootFunction> lootFunction) throws CommandSyntaxException
/*     */   {
/* 310 */     Inventory inventory = getInventoryAtPos(source, pos, NOT_A_CONTAINER_TARGET_EXCEPTION);
/* 311 */     if (slot < 0 || slot >= inventory.size())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 317 */       throw NO_SUCH_SLOT_TARGET_EXCEPTION.create(Integer.valueOf(slot)); } 
/*     */     ItemStack itemStack = getStackWithModifier(source, lootFunction, inventory.getStack(slot));
/*     */     inventory.setStack(slot, itemStack);
/*     */     source.sendFeedback(() -> Text.translatable("commands.item.block.set.success", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()), itemStack.toHoverableText() }), true);
/*     */     return 1; } private static int executeEntityModify(ServerCommandSource source, Collection<? extends Entity> targets, int slot, RegistryEntry<LootFunction> lootFunction) throws CommandSyntaxException {
/* 322 */     Map<Entity, ItemStack> map = Maps.newHashMapWithExpectedSize(targets.size());
/*     */     
/* 324 */     for (Entity entity : targets) {
/* 325 */       StackReference stackReference = entity.getStackReference(slot);
/* 326 */       if (stackReference != StackReference.EMPTY) {
/* 327 */         ItemStack itemStack = getStackWithModifier(source, lootFunction, stackReference.get().copy());
/* 328 */         if (stackReference.set(itemStack)) {
/* 329 */           map.put(entity, itemStack);
/* 330 */           if (entity instanceof ServerPlayerEntity) {
/* 331 */             ((ServerPlayerEntity)entity).currentScreenHandler.sendContentUpdates();
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 337 */     if (map.isEmpty()) {
/* 338 */       throw NO_CHANGES_EXCEPTION.create(Integer.valueOf(slot));
/*     */     }
/* 340 */     if (map.size() == 1) {
/* 341 */       Map.Entry<Entity, ItemStack> entry = map.entrySet().iterator().next();
/*     */ 
/*     */       
/* 344 */       source.sendFeedback(() -> Text.translatable("commands.item.entity.set.success.single", new Object[] { ((Entity)entry.getKey()).getDisplayName(), ((ItemStack)entry.getValue()).toHoverableText() }), true);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 349 */       source.sendFeedback(() -> Text.translatable("commands.item.entity.set.success.multiple", new Object[] { Integer.valueOf(map.size()) }), true);
/*     */     } 
/*     */     
/* 352 */     return map.size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeBlockReplace(ServerCommandSource source, BlockPos pos, int slot, ItemStack stack) throws CommandSyntaxException {
/* 357 */     Inventory inventory = getInventoryAtPos(source, pos, NOT_A_CONTAINER_TARGET_EXCEPTION);
/* 358 */     if (slot < 0 || slot >= inventory.size())
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 363 */       throw NO_SUCH_SLOT_TARGET_EXCEPTION.create(Integer.valueOf(slot)); } 
/*     */     inventory.setStack(slot, stack);
/*     */     source.sendFeedback(() -> Text.translatable("commands.item.block.set.success", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()), itemStack.toHoverableText() }), true);
/*     */     return 1;
/*     */   } static Inventory getInventoryAtPos(ServerCommandSource source, BlockPos pos, Dynamic3CommandExceptionType exception) throws CommandSyntaxException {
/* 368 */     BlockEntity blockEntity = source.getWorld().getBlockEntity(pos);
/* 369 */     if (!(blockEntity instanceof Inventory)) {
/* 370 */       throw exception.create(Integer.valueOf(pos.getX()), Integer.valueOf(pos.getY()), Integer.valueOf(pos.getZ()));
/*     */     }
/* 372 */     return (Inventory)blockEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeEntityReplace(ServerCommandSource source, Collection<? extends Entity> targets, int slot, ItemStack stack) throws CommandSyntaxException {
/* 377 */     List<Entity> list = Lists.newArrayListWithCapacity(targets.size());
/*     */     
/* 379 */     for (Entity entity : targets) {
/* 380 */       StackReference stackReference = entity.getStackReference(slot);
/* 381 */       if (stackReference != StackReference.EMPTY && stackReference.set(stack.copy())) {
/* 382 */         list.add(entity);
/* 383 */         if (entity instanceof ServerPlayerEntity) {
/* 384 */           ((ServerPlayerEntity)entity).currentScreenHandler.sendContentUpdates();
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 389 */     if (list.isEmpty()) {
/* 390 */       throw KNOWN_ITEM_EXCEPTION.create(stack.toHoverableText(), Integer.valueOf(slot));
/*     */     }
/* 392 */     if (list.size() == 1) {
/*     */       
/* 394 */       source.sendFeedback(() -> Text.translatable("commands.item.entity.set.success.single", new Object[] { ((Entity)list.iterator().next()).getDisplayName(), itemStack.toHoverableText() }), true);
/*     */     } else {
/*     */       
/* 397 */       source.sendFeedback(() -> Text.translatable("commands.item.entity.set.success.multiple", new Object[] { Integer.valueOf(list.size()), itemStack.toHoverableText() }), true);
/*     */     } 
/*     */     
/* 400 */     return list.size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeEntityCopyBlock(ServerCommandSource source, BlockPos sourcePos, int sourceSlot, Collection<? extends Entity> targets, int slot) throws CommandSyntaxException {
/* 405 */     return executeEntityReplace(source, targets, slot, getStackInSlotFromInventoryAt(source, sourcePos, sourceSlot));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeEntityCopyBlock(ServerCommandSource source, BlockPos sourcePos, int sourceSlot, Collection<? extends Entity> targets, int slot, RegistryEntry<LootFunction> lootFunction) throws CommandSyntaxException {
/* 411 */     return executeEntityReplace(source, targets, slot, getStackWithModifier(source, lootFunction, getStackInSlotFromInventoryAt(source, sourcePos, sourceSlot)));
/*     */   }
/*     */   
/*     */   private static int executeBlockCopyBlock(ServerCommandSource source, BlockPos sourcePos, int sourceSlot, BlockPos pos, int slot) throws CommandSyntaxException {
/* 415 */     return executeBlockReplace(source, pos, slot, getStackInSlotFromInventoryAt(source, sourcePos, sourceSlot));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeBlockCopyBlock(ServerCommandSource source, BlockPos sourcePos, int sourceSlot, BlockPos pos, int slot, RegistryEntry<LootFunction> lootFunction) throws CommandSyntaxException {
/* 421 */     return executeBlockReplace(source, pos, slot, getStackWithModifier(source, lootFunction, getStackInSlotFromInventoryAt(source, sourcePos, sourceSlot)));
/*     */   }
/*     */   
/*     */   private static int executeBlockCopyEntity(ServerCommandSource source, Entity sourceEntity, int sourceSlot, BlockPos pos, int slot) throws CommandSyntaxException {
/* 425 */     return executeBlockReplace(source, pos, slot, getStackInSlot(sourceEntity, sourceSlot));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeBlockCopyEntity(ServerCommandSource source, Entity sourceEntity, int sourceSlot, BlockPos pos, int slot, RegistryEntry<LootFunction> lootFunction) throws CommandSyntaxException {
/* 431 */     return executeBlockReplace(source, pos, slot, getStackWithModifier(source, lootFunction, getStackInSlot(sourceEntity, sourceSlot)));
/*     */   }
/*     */   
/*     */   private static int executeEntityCopyEntity(ServerCommandSource source, Entity sourceEntity, int sourceSlot, Collection<? extends Entity> targets, int slot) throws CommandSyntaxException {
/* 435 */     return executeEntityReplace(source, targets, slot, getStackInSlot(sourceEntity, sourceSlot));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeEntityCopyEntity(ServerCommandSource source, Entity sourceEntity, int sourceSlot, Collection<? extends Entity> targets, int slot, RegistryEntry<LootFunction> lootFunction) throws CommandSyntaxException {
/* 441 */     return executeEntityReplace(source, targets, slot, getStackWithModifier(source, lootFunction, getStackInSlot(sourceEntity, sourceSlot)));
/*     */   }
/*     */   
/*     */   private static ItemStack getStackWithModifier(ServerCommandSource source, RegistryEntry<LootFunction> lootFunction, ItemStack stack) {
/* 445 */     ServerWorld serverWorld = source.getWorld();
/*     */ 
/*     */ 
/*     */     
/* 449 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(serverWorld)).add(LootContextParameters.ORIGIN, source.getPosition()).addOptional(LootContextParameters.THIS_ENTITY, source.getEntity()).build(LootContextTypes.COMMAND);
/* 450 */     LootContext lootContext = (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/* 451 */     lootContext.markActive(LootContext.itemModifier((LootFunction)lootFunction.value()));
/* 452 */     ItemStack itemStack = (ItemStack)((LootFunction)lootFunction.value()).apply(stack, lootContext);
/* 453 */     itemStack.capCount(itemStack.getMaxCount());
/* 454 */     return itemStack;
/*     */   }
/*     */   
/*     */   private static ItemStack getStackInSlot(Entity entity, int slotId) throws CommandSyntaxException {
/* 458 */     StackReference stackReference = entity.getStackReference(slotId);
/* 459 */     if (stackReference == StackReference.EMPTY) {
/* 460 */       throw NO_SUCH_SLOT_SOURCE_EXCEPTION.create(Integer.valueOf(slotId));
/*     */     }
/* 462 */     return stackReference.get().copy();
/*     */   }
/*     */ 
/*     */   
/*     */   private static ItemStack getStackInSlotFromInventoryAt(ServerCommandSource source, BlockPos pos, int slotId) throws CommandSyntaxException {
/* 467 */     Inventory inventory = getInventoryAtPos(source, pos, NOT_A_CONTAINER_SOURCE_EXCEPTION);
/* 468 */     if (slotId < 0 || slotId >= inventory.size())
/*     */     {
/*     */       
/* 471 */       throw NO_SUCH_SLOT_SOURCE_EXCEPTION.create(Integer.valueOf(slotId)); }  return inventory.getStack(slotId).copy();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ItemCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */