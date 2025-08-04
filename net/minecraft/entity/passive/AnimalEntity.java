/*     */ package net.minecraft.entity.passive;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.UseRemainderComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AnimalEntity extends PassiveEntity {
/*     */   protected static final int BREEDING_COOLDOWN = 6000;
/*     */   private static final int DEFAULT_LOVE_TICKS = 0;
/*     */   
/*     */   protected AnimalEntity(EntityType<? extends AnimalEntity> entityType, World world) {
/*  46 */     super((EntityType)entityType, world); this.loveTicks = 0;
/*  47 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, 16.0F);
/*  48 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, -1.0F);
/*     */   } private int loveTicks; @Nullable
/*     */   private LazyEntityReference<ServerPlayerEntity> lovingPlayer;
/*     */   public static DefaultAttributeContainer.Builder createAnimalAttributes() {
/*  52 */     return MobEntity.createMobAttributes().add(EntityAttributes.TEMPT_RANGE, 10.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/*  57 */     if (getBreedingAge() != 0) {
/*  58 */       this.loveTicks = 0;
/*     */     }
/*     */     
/*  61 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  66 */     super.tickMovement();
/*  67 */     if (getBreedingAge() != 0) {
/*  68 */       this.loveTicks = 0;
/*     */     }
/*     */     
/*  71 */     if (this.loveTicks > 0) {
/*  72 */       this.loveTicks--;
/*  73 */       if (this.loveTicks % 10 == 0) {
/*  74 */         double d = this.random.nextGaussian() * 0.02D;
/*  75 */         double e = this.random.nextGaussian() * 0.02D;
/*  76 */         double f = this.random.nextGaussian() * 0.02D;
/*  77 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.HEART, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), d, e, f);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void applyDamage(ServerWorld world, DamageSource source, float amount) {
/*  84 */     resetLoveTicks();
/*  85 */     super.applyDamage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/*  90 */     return world.getBlockState(pos.down()).isOf(Blocks.GRASS_BLOCK) ? 10.0F : world.getPhototaxisFavor(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  95 */     super.writeCustomData(view);
/*  96 */     view.putInt("InLove", this.loveTicks);
/*  97 */     LazyEntityReference.writeData(this.lovingPlayer, view, "LoveCause");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 102 */     super.readCustomData(view);
/* 103 */     this.loveTicks = view.getInt("InLove", 0);
/* 104 */     this.lovingPlayer = LazyEntityReference.fromData(view, "LoveCause");
/*     */   }
/*     */   
/*     */   public static boolean isValidNaturalSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 108 */     boolean bl = (SpawnReason.isTrialSpawner(spawnReason) || isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/* 109 */     return (world.getBlockState(pos.down()).isIn(BlockTags.ANIMALS_SPAWNABLE_ON) && bl);
/*     */   }
/*     */   
/*     */   protected static boolean isLightLevelValidForNaturalSpawn(BlockRenderView world, BlockPos pos) {
/* 113 */     return (world.getBaseLightLevel(pos, 0) > 8);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMinAmbientSoundDelay() {
/* 118 */     return 120;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 123 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getExperienceToDrop(ServerWorld world) {
/* 128 */     return 1 + this.random.nextInt(3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 135 */     ItemStack itemStack = player.getStackInHand(hand);
/* 136 */     if (isBreedingItem(itemStack)) {
/* 137 */       int i = getBreedingAge();
/* 138 */       if (player instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player; if (i == 0 && canEat()) {
/* 139 */           eat(player, hand, itemStack);
/* 140 */           lovePlayer((PlayerEntity)serverPlayerEntity);
/* 141 */           playEatSound();
/* 142 */           return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */         }  }
/*     */       
/* 145 */       if (isBaby()) {
/* 146 */         eat(player, hand, itemStack);
/* 147 */         growUp(toGrowUpAge(-i), true);
/* 148 */         playEatSound();
/* 149 */         return (ActionResult)ActionResult.SUCCESS;
/*     */       } 
/*     */       
/* 152 */       if ((getWorld()).isClient) {
/* 153 */         return (ActionResult)ActionResult.CONSUME;
/*     */       }
/*     */     } 
/*     */     
/* 157 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playEatSound() {}
/*     */   
/*     */   protected void eat(PlayerEntity player, Hand hand, ItemStack stack) {
/* 164 */     int i = stack.getCount();
/* 165 */     UseRemainderComponent useRemainderComponent = (UseRemainderComponent)stack.get(DataComponentTypes.USE_REMAINDER);
/* 166 */     stack.decrementUnlessCreative(1, (LivingEntity)player);
/* 167 */     if (useRemainderComponent != null) {
/* 168 */       Objects.requireNonNull(player); ItemStack itemStack = useRemainderComponent.convert(stack, i, player.isInCreativeMode(), player::giveOrDropStack);
/* 169 */       player.setStackInHand(hand, itemStack);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean canEat() {
/* 174 */     return (this.loveTicks <= 0);
/*     */   }
/*     */   
/*     */   public void lovePlayer(@Nullable PlayerEntity player) {
/* 178 */     this.loveTicks = 600;
/* 179 */     if (player instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player;
/* 180 */       this.lovingPlayer = new LazyEntityReference((UniquelyIdentifiable)serverPlayerEntity); }
/*     */ 
/*     */     
/* 183 */     getWorld().sendEntityStatus((Entity)this, (byte)18);
/*     */   }
/*     */   
/*     */   public void setLoveTicks(int loveTicks) {
/* 187 */     this.loveTicks = loveTicks;
/*     */   }
/*     */   
/*     */   public int getLoveTicks() {
/* 191 */     return this.loveTicks;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ServerPlayerEntity getLovingPlayer() {
/* 196 */     Objects.requireNonNull(getWorld()); return (ServerPlayerEntity)LazyEntityReference.resolve(this.lovingPlayer, getWorld()::getPlayerByUuid, ServerPlayerEntity.class);
/*     */   }
/*     */   
/*     */   public boolean isInLove() {
/* 200 */     return (this.loveTicks > 0);
/*     */   }
/*     */   
/*     */   public void resetLoveTicks() {
/* 204 */     this.loveTicks = 0;
/*     */   }
/*     */   
/*     */   public boolean canBreedWith(AnimalEntity other) {
/* 208 */     if (other == this) {
/* 209 */       return false;
/*     */     }
/* 211 */     return (other.getClass() != getClass()) ? false : ((isInLove() && other.isInLove()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void breed(ServerWorld world, AnimalEntity other) {
/* 216 */     PassiveEntity passiveEntity = createChild(world, other);
/* 217 */     if (passiveEntity == null)
/* 218 */       return;  passiveEntity.setBaby(true);
/* 219 */     passiveEntity.refreshPositionAndAngles(getX(), getY(), getZ(), 0.0F, 0.0F);
/* 220 */     breed(world, other, passiveEntity);
/* 221 */     world.spawnEntityAndPassengers((Entity)passiveEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void breed(ServerWorld world, AnimalEntity other, @Nullable PassiveEntity baby) {
/* 226 */     Optional.<ServerPlayerEntity>ofNullable(getLovingPlayer()).or(() -> Optional.ofNullable(animalEntity.getLovingPlayer())).ifPresent(player -> {
/*     */           player.incrementStat(Stats.ANIMALS_BRED);
/*     */           Criteria.BRED_ANIMALS.trigger(player, this, animalEntity, passiveEntity);
/*     */         });
/* 230 */     setBreedingAge(6000);
/* 231 */     other.setBreedingAge(6000);
/* 232 */     resetLoveTicks();
/* 233 */     other.resetLoveTicks();
/* 234 */     world.sendEntityStatus((Entity)this, (byte)18);
/* 235 */     if (world.getGameRules().getBoolean(GameRules.DO_MOB_LOOT)) {
/* 236 */       world.spawnEntity((Entity)new ExperienceOrbEntity((World)world, getX(), getY(), getZ(), getRandom().nextInt(7) + 1));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 242 */     if (status == 18) {
/* 243 */       for (int i = 0; i < 7; i++) {
/* 244 */         double d = this.random.nextGaussian() * 0.02D;
/* 245 */         double e = this.random.nextGaussian() * 0.02D;
/* 246 */         double f = this.random.nextGaussian() * 0.02D;
/* 247 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.HEART, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), d, e, f);
/*     */       } 
/*     */     } else {
/* 250 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   public abstract boolean isBreedingItem(ItemStack paramItemStack);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AnimalEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */