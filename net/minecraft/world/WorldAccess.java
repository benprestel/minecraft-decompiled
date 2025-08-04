/*     */ package net.minecraft.world;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.block.NeighborUpdater;
/*     */ import net.minecraft.world.chunk.ChunkManager;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.OrderedTick;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import net.minecraft.world.tick.TickPriority;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface WorldAccess extends RegistryWorldView, LunarWorldView, ScheduledTickView {
/*     */   default long getLunarTime() {
/*  28 */     return getLevelProperties().getTimeOfDay();
/*     */   }
/*     */ 
/*     */   
/*     */   long getTickOrder();
/*     */   
/*     */   default <T> OrderedTick<T> createOrderedTick(BlockPos pos, T type, int delay, TickPriority priority) {
/*  35 */     return new OrderedTick(type, pos, getLevelProperties().getTime() + delay, priority, getTickOrder());
/*     */   }
/*     */ 
/*     */   
/*     */   default <T> OrderedTick<T> createOrderedTick(BlockPos pos, T type, int delay) {
/*  40 */     return new OrderedTick(type, pos, getLevelProperties().getTime() + delay, getTickOrder());
/*     */   }
/*     */   
/*     */   WorldProperties getLevelProperties();
/*     */   
/*     */   LocalDifficulty getLocalDifficulty(BlockPos paramBlockPos);
/*     */   
/*     */   @Nullable
/*     */   MinecraftServer getServer();
/*     */   
/*     */   default Difficulty getDifficulty() {
/*  51 */     return getLevelProperties().getDifficulty();
/*     */   }
/*     */ 
/*     */   
/*     */   ChunkManager getChunkManager();
/*     */   
/*     */   default boolean isChunkLoaded(int chunkX, int chunkZ) {
/*  58 */     return getChunkManager().isChunkLoaded(chunkX, chunkZ);
/*     */   }
/*     */ 
/*     */   
/*     */   Random getRandom();
/*     */ 
/*     */   
/*     */   default void updateNeighbors(BlockPos pos, Block block) {}
/*     */ 
/*     */   
/*     */   default void replaceWithStateForNeighborUpdate(Direction direction, BlockPos pos, BlockPos neighborPos, BlockState neighborState, int flags, int maxUpdateDepth) {
/*  69 */     NeighborUpdater.replaceWithStateForNeighborUpdate(this, direction, pos, neighborPos, neighborState, flags, maxUpdateDepth - 1);
/*     */   }
/*     */   
/*     */   default void playSound(@Nullable Entity source, BlockPos pos, SoundEvent sound, SoundCategory category) {
/*  73 */     playSound(source, pos, sound, category, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void playSound(@Nullable Entity paramEntity, BlockPos paramBlockPos, SoundEvent paramSoundEvent, SoundCategory paramSoundCategory, float paramFloat1, float paramFloat2);
/*     */ 
/*     */ 
/*     */   
/*     */   void addParticleClient(ParticleEffect paramParticleEffect, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6);
/*     */ 
/*     */   
/*     */   void syncWorldEvent(@Nullable Entity paramEntity, int paramInt1, BlockPos paramBlockPos, int paramInt2);
/*     */ 
/*     */   
/*     */   default void syncWorldEvent(int eventId, BlockPos pos, int data) {
/*  89 */     syncWorldEvent(null, eventId, pos, data);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void emitGameEvent(RegistryEntry<GameEvent> paramRegistryEntry, Vec3d paramVec3d, GameEvent.Emitter paramEmitter);
/*     */ 
/*     */   
/*     */   default void emitGameEvent(@Nullable Entity entity, RegistryEntry<GameEvent> event, Vec3d pos) {
/*  98 */     emitGameEvent(event, pos, new GameEvent.Emitter(entity, null));
/*     */   }
/*     */   
/*     */   default void emitGameEvent(@Nullable Entity entity, RegistryEntry<GameEvent> event, BlockPos pos) {
/* 102 */     emitGameEvent(event, pos, new GameEvent.Emitter(entity, null));
/*     */   }
/*     */   
/*     */   default void emitGameEvent(RegistryEntry<GameEvent> event, BlockPos pos, GameEvent.Emitter emitter) {
/* 106 */     emitGameEvent(event, Vec3d.ofCenter((Vec3i)pos), emitter);
/*     */   }
/*     */   
/*     */   default void emitGameEvent(RegistryKey<GameEvent> event, BlockPos pos, GameEvent.Emitter emitter) {
/* 110 */     emitGameEvent((RegistryEntry<GameEvent>)getRegistryManager().getOrThrow(RegistryKeys.GAME_EVENT).getOrThrow(event), pos, emitter);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\WorldAccess.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */