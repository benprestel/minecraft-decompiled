/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.time.LocalDate;
/*     */ import java.time.temporal.ChronoField;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.AnimationState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.AmbientEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BatEntity
/*     */   extends AmbientEntity
/*     */ {
/*     */   public static final float field_46966 = 0.5F;
/*     */   public static final float field_46967 = 10.0F;
/*     */   private static final TrackedData<Byte> BAT_FLAGS = DataTracker.registerData(BatEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final int ROOSTING_FLAG = 1;
/*     */   private static final TargetPredicate CLOSE_PLAYER_PREDICATE = TargetPredicate.createNonAttackable().setBaseMaxDistance(4.0D);
/*     */   private static final byte DEFAULT_BAT_FLAGS = 0;
/*     */   public final AnimationState flyingAnimationState;
/*     */   public final AnimationState roostingAnimationState;
/*     */   @Nullable
/*     */   private BlockPos hangingPosition;
/*     */   
/*     */   public BatEntity(EntityType<? extends BatEntity> entityType, World world) {
/*  52 */     super(entityType, world); this.flyingAnimationState = new AnimationState(); this.roostingAnimationState = new AnimationState();
/*  53 */     if (!world.isClient) {
/*  54 */       setRoosting(true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFlappingWings() {
/*  60 */     return (!isRoosting() && this.age % 10.0F == 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  65 */     super.initDataTracker(builder);
/*  66 */     builder.add(BAT_FLAGS, Byte.valueOf((byte)0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/*  71 */     return 0.1F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSoundPitch() {
/*  76 */     return super.getSoundPitch() * 0.95F;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public SoundEvent getAmbientSound() {
/*  82 */     return (isRoosting() && this.random.nextInt(4) != 0) ? null : SoundEvents.ENTITY_BAT_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  87 */     return SoundEvents.ENTITY_BAT_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  92 */     return SoundEvents.ENTITY_BAT_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushable() {
/*  97 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void pushAway(Entity entity) {}
/*     */ 
/*     */   
/*     */   protected void tickCramming() {}
/*     */ 
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createBatAttributes() {
/* 109 */     return MobEntity.createMobAttributes().add(EntityAttributes.MAX_HEALTH, 6.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRoosting() {
/* 116 */     return ((((Byte)this.dataTracker.get(BAT_FLAGS)).byteValue() & 0x1) != 0);
/*     */   }
/*     */   
/*     */   public void setRoosting(boolean roosting) {
/* 120 */     byte b = ((Byte)this.dataTracker.get(BAT_FLAGS)).byteValue();
/* 121 */     if (roosting) {
/* 122 */       this.dataTracker.set(BAT_FLAGS, Byte.valueOf((byte)(b | 0x1)));
/*     */     } else {
/* 124 */       this.dataTracker.set(BAT_FLAGS, Byte.valueOf((byte)(b & 0xFFFFFFFE)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 130 */     super.tick();
/* 131 */     if (isRoosting()) {
/* 132 */       setVelocity(Vec3d.ZERO);
/* 133 */       setPos(getX(), MathHelper.floor(getY()) + 1.0D - getHeight(), getZ());
/*     */     } else {
/* 135 */       setVelocity(getVelocity().multiply(1.0D, 0.6D, 1.0D));
/*     */     } 
/*     */     
/* 138 */     updateAnimations();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 143 */     super.mobTick(world);
/* 144 */     BlockPos blockPos = getBlockPos();
/* 145 */     BlockPos blockPos2 = blockPos.up();
/* 146 */     if (isRoosting()) {
/* 147 */       boolean bl = isSilent();
/* 148 */       if (world.getBlockState(blockPos2).isSolidBlock((BlockView)world, blockPos)) {
/* 149 */         if (this.random.nextInt(200) == 0) {
/* 150 */           this.headYaw = this.random.nextInt(360);
/*     */         }
/*     */         
/* 153 */         if (world.getClosestPlayer(CLOSE_PLAYER_PREDICATE, (LivingEntity)this) != null) {
/* 154 */           setRoosting(false);
/* 155 */           if (!bl) {
/* 156 */             world.syncWorldEvent(null, 1025, blockPos, 0);
/*     */           }
/*     */         } 
/*     */       } else {
/* 160 */         setRoosting(false);
/* 161 */         if (!bl) {
/* 162 */           world.syncWorldEvent(null, 1025, blockPos, 0);
/*     */         }
/*     */       } 
/*     */     } else {
/* 166 */       if (this.hangingPosition != null && (!world.isAir(this.hangingPosition) || this.hangingPosition.getY() <= world.getBottomY())) {
/* 167 */         this.hangingPosition = null;
/*     */       }
/*     */       
/* 170 */       if (this.hangingPosition == null || this.random.nextInt(30) == 0 || this.hangingPosition.isWithinDistance((Position)getPos(), 2.0D)) {
/* 171 */         this.hangingPosition = BlockPos.ofFloored(getX() + this.random.nextInt(7) - this.random.nextInt(7), getY() + this.random.nextInt(6) - 2.0D, getZ() + this.random.nextInt(7) - this.random.nextInt(7));
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 178 */       double d = this.hangingPosition.getX() + 0.5D - getX();
/* 179 */       double e = this.hangingPosition.getY() + 0.1D - getY();
/* 180 */       double f = this.hangingPosition.getZ() + 0.5D - getZ();
/* 181 */       Vec3d vec3d = getVelocity();
/* 182 */       Vec3d vec3d2 = vec3d.add((Math.signum(d) * 0.5D - vec3d.x) * 0.10000000149011612D, (Math.signum(e) * 0.699999988079071D - vec3d.y) * 0.10000000149011612D, (Math.signum(f) * 0.5D - vec3d.z) * 0.10000000149011612D);
/* 183 */       setVelocity(vec3d2);
/* 184 */       float g = (float)(MathHelper.atan2(vec3d2.z, vec3d2.x) * 57.2957763671875D) - 90.0F;
/* 185 */       float h = MathHelper.wrapDegrees(g - getYaw());
/* 186 */       this.forwardSpeed = 0.5F;
/* 187 */       setYaw(getYaw() + h);
/* 188 */       if (this.random.nextInt(100) == 0 && world.getBlockState(blockPos2).isSolidBlock((BlockView)world, blockPos2)) {
/* 189 */         setRoosting(true);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 196 */     return Entity.MoveEffect.EVENTS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {}
/*     */ 
/*     */   
/*     */   public boolean canAvoidTraps() {
/* 205 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 210 */     if (isInvulnerableTo(world, source)) {
/* 211 */       return false;
/*     */     }
/* 213 */     if (isRoosting()) {
/* 214 */       setRoosting(false);
/*     */     }
/*     */     
/* 217 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 223 */     super.readCustomData(view);
/* 224 */     this.dataTracker.set(BAT_FLAGS, Byte.valueOf(view.getByte("BatFlags", (byte)0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 229 */     super.writeCustomData(view);
/* 230 */     view.putByte("BatFlags", ((Byte)this.dataTracker.get(BAT_FLAGS)).byteValue());
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<BatEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 234 */     if (pos.getY() >= world.getTopPosition(Heightmap.Type.WORLD_SURFACE, pos).getY()) {
/* 235 */       return false;
/*     */     }
/* 237 */     int i = world.getLightLevel(pos);
/* 238 */     int j = 4;
/* 239 */     if (isTodayAroundHalloween()) {
/* 240 */       j = 7;
/* 241 */     } else if (random.nextBoolean()) {
/* 242 */       return false;
/*     */     } 
/*     */     
/* 245 */     if (i > random.nextInt(j)) {
/* 246 */       return false;
/*     */     }
/* 248 */     return !world.getBlockState(pos.down()).isIn(BlockTags.BATS_SPAWNABLE_ON) ? false : canMobSpawn(type, world, spawnReason, pos, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isTodayAroundHalloween() {
/* 254 */     LocalDate localDate = LocalDate.now();
/* 255 */     int i = localDate.get(ChronoField.DAY_OF_MONTH);
/* 256 */     int j = localDate.get(ChronoField.MONTH_OF_YEAR);
/* 257 */     return ((j == 10 && i >= 20) || (j == 11 && i <= 3));
/*     */   }
/*     */   
/*     */   private void updateAnimations() {
/* 261 */     if (isRoosting()) {
/* 262 */       this.flyingAnimationState.stop();
/* 263 */       this.roostingAnimationState.startIfNotRunning(this.age);
/*     */     } else {
/* 265 */       this.roostingAnimationState.stop();
/* 266 */       this.flyingAnimationState.startIfNotRunning(this.age);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\BatEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */