/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.InfestedBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.PowderSnowJumpGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SilverfishEntity extends HostileEntity {
/*     */   @Nullable
/*     */   private CallForHelpGoal callForHelpGoal;
/*     */   
/*     */   public SilverfishEntity(EntityType<? extends SilverfishEntity> entityType, World world) {
/*  39 */     super((EntityType)entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  44 */     this.callForHelpGoal = new CallForHelpGoal(this);
/*  45 */     this.goalSelector.add(1, (Goal)new SwimGoal(this));
/*  46 */     this.goalSelector.add(1, (Goal)new PowderSnowJumpGoal(this, getWorld()));
/*  47 */     this.goalSelector.add(3, this.callForHelpGoal);
/*  48 */     this.goalSelector.add(4, (Goal)new MeleeAttackGoal(this, 1.0D, false));
/*  49 */     this.goalSelector.add(5, (Goal)new WanderAndInfestGoal(this));
/*  50 */     this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
/*  51 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, true));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createSilverfishAttributes() {
/*  55 */     return HostileEntity.createHostileAttributes()
/*  56 */       .add(EntityAttributes.MAX_HEALTH, 8.0D)
/*  57 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.25D)
/*  58 */       .add(EntityAttributes.ATTACK_DAMAGE, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/*  63 */     return Entity.MoveEffect.EVENTS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  68 */     return SoundEvents.ENTITY_SILVERFISH_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  73 */     return SoundEvents.ENTITY_SILVERFISH_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  78 */     return SoundEvents.ENTITY_SILVERFISH_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/*  83 */     playSound(SoundEvents.ENTITY_SILVERFISH_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  88 */     if (isInvulnerableTo(world, source)) {
/*  89 */       return false;
/*     */     }
/*  91 */     if ((source.getAttacker() != null || source.isIn(DamageTypeTags.ALWAYS_TRIGGERS_SILVERFISH)) && this.callForHelpGoal != null) {
/*  92 */       this.callForHelpGoal.onHurt();
/*     */     }
/*     */     
/*  95 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/* 101 */     this.bodyYaw = getYaw();
/* 102 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBodyYaw(float bodyYaw) {
/* 107 */     setYaw(bodyYaw);
/* 108 */     super.setBodyYaw(bodyYaw);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 113 */     return InfestedBlock.isInfestable(world.getBlockState(pos.down())) ? 10.0F : super.getPathfindingFavor(pos, world);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<SilverfishEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 117 */     if (!canSpawnIgnoreLightLevel((EntityType)type, world, spawnReason, pos, random))
/* 118 */       return false; 
/* 119 */     if (SpawnReason.isAnySpawner(spawnReason)) {
/* 120 */       return true;
/*     */     }
/* 122 */     PlayerEntity playerEntity = world.getClosestPlayer(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 5.0D, true);
/* 123 */     return (playerEntity == null);
/*     */   }
/*     */   
/*     */   private static class CallForHelpGoal
/*     */     extends Goal {
/*     */     private final SilverfishEntity silverfish;
/*     */     private int delay;
/*     */     
/*     */     public CallForHelpGoal(SilverfishEntity silverfish) {
/* 132 */       this.silverfish = silverfish;
/*     */     }
/*     */     
/*     */     public void onHurt() {
/* 136 */       if (this.delay == 0) {
/* 137 */         this.delay = getTickCount(20);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 143 */       return (this.delay > 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 148 */       this.delay--;
/* 149 */       if (this.delay <= 0) {
/* 150 */         World world = this.silverfish.getWorld();
/* 151 */         Random random = this.silverfish.getRandom();
/* 152 */         BlockPos blockPos = this.silverfish.getBlockPos();
/*     */         int i;
/* 154 */         for (i = 0; i <= 5 && i >= -5; i = ((i <= 0) ? 1 : 0) - i) {
/* 155 */           int j; for (j = 0; j <= 10 && j >= -10; j = ((j <= 0) ? 1 : 0) - j) {
/* 156 */             int k; for (k = 0; k <= 10 && k >= -10; k = ((k <= 0) ? 1 : 0) - k) {
/* 157 */               BlockPos blockPos2 = blockPos.add(j, i, k);
/* 158 */               BlockState blockState = world.getBlockState(blockPos2);
/* 159 */               Block block = blockState.getBlock();
/* 160 */               if (block instanceof InfestedBlock) {
/* 161 */                 if (castToServerWorld(world).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 162 */                   world.breakBlock(blockPos2, true, (Entity)this.silverfish);
/*     */                 } else {
/* 164 */                   world.setBlockState(blockPos2, ((InfestedBlock)block).toRegularState(world.getBlockState(blockPos2)), 3);
/*     */                 } 
/*     */                 
/* 167 */                 if (random.nextBoolean())
/*     */                   // Byte code: goto -> 245 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class WanderAndInfestGoal
/*     */     extends WanderAroundGoal {
/*     */     @Nullable
/*     */     private Direction direction;
/*     */     private boolean canInfest;
/*     */     
/*     */     public WanderAndInfestGoal(SilverfishEntity silverfish) {
/* 184 */       super(silverfish, 1.0D, 10);
/* 185 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 190 */       if (this.mob.getTarget() != null)
/* 191 */         return false; 
/* 192 */       if (!this.mob.getNavigation().isIdle()) {
/* 193 */         return false;
/*     */       }
/* 195 */       Random random = this.mob.getRandom();
/* 196 */       if (getServerWorld((Entity)this.mob).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) && random.nextInt(toGoalTicks(10)) == 0) {
/* 197 */         this.direction = Direction.random(random);
/* 198 */         BlockPos blockPos = BlockPos.ofFloored(this.mob.getX(), this.mob.getY() + 0.5D, this.mob.getZ()).offset(this.direction);
/* 199 */         BlockState blockState = this.mob.getWorld().getBlockState(blockPos);
/* 200 */         if (InfestedBlock.isInfestable(blockState)) {
/* 201 */           this.canInfest = true;
/* 202 */           return true;
/*     */         } 
/*     */       } 
/*     */       
/* 206 */       this.canInfest = false;
/* 207 */       return super.canStart();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 213 */       return this.canInfest ? false : super.shouldContinue();
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 218 */       if (!this.canInfest) {
/* 219 */         super.start(); return;
/*     */       } 
/* 221 */       World world = this.mob.getWorld();
/* 222 */       BlockPos blockPos = BlockPos.ofFloored(this.mob.getX(), this.mob.getY() + 0.5D, this.mob.getZ()).offset(this.direction);
/* 223 */       BlockState blockState = world.getBlockState(blockPos);
/* 224 */       if (InfestedBlock.isInfestable(blockState)) {
/* 225 */         world.setBlockState(blockPos, InfestedBlock.fromRegularState(blockState), 3);
/* 226 */         this.mob.playSpawnEffects();
/* 227 */         this.mob.discard();
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SilverfishEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */