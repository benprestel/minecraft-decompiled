/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.time.LocalDate;
/*     */ import java.time.temporal.ChronoField;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.RangedAttackMob;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.AvoidSunlightGoal;
/*     */ import net.minecraft.entity.ai.goal.BowAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeSunlightGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.passive.TurtleEntity;
/*     */ import net.minecraft.entity.passive.WolfEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileUtil;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.RangedWeaponItem;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractSkeletonEntity
/*     */   extends HostileEntity
/*     */   implements RangedAttackMob
/*     */ {
/*     */   private static final int HARD_ATTACK_INTERVAL = 20;
/*     */   private static final int REGULAR_ATTACK_INTERVAL = 40;
/*     */   private final BowAttackGoal<AbstractSkeletonEntity> bowAttackGoal;
/*     */   private final MeleeAttackGoal meleeAttackGoal;
/*     */   
/*     */   protected AbstractSkeletonEntity(EntityType<? extends AbstractSkeletonEntity> entityType, World world) {
/*  69 */     super((EntityType)entityType, world); this.bowAttackGoal = new BowAttackGoal(this, 1.0D, 20, 15.0F); this.meleeAttackGoal = new MeleeAttackGoal(this, this, 1.2D, false) { public void stop() { super.stop(); this.field_7223.setAttacking(false); } public void start() { super.start(); this.field_7223.setAttacking(true); } }
/*  70 */       ; updateAttackType();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  75 */     this.goalSelector.add(2, (Goal)new AvoidSunlightGoal(this));
/*  76 */     this.goalSelector.add(3, (Goal)new EscapeSunlightGoal(this, 1.0D));
/*  77 */     this.goalSelector.add(3, (Goal)new FleeEntityGoal(this, WolfEntity.class, 6.0F, 1.0D, 1.2D));
/*  78 */     this.goalSelector.add(5, (Goal)new WanderAroundFarGoal(this, 1.0D));
/*  79 */     this.goalSelector.add(6, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
/*  80 */     this.goalSelector.add(6, (Goal)new LookAroundGoal(this));
/*  81 */     this.targetSelector.add(1, (Goal)new RevengeGoal(this, new Class[0]));
/*  82 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, true));
/*  83 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, IronGolemEntity.class, true));
/*  84 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, TurtleEntity.class, 10, true, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createAbstractSkeletonAttributes() {
/*  88 */     return HostileEntity.createHostileAttributes().add(EntityAttributes.MOVEMENT_SPEED, 0.25D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/*  93 */     playSound(getStepSound(), 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   abstract SoundEvent getStepSound();
/*     */   
/*     */   public void tickMovement() {
/* 100 */     boolean bl = isAffectedByDaylight();
/* 101 */     if (bl) {
/* 102 */       ItemStack itemStack = getEquippedStack(EquipmentSlot.HEAD);
/* 103 */       if (!itemStack.isEmpty()) {
/* 104 */         if (itemStack.isDamageable()) {
/* 105 */           Item item = itemStack.getItem();
/* 106 */           itemStack.setDamage(itemStack.getDamage() + this.random.nextInt(2));
/* 107 */           if (itemStack.getDamage() >= itemStack.getMaxDamage()) {
/* 108 */             sendEquipmentBreakStatus(item, EquipmentSlot.HEAD);
/* 109 */             equipStack(EquipmentSlot.HEAD, ItemStack.EMPTY);
/*     */           } 
/*     */         } 
/*     */         
/* 113 */         bl = false;
/*     */       } 
/*     */       
/* 116 */       if (bl) {
/* 117 */         setOnFireFor(8.0F);
/*     */       }
/*     */     } 
/*     */     
/* 121 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickRiding() {
/* 126 */     super.tickRiding();
/* 127 */     Entity entity = getControllingVehicle(); if (entity instanceof PathAwareEntity) { PathAwareEntity pathAwareEntity = (PathAwareEntity)entity;
/* 128 */       this.bodyYaw = pathAwareEntity.bodyYaw; }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/* 134 */     super.initEquipment(random, localDifficulty);
/* 135 */     equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.BOW));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 141 */     entityData = super.initialize(world, difficulty, spawnReason, entityData);
/* 142 */     Random random = world.getRandom();
/* 143 */     initEquipment(random, difficulty);
/* 144 */     updateEnchantments(world, random, difficulty);
/* 145 */     updateAttackType();
/* 146 */     setCanPickUpLoot((random.nextFloat() < 0.55F * difficulty.getClampedLocalDifficulty()));
/* 147 */     if (getEquippedStack(EquipmentSlot.HEAD).isEmpty()) {
/* 148 */       LocalDate localDate = LocalDate.now();
/* 149 */       int i = localDate.get(ChronoField.DAY_OF_MONTH);
/* 150 */       int j = localDate.get(ChronoField.MONTH_OF_YEAR);
/* 151 */       if (j == 10 && i == 31 && random.nextFloat() < 0.25F) {
/* 152 */         equipStack(EquipmentSlot.HEAD, new ItemStack((random.nextFloat() < 0.1F) ? (ItemConvertible)Blocks.JACK_O_LANTERN : (ItemConvertible)Blocks.CARVED_PUMPKIN));
/* 153 */         setEquipmentDropChance(EquipmentSlot.HEAD, 0.0F);
/*     */       } 
/*     */     } 
/*     */     
/* 157 */     return entityData;
/*     */   }
/*     */   
/*     */   public void updateAttackType() {
/* 161 */     if (getWorld() == null || (getWorld()).isClient)
/* 162 */       return;  this.goalSelector.remove((Goal)this.meleeAttackGoal);
/* 163 */     this.goalSelector.remove((Goal)this.bowAttackGoal);
/* 164 */     ItemStack itemStack = getStackInHand(ProjectileUtil.getHandPossiblyHolding(this, Items.BOW));
/* 165 */     if (itemStack.isOf(Items.BOW)) {
/* 166 */       int i = getHardAttackInterval();
/* 167 */       if (getWorld().getDifficulty() != Difficulty.HARD) {
/* 168 */         i = getRegularAttackInterval();
/*     */       }
/*     */       
/* 171 */       this.bowAttackGoal.setAttackInterval(i);
/* 172 */       this.goalSelector.add(4, (Goal)this.bowAttackGoal);
/*     */     } else {
/* 174 */       this.goalSelector.add(4, (Goal)this.meleeAttackGoal);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getHardAttackInterval() {
/* 180 */     return 20;
/*     */   }
/*     */   
/*     */   protected int getRegularAttackInterval() {
/* 184 */     return 40;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 189 */     ItemStack itemStack = getStackInHand(ProjectileUtil.getHandPossiblyHolding(this, Items.BOW));
/* 190 */     ItemStack itemStack2 = getProjectileType(itemStack);
/* 191 */     PersistentProjectileEntity persistentProjectileEntity = createArrowProjectile(itemStack2, pullProgress, itemStack);
/* 192 */     double d = target.getX() - getX();
/* 193 */     double e = target.getBodyY(0.3333333333333333D) - persistentProjectileEntity.getY();
/* 194 */     double f = target.getZ() - getZ();
/* 195 */     double g = Math.sqrt(d * d + f * f);
/* 196 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 197 */       ProjectileEntity.spawnWithVelocity((ProjectileEntity)persistentProjectileEntity, serverWorld, itemStack2, d, e + g * 0.20000000298023224D, f, 1.6F, (14 - serverWorld
/* 198 */           .getDifficulty().getId() * 4)); }
/*     */ 
/*     */ 
/*     */     
/* 202 */     playSound(SoundEvents.ENTITY_SKELETON_SHOOT, 1.0F, 1.0F / (getRandom().nextFloat() * 0.4F + 0.8F));
/*     */   }
/*     */   
/*     */   protected PersistentProjectileEntity createArrowProjectile(ItemStack arrow, float damageModifier, @Nullable ItemStack shotFrom) {
/* 206 */     return ProjectileUtil.createArrowProjectile(this, arrow, damageModifier, shotFrom);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseRangedWeapon(RangedWeaponItem weapon) {
/* 211 */     return (weapon == Items.BOW);
/*     */   }
/*     */ 
/*     */   
/*     */   public TagKey<Item> getPreferredWeapons() {
/* 216 */     return ItemTags.SKELETON_PREFERRED_WEAPONS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 221 */     super.readCustomData(view);
/* 222 */     updateAttackType();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onEquipStack(EquipmentSlot slot, ItemStack oldStack, ItemStack newStack) {
/* 227 */     super.onEquipStack(slot, oldStack, newStack);
/* 228 */     if (!(getWorld()).isClient) {
/* 229 */       updateAttackType();
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isShaking() {
/* 234 */     return isFrozen();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\AbstractSkeletonEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */