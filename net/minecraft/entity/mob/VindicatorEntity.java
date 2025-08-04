/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.EnumSet;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProvider;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProviders;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.passive.MerchantEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class VindicatorEntity extends IllagerEntity {
/*     */   private static final String JOHNNY_KEY = "Johnny";
/*     */   static final Predicate<Difficulty> DIFFICULTY_ALLOWS_DOOR_BREAKING_PREDICATE;
/*     */   
/*     */   static {
/*  48 */     DIFFICULTY_ALLOWS_DOOR_BREAKING_PREDICATE = (difficulty -> (difficulty == Difficulty.NORMAL || difficulty == Difficulty.HARD));
/*     */   }
/*     */   private static final boolean DEFAULT_JOHNNY = false; boolean johnny;
/*     */   
/*     */   public VindicatorEntity(EntityType<? extends VindicatorEntity> entityType, World world) {
/*  53 */     super((EntityType)entityType, world); this.johnny = false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  58 */     super.initGoals();
/*  59 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  60 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal((PathAwareEntity)this, CreakingEntity.class, 8.0F, 1.0D, 1.2D));
/*  61 */     this.goalSelector.add(2, (Goal)new BreakDoorGoal((MobEntity)this));
/*  62 */     this.goalSelector.add(3, (Goal)new IllagerEntity.LongDoorInteractGoal(this, this));
/*  63 */     this.goalSelector.add(4, (Goal)new RaiderEntity.PatrolApproachGoal(this, 10.0F));
/*  64 */     this.goalSelector.add(5, (Goal)new MeleeAttackGoal((PathAwareEntity)this, 1.0D, false));
/*  65 */     this.targetSelector.add(1, (Goal)(new RevengeGoal((PathAwareEntity)this, new Class[] { RaiderEntity.class })).setGroupRevenge(new Class[0]));
/*  66 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, true));
/*  67 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, MerchantEntity.class, true));
/*  68 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, IronGolemEntity.class, true));
/*  69 */     this.targetSelector.add(4, (Goal)new TargetGoal(this));
/*  70 */     this.goalSelector.add(8, (Goal)new WanderAroundGoal((PathAwareEntity)this, 0.6D));
/*  71 */     this.goalSelector.add(9, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 3.0F, 1.0F));
/*  72 */     this.goalSelector.add(10, (Goal)new LookAtEntityGoal((MobEntity)this, MobEntity.class, 8.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/*  77 */     if (!isAiDisabled() && NavigationConditions.hasMobNavigation((MobEntity)this)) {
/*  78 */       boolean bl = world.hasRaidAt(getBlockPos());
/*  79 */       getNavigation().setCanOpenDoors(bl);
/*     */     } 
/*     */     
/*  82 */     super.mobTick(world);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createVindicatorAttributes() {
/*  86 */     return HostileEntity.createHostileAttributes()
/*  87 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.3499999940395355D)
/*  88 */       .add(EntityAttributes.FOLLOW_RANGE, 12.0D)
/*  89 */       .add(EntityAttributes.MAX_HEALTH, 24.0D)
/*  90 */       .add(EntityAttributes.ATTACK_DAMAGE, 5.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  95 */     super.writeCustomData(view);
/*  96 */     if (this.johnny) {
/*  97 */       view.putBoolean("Johnny", true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public IllagerEntity.State getState() {
/* 103 */     if (isAttacking()) {
/* 104 */       return IllagerEntity.State.ATTACKING;
/*     */     }
/* 106 */     return isCelebrating() ? IllagerEntity.State.CELEBRATING : IllagerEntity.State.CROSSED;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 112 */     super.readCustomData(view);
/* 113 */     this.johnny = view.getBoolean("Johnny", false);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getCelebratingSound() {
/* 118 */     return SoundEvents.ENTITY_VINDICATOR_CELEBRATE;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 124 */     EntityData entityData2 = super.initialize(world, difficulty, spawnReason, entityData);
/* 125 */     getNavigation().setCanOpenDoors(true);
/* 126 */     Random random = world.getRandom();
/* 127 */     initEquipment(random, difficulty);
/* 128 */     updateEnchantments(world, random, difficulty);
/* 129 */     return entityData2;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/* 134 */     if (getRaid() == null) {
/* 135 */       equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.IRON_AXE));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCustomName(@Nullable Text name) {
/* 141 */     super.setCustomName(name);
/* 142 */     if (!this.johnny && name != null && name.getString().equals("Johnny")) {
/* 143 */       this.johnny = true;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 149 */     return SoundEvents.ENTITY_VINDICATOR_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 154 */     return SoundEvents.ENTITY_VINDICATOR_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 159 */     return SoundEvents.ENTITY_VINDICATOR_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addBonusForWave(ServerWorld world, int wave, boolean unused) {
/* 164 */     ItemStack itemStack = new ItemStack((ItemConvertible)Items.IRON_AXE);
/* 165 */     Raid raid = getRaid();
/* 166 */     boolean bl = (this.random.nextFloat() <= raid.getEnchantmentChance());
/* 167 */     if (bl) {
/*     */ 
/*     */       
/* 170 */       RegistryKey<EnchantmentProvider> registryKey = (wave > raid.getMaxWaves(Difficulty.NORMAL)) ? EnchantmentProviders.VINDICATOR_POST_WAVE_5_RAID : EnchantmentProviders.VINDICATOR_RAID;
/* 171 */       EnchantmentHelper.applyEnchantmentProvider(itemStack, world.getRegistryManager(), registryKey, world.getLocalDifficulty(getBlockPos()), this.random);
/*     */     } 
/*     */     
/* 174 */     equipStack(EquipmentSlot.MAINHAND, itemStack);
/*     */   }
/*     */   
/*     */   private static class BreakDoorGoal extends net.minecraft.entity.ai.goal.BreakDoorGoal {
/*     */     public BreakDoorGoal(MobEntity mobEntity) {
/* 179 */       super(mobEntity, 6, VindicatorEntity.DIFFICULTY_ALLOWS_DOOR_BREAKING_PREDICATE);
/* 180 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 185 */       VindicatorEntity vindicatorEntity = (VindicatorEntity)this.mob;
/* 186 */       return (vindicatorEntity.hasActiveRaid() && super.shouldContinue());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 191 */       VindicatorEntity vindicatorEntity = (VindicatorEntity)this.mob;
/* 192 */       return (vindicatorEntity.hasActiveRaid() && VindicatorEntity.method_20257(vindicatorEntity).nextInt(toGoalTicks(10)) == 0 && super.canStart());
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 197 */       super.start();
/* 198 */       this.mob.setDespawnCounter(0);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TargetGoal extends ActiveTargetGoal<LivingEntity> {
/*     */     public TargetGoal(VindicatorEntity vindicator) {
/* 204 */       super((MobEntity)vindicator, LivingEntity.class, 0, true, true, (target, world) -> target.isMobOrPlayer());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 209 */       return (((VindicatorEntity)this.mob).johnny && super.canStart());
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 214 */       super.start();
/* 215 */       this.mob.setDespawnCounter(0);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\VindicatorEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */