/*     */ package net.minecraft.block.entity;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.SculkCatalystBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Nullables;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.PositionSource;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ 
/*     */ public class SculkCatalystBlockEntity extends BlockEntity implements GameEventListener.Holder<SculkCatalystBlockEntity.Listener> {
/*     */   public SculkCatalystBlockEntity(BlockPos pos, BlockState state) {
/*  33 */     super(BlockEntityType.SCULK_CATALYST, pos, state);
/*  34 */     this.eventListener = new Listener(state, (PositionSource)new BlockPositionSource(pos));
/*     */   }
/*     */   private final Listener eventListener;
/*     */   public static void tick(World world, BlockPos pos, BlockState state, SculkCatalystBlockEntity blockEntity) {
/*  38 */     blockEntity.eventListener.getSpreadManager().tick((WorldAccess)world, pos, world.getRandom(), true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  43 */     super.readData(view);
/*  44 */     this.eventListener.spreadManager.readData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  49 */     this.eventListener.spreadManager.writeData(view);
/*  50 */     super.writeData(view);
/*     */   }
/*     */   
/*     */   public Listener getEventListener() {
/*  54 */     return this.eventListener;
/*     */   }
/*     */   
/*     */   public static class Listener implements GameEventListener {
/*     */     public static final int RANGE = 8;
/*     */     final SculkSpreadManager spreadManager;
/*     */     private final BlockState state;
/*     */     private final PositionSource positionSource;
/*     */     
/*     */     public Listener(BlockState state, PositionSource positionSource) {
/*  64 */       this.state = state;
/*  65 */       this.positionSource = positionSource;
/*  66 */       this.spreadManager = SculkSpreadManager.create();
/*     */     }
/*     */ 
/*     */     
/*     */     public PositionSource getPositionSource() {
/*  71 */       return this.positionSource;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getRange() {
/*  76 */       return 8;
/*     */     }
/*     */ 
/*     */     
/*     */     public GameEventListener.TriggerOrder getTriggerOrder() {
/*  81 */       return GameEventListener.TriggerOrder.BY_DISTANCE;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean listen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) {
/*  86 */       if (event.matches((RegistryEntry)GameEvent.ENTITY_DIE)) { Entity entity = emitter.sourceEntity(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/*  87 */           if (!livingEntity.isExperienceDroppingDisabled()) {
/*  88 */             DamageSource damageSource = livingEntity.getRecentDamageSource();
/*  89 */             int i = livingEntity.getExperienceToDrop(world, (Entity)Nullables.map(damageSource, DamageSource::getAttacker));
/*  90 */             if (livingEntity.shouldDropExperience() && i > 0) {
/*  91 */               this.spreadManager.spread(BlockPos.ofFloored((Position)emitterPos.offset(Direction.UP, 0.5D)), i);
/*  92 */               triggerCriteria((World)world, livingEntity);
/*     */             } 
/*     */             
/*  95 */             livingEntity.disableExperienceDropping();
/*  96 */             this.positionSource.getPos((World)world).ifPresent(pos -> bloom(serverWorld, BlockPos.ofFloored((Position)pos), this.state, serverWorld.getRandom()));
/*     */           } 
/*     */           
/*  99 */           return true; }
/*     */          }
/* 101 */        return false;
/*     */     }
/*     */ 
/*     */     
/*     */     @VisibleForTesting
/*     */     public SculkSpreadManager getSpreadManager() {
/* 107 */       return this.spreadManager;
/*     */     }
/*     */     
/*     */     private void bloom(ServerWorld world, BlockPos pos, BlockState state, Random random) {
/* 111 */       world.setBlockState(pos, (BlockState)state.with((Property)SculkCatalystBlock.BLOOM, Boolean.valueOf(true)), 3);
/* 112 */       world.scheduleBlockTick(pos, state.getBlock(), 8);
/* 113 */       world.spawnParticles((ParticleEffect)ParticleTypes.SCULK_SOUL, pos.getX() + 0.5D, pos.getY() + 1.15D, pos.getZ() + 0.5D, 2, 0.2D, 0.0D, 0.2D, 0.0D);
/* 114 */       world.playSound(null, pos, SoundEvents.BLOCK_SCULK_CATALYST_BLOOM, SoundCategory.BLOCKS, 2.0F, 0.6F + random.nextFloat() * 0.4F);
/*     */     }
/*     */     
/*     */     private void triggerCriteria(World world, LivingEntity deadEntity) {
/* 118 */       LivingEntity livingEntity = deadEntity.getAttacker(); if (livingEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity;
/* 119 */         DamageSource damageSource = (deadEntity.getRecentDamageSource() == null) ? world.getDamageSources().playerAttack((PlayerEntity)serverPlayerEntity) : deadEntity.getRecentDamageSource();
/*     */ 
/*     */         
/* 122 */         Criteria.KILL_MOB_NEAR_SCULK_CATALYST.trigger(serverPlayerEntity, (Entity)deadEntity, damageSource); }
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SculkCatalystBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */