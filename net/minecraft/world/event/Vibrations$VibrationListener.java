/*     */ package net.minecraft.world.event;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.BlockStateRaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VibrationListener
/*     */   implements GameEventListener
/*     */ {
/*     */   private final Vibrations receiver;
/*     */   
/*     */   public VibrationListener(Vibrations receiver) {
/* 338 */     this.receiver = receiver;
/*     */   }
/*     */ 
/*     */   
/*     */   public PositionSource getPositionSource() {
/* 343 */     return this.receiver.getVibrationCallback().getPositionSource();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRange() {
/* 348 */     return this.receiver.getVibrationCallback().getRange();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean listen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) {
/* 353 */     Vibrations.ListenerData listenerData = this.receiver.getVibrationListenerData();
/* 354 */     Vibrations.Callback callback = this.receiver.getVibrationCallback();
/* 355 */     if (listenerData.getVibration() != null)
/* 356 */       return false; 
/* 357 */     if (!callback.canAccept(event, emitter)) {
/* 358 */       return false;
/*     */     }
/* 360 */     Optional<Vec3d> optional = callback.getPositionSource().getPos((World)world);
/* 361 */     if (optional.isEmpty()) {
/* 362 */       return false;
/*     */     }
/* 364 */     Vec3d vec3d = optional.get();
/* 365 */     if (!callback.accepts(world, BlockPos.ofFloored((Position)emitterPos), event, emitter))
/* 366 */       return false; 
/* 367 */     if (isOccluded((World)world, emitterPos, vec3d)) {
/* 368 */       return false;
/*     */     }
/* 370 */     listen(world, listenerData, event, emitter, emitterPos, vec3d);
/* 371 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void forceListen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) {
/* 382 */     this.receiver.getVibrationCallback().getPositionSource().getPos((World)world).ifPresent(pos -> listen(serverWorld, this.receiver.getVibrationListenerData(), registryEntry, emitter, vec3d, pos));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void listen(ServerWorld world, Vibrations.ListenerData listenerData, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos, Vec3d listenerPos) {
/* 388 */     listenerData.vibrationSelector.tryAccept(new Vibration(event, (float)emitterPos.distanceTo(listenerPos), emitterPos, emitter.sourceEntity()), world.getTime());
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getTravelDelay(BlockPos emitterPos, BlockPos listenerPos) {
/* 393 */     return (float)Math.sqrt(emitterPos.getSquaredDistance((Vec3i)listenerPos));
/*     */   }
/*     */   
/*     */   private static boolean isOccluded(World world, Vec3d emitterPos, Vec3d listenerPos) {
/* 397 */     Vec3d vec3d = new Vec3d(MathHelper.floor(emitterPos.x) + 0.5D, MathHelper.floor(emitterPos.y) + 0.5D, MathHelper.floor(emitterPos.z) + 0.5D);
/* 398 */     Vec3d vec3d2 = new Vec3d(MathHelper.floor(listenerPos.x) + 0.5D, MathHelper.floor(listenerPos.y) + 0.5D, MathHelper.floor(listenerPos.z) + 0.5D);
/*     */     
/* 400 */     for (Direction direction : Direction.values()) {
/* 401 */       Vec3d vec3d3 = vec3d.offset(direction, 9.999999747378752E-6D);
/* 402 */       if (world.raycast(new BlockStateRaycastContext(vec3d3, vec3d2, state -> state.isIn(BlockTags.OCCLUDES_VIBRATION_SIGNALS))).getType() != HitResult.Type.BLOCK)
/*     */       {
/* 404 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 408 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\Vibrations$VibrationListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */