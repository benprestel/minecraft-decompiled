/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class PatrolEntity extends HostileEntity {
/*     */   private static final boolean DEFAULT_PATROL_LEADER = false;
/*     */   private static final boolean DEFAULT_PATROLLING = false;
/*     */   
/*     */   protected PatrolEntity(EntityType<? extends PatrolEntity> entityType, World world) {
/*  35 */     super((EntityType)entityType, world); this.patrolLeader = false; this.patrolling = false;
/*     */   }
/*     */   @Nullable
/*     */   private BlockPos patrolTarget; private boolean patrolLeader; private boolean patrolling;
/*     */   protected void initGoals() {
/*  40 */     super.initGoals();
/*  41 */     this.goalSelector.add(4, new PatrolGoal<>(this, 0.7D, 0.595D));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  46 */     super.writeCustomData(view);
/*  47 */     view.putNullable("patrol_target", BlockPos.CODEC, this.patrolTarget);
/*  48 */     view.putBoolean("PatrolLeader", this.patrolLeader);
/*  49 */     view.putBoolean("Patrolling", this.patrolling);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  54 */     super.readCustomData(view);
/*  55 */     this.patrolTarget = view.read("patrol_target", BlockPos.CODEC).orElse(null);
/*  56 */     this.patrolLeader = view.getBoolean("PatrolLeader", false);
/*  57 */     this.patrolling = view.getBoolean("Patrolling", false);
/*     */   }
/*     */   
/*     */   public boolean canLead() {
/*  61 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  67 */     if (spawnReason != SpawnReason.PATROL && spawnReason != SpawnReason.EVENT && spawnReason != SpawnReason.STRUCTURE)
/*     */     {
/*     */       
/*  70 */       if (world.getRandom().nextFloat() < 0.06F && canLead())
/*     */       {
/*  72 */         this.patrolLeader = true;
/*     */       }
/*     */     }
/*  75 */     if (isPatrolLeader()) {
/*  76 */       equipStack(EquipmentSlot.HEAD, Raid.createOminousBanner((RegistryEntryLookup)getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN)));
/*  77 */       setEquipmentDropChance(EquipmentSlot.HEAD, 2.0F);
/*     */     } 
/*     */     
/*  80 */     if (spawnReason == SpawnReason.PATROL) {
/*  81 */       this.patrolling = true;
/*     */     }
/*     */     
/*  84 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<? extends PatrolEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/*  88 */     return (world.getLightLevel(LightType.BLOCK, pos) > 8) ? false : canSpawnIgnoreLightLevel((EntityType)type, world, spawnReason, pos, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/*  93 */     return (!this.patrolling || distanceSquared > 16384.0D);
/*     */   }
/*     */   
/*     */   public void setPatrolTarget(BlockPos targetPos) {
/*  97 */     this.patrolTarget = targetPos;
/*  98 */     this.patrolling = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockPos getPatrolTarget() {
/* 105 */     return this.patrolTarget;
/*     */   }
/*     */   
/*     */   public boolean hasPatrolTarget() {
/* 109 */     return (this.patrolTarget != null);
/*     */   }
/*     */   
/*     */   public void setPatrolLeader(boolean patrolLeader) {
/* 113 */     this.patrolLeader = patrolLeader;
/* 114 */     this.patrolling = true;
/*     */   }
/*     */   
/*     */   public boolean isPatrolLeader() {
/* 118 */     return this.patrolLeader;
/*     */   }
/*     */   
/*     */   public boolean hasNoRaid() {
/* 122 */     return true;
/*     */   }
/*     */   
/*     */   public void setRandomPatrolTarget() {
/* 126 */     this.patrolTarget = getBlockPos().add(-500 + this.random.nextInt(1000), 0, -500 + this.random.nextInt(1000));
/* 127 */     this.patrolling = true;
/*     */   }
/*     */   
/*     */   protected boolean isRaidCenterSet() {
/* 131 */     return this.patrolling;
/*     */   }
/*     */   
/*     */   protected void setPatrolling(boolean patrolling) {
/* 135 */     this.patrolling = patrolling;
/*     */   }
/*     */   
/*     */   public static class PatrolGoal<T extends PatrolEntity> extends Goal {
/*     */     private static final int field_30474 = 200;
/*     */     private final T entity;
/*     */     private final double leaderSpeed;
/*     */     private final double followSpeed;
/*     */     private long nextPatrolSearchTime;
/*     */     
/*     */     public PatrolGoal(T entity, double leaderSpeed, double followSpeed) {
/* 146 */       this.entity = entity;
/* 147 */       this.leaderSpeed = leaderSpeed;
/* 148 */       this.followSpeed = followSpeed;
/* 149 */       this.nextPatrolSearchTime = -1L;
/* 150 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 155 */       boolean bl = (this.entity.getWorld().getTime() < this.nextPatrolSearchTime);
/* 156 */       return (this.entity.isRaidCenterSet() && this.entity.getTarget() == null && !this.entity.hasControllingPassenger() && this.entity.hasPatrolTarget() && !bl);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {}
/*     */ 
/*     */ 
/*     */     
/*     */     public void stop() {}
/*     */ 
/*     */     
/*     */     public void tick() {
/* 169 */       boolean bl = this.entity.isPatrolLeader();
/* 170 */       EntityNavigation entityNavigation = this.entity.getNavigation();
/* 171 */       if (entityNavigation.isIdle()) {
/* 172 */         List<PatrolEntity> list = findPatrolTargets();
/* 173 */         if (this.entity.isRaidCenterSet() && list.isEmpty()) {
/* 174 */           this.entity.setPatrolling(false);
/* 175 */         } else if (!bl || !this.entity.getPatrolTarget().isWithinDistance((Position)this.entity.getPos(), 10.0D)) {
/*     */ 
/*     */           
/* 178 */           Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)this.entity.getPatrolTarget());
/* 179 */           Vec3d vec3d2 = this.entity.getPos();
/* 180 */           Vec3d vec3d3 = vec3d2.subtract(vec3d);
/* 181 */           vec3d = vec3d3.rotateY(90.0F).multiply(0.4D).add(vec3d);
/* 182 */           Vec3d vec3d4 = vec3d.subtract(vec3d2).normalize().multiply(10.0D).add(vec3d2);
/* 183 */           BlockPos blockPos = BlockPos.ofFloored((Position)vec3d4);
/* 184 */           blockPos = this.entity.getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, blockPos);
/* 185 */           if (!entityNavigation.startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), bl ? this.followSpeed : this.leaderSpeed)) {
/* 186 */             wander();
/* 187 */             this.nextPatrolSearchTime = this.entity.getWorld().getTime() + 200L;
/* 188 */           } else if (bl) {
/* 189 */             for (PatrolEntity patrolEntity : list) {
/* 190 */               patrolEntity.setPatrolTarget(blockPos);
/*     */             }
/*     */           } 
/*     */         } else {
/*     */           this.entity.setRandomPatrolTarget();
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private List<PatrolEntity> findPatrolTargets() {
/* 201 */       return this.entity.getWorld().getEntitiesByClass(PatrolEntity.class, this.entity.getBoundingBox().expand(16.0D), patrolEntity -> (patrolEntity.hasNoRaid() && !patrolEntity.isPartOf((Entity)this.entity)));
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean wander() {
/* 206 */       Random random = this.entity.getRandom();
/* 207 */       BlockPos blockPos = this.entity.getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, this.entity.getBlockPos().add(-8 + random.nextInt(16), 0, -8 + random.nextInt(16)));
/*     */ 
/*     */       
/* 210 */       return this.entity.getNavigation().startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), this.leaderSpeed);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PatrolEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */