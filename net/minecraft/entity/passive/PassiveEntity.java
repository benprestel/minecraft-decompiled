/*     */ package net.minecraft.entity.passive;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.vehicle.AbstractBoatEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class PassiveEntity extends PathAwareEntity {
/*     */   private static final TrackedData<Boolean> CHILD = DataTracker.registerData(PassiveEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   public static final int BABY_AGE = -24000;
/*     */   private static final int HAPPY_TICKS = 40;
/*     */   protected static final int DEFAULT_AGE = 0;
/*     */   protected static final int DEFAULT_FORCED_AGE = 0;
/*     */   protected int breedingAge;
/*     */   protected int forcedAge;
/*     */   protected int happyTicksRemaining;
/*     */   
/*     */   protected PassiveEntity(EntityType<? extends PassiveEntity> entityType, World world) {
/*  32 */     super(entityType, world); this.breedingAge = 0; this.forcedAge = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  37 */     if (entityData == null) {
/*  38 */       entityData = new PassiveData(true);
/*     */     }
/*     */     
/*  41 */     PassiveData passiveData = (PassiveData)entityData;
/*  42 */     if (passiveData.canSpawnBaby() && passiveData.getSpawnedCount() > 0 && world.getRandom().nextFloat() <= passiveData.getBabyChance()) {
/*  43 */       setBreedingAge(-24000);
/*     */     }
/*     */     
/*  46 */     passiveData.countSpawned();
/*  47 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public abstract PassiveEntity createChild(ServerWorld paramServerWorld, PassiveEntity paramPassiveEntity);
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  55 */     super.initDataTracker(builder);
/*  56 */     builder.add(CHILD, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   public boolean isReadyToBreed() {
/*  60 */     return false;
/*     */   }
/*     */   
/*     */   public int getBreedingAge() {
/*  64 */     if ((getWorld()).isClient) {
/*  65 */       return ((Boolean)this.dataTracker.get(CHILD)).booleanValue() ? -1 : 1;
/*     */     }
/*  67 */     return this.breedingAge;
/*     */   }
/*     */ 
/*     */   
/*     */   public void growUp(int age, boolean overGrow) {
/*  72 */     int i = getBreedingAge();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  78 */     int j = i; i += age * 20; if (i > 0) i = 0;  int k = i - j;
/*  79 */     setBreedingAge(i);
/*  80 */     if (overGrow) {
/*  81 */       this.forcedAge += k;
/*  82 */       if (this.happyTicksRemaining == 0) {
/*  83 */         this.happyTicksRemaining = 40;
/*     */       }
/*     */     } 
/*     */     
/*  87 */     if (getBreedingAge() == 0) {
/*  88 */       setBreedingAge(this.forcedAge);
/*     */     }
/*     */   }
/*     */   
/*     */   public void growUp(int age) {
/*  93 */     growUp(age, false);
/*     */   }
/*     */   
/*     */   public void setBreedingAge(int age) {
/*  97 */     int i = getBreedingAge();
/*  98 */     this.breedingAge = age;
/*  99 */     if ((i < 0 && age >= 0) || (i >= 0 && age < 0)) {
/* 100 */       this.dataTracker.set(CHILD, Boolean.valueOf((age < 0)));
/* 101 */       onGrowUp();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 107 */     super.writeCustomData(view);
/* 108 */     view.putInt("Age", getBreedingAge());
/* 109 */     view.putInt("ForcedAge", this.forcedAge);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 114 */     super.readCustomData(view);
/* 115 */     setBreedingAge(view.getInt("Age", 0));
/* 116 */     this.forcedAge = view.getInt("ForcedAge", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 121 */     if (CHILD.equals(data)) {
/* 122 */       calculateDimensions();
/*     */     }
/*     */     
/* 125 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 130 */     super.tickMovement();
/* 131 */     if ((getWorld()).isClient) {
/* 132 */       if (this.happyTicksRemaining > 0) {
/* 133 */         if (this.happyTicksRemaining % 4 == 0) {
/* 134 */           getWorld().addParticleClient((ParticleEffect)ParticleTypes.HAPPY_VILLAGER, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), 0.0D, 0.0D, 0.0D);
/*     */         }
/*     */ 
/*     */         
/* 138 */         this.happyTicksRemaining--;
/*     */       } 
/* 140 */     } else if (isAlive()) {
/* 141 */       int i = getBreedingAge();
/* 142 */       if (i < 0) {
/* 143 */         setBreedingAge(++i);
/* 144 */       } else if (i > 0) {
/* 145 */         setBreedingAge(--i);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void onGrowUp() {
/* 151 */     if (!isBaby() && hasVehicle()) { Entity entity = getVehicle(); if (entity instanceof AbstractBoatEntity) { AbstractBoatEntity abstractBoatEntity = (AbstractBoatEntity)entity; if (!abstractBoatEntity.isSmallerThanBoat((Entity)this))
/* 152 */           stopRiding();  }
/*     */        }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean isBaby() {
/* 158 */     return (getBreedingAge() < 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBaby(boolean baby) {
/* 163 */     setBreedingAge(baby ? -24000 : 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int toGrowUpAge(int breedingAge) {
/* 175 */     return (int)((breedingAge / 20) * 0.1F);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public int getForcedAge() {
/* 180 */     return this.forcedAge;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public int getHappyTicksRemaining() {
/* 185 */     return this.happyTicksRemaining;
/*     */   }
/*     */   
/*     */   public static class PassiveData implements EntityData {
/*     */     private int spawnCount;
/*     */     private final boolean babyAllowed;
/*     */     private final float babyChance;
/*     */     
/*     */     public PassiveData(boolean babyAllowed, float babyChance) {
/* 194 */       this.babyAllowed = babyAllowed;
/* 195 */       this.babyChance = babyChance;
/*     */     }
/*     */     
/*     */     public PassiveData(boolean babyAllowed) {
/* 199 */       this(babyAllowed, 0.05F);
/*     */     }
/*     */     
/*     */     public PassiveData(float babyChance) {
/* 203 */       this(true, babyChance);
/*     */     }
/*     */     
/*     */     public int getSpawnedCount() {
/* 207 */       return this.spawnCount;
/*     */     }
/*     */     
/*     */     public void countSpawned() {
/* 211 */       this.spawnCount++;
/*     */     }
/*     */     
/*     */     public boolean canSpawnBaby() {
/* 215 */       return this.babyAllowed;
/*     */     }
/*     */     
/*     */     public float getBabyChance() {
/* 219 */       return this.babyChance;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\PassiveEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */