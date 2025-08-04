/*     */ package net.minecraft.entity.passive;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Shearable;
/*     */ import net.minecraft.entity.ai.RangedAttackMob;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.ProjectileAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.entity.projectile.thrown.SnowballEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SnowGolemEntity extends GolemEntity implements Shearable, RangedAttackMob {
/*     */   private static final TrackedData<Byte> SNOW_GOLEM_FLAGS = DataTracker.registerData(SnowGolemEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   
/*     */   public SnowGolemEntity(EntityType<? extends SnowGolemEntity> entityType, World world) {
/*  51 */     super((EntityType)entityType, world);
/*     */   }
/*     */   private static final byte HAS_PUMPKIN_FLAG = 16; private static final boolean DEFAULT_HAS_PUMPKIN = true;
/*     */   
/*     */   protected void initGoals() {
/*  56 */     this.goalSelector.add(1, (Goal)new ProjectileAttackGoal(this, 1.25D, 20, 10.0F));
/*  57 */     this.goalSelector.add(2, (Goal)new WanderAroundFarGoal(this, 1.0D, 1.0000001E-5F));
/*  58 */     this.goalSelector.add(3, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/*  59 */     this.goalSelector.add(4, (Goal)new LookAroundGoal((MobEntity)this));
/*  60 */     this.targetSelector.add(1, (Goal)new ActiveTargetGoal((MobEntity)this, MobEntity.class, 10, true, false, (entity, serverWorld) -> entity instanceof net.minecraft.entity.mob.Monster));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createSnowGolemAttributes() {
/*  64 */     return MobEntity.createMobAttributes().add(EntityAttributes.MAX_HEALTH, 4.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.20000000298023224D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  69 */     super.initDataTracker(builder);
/*  70 */     builder.add(SNOW_GOLEM_FLAGS, Byte.valueOf((byte)16));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  75 */     super.writeCustomData(view);
/*  76 */     view.putBoolean("Pumpkin", hasPumpkin());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  81 */     super.readCustomData(view);
/*  82 */     setHasPumpkin(view.getBoolean("Pumpkin", true));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hurtByWater() {
/*  87 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  92 */     super.tickMovement();
/*  93 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  94 */       if (getWorld().getBiome(getBlockPos()).isIn(BiomeTags.SNOW_GOLEM_MELTS)) {
/*  95 */         damage(serverWorld, getDamageSources().onFire(), 1.0F);
/*     */       }
/*     */       
/*  98 */       if (!serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/*     */         return;
/*     */       }
/*     */       
/* 102 */       BlockState blockState = Blocks.SNOW.getDefaultState();
/*     */       
/* 104 */       for (int i = 0; i < 4; i++) {
/* 105 */         int j = MathHelper.floor(getX() + ((i % 2 * 2 - 1) * 0.25F));
/* 106 */         int k = MathHelper.floor(getY());
/* 107 */         int l = MathHelper.floor(getZ() + ((i / 2 % 2 * 2 - 1) * 0.25F));
/* 108 */         BlockPos blockPos = new BlockPos(j, k, l);
/* 109 */         if (getWorld().getBlockState(blockPos).isAir() && blockState.canPlaceAt((WorldView)getWorld(), blockPos)) {
/* 110 */           getWorld().setBlockState(blockPos, blockState);
/* 111 */           getWorld().emitGameEvent((RegistryEntry)GameEvent.BLOCK_PLACE, blockPos, GameEvent.Emitter.of((Entity)this, blockState));
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 119 */     double d = target.getX() - getX();
/* 120 */     double e = target.getEyeY() - 1.100000023841858D;
/* 121 */     double f = target.getZ() - getZ();
/* 122 */     double g = Math.sqrt(d * d + f * f) * 0.20000000298023224D;
/* 123 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 124 */       ItemStack itemStack = new ItemStack((ItemConvertible)Items.SNOWBALL);
/*     */       
/* 126 */       ProjectileEntity.spawn((ProjectileEntity)new SnowballEntity((World)serverWorld, (LivingEntity)this, itemStack), serverWorld, itemStack, entity -> entity.setVelocity(d, e + f - entity.getY(), g, 1.6F, 12.0F)); }
/*     */ 
/*     */ 
/*     */     
/* 130 */     playSound(SoundEvents.ENTITY_SNOW_GOLEM_SHOOT, 1.0F, 0.4F / (getRandom().nextFloat() * 0.4F + 0.8F));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 135 */     ItemStack itemStack = player.getStackInHand(hand);
/* 136 */     if (itemStack.isOf(Items.SHEARS) && isShearable()) {
/* 137 */       World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 138 */         sheared(serverWorld, SoundCategory.PLAYERS, itemStack);
/* 139 */         emitGameEvent((RegistryEntry)GameEvent.SHEAR, (Entity)player);
/* 140 */         itemStack.damage(1, (LivingEntity)player, getSlotForHand(hand)); }
/*     */ 
/*     */       
/* 143 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 145 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void sheared(ServerWorld world, SoundCategory shearedSoundCategory, ItemStack shears) {
/* 151 */     world.playSoundFromEntity(null, (Entity)this, SoundEvents.ENTITY_SNOW_GOLEM_SHEAR, shearedSoundCategory, 1.0F, 1.0F);
/* 152 */     setHasPumpkin(false);
/*     */     
/* 154 */     forEachShearedItem(world, LootTables.SNOW_GOLEM_SHEARING, shears, (serverWorld, itemStack) -> dropStack(serverWorld, itemStack, getStandingEyeHeight()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isShearable() {
/* 160 */     return (isAlive() && hasPumpkin());
/*     */   }
/*     */   
/*     */   public boolean hasPumpkin() {
/* 164 */     return ((((Byte)this.dataTracker.get(SNOW_GOLEM_FLAGS)).byteValue() & 0x10) != 0);
/*     */   }
/*     */   
/*     */   public void setHasPumpkin(boolean hasPumpkin) {
/* 168 */     byte b = ((Byte)this.dataTracker.get(SNOW_GOLEM_FLAGS)).byteValue();
/* 169 */     if (hasPumpkin) {
/* 170 */       this.dataTracker.set(SNOW_GOLEM_FLAGS, Byte.valueOf((byte)(b | 0x10)));
/*     */     } else {
/* 172 */       this.dataTracker.set(SNOW_GOLEM_FLAGS, Byte.valueOf((byte)(b & 0xFFFFFFEF)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 179 */     return SoundEvents.ENTITY_SNOW_GOLEM_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 185 */     return SoundEvents.ENTITY_SNOW_GOLEM_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getDeathSound() {
/* 191 */     return SoundEvents.ENTITY_SNOW_GOLEM_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 196 */     return new Vec3d(0.0D, (0.75F * getStandingEyeHeight()), (getWidth() * 0.4F));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SnowGolemEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */