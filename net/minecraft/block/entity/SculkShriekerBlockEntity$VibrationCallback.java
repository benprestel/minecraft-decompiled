/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.SculkShriekerBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.GameEventTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.event.BlockPositionSource;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.PositionSource;
/*     */ import net.minecraft.world.event.Vibrations;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class VibrationCallback
/*     */   implements Vibrations.Callback
/*     */ {
/*     */   private static final int RANGE = 8;
/*     */   private final PositionSource positionSource;
/*     */   
/*     */   public VibrationCallback(SculkShriekerBlockEntity sculkShriekerBlockEntity) {
/* 180 */     this.positionSource = (PositionSource)new BlockPositionSource(sculkShriekerBlockEntity.pos);
/*     */   }
/*     */   
/*     */   public int getRange() {
/* 184 */     return 8;
/*     */   }
/*     */ 
/*     */   
/*     */   public PositionSource getPositionSource() {
/* 189 */     return this.positionSource;
/*     */   }
/*     */ 
/*     */   
/*     */   public TagKey<GameEvent> getTag() {
/* 194 */     return GameEventTags.SHRIEKER_CAN_LISTEN;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) {
/* 199 */     return (!((Boolean)this.field_44621.getCachedState().get((Property)SculkShriekerBlock.SHRIEKING)).booleanValue() && SculkShriekerBlockEntity.findResponsiblePlayerFromEntity(emitter.sourceEntity()) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, @Nullable Entity sourceEntity, @Nullable Entity entity, float distance) {
/* 205 */     this.field_44621.shriek(world, SculkShriekerBlockEntity.findResponsiblePlayerFromEntity((entity != null) ? entity : sourceEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onListen() {
/* 210 */     this.field_44621.markDirty();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean requiresTickingChunksAround() {
/* 215 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SculkShriekerBlockEntity$VibrationCallback.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */