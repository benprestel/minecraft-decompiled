/*     */ package net.minecraft.test;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.embedded.EmbeddedChannel;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntPredicate;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.LongStream;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.ButtonBlock;
/*     */ import net.minecraft.block.LeverBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.LockableContainerBlockEntity;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.InventoryOwner;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.ItemUsageContext;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.NetworkSide;
/*     */ import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.network.ConnectedClientData;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.GameMode;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TestContext {
/*     */   private final GameTestState test;
/*     */   
/*     */   public TestContext(GameTestState test) {
/*  74 */     this.test = test;
/*     */   }
/*     */   private boolean hasFinalClause;
/*     */   public GameTestException createError(Text message) {
/*  78 */     return new GameTestException(message, this.test.getTick());
/*     */   }
/*     */   
/*     */   public GameTestException createError(String translationKey, Object... args) {
/*  82 */     return createError((Text)Text.stringifiedTranslatable(translationKey, args));
/*     */   }
/*     */   
/*     */   public PositionedException createError(BlockPos pos, Text message) {
/*  86 */     return new PositionedException(message, getAbsolutePos(pos), pos, this.test.getTick());
/*     */   }
/*     */   
/*     */   public PositionedException createError(BlockPos pos, String translationKey, Object... args) {
/*  90 */     return createError(pos, (Text)Text.stringifiedTranslatable(translationKey, args));
/*     */   }
/*     */   
/*     */   public ServerWorld getWorld() {
/*  94 */     return this.test.getWorld();
/*     */   }
/*     */   
/*     */   public BlockState getBlockState(BlockPos pos) {
/*  98 */     return getWorld().getBlockState(getAbsolutePos(pos));
/*     */   }
/*     */   
/*     */   public <T extends BlockEntity> T getBlockEntity(BlockPos pos, Class<T> clazz) {
/* 102 */     BlockEntity blockEntity = getWorld().getBlockEntity(getAbsolutePos(pos));
/* 103 */     if (blockEntity == null)
/* 104 */       throw createError(pos, "test.error.missing_block_entity", new Object[0]); 
/* 105 */     if (clazz.isInstance(blockEntity)) {
/* 106 */       return clazz.cast(blockEntity);
/*     */     }
/* 108 */     throw createError(pos, "test.error.wrong_block_entity", new Object[] { blockEntity.getType().getRegistryEntry().getIdAsString() });
/*     */   }
/*     */ 
/*     */   
/*     */   public void killAllEntities() {
/* 113 */     killAllEntities(Entity.class);
/*     */   }
/*     */   
/*     */   public void killAllEntities(Class<? extends Entity> entityClass) {
/* 117 */     Box box = getTestBox();
/* 118 */     List<? extends Entity> list = getWorld().getEntitiesByClass(entityClass, box.expand(1.0D), entity -> !(entity instanceof PlayerEntity));
/* 119 */     list.forEach(entity -> entity.kill(getWorld()));
/*     */   }
/*     */   
/*     */   public ItemEntity spawnItem(Item item, Vec3d pos) {
/* 123 */     ServerWorld serverWorld = getWorld();
/* 124 */     Vec3d vec3d = getAbsolute(pos);
/* 125 */     ItemEntity itemEntity = new ItemEntity((World)serverWorld, vec3d.x, vec3d.y, vec3d.z, new ItemStack((ItemConvertible)item, 1));
/* 126 */     itemEntity.setVelocity(0.0D, 0.0D, 0.0D);
/* 127 */     serverWorld.spawnEntity((Entity)itemEntity);
/* 128 */     return itemEntity;
/*     */   }
/*     */   
/*     */   public ItemEntity spawnItem(Item item, float x, float y, float z) {
/* 132 */     return spawnItem(item, new Vec3d(x, y, z));
/*     */   }
/*     */   
/*     */   public ItemEntity spawnItem(Item item, BlockPos pos) {
/* 136 */     return spawnItem(item, pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public <E extends Entity> E spawnEntity(EntityType<E> type, BlockPos pos) {
/* 140 */     return spawnEntity(type, Vec3d.ofBottomCenter((Vec3i)pos));
/*     */   }
/*     */   
/*     */   public <E extends Entity> E spawnEntity(EntityType<E> type, Vec3d pos) {
/* 144 */     ServerWorld serverWorld = getWorld();
/* 145 */     Entity entity = type.create((World)serverWorld, SpawnReason.STRUCTURE);
/* 146 */     if (entity == null) {
/* 147 */       throw createError(BlockPos.ofFloored(pos), "test.error.spawn_failure", new Object[] { type.getRegistryEntry().getIdAsString() });
/*     */     }
/* 149 */     if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 150 */       mobEntity.setPersistent(); }
/*     */ 
/*     */     
/* 153 */     Vec3d vec3d = getAbsolute(pos);
/* 154 */     entity.refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, entity.getYaw(), entity.getPitch());
/* 155 */     serverWorld.spawnEntity(entity);
/* 156 */     return (E)entity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void damage(Entity entity, DamageSource damageSource, float amount) {
/* 161 */     entity.damage(getWorld(), damageSource, amount);
/*     */   }
/*     */   
/*     */   public void killEntity(Entity entity) {
/* 165 */     entity.kill(getWorld());
/*     */   }
/*     */   
/*     */   public <E extends Entity> E expectEntityInWorld(EntityType<E> type) {
/* 169 */     return expectEntity(type, 0, 0, 0, 2.147483647E9D);
/*     */   }
/*     */   
/*     */   public <E extends Entity> E expectEntity(EntityType<E> type, int x, int y, int z, double margin) {
/* 173 */     List<E> list = getEntitiesAround(type, x, y, z, margin);
/* 174 */     if (list.isEmpty())
/* 175 */       throw createError("test.error.expected_entity_around", new Object[] { type.getName(), Integer.valueOf(x), Integer.valueOf(y), Integer.valueOf(z) }); 
/* 176 */     if (list.size() > 1) {
/* 177 */       throw createError("test.error.too_many_entities", new Object[] { type.getUntranslatedName(), Integer.valueOf(x), Integer.valueOf(y), Integer.valueOf(z), Integer.valueOf(list.size()) });
/*     */     }
/* 179 */     Vec3d vec3d = getAbsolute(new Vec3d(x, y, z));
/* 180 */     list.sort((a, b) -> {
/*     */           double d = a.getPos().distanceTo(vec3d);
/*     */           double e = b.getPos().distanceTo(vec3d);
/*     */           return Double.compare(d, e);
/*     */         });
/* 185 */     return list.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public <E extends Entity> List<E> getEntitiesAround(EntityType<E> type, int x, int y, int z, double margin) {
/* 190 */     return getEntitiesAround(type, Vec3d.ofBottomCenter((Vec3i)new BlockPos(x, y, z)), margin);
/*     */   }
/*     */   
/*     */   public <E extends Entity> List<E> getEntitiesAround(EntityType<E> type, Vec3d pos, double margin) {
/* 194 */     ServerWorld serverWorld = getWorld();
/* 195 */     Vec3d vec3d = getAbsolute(pos);
/* 196 */     Box box = this.test.getBoundingBox();
/* 197 */     Box box2 = new Box(vec3d.add(-margin, -margin, -margin), vec3d.add(margin, margin, margin));
/* 198 */     return serverWorld.getEntitiesByType((TypeFilter)type, box, entity -> (entity.getBoundingBox().intersects(box) && entity.isAlive()));
/*     */   }
/*     */   
/*     */   public <E extends Entity> E spawnEntity(EntityType<E> type, int x, int y, int z) {
/* 202 */     return spawnEntity(type, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public <E extends Entity> E spawnEntity(EntityType<E> type, float x, float y, float z) {
/* 206 */     return spawnEntity(type, new Vec3d(x, y, z));
/*     */   }
/*     */   
/*     */   public <E extends MobEntity> E spawnMob(EntityType<E> type, BlockPos pos) {
/* 210 */     MobEntity mobEntity = spawnEntity(type, pos);
/* 211 */     mobEntity.clearGoalsAndTasks();
/* 212 */     return (E)mobEntity;
/*     */   }
/*     */   
/*     */   public <E extends MobEntity> E spawnMob(EntityType<E> type, int x, int y, int z) {
/* 216 */     return spawnMob(type, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public <E extends MobEntity> E spawnMob(EntityType<E> type, Vec3d pos) {
/* 220 */     MobEntity mobEntity = spawnEntity(type, pos);
/* 221 */     mobEntity.clearGoalsAndTasks();
/* 222 */     return (E)mobEntity;
/*     */   }
/*     */   
/*     */   public <E extends MobEntity> E spawnMob(EntityType<E> type, float x, float y, float z) {
/* 226 */     return spawnMob(type, new Vec3d(x, y, z));
/*     */   }
/*     */   
/*     */   public void setEntityPos(MobEntity entity, float x, float y, float z) {
/* 230 */     Vec3d vec3d = getAbsolute(new Vec3d(x, y, z));
/* 231 */     entity.refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, entity.getYaw(), entity.getPitch());
/*     */   }
/*     */   
/*     */   public TimedTaskRunner startMovingTowards(MobEntity entity, BlockPos pos, float speed) {
/* 235 */     return createTimedTaskRunner().expectMinDurationAndRun(2, () -> {
/*     */           Path path = mobEntity.getNavigation().findPathTo(getAbsolutePos(blockPos), 0);
/*     */           mobEntity.getNavigation().startMovingAlong(path, f);
/*     */         });
/*     */   }
/*     */   
/*     */   public void pushButton(int x, int y, int z) {
/* 242 */     pushButton(new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void pushButton(BlockPos pos) {
/* 246 */     expectBlockIn(BlockTags.BUTTONS, pos);
/* 247 */     BlockPos blockPos = getAbsolutePos(pos);
/* 248 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 249 */     ButtonBlock buttonBlock = (ButtonBlock)blockState.getBlock();
/* 250 */     buttonBlock.powerOn(blockState, (World)getWorld(), blockPos, null);
/*     */   }
/*     */   
/*     */   public void useBlock(BlockPos pos) {
/* 254 */     useBlock(pos, createMockPlayer(GameMode.CREATIVE));
/*     */   }
/*     */   
/*     */   public void useBlock(BlockPos pos, PlayerEntity player) {
/* 258 */     BlockPos blockPos = getAbsolutePos(pos);
/* 259 */     useBlock(pos, player, new BlockHitResult(Vec3d.ofCenter((Vec3i)blockPos), Direction.NORTH, blockPos, true));
/*     */   }
/*     */   
/*     */   public void useBlock(BlockPos pos, PlayerEntity player, BlockHitResult result) {
/* 263 */     BlockPos blockPos = getAbsolutePos(pos);
/* 264 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 265 */     Hand hand = Hand.MAIN_HAND;
/* 266 */     ActionResult actionResult = blockState.onUseWithItem(player.getStackInHand(hand), (World)getWorld(), player, hand, result);
/* 267 */     if (actionResult.isAccepted())
/* 268 */       return;  if (actionResult instanceof ActionResult.PassToDefaultBlockAction && blockState.onUse((World)getWorld(), player, result).isAccepted())
/* 269 */       return;  ItemUsageContext itemUsageContext = new ItemUsageContext(player, hand, result);
/* 270 */     player.getStackInHand(hand).useOnBlock(itemUsageContext);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LivingEntity drown(LivingEntity entity) {
/* 276 */     entity.setAir(0);
/* 277 */     entity.setHealth(0.25F);
/* 278 */     return entity;
/*     */   }
/*     */   
/*     */   public LivingEntity setHealthLow(LivingEntity entity) {
/* 282 */     entity.setHealth(0.25F);
/* 283 */     return entity;
/*     */   }
/*     */   
/*     */   public PlayerEntity createMockPlayer(GameMode gameMode) {
/* 287 */     return new PlayerEntity(this, (World)getWorld(), new GameProfile(UUID.randomUUID(), "test-mock-player"), gameMode)
/*     */       {
/*     */         @NotNull
/*     */         public GameMode getGameMode() {
/* 291 */           return this.field_48983;
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean isControlledByPlayer() {
/* 296 */           return false;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public ServerPlayerEntity createMockCreativeServerPlayerInWorld() {
/* 305 */     ConnectedClientData connectedClientData = ConnectedClientData.createDefault(new GameProfile(UUID.randomUUID(), "test-mock-player"), false);
/*     */     
/* 307 */     ServerPlayerEntity serverPlayerEntity = new ServerPlayerEntity(this, getWorld().getServer(), getWorld(), connectedClientData.gameProfile(), connectedClientData.syncedOptions())
/*     */       {
/*     */         public GameMode getGameMode()
/*     */         {
/* 311 */           return GameMode.CREATIVE;
/*     */         }
/*     */       };
/* 314 */     ClientConnection clientConnection = new ClientConnection(NetworkSide.SERVERBOUND);
/* 315 */     EmbeddedChannel embeddedChannel = new EmbeddedChannel(new ChannelHandler[] { (ChannelHandler)clientConnection });
/* 316 */     getWorld().getServer().getPlayerManager().onPlayerConnect(clientConnection, serverPlayerEntity, connectedClientData);
/* 317 */     return serverPlayerEntity;
/*     */   }
/*     */   
/*     */   public void toggleLever(int x, int y, int z) {
/* 321 */     toggleLever(new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void toggleLever(BlockPos pos) {
/* 325 */     expectBlock(Blocks.LEVER, pos);
/* 326 */     BlockPos blockPos = getAbsolutePos(pos);
/* 327 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 328 */     LeverBlock leverBlock = (LeverBlock)blockState.getBlock();
/* 329 */     leverBlock.togglePower(blockState, (World)getWorld(), blockPos, null);
/*     */   }
/*     */   
/*     */   public void putAndRemoveRedstoneBlock(BlockPos pos, long delay) {
/* 333 */     setBlockState(pos, Blocks.REDSTONE_BLOCK);
/* 334 */     waitAndRun(delay, () -> setBlockState(blockPos, Blocks.AIR));
/*     */   }
/*     */   
/*     */   public void removeBlock(BlockPos pos) {
/* 338 */     getWorld().breakBlock(getAbsolutePos(pos), false, null);
/*     */   }
/*     */   
/*     */   public void setBlockState(int x, int y, int z, Block block) {
/* 342 */     setBlockState(new BlockPos(x, y, z), block);
/*     */   }
/*     */   
/*     */   public void setBlockState(int x, int y, int z, BlockState state) {
/* 346 */     setBlockState(new BlockPos(x, y, z), state);
/*     */   }
/*     */   
/*     */   public void setBlockState(BlockPos pos, Block block) {
/* 350 */     setBlockState(pos, block.getDefaultState());
/*     */   }
/*     */   
/*     */   public void setBlockState(BlockPos pos, BlockState state) {
/* 354 */     getWorld().setBlockState(getAbsolutePos(pos), state, 3);
/*     */   }
/*     */   
/*     */   public void useNightTime() {
/* 358 */     setTime(13000);
/*     */   }
/*     */   
/*     */   public void setTime(int timeOfDay) {
/* 362 */     getWorld().setTimeOfDay(timeOfDay);
/*     */   }
/*     */   
/*     */   public void expectBlock(Block block, int x, int y, int z) {
/* 366 */     expectBlock(block, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void expectBlock(Block block, BlockPos pos) {
/* 370 */     BlockState blockState = getBlockState(pos);
/* 371 */     checkBlock(pos, block1 -> blockState.isOf(block), actualBlock -> Text.translatable("test.error.expected_block", new Object[] { block.getName(), actualBlock.getName() }));
/*     */   }
/*     */   
/*     */   public void dontExpectBlock(Block block, int x, int y, int z) {
/* 375 */     dontExpectBlock(block, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void dontExpectBlock(Block block, BlockPos pos) {
/* 379 */     checkBlock(pos, block1 -> !getBlockState(blockPos).isOf(block), actualBlock -> Text.translatable("test.error.unexpected_block", new Object[] { block.getName() }));
/*     */   }
/*     */ 
/*     */   
/*     */   public void expectBlockIn(TagKey<Block> tag, BlockPos pos) {
/* 384 */     checkBlockState(pos, state -> state.isIn(tagKey), state -> Text.translatable("test.error.expected_block_tag", new Object[] { Text.of(tagKey.id()), state.getBlock().getName() }));
/*     */   }
/*     */ 
/*     */   
/*     */   public void expectBlockAtEnd(Block block, int x, int y, int z) {
/* 389 */     expectBlockAtEnd(block, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void expectBlockAtEnd(Block block, BlockPos pos) {
/* 393 */     addInstantFinalTask(() -> expectBlock(block, blockPos));
/*     */   }
/*     */   
/*     */   public void checkBlock(BlockPos pos, Predicate<Block> predicate, Function<Block, Text> messageGetter) {
/* 397 */     checkBlockState(pos, state -> predicate.test(state.getBlock()), state -> (Text)function.apply(state.getBlock()));
/*     */   }
/*     */   
/*     */   public <T extends Comparable<T>> void expectBlockProperty(BlockPos pos, Property<T> property, T value) {
/* 401 */     BlockState blockState = getBlockState(pos);
/* 402 */     boolean bl = blockState.contains(property);
/* 403 */     if (!bl)
/* 404 */       throw createError(pos, "test.error.block_property_missing", new Object[] { property.getName(), value }); 
/* 405 */     if (!blockState.get(property).equals(value)) {
/* 406 */       throw createError(pos, "test.error.block_property_mismatch", new Object[] { property.getName(), value, blockState.get(property) });
/*     */     }
/*     */   }
/*     */   
/*     */   public <T extends Comparable<T>> void checkBlockProperty(BlockPos pos, Property<T> property, Predicate<T> predicate, Text message) {
/* 411 */     checkBlockState(pos, state -> {
/*     */           if (!state.contains(property)) {
/*     */             return false;
/*     */           }
/*     */           Comparable comparable = state.get(property);
/*     */           return predicate.test(comparable);
/*     */         }state -> text);
/*     */   }
/*     */ 
/*     */   
/*     */   public void expectBlockState(BlockPos pos, BlockState state) {
/* 422 */     BlockState blockState = getBlockState(pos);
/* 423 */     if (!blockState.equals(state)) {
/* 424 */       throw createError(pos, "test.error.state_not_equal", new Object[] { state, blockState });
/*     */     }
/*     */   }
/*     */   
/*     */   public void checkBlockState(BlockPos pos, Predicate<BlockState> predicate, Function<BlockState, Text> messageGetter) {
/* 429 */     BlockState blockState = getBlockState(pos);
/* 430 */     if (!predicate.test(blockState)) {
/* 431 */       throw createError(pos, (Text)messageGetter.apply(blockState));
/*     */     }
/*     */   }
/*     */   
/*     */   public <T extends BlockEntity> void checkBlockEntity(BlockPos pos, Class<T> clazz, Predicate<T> predicate, Supplier<Text> messageGetter) {
/* 436 */     T blockEntity = getBlockEntity(pos, clazz);
/* 437 */     if (!predicate.test(blockEntity)) {
/* 438 */       throw createError(pos, (Text)messageGetter.get());
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectRedstonePower(BlockPos pos, Direction direction, IntPredicate powerPredicate, Supplier<Text> messageGetter) {
/* 443 */     BlockPos blockPos = getAbsolutePos(pos);
/* 444 */     ServerWorld serverWorld = getWorld();
/* 445 */     BlockState blockState = serverWorld.getBlockState(blockPos);
/* 446 */     int i = blockState.getWeakRedstonePower((BlockView)serverWorld, blockPos, direction);
/* 447 */     if (!powerPredicate.test(i)) {
/* 448 */       throw createError(pos, (Text)messageGetter.get());
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntity(EntityType<?> type) {
/* 453 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, getTestBox(), Entity::isAlive);
/* 454 */     if (list.isEmpty()) {
/* 455 */       throw createError("test.error.expected_entity_in_test", new Object[] { type.getName() });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntityAt(EntityType<?> type, int x, int y, int z) {
/* 460 */     expectEntityAt(type, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void expectEntityAt(EntityType<?> type, BlockPos pos) {
/* 464 */     BlockPos blockPos = getAbsolutePos(pos);
/* 465 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, new Box(blockPos), Entity::isAlive);
/* 466 */     if (list.isEmpty()) {
/* 467 */       throw createError(pos, "test.error.expected_entity", new Object[] { type.getName() });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntityInside(EntityType<?> type, Box box) {
/* 472 */     Box box2 = getAbsolute(box);
/* 473 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, box2, Entity::isAlive);
/* 474 */     if (list.isEmpty()) {
/* 475 */       throw createError(BlockPos.ofFloored(box.getCenter()), "test.error.expected_entity", new Object[] { type.getName() });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntities(EntityType<?> type, int amount) {
/* 480 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, getTestBox(), Entity::isAlive);
/* 481 */     if (list.size() != amount) {
/* 482 */       throw createError("test.error.expected_entity_count", new Object[] { Integer.valueOf(amount), type.getName(), Integer.valueOf(list.size()) });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntitiesAround(EntityType<?> type, BlockPos pos, int amount, double radius) {
/* 487 */     BlockPos blockPos = getAbsolutePos(pos);
/* 488 */     List<? extends Entity> list = (List)getEntitiesAround(type, pos, radius);
/* 489 */     if (list.size() != amount) {
/* 490 */       throw createError(pos, "test.error.expected_entity_count", new Object[] { Integer.valueOf(amount), type.getName(), Integer.valueOf(list.size()) });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntityAround(EntityType<?> type, BlockPos pos, double radius) {
/* 495 */     List<? extends Entity> list = (List)getEntitiesAround(type, pos, radius);
/* 496 */     if (list.isEmpty()) {
/* 497 */       BlockPos blockPos = getAbsolutePos(pos);
/* 498 */       throw createError(pos, "test.error.expected_entity", new Object[] { type.getName() });
/*     */     } 
/*     */   }
/*     */   
/*     */   public <T extends Entity> List<T> getEntitiesAround(EntityType<T> type, BlockPos pos, double radius) {
/* 503 */     BlockPos blockPos = getAbsolutePos(pos);
/* 504 */     return getWorld().getEntitiesByType((TypeFilter)type, (new Box(blockPos)).expand(radius), Entity::isAlive);
/*     */   }
/*     */   
/*     */   public <T extends Entity> List<T> getEntities(EntityType<T> type) {
/* 508 */     return getWorld().getEntitiesByType((TypeFilter)type, getTestBox(), Entity::isAlive);
/*     */   }
/*     */   
/*     */   public void expectEntityAt(Entity entity, int x, int y, int z) {
/* 512 */     expectEntityAt(entity, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void expectEntityAt(Entity entity, BlockPos pos) {
/* 516 */     BlockPos blockPos = getAbsolutePos(pos);
/* 517 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)entity.getType(), new Box(blockPos), Entity::isAlive);
/* 518 */     list.stream().filter(e -> (e == entity)).findFirst().orElseThrow(() -> createError(blockPos, "test.error.expected_entity", new Object[] { entity.getType().getName() }));
/*     */   }
/*     */   
/*     */   public void expectItemsAt(Item item, BlockPos pos, double radius, int amount) {
/* 522 */     BlockPos blockPos = getAbsolutePos(pos);
/* 523 */     List<ItemEntity> list = getWorld().getEntitiesByType((TypeFilter)EntityType.ITEM, (new Box(blockPos)).expand(radius), Entity::isAlive);
/* 524 */     int i = 0;
/*     */     
/* 526 */     for (ItemEntity itemEntity : list) {
/* 527 */       ItemStack itemStack = itemEntity.getStack();
/* 528 */       if (itemStack.isOf(item)) {
/* 529 */         i += itemStack.getCount();
/*     */       }
/*     */     } 
/*     */     
/* 533 */     if (i != amount) {
/* 534 */       throw createError(pos, "test.error.expected_items_count", new Object[] { Integer.valueOf(amount), item.getName(), Integer.valueOf(i) });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectItemAt(Item item, BlockPos pos, double radius) {
/* 539 */     BlockPos blockPos = getAbsolutePos(pos);
/*     */     
/* 541 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)EntityType.ITEM, (new Box(blockPos)).expand(radius), Entity::isAlive); for (Entity entity : list) {
/* 542 */       ItemEntity itemEntity = (ItemEntity)entity;
/* 543 */       if (itemEntity.getStack().getItem().equals(item)) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 548 */     throw createError(pos, "test.error.expected_item", new Object[] { item.getName() });
/*     */   }
/*     */   
/*     */   public void dontExpectItemAt(Item item, BlockPos pos, double radius) {
/* 552 */     BlockPos blockPos = getAbsolutePos(pos);
/*     */     
/* 554 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)EntityType.ITEM, (new Box(blockPos)).expand(radius), Entity::isAlive); for (Entity entity : list) {
/* 555 */       ItemEntity itemEntity = (ItemEntity)entity;
/* 556 */       if (itemEntity.getStack().getItem().equals(item)) {
/* 557 */         throw createError(pos, "test.error.unexpected_item", new Object[] { item.getName() });
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void expectItem(Item item) {
/* 563 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)EntityType.ITEM, getTestBox(), Entity::isAlive); for (Entity entity : list) {
/* 564 */       ItemEntity itemEntity = (ItemEntity)entity;
/* 565 */       if (itemEntity.getStack().getItem().equals(item)) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 570 */     throw createError("test.error.expected_item", new Object[] { item.getName() });
/*     */   }
/*     */   
/*     */   public void dontExpectItem(Item item) {
/* 574 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)EntityType.ITEM, getTestBox(), Entity::isAlive); for (Entity entity : list) {
/* 575 */       ItemEntity itemEntity = (ItemEntity)entity;
/* 576 */       if (itemEntity.getStack().getItem().equals(item)) {
/* 577 */         throw createError("test.error.unexpected_item", new Object[] { item.getName() });
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void dontExpectEntity(EntityType<?> type) {
/* 583 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, getTestBox(), Entity::isAlive);
/* 584 */     if (!list.isEmpty()) {
/* 585 */       throw createError(((Entity)list.getFirst()).getBlockPos(), "test.error.unexpected_entity", new Object[] { type.getName() });
/*     */     }
/*     */   }
/*     */   
/*     */   public void dontExpectEntityAt(EntityType<?> type, int x, int y, int z) {
/* 590 */     dontExpectEntityAt(type, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void dontExpectEntityAt(EntityType<?> type, BlockPos pos) {
/* 594 */     BlockPos blockPos = getAbsolutePos(pos);
/* 595 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, new Box(blockPos), Entity::isAlive);
/* 596 */     if (!list.isEmpty()) {
/* 597 */       throw createError(pos, "test.error.unexpected_entity", new Object[] { type.getName() });
/*     */     }
/*     */   }
/*     */   
/*     */   public void dontExpectEntityBetween(EntityType<?> type, Box box) {
/* 602 */     Box box2 = getAbsolute(box);
/* 603 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, box2, Entity::isAlive);
/* 604 */     if (!list.isEmpty()) {
/* 605 */       throw createError(((Entity)list.getFirst()).getBlockPos(), "test.error.unexpected_entity", new Object[] { type.getName() });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntityToTouch(EntityType<?> type, double x, double y, double z) {
/* 610 */     Vec3d vec3d = new Vec3d(x, y, z);
/* 611 */     Vec3d vec3d2 = getAbsolute(vec3d);
/* 612 */     Predicate<? super Entity> predicate = entity -> entity.getBoundingBox().intersects(vec3d, vec3d);
/* 613 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, getTestBox(), predicate);
/* 614 */     if (list.isEmpty()) {
/* 615 */       throw createError("test.error.expected_entity_touching", new Object[] { type.getName(), Double.valueOf(vec3d2.getX()), Double.valueOf(vec3d2.getY()), Double.valueOf(vec3d2.getZ()), Double.valueOf(x), Double.valueOf(y), Double.valueOf(z) });
/*     */     }
/*     */   }
/*     */   
/*     */   public void dontExpectEntityToTouch(EntityType<?> type, double x, double y, double z) {
/* 620 */     Vec3d vec3d = new Vec3d(x, y, z);
/* 621 */     Vec3d vec3d2 = getAbsolute(vec3d);
/* 622 */     Predicate<? super Entity> predicate = entity -> !entity.getBoundingBox().intersects(vec3d, vec3d);
/* 623 */     List<? extends Entity> list = getWorld().getEntitiesByType((TypeFilter)type, getTestBox(), predicate);
/* 624 */     if (list.isEmpty()) {
/* 625 */       throw createError("test.error.expected_entity_not_touching", new Object[] { type.getName(), Double.valueOf(vec3d2.getX()), Double.valueOf(vec3d2.getY()), Double.valueOf(vec3d2.getZ()), Double.valueOf(x), Double.valueOf(y), Double.valueOf(z) });
/*     */     }
/*     */   }
/*     */   
/*     */   public <E extends Entity, T> void expectEntity(BlockPos pos, EntityType<E> type, Predicate<E> predicate) {
/* 630 */     BlockPos blockPos = getAbsolutePos(pos);
/* 631 */     List<E> list = getWorld().getEntitiesByType((TypeFilter)type, new Box(blockPos), Entity::isAlive);
/* 632 */     if (list.isEmpty()) {
/* 633 */       throw createError(pos, "test.error.expected_entity", new Object[] { type.getName() });
/*     */     }
/* 635 */     for (Entity entity : list) {
/* 636 */       if (!predicate.test((E)entity)) {
/* 637 */         throw createError(entity.getBlockPos(), "test.error.expected_entity_data_predicate", new Object[] { entity.getName() });
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public <E extends Entity, T> void expectEntityWithData(BlockPos pos, EntityType<E> type, Function<? super E, T> entityDataGetter, @Nullable T data) {
/* 644 */     BlockPos blockPos = getAbsolutePos(pos);
/* 645 */     List<E> list = getWorld().getEntitiesByType((TypeFilter)type, new Box(blockPos), Entity::isAlive);
/* 646 */     if (list.isEmpty()) {
/* 647 */       throw createError(pos, "test.error.expected_entity", new Object[] { type.getName() });
/*     */     }
/* 649 */     for (Entity entity : list) {
/* 650 */       T object = entityDataGetter.apply((E)entity);
/* 651 */       if (!Objects.equals(object, data)) {
/* 652 */         throw createError(pos, "test.error.expected_entity_data", new Object[] { data, object });
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public <E extends LivingEntity> void expectEntityHoldingItem(BlockPos pos, EntityType<E> entityType, Item item) {
/* 659 */     BlockPos blockPos = getAbsolutePos(pos);
/* 660 */     List<E> list = getWorld().getEntitiesByType((TypeFilter)entityType, new Box(blockPos), Entity::isAlive);
/* 661 */     if (list.isEmpty()) {
/* 662 */       throw createError(pos, "test.error.expected_entity", new Object[] { entityType.getName() });
/*     */     }
/* 664 */     for (LivingEntity livingEntity : list) {
/* 665 */       if (livingEntity.isHolding(item)) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 670 */     throw createError(pos, "test.error.expected_entity_holding", new Object[] { item.getName() });
/*     */   }
/*     */ 
/*     */   
/*     */   public <E extends Entity & InventoryOwner> void expectEntityWithItem(BlockPos pos, EntityType<E> entityType, Item item) {
/* 675 */     BlockPos blockPos = getAbsolutePos(pos);
/* 676 */     List<E> list = getWorld().getEntitiesByType((TypeFilter)entityType, new Box(blockPos), entity -> ((Entity)entity).isAlive());
/* 677 */     if (list.isEmpty()) {
/* 678 */       throw createError(pos, "test.error.expected_entity", new Object[] { entityType.getName() });
/*     */     }
/* 680 */     for (Entity entity : list) {
/* 681 */       if (((InventoryOwner)entity).getInventory().containsAny(stack -> stack.isOf(item))) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 686 */     throw createError(pos, "test.error.expected_entity_having", new Object[] { item.getName() });
/*     */   }
/*     */ 
/*     */   
/*     */   public void expectEmptyContainer(BlockPos pos) {
/* 691 */     LockableContainerBlockEntity lockableContainerBlockEntity = getBlockEntity(pos, LockableContainerBlockEntity.class);
/* 692 */     if (!lockableContainerBlockEntity.isEmpty()) {
/* 693 */       throw createError(pos, "test.error.expected_empty_container", new Object[0]);
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectContainerWithSingle(BlockPos pos, Item item) {
/* 698 */     LockableContainerBlockEntity lockableContainerBlockEntity = getBlockEntity(pos, LockableContainerBlockEntity.class);
/* 699 */     if (lockableContainerBlockEntity.count(item) != 1) {
/* 700 */       throw createError(pos, "test.error.expected_container_contents_single", new Object[] { item.getName() });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectContainerWith(BlockPos pos, Item item) {
/* 705 */     LockableContainerBlockEntity lockableContainerBlockEntity = getBlockEntity(pos, LockableContainerBlockEntity.class);
/* 706 */     if (lockableContainerBlockEntity.count(item) == 0) {
/* 707 */       throw createError(pos, "test.error.expected_container_contents", new Object[] { item.getName() });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectSameStates(BlockBox checkedBlockBox, BlockPos correctStatePos) {
/* 712 */     BlockPos.stream(checkedBlockBox)
/* 713 */       .forEach(checkedPos -> {
/*     */           BlockPos blockPos2 = blockPos.add(checkedPos.getX() - blockBox.getMinX(), checkedPos.getY() - blockBox.getMinY(), checkedPos.getZ() - blockBox.getMinZ());
/*     */           expectSameStates(checkedPos, blockPos2);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void expectSameStates(BlockPos checkedPos, BlockPos correctStatePos) {
/* 724 */     BlockState blockState = getBlockState(checkedPos);
/* 725 */     BlockState blockState2 = getBlockState(correctStatePos);
/* 726 */     if (blockState != blockState2) {
/* 727 */       throw createError(checkedPos, "test.error.state_not_equal", new Object[] { blockState2, blockState });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectContainerWith(long delay, BlockPos pos, Item item) {
/* 732 */     runAtTick(delay, () -> expectContainerWithSingle(blockPos, item));
/*     */   }
/*     */   
/*     */   public void expectEmptyContainer(long delay, BlockPos pos) {
/* 736 */     runAtTick(delay, () -> expectEmptyContainer(blockPos));
/*     */   }
/*     */   
/*     */   public <E extends Entity, T> void expectEntityWithDataEnd(BlockPos pos, EntityType<E> type, Function<E, T> entityDataGetter, T data) {
/* 740 */     addInstantFinalTask(() -> expectEntityWithData(blockPos, entityType, function, object));
/*     */   }
/*     */   
/*     */   public void expectEntityIn(Entity entity, Box box, Text message) {
/* 744 */     if (!box.contains(getRelative(entity.getPos()))) {
/* 745 */       throw createError(message);
/*     */     }
/*     */   }
/*     */   
/*     */   public <E extends Entity> void testEntity(E entity, Predicate<E> predicate, Text message) {
/* 750 */     if (!predicate.test(entity)) {
/* 751 */       throw createError(entity.getBlockPos(), "test.error.entity_property", new Object[] { entity.getName(), message });
/*     */     }
/*     */   }
/*     */   
/*     */   public <E extends Entity, T> void testEntityProperty(E entity, Function<E, T> propertyGetter, T value, Text message) {
/* 756 */     T object = propertyGetter.apply(entity);
/* 757 */     if (!object.equals(value)) {
/* 758 */       throw createError(entity.getBlockPos(), "test.error.entity_property_details", new Object[] { entity.getName(), message, object, value });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntityHasEffect(LivingEntity entity, RegistryEntry<StatusEffect> effect, int amplifier) {
/* 763 */     StatusEffectInstance statusEffectInstance = entity.getStatusEffect(effect);
/* 764 */     if (statusEffectInstance == null || statusEffectInstance.getAmplifier() != amplifier) {
/* 765 */       throw createError("test.error.expected_entity_effect", new Object[] { entity.getName(), PotionContentsComponent.getEffectText(effect, amplifier) });
/*     */     }
/*     */   }
/*     */   
/*     */   public void expectEntityAtEnd(EntityType<?> type, int x, int y, int z) {
/* 770 */     expectEntityAtEnd(type, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void expectEntityAtEnd(EntityType<?> type, BlockPos pos) {
/* 774 */     addInstantFinalTask(() -> expectEntityAt(entityType, blockPos));
/*     */   }
/*     */   
/*     */   public void dontExpectEntityAtEnd(EntityType<?> type, int x, int y, int z) {
/* 778 */     dontExpectEntityAtEnd(type, new BlockPos(x, y, z));
/*     */   }
/*     */   
/*     */   public void dontExpectEntityAtEnd(EntityType<?> type, BlockPos pos) {
/* 782 */     addInstantFinalTask(() -> dontExpectEntityAt(entityType, blockPos));
/*     */   }
/*     */   
/*     */   public void complete() {
/* 786 */     this.test.completeIfSuccessful();
/*     */   }
/*     */   
/*     */   private void markFinalCause() {
/* 790 */     if (this.hasFinalClause) {
/* 791 */       throw new IllegalStateException("This test already has final clause");
/*     */     }
/* 793 */     this.hasFinalClause = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addFinalTask(Runnable runnable) {
/* 798 */     markFinalCause();
/* 799 */     this.test.createTimedTaskRunner().createAndAdd(0L, runnable).completeIfSuccessful();
/*     */   }
/*     */   
/*     */   public void addInstantFinalTask(Runnable runnable) {
/* 803 */     markFinalCause();
/* 804 */     this.test.createTimedTaskRunner().createAndAdd(runnable).completeIfSuccessful();
/*     */   }
/*     */   
/*     */   public void addFinalTaskWithDuration(int duration, Runnable runnable) {
/* 808 */     markFinalCause();
/* 809 */     this.test.createTimedTaskRunner().createAndAdd(duration, runnable).completeIfSuccessful();
/*     */   }
/*     */   
/*     */   public void runAtTick(long tick, Runnable runnable) {
/* 813 */     this.test.runAtTick(tick, runnable);
/*     */   }
/*     */   
/*     */   public void waitAndRun(long ticks, Runnable runnable) {
/* 817 */     runAtTick(this.test.getTick() + ticks, runnable);
/*     */   }
/*     */   
/*     */   public void forceRandomTick(BlockPos pos) {
/* 821 */     BlockPos blockPos = getAbsolutePos(pos);
/* 822 */     ServerWorld serverWorld = getWorld();
/* 823 */     serverWorld.getBlockState(blockPos).randomTick(serverWorld, blockPos, serverWorld.random);
/*     */   }
/*     */   
/*     */   public void forceScheduledTick(BlockPos pos) {
/* 827 */     BlockPos blockPos = getAbsolutePos(pos);
/* 828 */     ServerWorld serverWorld = getWorld();
/* 829 */     serverWorld.getBlockState(blockPos).scheduledTick(serverWorld, blockPos, serverWorld.random);
/*     */   }
/*     */   
/*     */   public void forceTickIceAndSnow(BlockPos pos) {
/* 833 */     BlockPos blockPos = getAbsolutePos(pos);
/* 834 */     ServerWorld serverWorld = getWorld();
/* 835 */     serverWorld.tickIceAndSnow(blockPos);
/*     */   }
/*     */   
/*     */   public void forceTickIceAndSnow() {
/* 839 */     Box box = getRelativeTestBox();
/* 840 */     int i = (int)Math.floor(box.maxX);
/* 841 */     int j = (int)Math.floor(box.maxZ);
/* 842 */     int k = (int)Math.floor(box.maxY);
/*     */     
/* 844 */     for (int l = (int)Math.floor(box.minX); l < i; l++) {
/* 845 */       for (int m = (int)Math.floor(box.minZ); m < j; m++) {
/* 846 */         forceTickIceAndSnow(new BlockPos(l, k, m));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getRelativeTopY(Heightmap.Type heightmap, int x, int z) {
/* 852 */     BlockPos blockPos = getAbsolutePos(new BlockPos(x, 0, z));
/* 853 */     return getRelativePos(getWorld().getTopPosition(heightmap, blockPos)).getY();
/*     */   }
/*     */   
/*     */   public void throwPositionedException(Text message, BlockPos pos) {
/* 857 */     throw createError(pos, message);
/*     */   }
/*     */   
/*     */   public void throwPositionedException(Text message, Entity entity) {
/* 861 */     throw createError(entity.getBlockPos(), message);
/*     */   }
/*     */   
/*     */   public void throwGameTestException(Text message) {
/* 865 */     throw createError(message);
/*     */   }
/*     */   
/*     */   public void addTask(Runnable task) {
/* 869 */     this.test.createTimedTaskRunner().createAndAdd(task).fail(() -> createError("test.error.fail", new Object[0]));
/*     */   }
/*     */   
/*     */   public void runAtEveryTick(Runnable task) {
/* 873 */     LongStream.range(this.test.getTick(), this.test.getTickLimit()).forEach(tick -> {
/*     */           Objects.requireNonNull(runnable);
/*     */           this.test.runAtTick(tick, runnable::run);
/*     */         }); } public TimedTaskRunner createTimedTaskRunner() {
/* 877 */     return this.test.createTimedTaskRunner();
/*     */   }
/*     */   
/*     */   public BlockPos getAbsolutePos(BlockPos pos) {
/* 881 */     BlockPos blockPos = this.test.getOrigin();
/* 882 */     BlockPos blockPos2 = blockPos.add((Vec3i)pos);
/* 883 */     return StructureTemplate.transformAround(blockPos2, BlockMirror.NONE, this.test.getRotation(), blockPos);
/*     */   }
/*     */   
/*     */   public BlockPos getRelativePos(BlockPos pos) {
/* 887 */     BlockPos blockPos = this.test.getOrigin();
/* 888 */     BlockRotation blockRotation = this.test.getRotation().rotate(BlockRotation.CLOCKWISE_180);
/* 889 */     BlockPos blockPos2 = StructureTemplate.transformAround(pos, BlockMirror.NONE, blockRotation, blockPos);
/* 890 */     return blockPos2.subtract((Vec3i)blockPos);
/*     */   }
/*     */   
/*     */   public Box getAbsolute(Box box) {
/* 894 */     Vec3d vec3d = getAbsolute(box.getMinPos());
/* 895 */     Vec3d vec3d2 = getAbsolute(box.getMaxPos());
/* 896 */     return new Box(vec3d, vec3d2);
/*     */   }
/*     */   
/*     */   public Box getRelative(Box box) {
/* 900 */     Vec3d vec3d = getRelative(box.getMinPos());
/* 901 */     Vec3d vec3d2 = getRelative(box.getMaxPos());
/* 902 */     return new Box(vec3d, vec3d2);
/*     */   }
/*     */   
/*     */   public Vec3d getAbsolute(Vec3d pos) {
/* 906 */     Vec3d vec3d = Vec3d.of((Vec3i)this.test.getOrigin());
/* 907 */     return StructureTemplate.transformAround(vec3d.add(pos), BlockMirror.NONE, this.test.getRotation(), this.test.getOrigin());
/*     */   }
/*     */   
/*     */   public Vec3d getRelative(Vec3d pos) {
/* 911 */     Vec3d vec3d = Vec3d.of((Vec3i)this.test.getOrigin());
/* 912 */     return StructureTemplate.transformAround(pos.subtract(vec3d), BlockMirror.NONE, this.test.getRotation(), this.test.getOrigin());
/*     */   }
/*     */   
/*     */   public BlockRotation getRotation() {
/* 916 */     return this.test.getRotation();
/*     */   }
/*     */   
/*     */   public void assertTrue(boolean condition, Text message) {
/* 920 */     if (!condition) {
/* 921 */       throw createError(message);
/*     */     }
/*     */   }
/*     */   
/*     */   public <N> void assertEquals(N expected, N value, Text message) {
/* 926 */     if (!expected.equals(value)) {
/* 927 */       throw createError("test.error.value_not_equal", new Object[] { message, expected, value });
/*     */     }
/*     */   }
/*     */   
/*     */   public void assertFalse(boolean condition, Text message) {
/* 932 */     assertTrue(!condition, message);
/*     */   }
/*     */   
/*     */   public long getTick() {
/* 936 */     return this.test.getTick();
/*     */   }
/*     */   
/*     */   public Box getTestBox() {
/* 940 */     return this.test.getBoundingBox();
/*     */   }
/*     */   
/*     */   private Box getRelativeTestBox() {
/* 944 */     Box box = this.test.getBoundingBox();
/* 945 */     BlockRotation blockRotation = this.test.getRotation();
/* 946 */     switch (null.field_53733[blockRotation.ordinal()]) {
/*     */       case 1:
/*     */       case 2:
/* 949 */         return new Box(0.0D, 0.0D, 0.0D, box.getLengthZ(), box.getLengthY(), box.getLengthX());
/*     */     } 
/* 951 */     return new Box(0.0D, 0.0D, 0.0D, box.getLengthX(), box.getLengthY(), box.getLengthZ());
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachRelativePos(Consumer<BlockPos> posConsumer) {
/* 956 */     Box box = getRelativeTestBox().shrink(1.0D, 1.0D, 1.0D);
/* 957 */     BlockPos.Mutable.stream(box).forEach(posConsumer);
/*     */   }
/*     */   
/*     */   public void forEachRemainingTick(Runnable runnable) {
/* 961 */     LongStream.range(this.test.getTick(), this.test.getTickLimit()).forEach(tick -> {
/*     */           Objects.requireNonNull(runnable);
/*     */           this.test.runAtTick(tick, runnable::run);
/*     */         }); } public void useStackOnBlock(PlayerEntity player, ItemStack stack, BlockPos pos, Direction direction) {
/* 965 */     BlockPos blockPos = getAbsolutePos(pos.offset(direction));
/* 966 */     BlockHitResult blockHitResult = new BlockHitResult(Vec3d.ofCenter((Vec3i)blockPos), direction, blockPos, false);
/* 967 */     ItemUsageContext itemUsageContext = new ItemUsageContext(player, Hand.MAIN_HAND, blockHitResult);
/* 968 */     stack.useOnBlock(itemUsageContext);
/*     */   }
/*     */   
/*     */   public void setBiome(RegistryKey<Biome> biome) {
/* 972 */     Box box = getTestBox();
/* 973 */     BlockPos blockPos = BlockPos.ofFloored(box.minX, box.minY, box.minZ);
/* 974 */     BlockPos blockPos2 = BlockPos.ofFloored(box.maxX, box.maxY, box.maxZ);
/*     */     
/* 976 */     Either<Integer, CommandSyntaxException> either = FillBiomeCommand.fillBiome(getWorld(), blockPos, blockPos2, (RegistryEntry)getWorld().getRegistryManager().getOrThrow(RegistryKeys.BIOME).getOrThrow(biome));
/*     */     
/* 978 */     if (either.right().isPresent())
/* 979 */       throw createError("test.error.set_biome", new Object[0]); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */