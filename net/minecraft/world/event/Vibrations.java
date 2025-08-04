/*     */ package net.minecraft.world.event;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.ToIntFunction;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.VibrationParticleEffect;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.GameEventTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.BlockStateRaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ import net.minecraft.world.event.listener.Vibration;
/*     */ import net.minecraft.world.event.listener.VibrationSelector;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Vibrations
/*     */ {
/*     */   public static final List<RegistryKey<GameEvent>> RESONATIONS = List.of((RegistryKey<GameEvent>[])new RegistryKey[] { 
/*     */         GameEvent.RESONATE_1.registryKey(), GameEvent.RESONATE_2.registryKey(), GameEvent.RESONATE_3.registryKey(), GameEvent.RESONATE_4.registryKey(), GameEvent.RESONATE_5.registryKey(), GameEvent.RESONATE_6.registryKey(), GameEvent.RESONATE_7.registryKey(), GameEvent.RESONATE_8.registryKey(), GameEvent.RESONATE_9.registryKey(), GameEvent.RESONATE_10.registryKey(), 
/*     */         GameEvent.RESONATE_11.registryKey(), GameEvent.RESONATE_12.registryKey(), GameEvent.RESONATE_13.registryKey(), GameEvent.RESONATE_14.registryKey(), GameEvent.RESONATE_15.registryKey() });
/*     */   public static final int DEFAULT_FREQUENCY = 0;
/*     */   public static final ToIntFunction<RegistryKey<GameEvent>> FREQUENCIES;
/*     */   
/*     */   static int getFrequency(RegistryEntry<GameEvent> gameEvent) {
/* 106 */     return ((Integer)gameEvent.getKey().map(Vibrations::getFrequency).orElse(Integer.valueOf(0))).intValue();
/*     */   }
/*     */   
/*     */   static int getFrequency(RegistryKey<GameEvent> gameEvent) {
/* 110 */     return FREQUENCIES.applyAsInt(gameEvent);
/*     */   }
/*     */   
/*     */   static RegistryKey<GameEvent> getResonation(int frequency) {
/* 114 */     return RESONATIONS.get(frequency - 1);
/*     */   }
/*     */   
/*     */   static int getSignalStrength(float distance, int range) {
/* 118 */     double d = 15.0D / range;
/* 119 */     return Math.max(1, 15 - MathHelper.floor(d * distance));
/*     */   } ListenerData getVibrationListenerData(); Callback getVibrationCallback(); static { FREQUENCIES = (ToIntFunction<RegistryKey<GameEvent>>)Util.make(new Reference2IntOpenHashMap(), frequencies -> {
/*     */           frequencies.defaultReturnValue(0); frequencies.put(GameEvent.STEP.registryKey(), 1); frequencies.put(GameEvent.SWIM.registryKey(), 1); frequencies.put(GameEvent.FLAP.registryKey(), 1); frequencies.put(GameEvent.PROJECTILE_LAND.registryKey(), 2); frequencies.put(GameEvent.HIT_GROUND.registryKey(), 2); frequencies.put(GameEvent.SPLASH.registryKey(), 2); frequencies.put(GameEvent.ITEM_INTERACT_FINISH.registryKey(), 3); frequencies.put(GameEvent.PROJECTILE_SHOOT.registryKey(), 3); frequencies.put(GameEvent.INSTRUMENT_PLAY.registryKey(), 3); frequencies.put(GameEvent.ENTITY_ACTION.registryKey(), 4); frequencies.put(GameEvent.ELYTRA_GLIDE.registryKey(), 4); frequencies.put(GameEvent.UNEQUIP.registryKey(), 4); frequencies.put(GameEvent.ENTITY_DISMOUNT.registryKey(), 5); frequencies.put(GameEvent.EQUIP.registryKey(), 5); frequencies.put(GameEvent.ENTITY_INTERACT.registryKey(), 6); frequencies.put(GameEvent.SHEAR.registryKey(), 6); frequencies.put(GameEvent.ENTITY_MOUNT.registryKey(), 6); frequencies.put(GameEvent.ENTITY_DAMAGE.registryKey(), 7); frequencies.put(GameEvent.DRINK.registryKey(), 8); frequencies.put(GameEvent.EAT.registryKey(), 8); frequencies.put(GameEvent.CONTAINER_CLOSE.registryKey(), 9); frequencies.put(GameEvent.BLOCK_CLOSE.registryKey(), 9); frequencies.put(GameEvent.BLOCK_DEACTIVATE.registryKey(), 9); frequencies.put(GameEvent.BLOCK_DETACH.registryKey(), 9); frequencies.put(GameEvent.CONTAINER_OPEN.registryKey(), 10); frequencies.put(GameEvent.BLOCK_OPEN.registryKey(), 10);
/*     */           frequencies.put(GameEvent.BLOCK_ACTIVATE.registryKey(), 10);
/*     */           frequencies.put(GameEvent.BLOCK_ATTACH.registryKey(), 10);
/*     */           frequencies.put(GameEvent.PRIME_FUSE.registryKey(), 10);
/*     */           frequencies.put(GameEvent.NOTE_BLOCK_PLAY.registryKey(), 10);
/*     */           frequencies.put(GameEvent.BLOCK_CHANGE.registryKey(), 11);
/*     */           frequencies.put(GameEvent.BLOCK_DESTROY.registryKey(), 12);
/*     */           frequencies.put(GameEvent.FLUID_PICKUP.registryKey(), 12);
/*     */           frequencies.put(GameEvent.BLOCK_PLACE.registryKey(), 13);
/*     */           frequencies.put(GameEvent.FLUID_PLACE.registryKey(), 13);
/*     */           frequencies.put(GameEvent.ENTITY_PLACE.registryKey(), 14);
/*     */           frequencies.put(GameEvent.LIGHTNING_STRIKE.registryKey(), 14);
/*     */           frequencies.put(GameEvent.TELEPORT.registryKey(), 14);
/*     */           frequencies.put(GameEvent.ENTITY_DIE.registryKey(), 15);
/*     */           frequencies.put(GameEvent.EXPLODE.registryKey(), 15);
/*     */           for (int i = 1; i <= 15; i++)
/*     */             frequencies.put(getResonation(i), i); 
/* 138 */         }); } public static interface Callback { int getRange(); PositionSource getPositionSource(); default TagKey<GameEvent> getTag() { return GameEventTags.VIBRATIONS; }
/*     */      boolean accepts(ServerWorld param1ServerWorld, BlockPos param1BlockPos, RegistryEntry<GameEvent> param1RegistryEntry, GameEvent.Emitter param1Emitter);
/*     */     void accept(ServerWorld param1ServerWorld, BlockPos param1BlockPos, RegistryEntry<GameEvent> param1RegistryEntry, @Nullable Entity param1Entity1, @Nullable Entity param1Entity2, float param1Float);
/*     */     default boolean triggersAvoidCriterion() {
/* 142 */       return false;
/*     */     }
/*     */     
/*     */     default boolean requiresTickingChunksAround() {
/* 146 */       return false;
/*     */     }
/*     */     
/*     */     default int getDelay(float distance) {
/* 150 */       return MathHelper.floor(distance);
/*     */     }
/*     */     
/*     */     default boolean canAccept(RegistryEntry<GameEvent> gameEvent, GameEvent.Emitter emitter) {
/* 154 */       if (!gameEvent.isIn(getTag())) {
/* 155 */         return false;
/*     */       }
/* 157 */       Entity entity = emitter.sourceEntity();
/* 158 */       if (entity != null) {
/* 159 */         if (entity.isSpectator()) {
/* 160 */           return false;
/*     */         }
/*     */         
/* 163 */         if (entity.bypassesSteppingEffects() && gameEvent.isIn(GameEventTags.IGNORE_VIBRATIONS_SNEAKING)) {
/* 164 */           if (triggersAvoidCriterion() && entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 165 */             Criteria.AVOID_VIBRATION.trigger(serverPlayerEntity); }
/*     */ 
/*     */           
/* 168 */           return false;
/*     */         } 
/*     */         
/* 171 */         if (entity.occludeVibrationSignals()) {
/* 172 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 176 */       return (emitter.affectedState() != null) ? (!emitter.affectedState().isIn(BlockTags.DAMPENS_VIBRATIONS)) : true;
/*     */     }
/*     */     default void onListen() {} }
/*     */   public static final class ListenerData { public static Codec<ListenerData> CODEC; public static final String LISTENER_NBT_KEY = "listener"; @Nullable
/*     */     Vibration vibration;
/*     */     private int delay;
/*     */     final VibrationSelector vibrationSelector;
/*     */     private boolean spawnParticle;
/*     */     
/*     */     static {
/* 186 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Vibration.CODEC.lenientOptionalFieldOf("event").forGetter(()), (App)VibrationSelector.CODEC.fieldOf("selector").forGetter(ListenerData::getSelector), (App)Codecs.NON_NEGATIVE_INT.fieldOf("event_delay").orElse(Integer.valueOf(0)).forGetter(ListenerData::getDelay)).apply((Applicative)instance, ()));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private ListenerData(@Nullable Vibration vibration, VibrationSelector vibrationSelector, int delay, boolean spawnParticle) {
/* 201 */       this.vibration = vibration;
/* 202 */       this.delay = delay;
/* 203 */       this.vibrationSelector = vibrationSelector;
/* 204 */       this.spawnParticle = spawnParticle;
/*     */     }
/*     */     
/*     */     public ListenerData() {
/* 208 */       this(null, new VibrationSelector(), 0, false);
/*     */     }
/*     */     
/*     */     public VibrationSelector getSelector() {
/* 212 */       return this.vibrationSelector;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public Vibration getVibration() {
/* 217 */       return this.vibration;
/*     */     }
/*     */     
/*     */     public void setVibration(@Nullable Vibration vibration) {
/* 221 */       this.vibration = vibration;
/*     */     }
/*     */     
/*     */     public int getDelay() {
/* 225 */       return this.delay;
/*     */     }
/*     */     
/*     */     public void setDelay(int delay) {
/* 229 */       this.delay = delay;
/*     */     }
/*     */     
/*     */     public void tickDelay() {
/* 233 */       this.delay = Math.max(0, this.delay - 1);
/*     */     }
/*     */     
/*     */     public boolean shouldSpawnParticle() {
/* 237 */       return this.spawnParticle;
/*     */     }
/*     */     
/*     */     public void setSpawnParticle(boolean spawnParticle) {
/* 241 */       this.spawnParticle = spawnParticle;
/*     */     } }
/*     */   
/*     */   public static interface Ticker {
/*     */     static void tick(World world, Vibrations.ListenerData listenerData, Vibrations.Callback callback) {
/*     */       ServerWorld serverWorld;
/* 247 */       if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 248 */        if (listenerData.vibration == null) {
/* 249 */         tryListen(serverWorld, listenerData, callback);
/*     */       }
/*     */       
/* 252 */       if (listenerData.vibration == null)
/* 253 */         return;  boolean bl = (listenerData.getDelay() > 0);
/* 254 */       spawnVibrationParticle(serverWorld, listenerData, callback);
/* 255 */       listenerData.tickDelay();
/* 256 */       if (listenerData.getDelay() <= 0) {
/* 257 */         bl = accept(serverWorld, listenerData, callback, listenerData.vibration);
/*     */       }
/*     */       
/* 260 */       if (bl) {
/* 261 */         callback.onListen();
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static void tryListen(ServerWorld world, Vibrations.ListenerData listenerData, Vibrations.Callback callback) {
/* 268 */       listenerData.getSelector().getVibrationToTick(world.getTime()).ifPresent(vibration -> {
/*     */             listenerData.setVibration(vibration);
/*     */             Vec3d vec3d = vibration.pos();
/*     */             listenerData.setDelay(callback.getDelay(vibration.distance()));
/*     */             serverWorld.spawnParticles((ParticleEffect)new VibrationParticleEffect(callback.getPositionSource(), listenerData.getDelay()), vec3d.x, vec3d.y, vec3d.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
/*     */             callback.onListen();
/*     */             listenerData.getSelector().clear();
/*     */           });
/*     */     }
/*     */     
/*     */     private static void spawnVibrationParticle(ServerWorld world, Vibrations.ListenerData listenerData, Vibrations.Callback callback) {
/* 279 */       if (!listenerData.shouldSpawnParticle())
/* 280 */         return;  if (listenerData.vibration == null) {
/* 281 */         listenerData.setSpawnParticle(false); return;
/*     */       } 
/* 283 */       Vec3d vec3d = listenerData.vibration.pos();
/* 284 */       PositionSource positionSource = callback.getPositionSource();
/* 285 */       Vec3d vec3d2 = positionSource.getPos((World)world).orElse(vec3d);
/* 286 */       int i = listenerData.getDelay();
/* 287 */       int j = callback.getDelay(listenerData.vibration.distance());
/* 288 */       double d = 1.0D - i / j;
/* 289 */       double e = MathHelper.lerp(d, vec3d.x, vec3d2.x);
/* 290 */       double f = MathHelper.lerp(d, vec3d.y, vec3d2.y);
/* 291 */       double g = MathHelper.lerp(d, vec3d.z, vec3d2.z);
/* 292 */       boolean bl = (world.spawnParticles((ParticleEffect)new VibrationParticleEffect(positionSource, i), e, f, g, 1, 0.0D, 0.0D, 0.0D, 0.0D) > 0);
/* 293 */       if (bl) {
/* 294 */         listenerData.setSpawnParticle(false);
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static boolean accept(ServerWorld world, Vibrations.ListenerData listenerData, Vibrations.Callback callback, Vibration vibration) {
/* 301 */       BlockPos blockPos = BlockPos.ofFloored((Position)vibration.pos());
/* 302 */       BlockPos blockPos2 = callback.getPositionSource().getPos((World)world).<BlockPos>map(BlockPos::ofFloored).orElse(blockPos);
/* 303 */       if (callback.requiresTickingChunksAround() && !areChunksTickingAround((World)world, blockPos2)) {
/* 304 */         return false;
/*     */       }
/* 306 */       callback.accept(world, blockPos, vibration
/*     */ 
/*     */           
/* 309 */           .gameEvent(), vibration
/* 310 */           .getEntity(world).orElse(null), vibration
/* 311 */           .getOwner(world).orElse(null), 
/* 312 */           Vibrations.VibrationListener.getTravelDelay(blockPos, blockPos2));
/*     */       
/* 314 */       listenerData.setVibration(null);
/* 315 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     private static boolean areChunksTickingAround(World world, BlockPos pos) {
/* 320 */       ChunkPos chunkPos = new ChunkPos(pos);
/*     */       
/* 322 */       for (int i = chunkPos.x - 1; i <= chunkPos.x + 1; i++) {
/* 323 */         for (int j = chunkPos.z - 1; j <= chunkPos.z + 1; j++) {
/* 324 */           if (!world.shouldTickBlocksInChunk(ChunkPos.toLong(i, j)) || world.getChunkManager().getWorldChunk(i, j) == null) {
/* 325 */             return false;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 330 */       return true;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class VibrationListener implements GameEventListener {
/*     */     private final Vibrations receiver;
/*     */     
/*     */     public VibrationListener(Vibrations receiver) {
/* 338 */       this.receiver = receiver;
/*     */     }
/*     */ 
/*     */     
/*     */     public PositionSource getPositionSource() {
/* 343 */       return this.receiver.getVibrationCallback().getPositionSource();
/*     */     }
/*     */ 
/*     */     
/*     */     public int getRange() {
/* 348 */       return this.receiver.getVibrationCallback().getRange();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean listen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) {
/* 353 */       Vibrations.ListenerData listenerData = this.receiver.getVibrationListenerData();
/* 354 */       Vibrations.Callback callback = this.receiver.getVibrationCallback();
/* 355 */       if (listenerData.getVibration() != null)
/* 356 */         return false; 
/* 357 */       if (!callback.canAccept(event, emitter)) {
/* 358 */         return false;
/*     */       }
/* 360 */       Optional<Vec3d> optional = callback.getPositionSource().getPos((World)world);
/* 361 */       if (optional.isEmpty()) {
/* 362 */         return false;
/*     */       }
/* 364 */       Vec3d vec3d = optional.get();
/* 365 */       if (!callback.accepts(world, BlockPos.ofFloored((Position)emitterPos), event, emitter))
/* 366 */         return false; 
/* 367 */       if (isOccluded((World)world, emitterPos, vec3d)) {
/* 368 */         return false;
/*     */       }
/* 370 */       listen(world, listenerData, event, emitter, emitterPos, vec3d);
/* 371 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void forceListen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) {
/* 382 */       this.receiver.getVibrationCallback().getPositionSource().getPos((World)world).ifPresent(pos -> listen(serverWorld, this.receiver.getVibrationListenerData(), registryEntry, emitter, vec3d, pos));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private void listen(ServerWorld world, Vibrations.ListenerData listenerData, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos, Vec3d listenerPos) {
/* 388 */       listenerData.vibrationSelector.tryAccept(new Vibration(event, (float)emitterPos.distanceTo(listenerPos), emitterPos, emitter.sourceEntity()), world.getTime());
/*     */     }
/*     */ 
/*     */     
/*     */     public static float getTravelDelay(BlockPos emitterPos, BlockPos listenerPos) {
/* 393 */       return (float)Math.sqrt(emitterPos.getSquaredDistance((Vec3i)listenerPos));
/*     */     }
/*     */     
/*     */     private static boolean isOccluded(World world, Vec3d emitterPos, Vec3d listenerPos) {
/* 397 */       Vec3d vec3d = new Vec3d(MathHelper.floor(emitterPos.x) + 0.5D, MathHelper.floor(emitterPos.y) + 0.5D, MathHelper.floor(emitterPos.z) + 0.5D);
/* 398 */       Vec3d vec3d2 = new Vec3d(MathHelper.floor(listenerPos.x) + 0.5D, MathHelper.floor(listenerPos.y) + 0.5D, MathHelper.floor(listenerPos.z) + 0.5D);
/*     */       
/* 400 */       for (Direction direction : Direction.values()) {
/* 401 */         Vec3d vec3d3 = vec3d.offset(direction, 9.999999747378752E-6D);
/* 402 */         if (world.raycast(new BlockStateRaycastContext(vec3d3, vec3d2, state -> state.isIn(BlockTags.OCCLUDES_VIBRATION_SIGNALS))).getType() != HitResult.Type.BLOCK)
/*     */         {
/* 404 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 408 */       return true;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\Vibrations.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */