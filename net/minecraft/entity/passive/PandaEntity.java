/*      */ package net.minecraft.entity.passive;
/*      */ import com.mojang.serialization.Codec;
/*      */ import java.util.EnumSet;
/*      */ import java.util.List;
/*      */ import java.util.function.IntFunction;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityAttachmentType;
/*      */ import net.minecraft.entity.EntityAttachments;
/*      */ import net.minecraft.entity.EntityData;
/*      */ import net.minecraft.entity.EntityDimensions;
/*      */ import net.minecraft.entity.EntityPose;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.EquipmentSlot;
/*      */ import net.minecraft.entity.ItemEntity;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.ai.TargetPredicate;
/*      */ import net.minecraft.entity.ai.control.MoveControl;
/*      */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*      */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*      */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*      */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*      */ import net.minecraft.entity.ai.goal.Goal;
/*      */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*      */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*      */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*      */ import net.minecraft.entity.ai.goal.SwimGoal;
/*      */ import net.minecraft.entity.ai.goal.TemptGoal;
/*      */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*      */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.data.DataTracker;
/*      */ import net.minecraft.entity.data.TrackedData;
/*      */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*      */ import net.minecraft.entity.mob.HostileEntity;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.loot.LootTables;
/*      */ import net.minecraft.particle.ItemStackParticleEffect;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.predicate.entity.EntityPredicates;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.DamageTypeTags;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.StringIdentifiable;
/*      */ import net.minecraft.util.function.ValueLists;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.LocalDifficulty;
/*      */ import net.minecraft.world.ServerWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ public class PandaEntity extends AnimalEntity {
/*      */   private static final TrackedData<Integer> ASK_FOR_BAMBOO_TICKS = DataTracker.registerData(PandaEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   private static final TrackedData<Integer> SNEEZE_PROGRESS = DataTracker.registerData(PandaEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   private static final TrackedData<Integer> EATING_TICKS = DataTracker.registerData(PandaEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   private static final TrackedData<Byte> MAIN_GENE = DataTracker.registerData(PandaEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   private static final TrackedData<Byte> HIDDEN_GENE = DataTracker.registerData(PandaEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   private static final TrackedData<Byte> PANDA_FLAGS = DataTracker.registerData(PandaEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   static final TargetPredicate ASK_FOR_BAMBOO_TARGET = TargetPredicate.createNonAttackable().setBaseMaxDistance(8.0D);
/*      */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.PANDA.getDimensions().scaled(0.5F).withAttachments(EntityAttachments.builder().add(EntityAttachmentType.PASSENGER, 0.0F, 0.40625F, 0.0F));
/*      */   private static final int SNEEZING_FLAG = 2;
/*      */   private static final int PLAYING_FLAG = 4;
/*      */   private static final int SITTING_FLAG = 8;
/*      */   private static final int LYING_ON_BACK_FLAG = 16;
/*      */   private static final int EATING_ANIMATION_INTERVAL = 5;
/*      */   public static final int MAIN_GENE_MUTATION_CHANCE = 32;
/*      */   private static final int HIDDEN_GENE_MUTATION_CHANCE = 32;
/*      */   boolean shouldGetRevenge;
/*      */   boolean shouldAttack;
/*      */   public int playingTicks;
/*      */   private Vec3d playingJump;
/*      */   private float sittingAnimationProgress;
/*      */   private float lastSittingAnimationProgress;
/*      */   private float lieOnBackAnimationProgress;
/*      */   private float lastLieOnBackAnimationProgress;
/*      */   private float rollOverAnimationProgress;
/*      */   private float lastRollOverAnimationProgress;
/*      */   LookAtEntityGoal lookAtPlayerGoal;
/*      */   
/*      */   public PandaEntity(EntityType<? extends PandaEntity> entityType, World world) {
/*  101 */     super((EntityType)entityType, world);
/*  102 */     this.moveControl = new PandaMoveControl(this);
/*  103 */     if (!isBaby()) {
/*  104 */       setCanPickUpLoot(true);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/*  110 */     return (slot == EquipmentSlot.MAINHAND && canPickUpLoot());
/*      */   }
/*      */   
/*      */   public int getAskForBambooTicks() {
/*  114 */     return ((Integer)this.dataTracker.get(ASK_FOR_BAMBOO_TICKS)).intValue();
/*      */   }
/*      */   
/*      */   public void setAskForBambooTicks(int askForBambooTicks) {
/*  118 */     this.dataTracker.set(ASK_FOR_BAMBOO_TICKS, Integer.valueOf(askForBambooTicks));
/*      */   }
/*      */   
/*      */   public boolean isSneezing() {
/*  122 */     return hasPandaFlag(2);
/*      */   }
/*      */   
/*      */   public boolean isSitting() {
/*  126 */     return hasPandaFlag(8);
/*      */   }
/*      */   
/*      */   public void setSitting(boolean sitting) {
/*  130 */     setPandaFlag(8, sitting);
/*      */   }
/*      */   
/*      */   public boolean isLyingOnBack() {
/*  134 */     return hasPandaFlag(16);
/*      */   }
/*      */   
/*      */   public void setLyingOnBack(boolean lyingOnBack) {
/*  138 */     setPandaFlag(16, lyingOnBack);
/*      */   }
/*      */   
/*      */   public boolean isEating() {
/*  142 */     return (((Integer)this.dataTracker.get(EATING_TICKS)).intValue() > 0);
/*      */   }
/*      */   
/*      */   public void setEating(boolean eating) {
/*  146 */     this.dataTracker.set(EATING_TICKS, Integer.valueOf(eating ? 1 : 0));
/*      */   }
/*      */   
/*      */   private int getEatingTicks() {
/*  150 */     return ((Integer)this.dataTracker.get(EATING_TICKS)).intValue();
/*      */   }
/*      */   
/*      */   private void setEatingTicks(int eatingTicks) {
/*  154 */     this.dataTracker.set(EATING_TICKS, Integer.valueOf(eatingTicks));
/*      */   }
/*      */   
/*      */   public void setSneezing(boolean sneezing) {
/*  158 */     setPandaFlag(2, sneezing);
/*  159 */     if (!sneezing) {
/*  160 */       setSneezeProgress(0);
/*      */     }
/*      */   }
/*      */   
/*      */   public int getSneezeProgress() {
/*  165 */     return ((Integer)this.dataTracker.get(SNEEZE_PROGRESS)).intValue();
/*      */   }
/*      */   
/*      */   public void setSneezeProgress(int sneezeProgress) {
/*  169 */     this.dataTracker.set(SNEEZE_PROGRESS, Integer.valueOf(sneezeProgress));
/*      */   }
/*      */   
/*      */   public Gene getMainGene() {
/*  173 */     return Gene.byId(((Byte)this.dataTracker.get(MAIN_GENE)).byteValue());
/*      */   }
/*      */   
/*      */   public void setMainGene(Gene gene) {
/*  177 */     if (gene.getId() > 6) {
/*  178 */       gene = Gene.createRandom(this.random);
/*      */     }
/*      */     
/*  181 */     this.dataTracker.set(MAIN_GENE, Byte.valueOf((byte)gene.getId()));
/*      */   }
/*      */   
/*      */   public Gene getHiddenGene() {
/*  185 */     return Gene.byId(((Byte)this.dataTracker.get(HIDDEN_GENE)).byteValue());
/*      */   }
/*      */   
/*      */   public void setHiddenGene(Gene gene) {
/*  189 */     if (gene.getId() > 6) {
/*  190 */       gene = Gene.createRandom(this.random);
/*      */     }
/*      */     
/*  193 */     this.dataTracker.set(HIDDEN_GENE, Byte.valueOf((byte)gene.getId()));
/*      */   }
/*      */   
/*      */   public boolean isPlaying() {
/*  197 */     return hasPandaFlag(4);
/*      */   }
/*      */   
/*      */   public void setPlaying(boolean playing) {
/*  201 */     setPandaFlag(4, playing);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initDataTracker(DataTracker.Builder builder) {
/*  206 */     super.initDataTracker(builder);
/*  207 */     builder.add(ASK_FOR_BAMBOO_TICKS, Integer.valueOf(0));
/*  208 */     builder.add(SNEEZE_PROGRESS, Integer.valueOf(0));
/*  209 */     builder.add(MAIN_GENE, Byte.valueOf((byte)0));
/*  210 */     builder.add(HIDDEN_GENE, Byte.valueOf((byte)0));
/*  211 */     builder.add(PANDA_FLAGS, Byte.valueOf((byte)0));
/*  212 */     builder.add(EATING_TICKS, Integer.valueOf(0));
/*      */   }
/*      */   
/*      */   private boolean hasPandaFlag(int bitmask) {
/*  216 */     return ((((Byte)this.dataTracker.get(PANDA_FLAGS)).byteValue() & bitmask) != 0);
/*      */   }
/*      */   
/*      */   private void setPandaFlag(int mask, boolean value) {
/*  220 */     byte b = ((Byte)this.dataTracker.get(PANDA_FLAGS)).byteValue();
/*  221 */     if (value) {
/*  222 */       this.dataTracker.set(PANDA_FLAGS, Byte.valueOf((byte)(b | mask)));
/*      */     } else {
/*  224 */       this.dataTracker.set(PANDA_FLAGS, Byte.valueOf((byte)(b & (mask ^ 0xFFFFFFFF))));
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeCustomData(WriteView view) {
/*  230 */     super.writeCustomData(view);
/*  231 */     view.put("MainGene", Gene.CODEC, getMainGene());
/*  232 */     view.put("HiddenGene", Gene.CODEC, getHiddenGene());
/*      */   }
/*      */ 
/*      */   
/*      */   protected void readCustomData(ReadView view) {
/*  237 */     super.readCustomData(view);
/*  238 */     setMainGene(view.read("MainGene", Gene.CODEC).orElse(Gene.NORMAL));
/*  239 */     setHiddenGene(view.read("HiddenGene", Gene.CODEC).orElse(Gene.NORMAL));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/*  245 */     PandaEntity pandaEntity = (PandaEntity)EntityType.PANDA.create((World)world, SpawnReason.BREEDING);
/*  246 */     if (pandaEntity != null) {
/*  247 */       if (entity instanceof PandaEntity) { PandaEntity pandaEntity2 = (PandaEntity)entity;
/*  248 */         pandaEntity.initGenes(this, pandaEntity2); }
/*      */ 
/*      */       
/*  251 */       pandaEntity.resetAttributes();
/*      */     } 
/*      */     
/*  254 */     return pandaEntity;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initGoals() {
/*  259 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  260 */     this.goalSelector.add(2, (Goal)new PandaEscapeDangerGoal(this, 2.0D));
/*  261 */     this.goalSelector.add(2, (Goal)new PandaMateGoal(this, 1.0D));
/*  262 */     this.goalSelector.add(3, (Goal)new AttackGoal(this, 1.2000000476837158D, true));
/*  263 */     this.goalSelector.add(4, (Goal)new TemptGoal(this, 1.0D, stack -> stack.isIn(ItemTags.PANDA_FOOD), false));
/*  264 */     this.goalSelector.add(6, (Goal)new PandaFleeGoal<>(this, PlayerEntity.class, 8.0F, 2.0D, 2.0D));
/*  265 */     this.goalSelector.add(6, (Goal)new PandaFleeGoal<>(this, HostileEntity.class, 4.0F, 2.0D, 2.0D));
/*  266 */     this.goalSelector.add(7, new PickUpFoodGoal(this));
/*  267 */     this.goalSelector.add(8, new LieOnBackGoal(this));
/*  268 */     this.goalSelector.add(8, new SneezeGoal(this));
/*  269 */     this.lookAtPlayerGoal = new LookAtEntityGoal(this, (Class)PlayerEntity.class, 6.0F);
/*  270 */     this.goalSelector.add(9, (Goal)this.lookAtPlayerGoal);
/*  271 */     this.goalSelector.add(10, (Goal)new LookAroundGoal((MobEntity)this));
/*  272 */     this.goalSelector.add(12, new PlayGoal(this));
/*  273 */     this.goalSelector.add(13, (Goal)new FollowParentGoal(this, 1.25D));
/*  274 */     this.goalSelector.add(14, (Goal)new WanderAroundFarGoal(this, 1.0D));
/*  275 */     this.targetSelector.add(1, (Goal)(new PandaRevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
/*      */   }
/*      */   
/*      */   public static DefaultAttributeContainer.Builder createPandaAttributes() {
/*  279 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MOVEMENT_SPEED, 0.15000000596046448D).add(EntityAttributes.ATTACK_DAMAGE, 6.0D);
/*      */   }
/*      */   
/*      */   public Gene getProductGene() {
/*  283 */     return Gene.getProductGene(getMainGene(), getHiddenGene());
/*      */   }
/*      */   
/*      */   public boolean isLazy() {
/*  287 */     return (getProductGene() == Gene.LAZY);
/*      */   }
/*      */   
/*      */   public boolean isWorried() {
/*  291 */     return (getProductGene() == Gene.WORRIED);
/*      */   }
/*      */   
/*      */   public boolean isPlayful() {
/*  295 */     return (getProductGene() == Gene.PLAYFUL);
/*      */   }
/*      */   
/*      */   public boolean isBrown() {
/*  299 */     return (getProductGene() == Gene.BROWN);
/*      */   }
/*      */   
/*      */   public boolean isWeak() {
/*  303 */     return (getProductGene() == Gene.WEAK);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isAttacking() {
/*  308 */     return (getProductGene() == Gene.AGGRESSIVE);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canBeLeashed() {
/*  313 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean tryAttack(ServerWorld world, Entity target) {
/*  318 */     if (!isAttacking()) {
/*  319 */       this.shouldAttack = true;
/*      */     }
/*      */     
/*  322 */     return super.tryAttack(world, target);
/*      */   }
/*      */ 
/*      */   
/*      */   public void playAttackSound() {
/*  327 */     playSound(SoundEvents.ENTITY_PANDA_BITE, 1.0F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  332 */     super.tick();
/*  333 */     if (isWorried()) {
/*  334 */       if (getWorld().isThundering() && !isTouchingWater()) {
/*  335 */         setSitting(true);
/*  336 */         setEating(false);
/*  337 */       } else if (!isEating()) {
/*  338 */         setSitting(false);
/*      */       } 
/*      */     }
/*      */     
/*  342 */     LivingEntity livingEntity = getTarget();
/*  343 */     if (livingEntity == null) {
/*  344 */       this.shouldGetRevenge = false;
/*  345 */       this.shouldAttack = false;
/*      */     } 
/*      */     
/*  348 */     if (getAskForBambooTicks() > 0) {
/*  349 */       if (livingEntity != null) {
/*  350 */         lookAtEntity((Entity)livingEntity, 90.0F, 90.0F);
/*      */       }
/*      */       
/*  353 */       if (getAskForBambooTicks() == 29 || getAskForBambooTicks() == 14) {
/*  354 */         playSound(SoundEvents.ENTITY_PANDA_CANT_BREED, 1.0F, 1.0F);
/*      */       }
/*      */       
/*  357 */       setAskForBambooTicks(getAskForBambooTicks() - 1);
/*      */     } 
/*      */     
/*  360 */     if (isSneezing()) {
/*  361 */       setSneezeProgress(getSneezeProgress() + 1);
/*  362 */       if (getSneezeProgress() > 20) {
/*  363 */         setSneezing(false);
/*  364 */         sneeze();
/*  365 */       } else if (getSneezeProgress() == 1) {
/*  366 */         playSound(SoundEvents.ENTITY_PANDA_PRE_SNEEZE, 1.0F, 1.0F);
/*      */       } 
/*      */     } 
/*      */     
/*  370 */     if (isPlaying()) {
/*  371 */       updatePlaying();
/*      */     } else {
/*  373 */       this.playingTicks = 0;
/*      */     } 
/*      */     
/*  376 */     if (isSitting()) {
/*  377 */       setPitch(0.0F);
/*      */     }
/*      */     
/*  380 */     updateSittingAnimation();
/*  381 */     updateEatingAnimation();
/*  382 */     updateLieOnBackAnimation();
/*  383 */     updateRollOverAnimation();
/*      */   }
/*      */   
/*      */   public boolean isScaredByThunderstorm() {
/*  387 */     return (isWorried() && getWorld().isThundering());
/*      */   }
/*      */   
/*      */   private void updateEatingAnimation() {
/*  391 */     if (!isEating() && isSitting() && !isScaredByThunderstorm() && !getEquippedStack(EquipmentSlot.MAINHAND).isEmpty() && this.random.nextInt(80) == 1) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  396 */       setEating(true);
/*  397 */     } else if (getEquippedStack(EquipmentSlot.MAINHAND).isEmpty() || !isSitting()) {
/*  398 */       setEating(false);
/*      */     } 
/*      */     
/*  401 */     if (isEating()) {
/*  402 */       playEatingAnimation();
/*  403 */       if (!(getWorld()).isClient && getEatingTicks() > 80 && this.random.nextInt(20) == 1) {
/*  404 */         if (getEatingTicks() > 100 && getEquippedStack(EquipmentSlot.MAINHAND).isIn(ItemTags.PANDA_EATS_FROM_GROUND)) {
/*  405 */           if (!(getWorld()).isClient) {
/*  406 */             equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/*  407 */             emitGameEvent((RegistryEntry)GameEvent.EAT);
/*      */           } 
/*      */           
/*  410 */           setSitting(false);
/*      */         } 
/*      */         
/*  413 */         setEating(false);
/*      */         
/*      */         return;
/*      */       } 
/*  417 */       setEatingTicks(getEatingTicks() + 1);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void playEatingAnimation() {
/*  422 */     if (getEatingTicks() % 5 == 0) {
/*  423 */       playSound(SoundEvents.ENTITY_PANDA_EAT, 0.5F + 0.5F * this.random.nextInt(2), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*      */       
/*  425 */       for (int i = 0; i < 6; i++) {
/*  426 */         Vec3d vec3d = new Vec3d((this.random.nextFloat() - 0.5D) * 0.1D, Math.random() * 0.1D + 0.1D, (this.random.nextFloat() - 0.5D) * 0.1D);
/*  427 */         vec3d = vec3d.rotateX(-getPitch() * 0.017453292F);
/*  428 */         vec3d = vec3d.rotateY(-getYaw() * 0.017453292F);
/*  429 */         double d = -this.random.nextFloat() * 0.6D - 0.3D;
/*  430 */         Vec3d vec3d2 = new Vec3d((this.random.nextFloat() - 0.5D) * 0.8D, d, 1.0D + (this.random.nextFloat() - 0.5D) * 0.4D);
/*  431 */         vec3d2 = vec3d2.rotateY(-this.bodyYaw * 0.017453292F);
/*  432 */         vec3d2 = vec3d2.add(getX(), getEyeY() + 1.0D, getZ());
/*  433 */         getWorld().addParticleClient((ParticleEffect)new ItemStackParticleEffect(ParticleTypes.ITEM, getEquippedStack(EquipmentSlot.MAINHAND)), vec3d2.x, vec3d2.y, vec3d2.z, vec3d.x, vec3d.y + 0.05D, vec3d.z);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void updateSittingAnimation() {
/*  448 */     this.lastSittingAnimationProgress = this.sittingAnimationProgress;
/*  449 */     if (isSitting()) {
/*  450 */       this.sittingAnimationProgress = Math.min(1.0F, this.sittingAnimationProgress + 0.15F);
/*      */     } else {
/*  452 */       this.sittingAnimationProgress = Math.max(0.0F, this.sittingAnimationProgress - 0.19F);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void updateLieOnBackAnimation() {
/*  457 */     this.lastLieOnBackAnimationProgress = this.lieOnBackAnimationProgress;
/*  458 */     if (isLyingOnBack()) {
/*  459 */       this.lieOnBackAnimationProgress = Math.min(1.0F, this.lieOnBackAnimationProgress + 0.15F);
/*      */     } else {
/*  461 */       this.lieOnBackAnimationProgress = Math.max(0.0F, this.lieOnBackAnimationProgress - 0.19F);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void updateRollOverAnimation() {
/*  466 */     this.lastRollOverAnimationProgress = this.rollOverAnimationProgress;
/*  467 */     if (isPlaying()) {
/*  468 */       this.rollOverAnimationProgress = Math.min(1.0F, this.rollOverAnimationProgress + 0.15F);
/*      */     } else {
/*  470 */       this.rollOverAnimationProgress = Math.max(0.0F, this.rollOverAnimationProgress - 0.19F);
/*      */     } 
/*      */   }
/*      */   
/*      */   public float getSittingAnimationProgress(float tickProgress) {
/*  475 */     return MathHelper.lerp(tickProgress, this.lastSittingAnimationProgress, this.sittingAnimationProgress);
/*      */   }
/*      */   
/*      */   public float getLieOnBackAnimationProgress(float tickProgress) {
/*  479 */     return MathHelper.lerp(tickProgress, this.lastLieOnBackAnimationProgress, this.lieOnBackAnimationProgress);
/*      */   }
/*      */   
/*      */   public float getRollOverAnimationProgress(float tickProgress) {
/*  483 */     return MathHelper.lerp(tickProgress, this.lastRollOverAnimationProgress, this.rollOverAnimationProgress);
/*      */   }
/*      */   
/*      */   private void updatePlaying() {
/*  487 */     this.playingTicks++;
/*  488 */     if (this.playingTicks > 32) {
/*  489 */       setPlaying(false); return;
/*      */     } 
/*  491 */     if (!(getWorld()).isClient) {
/*  492 */       Vec3d vec3d = getVelocity();
/*  493 */       if (this.playingTicks == 1) {
/*  494 */         float f = getYaw() * 0.017453292F;
/*  495 */         float g = isBaby() ? 0.1F : 0.2F;
/*  496 */         this.playingJump = new Vec3d(vec3d.x + (-MathHelper.sin(f) * g), 0.0D, vec3d.z + (MathHelper.cos(f) * g));
/*  497 */         setVelocity(this.playingJump.add(0.0D, 0.27D, 0.0D));
/*  498 */       } else if (this.playingTicks == 7.0F || this.playingTicks == 15.0F || this.playingTicks == 23.0F) {
/*      */ 
/*      */         
/*  501 */         setVelocity(0.0D, isOnGround() ? 0.27D : vec3d.y, 0.0D);
/*      */       } else {
/*      */         setVelocity(this.playingJump.x, vec3d.y, this.playingJump.z);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   private void sneeze() {
/*  508 */     Vec3d vec3d = getVelocity();
/*  509 */     World world = getWorld();
/*  510 */     world.addParticleClient((ParticleEffect)ParticleTypes.SNEEZE, getX() - (getWidth() + 1.0F) * 0.5D * MathHelper.sin(this.bodyYaw * 0.017453292F), getEyeY() - 0.10000000149011612D, getZ() + (getWidth() + 1.0F) * 0.5D * MathHelper.cos(this.bodyYaw * 0.017453292F), vec3d.x, 0.0D, vec3d.z);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  519 */     playSound(SoundEvents.ENTITY_PANDA_SNEEZE, 1.0F, 1.0F);
/*      */     
/*  521 */     List<PandaEntity> list = world.getNonSpectatingEntities(PandaEntity.class, getBoundingBox().expand(10.0D)); for (PandaEntity pandaEntity : list) {
/*  522 */       if (!pandaEntity.isBaby() && pandaEntity.isOnGround() && !pandaEntity.isTouchingWater() && pandaEntity.isIdle()) {
/*  523 */         pandaEntity.jump();
/*      */       }
/*      */     } 
/*      */     
/*  527 */     World world1 = getWorld(); if (world1 instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world1; if (serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_LOOT)) {
/*  528 */         forEachGiftedItem(serverWorld, LootTables.PANDA_SNEEZE_GAMEPLAY, this::dropStack);
/*      */       } }
/*      */   
/*      */   }
/*      */   
/*      */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/*  534 */     if (getEquippedStack(EquipmentSlot.MAINHAND).isEmpty() && canEatFromGround(itemEntity)) {
/*  535 */       triggerItemPickedUpByEntityCriteria(itemEntity);
/*  536 */       ItemStack itemStack = itemEntity.getStack();
/*  537 */       equipStack(EquipmentSlot.MAINHAND, itemStack);
/*  538 */       setDropGuaranteed(EquipmentSlot.MAINHAND);
/*  539 */       sendPickup((Entity)itemEntity, itemStack.getCount());
/*  540 */       itemEntity.discard();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  546 */     setSitting(false);
/*  547 */     return super.damage(world, source, amount);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  553 */     Random random = world.getRandom();
/*  554 */     setMainGene(Gene.createRandom(random));
/*  555 */     setHiddenGene(Gene.createRandom(random));
/*  556 */     resetAttributes();
/*  557 */     if (entityData == null) {
/*  558 */       entityData = new PassiveEntity.PassiveData(0.2F);
/*      */     }
/*      */     
/*  561 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*      */   }
/*      */   
/*      */   public void initGenes(PandaEntity mother, @Nullable PandaEntity father) {
/*  565 */     if (father == null) {
/*  566 */       if (this.random.nextBoolean()) {
/*  567 */         setMainGene(mother.getRandomGene());
/*  568 */         setHiddenGene(Gene.createRandom(this.random));
/*      */       } else {
/*  570 */         setMainGene(Gene.createRandom(this.random));
/*  571 */         setHiddenGene(mother.getRandomGene());
/*      */       } 
/*  573 */     } else if (this.random.nextBoolean()) {
/*  574 */       setMainGene(mother.getRandomGene());
/*  575 */       setHiddenGene(father.getRandomGene());
/*      */     } else {
/*  577 */       setMainGene(father.getRandomGene());
/*  578 */       setHiddenGene(mother.getRandomGene());
/*      */     } 
/*      */     
/*  581 */     if (this.random.nextInt(32) == 0) {
/*  582 */       setMainGene(Gene.createRandom(this.random));
/*      */     }
/*      */     
/*  585 */     if (this.random.nextInt(32) == 0) {
/*  586 */       setHiddenGene(Gene.createRandom(this.random));
/*      */     }
/*      */   }
/*      */   
/*      */   private Gene getRandomGene() {
/*  591 */     return this.random.nextBoolean() ? getMainGene() : getHiddenGene();
/*      */   }
/*      */   
/*      */   public void resetAttributes() {
/*  595 */     if (isWeak()) {
/*  596 */       getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue(10.0D);
/*      */     }
/*      */     
/*  599 */     if (isLazy()) {
/*  600 */       getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).setBaseValue(0.07000000029802322D);
/*      */     }
/*      */   }
/*      */   
/*      */   void stop() {
/*  605 */     if (!isTouchingWater()) {
/*  606 */       setForwardSpeed(0.0F);
/*  607 */       getNavigation().stop();
/*  608 */       setSitting(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/*  614 */     ItemStack itemStack = player.getStackInHand(hand);
/*  615 */     if (isScaredByThunderstorm())
/*  616 */       return (ActionResult)ActionResult.PASS; 
/*  617 */     if (isLyingOnBack()) {
/*  618 */       setLyingOnBack(false);
/*  619 */       return (ActionResult)ActionResult.SUCCESS;
/*  620 */     }  if (isBreedingItem(itemStack)) {
/*  621 */       if (getTarget() != null) {
/*  622 */         this.shouldGetRevenge = true;
/*      */       }
/*      */       
/*  625 */       if (isBaby()) {
/*  626 */         eat(player, hand, itemStack);
/*  627 */         growUp((int)((-getBreedingAge() / 20) * 0.1F), true);
/*  628 */       } else if (!(getWorld()).isClient && getBreedingAge() == 0 && canEat()) {
/*  629 */         eat(player, hand, itemStack);
/*  630 */         lovePlayer(player);
/*      */       } else {
/*  632 */         World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!isSitting() && !isTouchingWater())
/*      */           
/*      */           { 
/*      */             
/*  636 */             stop();
/*  637 */             setEating(true);
/*  638 */             ItemStack itemStack2 = getEquippedStack(EquipmentSlot.MAINHAND);
/*  639 */             if (!itemStack2.isEmpty() && !player.isInCreativeMode()) {
/*  640 */               dropStack(serverWorld, itemStack2);
/*      */             }
/*      */             
/*  643 */             equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)itemStack.getItem(), 1));
/*  644 */             eat(player, hand, itemStack); } else { return (ActionResult)ActionResult.PASS; }  }
/*      */         else { return (ActionResult)ActionResult.PASS; }
/*      */       
/*  647 */       }  return (ActionResult)ActionResult.SUCCESS_SERVER;
/*      */     } 
/*  649 */     return (ActionResult)ActionResult.PASS;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getAmbientSound() {
/*  656 */     if (isAttacking()) {
/*  657 */       return SoundEvents.ENTITY_PANDA_AGGRESSIVE_AMBIENT;
/*      */     }
/*  659 */     return isWorried() ? SoundEvents.ENTITY_PANDA_WORRIED_AMBIENT : SoundEvents.ENTITY_PANDA_AMBIENT;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void playStepSound(BlockPos pos, BlockState state) {
/*  665 */     playSound(SoundEvents.ENTITY_PANDA_STEP, 0.15F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isBreedingItem(ItemStack stack) {
/*  670 */     return stack.isIn(ItemTags.PANDA_FOOD);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getDeathSound() {
/*  676 */     return SoundEvents.ENTITY_PANDA_DEATH;
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getHurtSound(DamageSource source) {
/*  682 */     return SoundEvents.ENTITY_PANDA_HURT;
/*      */   }
/*      */   
/*      */   public boolean isIdle() {
/*  686 */     return (!isLyingOnBack() && !isScaredByThunderstorm() && !isEating() && !isPlaying() && !isSitting());
/*      */   }
/*      */ 
/*      */   
/*      */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/*  691 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*      */   }
/*      */   
/*      */   private static boolean canEatFromGround(ItemEntity itemEntity) {
/*  695 */     return (itemEntity.getStack().isIn(ItemTags.PANDA_EATS_FROM_GROUND) && itemEntity.isAlive() && !itemEntity.cannotPickup());
/*      */   }
/*      */   
/*      */   private static class AttackGoal extends MeleeAttackGoal {
/*      */     private final PandaEntity panda;
/*      */     
/*      */     public AttackGoal(PandaEntity panda, double speed, boolean pauseWhenMobIdle) {
/*  702 */       super(panda, speed, pauseWhenMobIdle);
/*  703 */       this.panda = panda;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/*  708 */       return (this.panda.isIdle() && super.canStart());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public enum Gene
/*      */     implements StringIdentifiable
/*      */   {
/*      */     NORMAL(0, "normal", false),
/*      */     LAZY(1, "lazy", false),
/*      */     WORRIED(2, "worried", false),
/*      */     PLAYFUL(3, "playful", false),
/*      */     BROWN(4, "brown", true),
/*      */     WEAK(5, "weak", true),
/*      */     AGGRESSIVE(6, "aggressive", false);
/*      */     public static final Codec<Gene> CODEC = (Codec<Gene>)StringIdentifiable.createCodec(Gene::values);
/*      */     private static final IntFunction<Gene> BY_ID = ValueLists.createIndexToValueFunction(Gene::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*      */     private static final int field_30350 = 6;
/*      */     private final int id;
/*      */     private final String name;
/*      */     private final boolean recessive;
/*      */     
/*      */     Gene(int id, String name, boolean recessive) {
/*  731 */       this.id = id;
/*  732 */       this.name = name;
/*  733 */       this.recessive = recessive;
/*      */     }
/*      */     
/*      */     public int getId() {
/*  737 */       return this.id;
/*      */     }
/*      */ 
/*      */     
/*      */     public String asString() {
/*  742 */       return this.name;
/*      */     }
/*      */     
/*      */     public boolean isRecessive() {
/*  746 */       return this.recessive;
/*      */     }
/*      */     
/*      */     static Gene getProductGene(Gene mainGene, Gene hiddenGene) {
/*  750 */       if (mainGene.isRecessive()) {
/*  751 */         return (mainGene == hiddenGene) ? mainGene : NORMAL;
/*      */       }
/*  753 */       return mainGene;
/*      */     }
/*      */ 
/*      */     
/*      */     public static Gene byId(int id) {
/*  758 */       return BY_ID.apply(id);
/*      */     }
/*      */     
/*      */     public static Gene createRandom(Random random) {
/*  762 */       int i = random.nextInt(16);
/*  763 */       if (i == 0)
/*  764 */         return LAZY; 
/*  765 */       if (i == 1)
/*  766 */         return WORRIED; 
/*  767 */       if (i == 2)
/*  768 */         return PLAYFUL; 
/*  769 */       if (i == 4)
/*  770 */         return AGGRESSIVE; 
/*  771 */       if (i < 9) {
/*  772 */         return WEAK;
/*      */       }
/*  774 */       return (i < 11) ? BROWN : NORMAL;
/*      */     }
/*      */     static {
/*      */     
/*      */     } }
/*      */   
/*      */   private static class LieOnBackGoal extends Goal { private final PandaEntity panda;
/*      */     private int nextLieOnBackAge;
/*      */     
/*      */     public LieOnBackGoal(PandaEntity panda) {
/*  784 */       this.panda = panda;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/*  789 */       return (this.nextLieOnBackAge < this.panda.age && this.panda.isLazy() && this.panda.isIdle() && PandaEntity.method_6511(this.panda).nextInt(toGoalTicks(400)) == 1);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/*  794 */       if (this.panda.isTouchingWater() || (!this.panda.isLazy() && PandaEntity.method_6531(this.panda).nextInt(toGoalTicks(600)) == 1))
/*      */       {
/*  796 */         return false; } 
/*      */       return !(PandaEntity.method_6506(this.panda).nextInt(toGoalTicks(2000)) == 1);
/*      */     }
/*      */     
/*      */     public void start() {
/*  801 */       this.panda.setLyingOnBack(true);
/*  802 */       this.nextLieOnBackAge = 0;
/*      */     }
/*      */ 
/*      */     
/*      */     public void stop() {
/*  807 */       this.panda.setLyingOnBack(false);
/*  808 */       this.nextLieOnBackAge = this.panda.age + 200;
/*      */     } }
/*      */ 
/*      */   
/*      */   private static class LookAtEntityGoal extends net.minecraft.entity.ai.goal.LookAtEntityGoal {
/*      */     private final PandaEntity panda;
/*      */     
/*      */     public LookAtEntityGoal(PandaEntity panda, Class<? extends LivingEntity> targetType, float range) {
/*  816 */       super((MobEntity)panda, targetType, range);
/*  817 */       this.panda = panda;
/*      */     }
/*      */     
/*      */     public void setTarget(LivingEntity target) {
/*  821 */       this.target = (Entity)target;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/*  826 */       return (this.target != null && super.shouldContinue());
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/*  831 */       if (this.mob.getRandom().nextFloat() >= this.chance) {
/*  832 */         return false;
/*      */       }
/*  834 */       if (this.target == null) {
/*  835 */         ServerWorld serverWorld = getServerWorld((Entity)this.mob);
/*  836 */         if (this.targetType == PlayerEntity.class) {
/*  837 */           this.target = (Entity)serverWorld.getClosestPlayer(this.targetPredicate, (LivingEntity)this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
/*      */         } else {
/*      */           
/*  840 */           this.target = (Entity)serverWorld.getClosestEntity(this.mob.getWorld().getEntitiesByClass(this.targetType, this.mob.getBoundingBox().expand(this.range, 3.0D, this.range), livingEntity -> true), this.targetPredicate, (LivingEntity)this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  850 */       return (this.panda.isIdle() && this.target != null);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void tick() {
/*  856 */       if (this.target != null)
/*  857 */         super.tick(); 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PandaEscapeDangerGoal
/*      */     extends EscapeDangerGoal {
/*      */     private final PandaEntity panda;
/*      */     
/*      */     public PandaEscapeDangerGoal(PandaEntity panda, double speed) {
/*  866 */       super(panda, speed, DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES);
/*  867 */       this.panda = panda;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/*  872 */       if (this.panda.isSitting()) {
/*  873 */         this.panda.getNavigation().stop();
/*  874 */         return false;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1124 */       return super.shouldContinue();
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PandaFleeGoal<T extends LivingEntity> extends FleeEntityGoal<T> {
/*      */     private final PandaEntity panda;
/*      */     
/*      */     public PandaFleeGoal(PandaEntity panda, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) {
/*      */       super(panda, fleeFromType, distance, slowSpeed, fastSpeed, EntityPredicates.EXCEPT_SPECTATOR::test);
/*      */       this.panda = panda;
/*      */     }
/*      */     
/*      */     public boolean canStart() {
/*      */       return (this.panda.isWorried() && this.panda.isIdle() && super.canStart());
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PandaMateGoal extends AnimalMateGoal {
/*      */     private final PandaEntity panda;
/*      */     private int nextAskPlayerForBambooAge;
/*      */     
/*      */     public PandaMateGoal(PandaEntity panda, double chance) {
/*      */       super(panda, chance);
/*      */       this.panda = panda;
/*      */     }
/*      */     
/*      */     public boolean canStart() {
/*      */       if (super.canStart() && this.panda.getAskForBambooTicks() == 0) {
/*      */         if (!isBambooClose()) {
/*      */           if (this.nextAskPlayerForBambooAge <= this.panda.age) {
/*      */             this.panda.setAskForBambooTicks(32);
/*      */             this.nextAskPlayerForBambooAge = this.panda.age + 600;
/*      */             if (this.panda.canActVoluntarily()) {
/*      */               PlayerEntity playerEntity = this.world.getClosestPlayer(PandaEntity.ASK_FOR_BAMBOO_TARGET, (LivingEntity)this.panda);
/*      */               this.panda.lookAtPlayerGoal.setTarget((LivingEntity)playerEntity);
/*      */             } 
/*      */           } 
/*      */           return false;
/*      */         } 
/*      */         return true;
/*      */       } 
/*      */       return false;
/*      */     }
/*      */     
/*      */     private boolean isBambooClose() {
/*      */       BlockPos blockPos = this.panda.getBlockPos();
/*      */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/*      */       for (int i = 0; i < 3; i++) {
/*      */         for (int j = 0; j < 8; j++) {
/*      */           int k;
/*      */           for (k = 0; k <= j; k = (k > 0) ? -k : (1 - k)) {
/*      */             int l;
/*      */             for (l = (k < j && k > -j) ? j : 0; l <= j; l = (l > 0) ? -l : (1 - l)) {
/*      */               mutable.set((Vec3i)blockPos, k, i, l);
/*      */               if (this.world.getBlockState((BlockPos)mutable).isOf(Blocks.BAMBOO))
/*      */                 return true; 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       return false;
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PandaMoveControl extends MoveControl {
/*      */     private final PandaEntity panda;
/*      */     
/*      */     public PandaMoveControl(PandaEntity panda) {
/*      */       super((MobEntity)panda);
/*      */       this.panda = panda;
/*      */     }
/*      */     
/*      */     public void tick() {
/*      */       if (!this.panda.isIdle())
/*      */         return; 
/*      */       super.tick();
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PandaRevengeGoal extends RevengeGoal {
/*      */     private final PandaEntity panda;
/*      */     
/*      */     public PandaRevengeGoal(PandaEntity panda, Class<?>... noRevengeTypes) {
/*      */       super(panda, noRevengeTypes);
/*      */       this.panda = panda;
/*      */     }
/*      */     
/*      */     public boolean shouldContinue() {
/*      */       if (this.panda.shouldGetRevenge || this.panda.shouldAttack) {
/*      */         this.panda.setTarget(null);
/*      */         return false;
/*      */       } 
/*      */       return super.shouldContinue();
/*      */     }
/*      */     
/*      */     protected void setMobEntityTarget(MobEntity mob, LivingEntity target) {
/*      */       if (mob instanceof PandaEntity && mob.isAttacking())
/*      */         mob.setTarget(target); 
/*      */     }
/*      */   }
/*      */   
/*      */   private class PickUpFoodGoal extends Goal {
/*      */     private int startAge;
/*      */     
/*      */     public PickUpFoodGoal(PandaEntity pandaEntity) {
/*      */       setControls(EnumSet.of(Goal.Control.MOVE));
/*      */     }
/*      */     
/*      */     public boolean canStart() {
/*      */       if (this.startAge > this.field_6805.age || this.field_6805.isBaby() || this.field_6805.isTouchingWater() || !this.field_6805.isIdle() || this.field_6805.getAskForBambooTicks() > 0)
/*      */         return false; 
/*      */       if (!this.field_6805.getEquippedStack(EquipmentSlot.MAINHAND).isEmpty())
/*      */         return true; 
/*      */       return !this.field_6805.getWorld().getEntitiesByClass(ItemEntity.class, this.field_6805.getBoundingBox().expand(6.0D, 6.0D, 6.0D), PandaEntity::canEatFromGround).isEmpty();
/*      */     }
/*      */     
/*      */     public boolean shouldContinue() {
/*      */       if (this.field_6805.isTouchingWater() || (!this.field_6805.isLazy() && PandaEntity.method_6559(this.field_6805).nextInt(toGoalTicks(600)) == 1))
/*      */         return false; 
/*      */       return !(PandaEntity.method_6507(this.field_6805).nextInt(toGoalTicks(2000)) == 1);
/*      */     }
/*      */     
/*      */     public void tick() {
/*      */       if (!this.field_6805.isSitting() && !this.field_6805.getEquippedStack(EquipmentSlot.MAINHAND).isEmpty())
/*      */         this.field_6805.stop(); 
/*      */     }
/*      */     
/*      */     public void start() {
/*      */       if (this.field_6805.getEquippedStack(EquipmentSlot.MAINHAND).isEmpty()) {
/*      */         List<ItemEntity> list = this.field_6805.getWorld().getEntitiesByClass(ItemEntity.class, this.field_6805.getBoundingBox().expand(8.0D, 8.0D, 8.0D), PandaEntity::canEatFromGround);
/*      */         if (!list.isEmpty())
/*      */           this.field_6805.getNavigation().startMovingTo((Entity)list.getFirst(), 1.2000000476837158D); 
/*      */       } else {
/*      */         this.field_6805.stop();
/*      */       } 
/*      */       this.startAge = 0;
/*      */     }
/*      */     
/*      */     public void stop() {
/*      */       ItemStack itemStack = this.field_6805.getEquippedStack(EquipmentSlot.MAINHAND);
/*      */       if (!itemStack.isEmpty()) {
/*      */         this.field_6805.dropStack(castToServerWorld(this.field_6805.getWorld()), itemStack);
/*      */         this.field_6805.equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/*      */         int i = this.field_6805.isLazy() ? (PandaEntity.method_36641(this.field_6805).nextInt(50) + 10) : (PandaEntity.method_6542(this.field_6805).nextInt(150) + 10);
/*      */         this.startAge = this.field_6805.age + i * 20;
/*      */       } 
/*      */       this.field_6805.setSitting(false);
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PlayGoal extends Goal {
/*      */     private final PandaEntity panda;
/*      */     
/*      */     public PlayGoal(PandaEntity panda) {
/*      */       this.panda = panda;
/*      */       setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK, Goal.Control.JUMP));
/*      */     }
/*      */     
/*      */     public boolean canStart() {
/*      */       if ((!this.panda.isBaby() && !this.panda.isPlayful()) || !this.panda.isOnGround())
/*      */         return false; 
/*      */       if (!this.panda.isIdle())
/*      */         return false; 
/*      */       float f = this.panda.getYaw() * 0.017453292F;
/*      */       float g = -MathHelper.sin(f);
/*      */       float h = MathHelper.cos(f);
/*      */       int i = (Math.abs(g) > 0.5D) ? MathHelper.sign(g) : 0;
/*      */       int j = (Math.abs(h) > 0.5D) ? MathHelper.sign(h) : 0;
/*      */       if (this.panda.getWorld().getBlockState(this.panda.getBlockPos().add(i, -1, j)).isAir())
/*      */         return true; 
/*      */       return (this.panda.isPlayful() && PandaEntity.method_36640(this.panda).nextInt(toGoalTicks(60)) == 1) ? true : ((PandaEntity.method_24838(this.panda).nextInt(toGoalTicks(500)) == 1));
/*      */     }
/*      */     
/*      */     public boolean shouldContinue() {
/*      */       return false;
/*      */     }
/*      */     
/*      */     public void start() {
/*      */       this.panda.setPlaying(true);
/*      */     }
/*      */     
/*      */     public boolean canStop() {
/*      */       return false;
/*      */     }
/*      */   }
/*      */   
/*      */   private static class SneezeGoal extends Goal {
/*      */     private final PandaEntity panda;
/*      */     
/*      */     public SneezeGoal(PandaEntity panda) {
/*      */       this.panda = panda;
/*      */     }
/*      */     
/*      */     public boolean canStart() {
/*      */       if (!this.panda.isBaby() || !this.panda.isIdle())
/*      */         return false; 
/*      */       return (this.panda.isWeak() && PandaEntity.method_6551(this.panda).nextInt(toGoalTicks(500)) == 1) ? true : ((PandaEntity.method_6556(this.panda).nextInt(toGoalTicks(6000)) == 1));
/*      */     }
/*      */     
/*      */     public boolean shouldContinue() {
/*      */       return false;
/*      */     }
/*      */     
/*      */     public void start() {
/*      */       this.panda.setSneezing(true);
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\PandaEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */