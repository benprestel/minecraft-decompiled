/*     */ package net.minecraft.world.event;
/*     */ 
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.GameEventTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Callback
/*     */ {
/*     */   int getRange();
/*     */   
/*     */   PositionSource getPositionSource();
/*     */   
/*     */   boolean accepts(ServerWorld paramServerWorld, BlockPos paramBlockPos, RegistryEntry<GameEvent> paramRegistryEntry, GameEvent.Emitter paramEmitter);
/*     */   
/*     */   void accept(ServerWorld paramServerWorld, BlockPos paramBlockPos, RegistryEntry<GameEvent> paramRegistryEntry, @Nullable Entity paramEntity1, @Nullable Entity paramEntity2, float paramFloat);
/*     */   
/*     */   default TagKey<GameEvent> getTag() {
/* 138 */     return GameEventTags.VIBRATIONS;
/*     */   }
/*     */   
/*     */   default boolean triggersAvoidCriterion() {
/* 142 */     return false;
/*     */   }
/*     */   
/*     */   default boolean requiresTickingChunksAround() {
/* 146 */     return false;
/*     */   }
/*     */   
/*     */   default int getDelay(float distance) {
/* 150 */     return MathHelper.floor(distance);
/*     */   }
/*     */   
/*     */   default boolean canAccept(RegistryEntry<GameEvent> gameEvent, GameEvent.Emitter emitter) {
/* 154 */     if (!gameEvent.isIn(getTag())) {
/* 155 */       return false;
/*     */     }
/* 157 */     Entity entity = emitter.sourceEntity();
/* 158 */     if (entity != null) {
/* 159 */       if (entity.isSpectator()) {
/* 160 */         return false;
/*     */       }
/*     */       
/* 163 */       if (entity.bypassesSteppingEffects() && gameEvent.isIn(GameEventTags.IGNORE_VIBRATIONS_SNEAKING)) {
/* 164 */         if (triggersAvoidCriterion() && entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 165 */           Criteria.AVOID_VIBRATION.trigger(serverPlayerEntity); }
/*     */ 
/*     */         
/* 168 */         return false;
/*     */       } 
/*     */       
/* 171 */       if (entity.occludeVibrationSignals()) {
/* 172 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 176 */     return (emitter.affectedState() != null) ? (!emitter.affectedState().isIn(BlockTags.DAMPENS_VIBRATIONS)) : true;
/*     */   }
/*     */   
/*     */   default void onListen() {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\Vibrations$Callback.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */