/*     */ package net.minecraft.entity.decoration;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LightningEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class BlockAttachedEntity extends Entity {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private int attachCheckTimer;
/*     */   protected BlockPos attachedBlockPos;
/*     */   
/*     */   protected BlockAttachedEntity(EntityType<? extends BlockAttachedEntity> entityType, World world) {
/*  28 */     super(entityType, world);
/*     */   }
/*     */   
/*     */   protected BlockAttachedEntity(EntityType<? extends BlockAttachedEntity> type, World world, BlockPos attachedBlockPos) {
/*  32 */     this(type, world);
/*  33 */     this.attachedBlockPos = attachedBlockPos;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract void updateAttachmentPosition();
/*     */   
/*     */   public void tick() {
/*  40 */     World world = getWorld(); ServerWorld serverWorld = (ServerWorld)world;
/*  41 */     attemptTickInVoid();
/*  42 */     if (world instanceof ServerWorld && this.attachCheckTimer++ == 100) {
/*  43 */       this.attachCheckTimer = 0;
/*  44 */       if (!isRemoved() && !canStayAttached()) {
/*  45 */         discard();
/*  46 */         onBreak(serverWorld, (Entity)null);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract boolean canStayAttached();
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/*  56 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleAttack(Entity attacker) {
/*  61 */     if (attacker instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)attacker;
/*  62 */       if (!getWorld().canEntityModifyAt((Entity)playerEntity, this.attachedBlockPos))
/*  63 */         return true; 
/*  64 */       return sidedDamage(getDamageSources().playerAttack(playerEntity), 0.0F); }
/*     */     
/*  66 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean clientDamage(DamageSource source) {
/*  72 */     return !isAlwaysInvulnerableTo(source);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  77 */     if (isAlwaysInvulnerableTo(source))
/*  78 */       return false; 
/*  79 */     if (!world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) && source.getAttacker() instanceof net.minecraft.entity.mob.MobEntity) {
/*  80 */       return false;
/*     */     }
/*  82 */     if (!isRemoved()) {
/*  83 */       kill(world);
/*  84 */       scheduleVelocityUpdate();
/*  85 */       onBreak(world, source.getAttacker());
/*     */     } 
/*     */     
/*  88 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isImmuneToExplosion(Explosion explosion) {
/*  94 */     Entity entity = explosion.getEntity();
/*  95 */     if (entity != null && entity.isTouchingWater()) {
/*  96 */       return true;
/*     */     }
/*  98 */     return explosion.preservesDecorativeEntities() ? super.isImmuneToExplosion(explosion) : true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void move(MovementType type, Vec3d movement) {
/* 104 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!isRemoved() && movement.lengthSquared() > 0.0D) {
/* 105 */         kill(serverWorld);
/* 106 */         onBreak(serverWorld, (Entity)null);
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public void addVelocity(double deltaX, double deltaY, double deltaZ) {
/* 112 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!isRemoved() && deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ > 0.0D) {
/* 113 */         kill(serverWorld);
/* 114 */         onBreak(serverWorld, (Entity)null);
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 120 */     view.put("block_pos", BlockPos.CODEC, getAttachedBlockPos());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 125 */     BlockPos blockPos = view.read("block_pos", BlockPos.CODEC).orElse(null);
/* 126 */     if (blockPos == null || !blockPos.isWithinDistance((Vec3i)getBlockPos(), 16.0D)) {
/*     */ 
/*     */       
/* 129 */       LOGGER.error("Block-attached entity at invalid position: {}", blockPos);
/*     */       return;
/*     */     } 
/*     */     this.attachedBlockPos = blockPos;
/*     */   }
/*     */   public abstract void onBreak(ServerWorld paramServerWorld, @Nullable Entity paramEntity);
/*     */   
/*     */   protected boolean shouldSetPositionOnLoad() {
/* 137 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(double x, double y, double z) {
/* 142 */     this.attachedBlockPos = BlockPos.ofFloored(x, y, z);
/* 143 */     updateAttachmentPosition();
/* 144 */     this.velocityDirty = true;
/*     */   }
/*     */   
/*     */   public BlockPos getAttachedBlockPos() {
/* 148 */     return this.attachedBlockPos;
/*     */   }
/*     */   
/*     */   public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {}
/*     */   
/*     */   public void calculateDimensions() {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\BlockAttachedEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */