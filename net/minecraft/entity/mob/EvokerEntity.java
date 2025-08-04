/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.passive.MerchantEntity;
/*     */ import net.minecraft.entity.passive.SheepEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EvokerEntity extends SpellcastingIllagerEntity {
/*     */   public EvokerEntity(EntityType<? extends EvokerEntity> entityType, World world) {
/*  44 */     super((EntityType)entityType, world);
/*  45 */     this.experiencePoints = 10;
/*     */   }
/*     */   @Nullable
/*     */   private SheepEntity wololoTarget;
/*     */   protected void initGoals() {
/*  50 */     super.initGoals();
/*  51 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  52 */     this.goalSelector.add(1, new LookAtTargetOrWololoTarget(this));
/*  53 */     this.goalSelector.add(2, (Goal)new FleeEntityGoal((PathAwareEntity)this, PlayerEntity.class, 8.0F, 0.6D, 1.0D));
/*  54 */     this.goalSelector.add(3, (Goal)new FleeEntityGoal((PathAwareEntity)this, CreakingEntity.class, 8.0F, 0.6D, 1.0D));
/*  55 */     this.goalSelector.add(4, new SummonVexGoal(this));
/*  56 */     this.goalSelector.add(5, new ConjureFangsGoal(this));
/*  57 */     this.goalSelector.add(6, new WololoGoal(this));
/*  58 */     this.goalSelector.add(8, (Goal)new WanderAroundGoal((PathAwareEntity)this, 0.6D));
/*  59 */     this.goalSelector.add(9, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 3.0F, 1.0F));
/*  60 */     this.goalSelector.add(10, (Goal)new LookAtEntityGoal((MobEntity)this, MobEntity.class, 8.0F));
/*  61 */     this.targetSelector.add(1, (Goal)(new RevengeGoal((PathAwareEntity)this, new Class[] { RaiderEntity.class })).setGroupRevenge(new Class[0]));
/*  62 */     this.targetSelector.add(2, (Goal)(new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, true)).setMaxTimeWithoutVisibility(300));
/*  63 */     this.targetSelector.add(3, (Goal)(new ActiveTargetGoal((MobEntity)this, MerchantEntity.class, false)).setMaxTimeWithoutVisibility(300));
/*  64 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, IronGolemEntity.class, false));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createEvokerAttributes() {
/*  68 */     return HostileEntity.createHostileAttributes()
/*  69 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.5D)
/*  70 */       .add(EntityAttributes.FOLLOW_RANGE, 12.0D)
/*  71 */       .add(EntityAttributes.MAX_HEALTH, 24.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getCelebratingSound() {
/*  76 */     return SoundEvents.ENTITY_EVOKER_CELEBRATE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isInSameTeam(Entity other) {
/*  81 */     if (other == this)
/*  82 */       return true; 
/*  83 */     if (super.isInSameTeam(other)) {
/*  84 */       return true;
/*     */     }
/*  86 */     if (other instanceof VexEntity) { VexEntity vexEntity = (VexEntity)other; if (vexEntity.getOwner() != null) return isInSameTeam((Entity)vexEntity.getOwner());  }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  92 */     return SoundEvents.ENTITY_EVOKER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  97 */     return SoundEvents.ENTITY_EVOKER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 102 */     return SoundEvents.ENTITY_EVOKER_HURT;
/*     */   }
/*     */   
/*     */   void setWololoTarget(@Nullable SheepEntity wololoTarget) {
/* 106 */     this.wololoTarget = wololoTarget;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   SheepEntity getWololoTarget() {
/* 111 */     return this.wololoTarget;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getCastSpellSound() {
/* 116 */     return SoundEvents.ENTITY_EVOKER_CAST_SPELL;
/*     */   }
/*     */   
/*     */   public void addBonusForWave(ServerWorld world, int wave, boolean unused) {}
/*     */   
/*     */   private class ConjureFangsGoal extends SpellcastingIllagerEntity.CastSpellGoal { ConjureFangsGoal(EvokerEntity evokerEntity) {
/*     */       super(evokerEntity);
/*     */     }
/*     */     
/*     */     protected int getSpellTicks() {
/* 126 */       return 40;
/*     */     }
/*     */ 
/*     */     
/*     */     protected int startTimeDelay() {
/* 131 */       return 100;
/*     */     }
/*     */ 
/*     */     
/*     */     protected void castSpell() {
/* 136 */       LivingEntity livingEntity = this.field_7265.getTarget();
/* 137 */       double d = Math.min(livingEntity.getY(), this.field_7265.getY());
/* 138 */       double e = Math.max(livingEntity.getY(), this.field_7265.getY()) + 1.0D;
/* 139 */       float f = (float)MathHelper.atan2(livingEntity.getZ() - this.field_7265.getZ(), livingEntity.getX() - this.field_7265.getX());
/* 140 */       if (this.field_7265.squaredDistanceTo((Entity)livingEntity) < 9.0D) {
/* 141 */         int i; for (i = 0; i < 5; i++) {
/* 142 */           float g = f + i * 3.1415927F * 0.4F;
/* 143 */           conjureFangs(this.field_7265.getX() + MathHelper.cos(g) * 1.5D, this.field_7265.getZ() + MathHelper.sin(g) * 1.5D, d, e, g, 0);
/*     */         } 
/*     */         
/* 146 */         for (i = 0; i < 8; i++) {
/* 147 */           float g = f + i * 3.1415927F * 2.0F / 8.0F + 1.2566371F;
/* 148 */           conjureFangs(this.field_7265.getX() + MathHelper.cos(g) * 2.5D, this.field_7265.getZ() + MathHelper.sin(g) * 2.5D, d, e, g, 3);
/*     */         } 
/*     */       } else {
/* 151 */         for (int i = 0; i < 16; i++) {
/* 152 */           double h = 1.25D * (i + 1);
/* 153 */           int j = 1 * i;
/* 154 */           conjureFangs(this.field_7265.getX() + MathHelper.cos(f) * h, this.field_7265.getZ() + MathHelper.sin(f) * h, d, e, f, j);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     private void conjureFangs(double x, double z, double maxY, double y, float yaw, int warmup) {
/* 160 */       BlockPos blockPos = BlockPos.ofFloored(x, y, z);
/* 161 */       boolean bl = false;
/* 162 */       double d = 0.0D;
/*     */       
/*     */       do {
/* 165 */         BlockPos blockPos2 = blockPos.down();
/* 166 */         BlockState blockState = this.field_7265.getWorld().getBlockState(blockPos2);
/* 167 */         if (blockState.isSideSolidFullSquare((BlockView)this.field_7265.getWorld(), blockPos2, Direction.UP)) {
/* 168 */           if (!this.field_7265.getWorld().isAir(blockPos)) {
/* 169 */             BlockState blockState2 = this.field_7265.getWorld().getBlockState(blockPos);
/* 170 */             VoxelShape voxelShape = blockState2.getCollisionShape((BlockView)this.field_7265.getWorld(), blockPos);
/* 171 */             if (!voxelShape.isEmpty()) {
/* 172 */               d = voxelShape.getMax(Direction.Axis.Y);
/*     */             }
/*     */           } 
/*     */           
/* 176 */           bl = true;
/*     */           
/*     */           break;
/*     */         } 
/* 180 */         blockPos = blockPos.down();
/* 181 */       } while (blockPos.getY() >= MathHelper.floor(maxY) - 1);
/*     */       
/* 183 */       if (bl) {
/* 184 */         this.field_7265.getWorld().spawnEntity(new EvokerFangsEntity(this.field_7265.getWorld(), x, blockPos.getY() + d, z, yaw, warmup, (LivingEntity)this.field_7265));
/* 185 */         this.field_7265.getWorld().emitGameEvent((RegistryEntry)GameEvent.ENTITY_PLACE, new Vec3d(x, blockPos.getY() + d, z), GameEvent.Emitter.of((Entity)this.field_7265));
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     protected SoundEvent getSoundPrepare() {
/* 191 */       return SoundEvents.ENTITY_EVOKER_PREPARE_ATTACK;
/*     */     }
/*     */ 
/*     */     
/*     */     protected SpellcastingIllagerEntity.Spell getSpell() {
/* 196 */       return SpellcastingIllagerEntity.Spell.FANGS;
/*     */     } }
/*     */   private class LookAtTargetOrWololoTarget extends SpellcastingIllagerEntity.LookAtTargetGoal { LookAtTargetOrWololoTarget(EvokerEntity evokerEntity) {
/*     */       super(evokerEntity);
/*     */     }
/*     */     
/*     */     public void tick() {
/* 203 */       if (this.field_7266.getTarget() != null) {
/* 204 */         this.field_7266.getLookControl().lookAt((Entity)this.field_7266.getTarget(), this.field_7266.getMaxHeadRotation(), this.field_7266.getMaxLookPitchChange());
/* 205 */       } else if (this.field_7266.getWololoTarget() != null) {
/* 206 */         this.field_7266.getLookControl().lookAt((Entity)this.field_7266.getWololoTarget(), this.field_7266.getMaxHeadRotation(), this.field_7266.getMaxLookPitchChange());
/*     */       } 
/*     */     } }
/*     */ 
/*     */   
/*     */   private class SummonVexGoal
/*     */     extends SpellcastingIllagerEntity.CastSpellGoal {
/*     */     private final TargetPredicate closeVexPredicate = TargetPredicate.createNonAttackable().setBaseMaxDistance(16.0D).ignoreVisibility().ignoreDistanceScalingFactor();
/*     */     
/*     */     SummonVexGoal(EvokerEntity evokerEntity) {
/*     */       super(evokerEntity);
/*     */     }
/*     */     
/*     */     public boolean canStart() {
/* 220 */       if (!super.canStart()) {
/* 221 */         return false;
/*     */       }
/* 223 */       int i = castToServerWorld(this.field_7267.getWorld()).getTargets(VexEntity.class, this.closeVexPredicate, (LivingEntity)this.field_7267, this.field_7267.getBoundingBox().expand(16.0D)).size();
/*     */ 
/*     */       
/* 226 */       return (EvokerEntity.method_7038(this.field_7267).nextInt(8) + 1 > i);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected int getSpellTicks() {
/* 232 */       return 100;
/*     */     }
/*     */ 
/*     */     
/*     */     protected int startTimeDelay() {
/* 237 */       return 340;
/*     */     }
/*     */ 
/*     */     
/*     */     protected void castSpell() {
/* 242 */       ServerWorld serverWorld = (ServerWorld)this.field_7267.getWorld();
/* 243 */       Team team = this.field_7267.getScoreboardTeam();
/*     */       
/* 245 */       for (int i = 0; i < 3; i++) {
/* 246 */         BlockPos blockPos = this.field_7267.getBlockPos().add(-2 + EvokerEntity.method_7037(this.field_7267).nextInt(5), 1, -2 + EvokerEntity.method_7043(this.field_7267).nextInt(5));
/* 247 */         VexEntity vexEntity = (VexEntity)EntityType.VEX.create(this.field_7267.getWorld(), SpawnReason.MOB_SUMMONED);
/* 248 */         if (vexEntity != null) {
/* 249 */           vexEntity.refreshPositionAndAngles(blockPos, 0.0F, 0.0F);
/* 250 */           vexEntity.initialize((ServerWorldAccess)serverWorld, this.field_7267.getWorld().getLocalDifficulty(blockPos), SpawnReason.MOB_SUMMONED, (EntityData)null);
/* 251 */           vexEntity.setOwner((MobEntity)this.field_7267);
/* 252 */           vexEntity.setBounds(blockPos);
/* 253 */           vexEntity.setLifeTicks(20 * (30 + EvokerEntity.method_7041(this.field_7267).nextInt(90)));
/* 254 */           if (team != null) {
/* 255 */             serverWorld.getScoreboard().addScoreHolderToTeam(vexEntity.getNameForScoreboard(), team);
/*     */           }
/*     */           
/* 258 */           serverWorld.spawnEntityAndPassengers((Entity)vexEntity);
/* 259 */           serverWorld.emitGameEvent((RegistryEntry)GameEvent.ENTITY_PLACE, blockPos, GameEvent.Emitter.of((Entity)this.field_7267));
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     protected SoundEvent getSoundPrepare() {
/* 266 */       return SoundEvents.ENTITY_EVOKER_PREPARE_SUMMON;
/*     */     }
/*     */ 
/*     */     
/*     */     protected SpellcastingIllagerEntity.Spell getSpell() {
/* 271 */       return SpellcastingIllagerEntity.Spell.SUMMON_VEX;
/*     */     } }
/*     */   
/*     */   public class WololoGoal extends SpellcastingIllagerEntity.CastSpellGoal {
/*     */     private final TargetPredicate convertibleSheepPredicate;
/*     */     
/*     */     public WololoGoal(EvokerEntity evokerEntity) {
/* 278 */       super(evokerEntity); this.convertibleSheepPredicate = TargetPredicate.createNonAttackable().setBaseMaxDistance(16.0D).setPredicate((sheep, world) -> (((SheepEntity)sheep).getColor() == DyeColor.BLUE));
/*     */     }
/*     */     
/*     */     public boolean canStart() {
/* 282 */       if (this.field_7268.getTarget() != null)
/* 283 */         return false; 
/* 284 */       if (this.field_7268.isSpellcasting())
/* 285 */         return false; 
/* 286 */       if (this.field_7268.age < this.startTime) {
/* 287 */         return false;
/*     */       }
/* 289 */       ServerWorld serverWorld = castToServerWorld(this.field_7268.getWorld());
/* 290 */       if (!serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 291 */         return false;
/*     */       }
/* 293 */       List<SheepEntity> list = serverWorld.getTargets(SheepEntity.class, this.convertibleSheepPredicate, (LivingEntity)this.field_7268, this.field_7268.getBoundingBox().expand(16.0D, 4.0D, 16.0D));
/*     */ 
/*     */       
/* 296 */       if (list.isEmpty()) {
/* 297 */         return false;
/*     */       }
/* 299 */       this.field_7268.setWololoTarget(list.get(EvokerEntity.method_7040(this.field_7268).nextInt(list.size())));
/* 300 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 308 */       return (this.field_7268.getWololoTarget() != null && this.spellCooldown > 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 313 */       super.stop();
/* 314 */       this.field_7268.setWololoTarget((SheepEntity)null);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void castSpell() {
/* 319 */       SheepEntity sheepEntity = this.field_7268.getWololoTarget();
/* 320 */       if (sheepEntity != null && sheepEntity.isAlive()) {
/* 321 */         sheepEntity.setColor(DyeColor.RED);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     protected int getInitialCooldown() {
/* 327 */       return 40;
/*     */     }
/*     */ 
/*     */     
/*     */     protected int getSpellTicks() {
/* 332 */       return 60;
/*     */     }
/*     */ 
/*     */     
/*     */     protected int startTimeDelay() {
/* 337 */       return 140;
/*     */     }
/*     */ 
/*     */     
/*     */     protected SoundEvent getSoundPrepare() {
/* 342 */       return SoundEvents.ENTITY_EVOKER_PREPARE_WOLOLO;
/*     */     }
/*     */ 
/*     */     
/*     */     protected SpellcastingIllagerEntity.Spell getSpell() {
/* 347 */       return SpellcastingIllagerEntity.Spell.WOLOLO;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\EvokerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */