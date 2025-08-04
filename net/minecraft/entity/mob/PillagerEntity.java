/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProvider;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProviders;
/*     */ import net.minecraft.entity.CrossbowUser;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.InventoryOwner;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.CrossbowAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.passive.MerchantEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.RangedWeaponItem;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PillagerEntity extends IllagerEntity implements CrossbowUser, InventoryOwner {
/*     */   private static final TrackedData<Boolean> CHARGING = DataTracker.registerData(PillagerEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final int field_30478 = 5;
/*     */   
/*     */   public PillagerEntity(EntityType<? extends PillagerEntity> entityType, World world) {
/*  63 */     super((EntityType)entityType, world); this.inventory = new SimpleInventory(5);
/*     */   }
/*     */   private static final int field_30476 = 300; private final SimpleInventory inventory;
/*     */   
/*     */   protected void initGoals() {
/*  68 */     super.initGoals();
/*  69 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  70 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal((PathAwareEntity)this, CreakingEntity.class, 8.0F, 1.0D, 1.2D));
/*  71 */     this.goalSelector.add(2, (Goal)new RaiderEntity.PatrolApproachGoal(this, 10.0F));
/*  72 */     this.goalSelector.add(3, (Goal)new CrossbowAttackGoal((HostileEntity)this, 1.0D, 8.0F));
/*  73 */     this.goalSelector.add(8, (Goal)new WanderAroundGoal((PathAwareEntity)this, 0.6D));
/*  74 */     this.goalSelector.add(9, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 15.0F, 1.0F));
/*  75 */     this.goalSelector.add(10, (Goal)new LookAtEntityGoal((MobEntity)this, MobEntity.class, 15.0F));
/*  76 */     this.targetSelector.add(1, (Goal)(new RevengeGoal((PathAwareEntity)this, new Class[] { RaiderEntity.class })).setGroupRevenge(new Class[0]));
/*  77 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, true));
/*  78 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, MerchantEntity.class, false));
/*  79 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, IronGolemEntity.class, true));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createPillagerAttributes() {
/*  83 */     return HostileEntity.createHostileAttributes()
/*  84 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.3499999940395355D)
/*  85 */       .add(EntityAttributes.MAX_HEALTH, 24.0D)
/*  86 */       .add(EntityAttributes.ATTACK_DAMAGE, 5.0D)
/*  87 */       .add(EntityAttributes.FOLLOW_RANGE, 32.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  92 */     super.initDataTracker(builder);
/*  93 */     builder.add(CHARGING, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseRangedWeapon(RangedWeaponItem weapon) {
/*  98 */     return (weapon == Items.CROSSBOW);
/*     */   }
/*     */   
/*     */   public boolean isCharging() {
/* 102 */     return ((Boolean)this.dataTracker.get(CHARGING)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCharging(boolean charging) {
/* 107 */     this.dataTracker.set(CHARGING, Boolean.valueOf(charging));
/*     */   }
/*     */ 
/*     */   
/*     */   public void postShoot() {
/* 112 */     this.despawnCounter = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public TagKey<Item> getPreferredWeapons() {
/* 117 */     return ItemTags.PILLAGER_PREFERRED_WEAPONS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 122 */     super.writeCustomData(view);
/* 123 */     writeInventory(view);
/*     */   }
/*     */ 
/*     */   
/*     */   public IllagerEntity.State getState() {
/* 128 */     if (isCharging())
/* 129 */       return IllagerEntity.State.CROSSBOW_CHARGE; 
/* 130 */     if (isHolding(Items.CROSSBOW)) {
/* 131 */       return IllagerEntity.State.CROSSBOW_HOLD;
/*     */     }
/* 133 */     return isAttacking() ? IllagerEntity.State.ATTACKING : IllagerEntity.State.NEUTRAL;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 139 */     super.readCustomData(view);
/* 140 */     readInventory(view);
/* 141 */     setCanPickUpLoot(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 146 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLimitPerChunk() {
/* 151 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 157 */     Random random = world.getRandom();
/* 158 */     initEquipment(random, difficulty);
/* 159 */     updateEnchantments(world, random, difficulty);
/* 160 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/* 165 */     equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.CROSSBOW));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void enchantMainHandItem(ServerWorldAccess world, Random random, LocalDifficulty localDifficulty) {
/* 170 */     super.enchantMainHandItem(world, random, localDifficulty);
/* 171 */     if (random.nextInt(300) == 0) {
/* 172 */       ItemStack itemStack = getMainHandStack();
/* 173 */       if (itemStack.isOf(Items.CROSSBOW)) {
/* 174 */         EnchantmentHelper.applyEnchantmentProvider(itemStack, world.getRegistryManager(), EnchantmentProviders.PILLAGER_SPAWN_CROSSBOW, localDifficulty, random);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 181 */     return SoundEvents.ENTITY_PILLAGER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 186 */     return SoundEvents.ENTITY_PILLAGER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 191 */     return SoundEvents.ENTITY_PILLAGER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 196 */     shoot((LivingEntity)this, 1.6F);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleInventory getInventory() {
/* 201 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/* 206 */     ItemStack itemStack = itemEntity.getStack();
/* 207 */     if (itemStack.getItem() instanceof net.minecraft.item.BannerItem) {
/* 208 */       super.loot(world, itemEntity);
/* 209 */     } else if (isRaidCaptain(itemStack)) {
/* 210 */       triggerItemPickedUpByEntityCriteria(itemEntity);
/* 211 */       ItemStack itemStack2 = this.inventory.addStack(itemStack);
/* 212 */       if (itemStack2.isEmpty()) {
/* 213 */         itemEntity.discard();
/*     */       } else {
/* 215 */         itemStack.setCount(itemStack2.getCount());
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean isRaidCaptain(ItemStack stack) {
/* 221 */     return (hasActiveRaid() && stack.isOf(Items.WHITE_BANNER));
/*     */   }
/*     */ 
/*     */   
/*     */   public StackReference getStackReference(int mappedIndex) {
/* 226 */     int i = mappedIndex - 300;
/* 227 */     return (i >= 0 && i < this.inventory.size()) ? StackReference.of((Inventory)this.inventory, i) : super.getStackReference(mappedIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addBonusForWave(ServerWorld world, int wave, boolean unused) {
/* 232 */     Raid raid = getRaid();
/* 233 */     boolean bl = (this.random.nextFloat() <= raid.getEnchantmentChance());
/* 234 */     if (bl) {
/* 235 */       RegistryKey<EnchantmentProvider> registryKey; ItemStack itemStack = new ItemStack((ItemConvertible)Items.CROSSBOW);
/*     */       
/* 237 */       if (wave > raid.getMaxWaves(Difficulty.NORMAL)) {
/* 238 */         registryKey = EnchantmentProviders.PILLAGER_POST_WAVE_5_RAID;
/* 239 */       } else if (wave > raid.getMaxWaves(Difficulty.EASY)) {
/* 240 */         registryKey = EnchantmentProviders.PILLAGER_POST_WAVE_3_RAID;
/*     */       } else {
/* 242 */         registryKey = null;
/*     */       } 
/*     */       
/* 245 */       if (registryKey != null) {
/*     */         
/* 247 */         EnchantmentHelper.applyEnchantmentProvider(itemStack, world.getRegistryManager(), registryKey, world.getLocalDifficulty(getBlockPos()), getRandom());
/*     */         
/* 249 */         equipStack(EquipmentSlot.MAINHAND, itemStack);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getCelebratingSound() {
/* 256 */     return SoundEvents.ENTITY_PILLAGER_CELEBRATE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PillagerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */