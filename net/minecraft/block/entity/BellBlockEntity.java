/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.TintedParticleEffect;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.world.World;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BellBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   private static final int MAX_RINGING_TICKS = 50;
/*     */   private static final int field_31317 = 60;
/*     */   private static final int field_31318 = 60;
/*     */   private static final int MAX_RESONATING_TICKS = 40;
/*     */   private static final int field_31320 = 5;
/*     */   private static final int field_31321 = 48;
/*     */   private static final int MAX_BELL_HEARING_DISTANCE = 32;
/*     */   
/*     */   public BellBlockEntity(BlockPos pos, BlockState state) {
/*  39 */     super(BlockEntityType.BELL, pos, state);
/*     */   }
/*     */   private static final int field_31323 = 48; private long lastRingTime; public int ringTicks; public boolean ringing; public Direction lastSideHit; private List<LivingEntity> hearingEntities; private boolean resonating; private int resonateTime;
/*     */   
/*     */   public boolean onSyncedBlockEvent(int type, int data) {
/*  44 */     if (type == 1) {
/*  45 */       notifyMemoriesOfBell();
/*  46 */       this.resonateTime = 0;
/*  47 */       this.lastSideHit = Direction.byIndex(data);
/*  48 */       this.ringTicks = 0;
/*  49 */       this.ringing = true;
/*  50 */       return true;
/*     */     } 
/*  52 */     return super.onSyncedBlockEvent(type, data);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void tick(World world, BlockPos pos, BlockState state, BellBlockEntity blockEntity, Effect bellEffect) {
/*  57 */     if (blockEntity.ringing) {
/*  58 */       blockEntity.ringTicks++;
/*     */     }
/*     */     
/*  61 */     if (blockEntity.ringTicks >= 50) {
/*  62 */       blockEntity.ringing = false;
/*  63 */       blockEntity.ringTicks = 0;
/*     */     } 
/*     */     
/*  66 */     if (blockEntity.ringTicks >= 5 && blockEntity.resonateTime == 0 && raidersHearBell(pos, blockEntity.hearingEntities)) {
/*  67 */       blockEntity.resonating = true;
/*  68 */       world.playSound(null, pos, SoundEvents.BLOCK_BELL_RESONATE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     } 
/*     */     
/*  71 */     if (blockEntity.resonating) {
/*  72 */       if (blockEntity.resonateTime < 40) {
/*  73 */         blockEntity.resonateTime++;
/*     */       } else {
/*  75 */         bellEffect.run(world, pos, blockEntity.hearingEntities);
/*  76 */         blockEntity.resonating = false;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static void clientTick(World world, BlockPos pos, BlockState state, BellBlockEntity blockEntity) {
/*  82 */     tick(world, pos, state, blockEntity, BellBlockEntity::applyParticlesToRaiders);
/*     */   }
/*     */   
/*     */   public static void serverTick(World world, BlockPos pos, BlockState state, BellBlockEntity blockEntity) {
/*  86 */     tick(world, pos, state, blockEntity, BellBlockEntity::applyGlowToRaiders);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void activate(Direction direction) {
/*  93 */     BlockPos blockPos = getPos();
/*  94 */     this.lastSideHit = direction;
/*  95 */     if (this.ringing) {
/*  96 */       this.ringTicks = 0;
/*     */     } else {
/*  98 */       this.ringing = true;
/*     */     } 
/*     */     
/* 101 */     this.world.addSyncedBlockEvent(blockPos, getCachedState().getBlock(), 1, direction.getIndex());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void notifyMemoriesOfBell() {
/* 108 */     BlockPos blockPos = getPos();
/* 109 */     if (this.world.getTime() > this.lastRingTime + 60L || this.hearingEntities == null) {
/* 110 */       this.lastRingTime = this.world.getTime();
/* 111 */       Box box = (new Box(blockPos)).expand(48.0D);
/* 112 */       this.hearingEntities = this.world.getNonSpectatingEntities(LivingEntity.class, box);
/*     */     } 
/*     */     
/* 115 */     if (!this.world.isClient) {
/* 116 */       for (LivingEntity livingEntity : this.hearingEntities) {
/* 117 */         if (livingEntity.isAlive() && !livingEntity.isRemoved() && blockPos.isWithinDistance((Position)livingEntity.getPos(), 32.0D)) {
/* 118 */           livingEntity.getBrain().remember(MemoryModuleType.HEARD_BELL_TIME, Long.valueOf(this.world.getTime()));
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean raidersHearBell(BlockPos pos, List<LivingEntity> hearingEntities) {
/* 131 */     for (LivingEntity livingEntity : hearingEntities) {
/* 132 */       if (!livingEntity.isAlive() || livingEntity.isRemoved())
/*     */         continue; 
/* 134 */       if (pos.isWithinDistance((Position)livingEntity.getPos(), 32.0D) && 
/* 135 */         livingEntity.getType().isIn(EntityTypeTags.RAIDERS)) {
/* 136 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 140 */     return false;
/*     */   }
/*     */   
/*     */   private static void applyGlowToRaiders(World world, BlockPos pos, List<LivingEntity> hearingEntities) {
/* 144 */     hearingEntities.stream().filter(entity -> isRaiderEntity(blockPos, entity)).forEach(BellBlockEntity::applyGlowToEntity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void applyParticlesToRaiders(World world, BlockPos pos, List<LivingEntity> hearingEntities) {
/* 151 */     MutableInt mutableInt = new MutableInt(16700985);
/* 152 */     int i = (int)hearingEntities.stream().filter(entity -> blockPos.isWithinDistance((Position)entity.getPos(), 48.0D)).count();
/* 153 */     hearingEntities.stream().filter(entity -> isRaiderEntity(blockPos, entity)).forEach(entity -> {
/*     */           float f = 1.0F;
/*     */           double d = Math.sqrt((entity.getX() - blockPos.getX()) * (entity.getX() - blockPos.getX()) + (entity.getZ() - blockPos.getZ()) * (entity.getZ() - blockPos.getZ()));
/*     */           double e = (blockPos.getX() + 0.5F) + 1.0D / d * (entity.getX() - blockPos.getX());
/*     */           double g = (blockPos.getZ() + 0.5F) + 1.0D / d * (entity.getZ() - blockPos.getZ());
/*     */           int j = MathHelper.clamp((i - 21) / -2, 3, 15);
/*     */           for (int k = 0; k < j; k++) {
/*     */             int l = mutableInt.addAndGet(5);
/*     */             world.addParticleClient((ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, l), e, (blockPos.getY() + 0.5F), g, 0.0D, 0.0D, 0.0D);
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isRaiderEntity(BlockPos pos, LivingEntity entity) {
/* 171 */     return (entity.isAlive() && !entity.isRemoved() && pos.isWithinDistance((Position)entity.getPos(), 48.0D) && entity.getType().isIn(EntityTypeTags.RAIDERS));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void applyGlowToEntity(LivingEntity entity) {
/* 178 */     entity.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 60));
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Effect {
/*     */     void run(World param1World, BlockPos param1BlockPos, List<LivingEntity> param1List);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BellBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */