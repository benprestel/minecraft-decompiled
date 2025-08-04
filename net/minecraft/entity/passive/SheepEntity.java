/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Shearable;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.EatGrassGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SheepEntity extends AnimalEntity implements Shearable {
/*     */   private static final int MAX_GRASS_TIMER = 40;
/*     */   private static final TrackedData<Byte> COLOR = DataTracker.registerData(SheepEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final DyeColor DEFAULT_COLOR = DyeColor.WHITE;
/*     */   
/*     */   public SheepEntity(EntityType<? extends SheepEntity> entityType, World world) {
/*  61 */     super((EntityType)entityType, world);
/*     */   }
/*     */   private static final boolean DEFAULT_SHEARED = false; private int eatGrassTimer; private EatGrassGoal eatGrassGoal;
/*     */   
/*     */   protected void initGoals() {
/*  66 */     this.eatGrassGoal = new EatGrassGoal((MobEntity)this);
/*  67 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  68 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 1.25D));
/*  69 */     this.goalSelector.add(2, (Goal)new AnimalMateGoal(this, 1.0D));
/*  70 */     this.goalSelector.add(3, (Goal)new TemptGoal(this, 1.1D, stack -> stack.isIn(ItemTags.SHEEP_FOOD), false));
/*  71 */     this.goalSelector.add(4, (Goal)new FollowParentGoal(this, 1.1D));
/*  72 */     this.goalSelector.add(5, (Goal)this.eatGrassGoal);
/*  73 */     this.goalSelector.add(6, (Goal)new WanderAroundFarGoal(this, 1.0D));
/*  74 */     this.goalSelector.add(7, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/*  75 */     this.goalSelector.add(8, (Goal)new LookAroundGoal((MobEntity)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/*  80 */     return stack.isIn(ItemTags.SHEEP_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/*  85 */     this.eatGrassTimer = this.eatGrassGoal.getTimer();
/*  86 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  91 */     if ((getWorld()).isClient) {
/*  92 */       this.eatGrassTimer = Math.max(0, this.eatGrassTimer - 1);
/*     */     }
/*     */     
/*  95 */     super.tickMovement();
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createSheepAttributes() {
/*  99 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MAX_HEALTH, 8.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.23000000417232513D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 104 */     super.initDataTracker(builder);
/* 105 */     builder.add(COLOR, Byte.valueOf((byte)0));
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 110 */     if (status == 10) {
/* 111 */       this.eatGrassTimer = 40;
/*     */     } else {
/* 113 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getNeckAngle(float tickProgress) {
/* 118 */     if (this.eatGrassTimer <= 0)
/* 119 */       return 0.0F; 
/* 120 */     if (this.eatGrassTimer >= 4 && this.eatGrassTimer <= 36) {
/* 121 */       return 1.0F;
/*     */     }
/* 123 */     return (this.eatGrassTimer < 4) ? ((this.eatGrassTimer - tickProgress) / 4.0F) : (-((this.eatGrassTimer - 40) - tickProgress) / 4.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getHeadAngle(float tickProgress) {
/* 128 */     if (this.eatGrassTimer > 4 && this.eatGrassTimer <= 36) {
/* 129 */       float f = ((this.eatGrassTimer - 4) - tickProgress) / 32.0F;
/* 130 */       return 0.62831855F + 0.21991149F * MathHelper.sin(f * 28.7F);
/*     */     } 
/* 132 */     return (this.eatGrassTimer > 0) ? 0.62831855F : (getLerpedPitch(tickProgress) * 0.017453292F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 138 */     ItemStack itemStack = player.getStackInHand(hand);
/* 139 */     if (itemStack.isOf(Items.SHEARS)) {
/* 140 */       World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (isShearable()) {
/* 141 */           sheared(serverWorld, SoundCategory.PLAYERS, itemStack);
/* 142 */           emitGameEvent((RegistryEntry)GameEvent.SHEAR, (Entity)player);
/* 143 */           itemStack.damage(1, (LivingEntity)player, getSlotForHand(hand));
/* 144 */           return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */         }  }
/* 146 */        return (ActionResult)ActionResult.CONSUME;
/*     */     } 
/*     */     
/* 149 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void sheared(ServerWorld world, SoundCategory shearedSoundCategory, ItemStack shears) {
/* 155 */     world.playSoundFromEntity(null, (Entity)this, SoundEvents.ENTITY_SHEEP_SHEAR, shearedSoundCategory, 1.0F, 1.0F);
/* 156 */     forEachShearedItem(world, LootTables.SHEEP_SHEARING, shears, (world, stack) -> {
/*     */           for (int i = 0; i < stack.getCount(); i++) {
/*     */             ItemEntity itemEntity = dropStack(world, stack.copyWithCount(1), 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             if (itemEntity != null) {
/*     */               itemEntity.setVelocity(itemEntity.getVelocity().add(((this.random.nextFloat() - this.random.nextFloat()) * 0.1F), (this.random.nextFloat() * 0.05F), ((this.random.nextFloat() - this.random.nextFloat()) * 0.1F)));
/*     */             }
/*     */           } 
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 176 */     setSheared(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isShearable() {
/* 181 */     return (isAlive() && !isSheared() && !isBaby());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 186 */     super.writeCustomData(view);
/* 187 */     view.putBoolean("Sheared", isSheared());
/* 188 */     view.put("Color", DyeColor.INDEX_CODEC, getColor());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 193 */     super.readCustomData(view);
/* 194 */     setSheared(view.getBoolean("Sheared", false));
/* 195 */     setColor(view.read("Color", DyeColor.INDEX_CODEC).orElse(DEFAULT_COLOR));
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 200 */     return SoundEvents.ENTITY_SHEEP_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 205 */     return SoundEvents.ENTITY_SHEEP_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 210 */     return SoundEvents.ENTITY_SHEEP_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 215 */     playSound(SoundEvents.ENTITY_SHEEP_STEP, 0.15F, 1.0F);
/*     */   }
/*     */   
/*     */   public DyeColor getColor() {
/* 219 */     return DyeColor.byIndex(((Byte)this.dataTracker.get(COLOR)).byteValue() & 0xF);
/*     */   }
/*     */   
/*     */   public void setColor(DyeColor color) {
/* 223 */     byte b = ((Byte)this.dataTracker.get(COLOR)).byteValue();
/* 224 */     this.dataTracker.set(COLOR, Byte.valueOf((byte)(b & 0xF0 | color.getIndex() & 0xF)));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 230 */     return (T)((type == DataComponentTypes.SHEEP_COLOR) ? castComponentValue(type, getColor()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 235 */     copyComponentFrom(from, DataComponentTypes.SHEEP_COLOR);
/* 236 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 241 */     if (type == DataComponentTypes.SHEEP_COLOR) {
/* 242 */       setColor((DyeColor)castComponentValue(DataComponentTypes.SHEEP_COLOR, value));
/* 243 */       return true;
/*     */     } 
/* 245 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSheared() {
/* 250 */     return ((((Byte)this.dataTracker.get(COLOR)).byteValue() & 0x10) != 0);
/*     */   }
/*     */   
/*     */   public void setSheared(boolean sheared) {
/* 254 */     byte b = ((Byte)this.dataTracker.get(COLOR)).byteValue();
/* 255 */     if (sheared) {
/* 256 */       this.dataTracker.set(COLOR, Byte.valueOf((byte)(b | 0x10)));
/*     */     } else {
/* 258 */       this.dataTracker.set(COLOR, Byte.valueOf((byte)(b & 0xFFFFFFEF)));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static DyeColor selectSpawnColor(ServerWorldAccess world, BlockPos pos) {
/* 263 */     RegistryEntry<Biome> registryEntry = world.getBiome(pos);
/* 264 */     return SheepColors.select(registryEntry, world.getRandom());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public SheepEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 269 */     SheepEntity sheepEntity = (SheepEntity)EntityType.SHEEP.create((World)serverWorld, SpawnReason.BREEDING);
/* 270 */     if (sheepEntity != null) {
/* 271 */       DyeColor dyeColor = getColor();
/* 272 */       DyeColor dyeColor2 = ((SheepEntity)passiveEntity).getColor();
/* 273 */       sheepEntity.setColor(DyeColor.mixColors(serverWorld, dyeColor, dyeColor2));
/*     */     } 
/*     */     
/* 276 */     return sheepEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onEatingGrass() {
/* 281 */     super.onEatingGrass();
/* 282 */     setSheared(false);
/* 283 */     if (isBaby()) {
/* 284 */       growUp(60);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 291 */     setColor(selectSpawnColor(world, getBlockPos()));
/* 292 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SheepEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */