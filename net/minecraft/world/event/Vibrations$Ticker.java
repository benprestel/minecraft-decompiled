/*     */ package net.minecraft.world.event;
/*     */ 
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.VibrationParticleEffect;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.listener.Vibration;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Ticker
/*     */ {
/*     */   static void tick(World world, Vibrations.ListenerData listenerData, Vibrations.Callback callback) {
/*     */     ServerWorld serverWorld;
/* 247 */     if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 248 */      if (listenerData.vibration == null) {
/* 249 */       tryListen(serverWorld, listenerData, callback);
/*     */     }
/*     */     
/* 252 */     if (listenerData.vibration == null)
/* 253 */       return;  boolean bl = (listenerData.getDelay() > 0);
/* 254 */     spawnVibrationParticle(serverWorld, listenerData, callback);
/* 255 */     listenerData.tickDelay();
/* 256 */     if (listenerData.getDelay() <= 0) {
/* 257 */       bl = accept(serverWorld, listenerData, callback, listenerData.vibration);
/*     */     }
/*     */     
/* 260 */     if (bl) {
/* 261 */       callback.onListen();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void tryListen(ServerWorld world, Vibrations.ListenerData listenerData, Vibrations.Callback callback) {
/* 268 */     listenerData.getSelector().getVibrationToTick(world.getTime()).ifPresent(vibration -> {
/*     */           listenerData.setVibration(vibration);
/*     */           Vec3d vec3d = vibration.pos();
/*     */           listenerData.setDelay(callback.getDelay(vibration.distance()));
/*     */           serverWorld.spawnParticles((ParticleEffect)new VibrationParticleEffect(callback.getPositionSource(), listenerData.getDelay()), vec3d.x, vec3d.y, vec3d.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
/*     */           callback.onListen();
/*     */           listenerData.getSelector().clear();
/*     */         });
/*     */   }
/*     */   
/*     */   private static void spawnVibrationParticle(ServerWorld world, Vibrations.ListenerData listenerData, Vibrations.Callback callback) {
/* 279 */     if (!listenerData.shouldSpawnParticle())
/* 280 */       return;  if (listenerData.vibration == null) {
/* 281 */       listenerData.setSpawnParticle(false); return;
/*     */     } 
/* 283 */     Vec3d vec3d = listenerData.vibration.pos();
/* 284 */     PositionSource positionSource = callback.getPositionSource();
/* 285 */     Vec3d vec3d2 = positionSource.getPos((World)world).orElse(vec3d);
/* 286 */     int i = listenerData.getDelay();
/* 287 */     int j = callback.getDelay(listenerData.vibration.distance());
/* 288 */     double d = 1.0D - i / j;
/* 289 */     double e = MathHelper.lerp(d, vec3d.x, vec3d2.x);
/* 290 */     double f = MathHelper.lerp(d, vec3d.y, vec3d2.y);
/* 291 */     double g = MathHelper.lerp(d, vec3d.z, vec3d2.z);
/* 292 */     boolean bl = (world.spawnParticles((ParticleEffect)new VibrationParticleEffect(positionSource, i), e, f, g, 1, 0.0D, 0.0D, 0.0D, 0.0D) > 0);
/* 293 */     if (bl) {
/* 294 */       listenerData.setSpawnParticle(false);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean accept(ServerWorld world, Vibrations.ListenerData listenerData, Vibrations.Callback callback, Vibration vibration) {
/* 301 */     BlockPos blockPos = BlockPos.ofFloored((Position)vibration.pos());
/* 302 */     BlockPos blockPos2 = callback.getPositionSource().getPos((World)world).<BlockPos>map(BlockPos::ofFloored).orElse(blockPos);
/* 303 */     if (callback.requiresTickingChunksAround() && !areChunksTickingAround((World)world, blockPos2)) {
/* 304 */       return false;
/*     */     }
/* 306 */     callback.accept(world, blockPos, vibration
/*     */ 
/*     */         
/* 309 */         .gameEvent(), vibration
/* 310 */         .getEntity(world).orElse(null), vibration
/* 311 */         .getOwner(world).orElse(null), 
/* 312 */         Vibrations.VibrationListener.getTravelDelay(blockPos, blockPos2));
/*     */     
/* 314 */     listenerData.setVibration(null);
/* 315 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean areChunksTickingAround(World world, BlockPos pos) {
/* 320 */     ChunkPos chunkPos = new ChunkPos(pos);
/*     */     
/* 322 */     for (int i = chunkPos.x - 1; i <= chunkPos.x + 1; i++) {
/* 323 */       for (int j = chunkPos.z - 1; j <= chunkPos.z + 1; j++) {
/* 324 */         if (!world.shouldTickBlocksInChunk(ChunkPos.toLong(i, j)) || world.getChunkManager().getWorldChunk(i, j) == null) {
/* 325 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 330 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\Vibrations$Ticker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */