/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.EntityAttachmentType;
/*     */ import net.minecraft.entity.EntityAttachments;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.BlockSoundGroup;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class HorseEntity
/*     */   extends AbstractHorseEntity
/*     */ {
/*     */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(HorseEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.HORSE.getDimensions().withAttachments(EntityAttachments.builder().add(EntityAttachmentType.PASSENGER, 0.0F, EntityType.HORSE.getHeight() + 0.125F, 0.0F)).scaled(0.5F);
/*     */   private static final int DEFAULT_VARIANT = 0;
/*     */   
/*     */   public HorseEntity(EntityType<? extends HorseEntity> entityType, World world) {
/*  45 */     super((EntityType)entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initAttributes(Random random) {
/*  50 */     Objects.requireNonNull(random); getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue(getChildHealthBonus(random::nextInt));
/*  51 */     Objects.requireNonNull(random); getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).setBaseValue(getChildMovementSpeedBonus(random::nextDouble));
/*  52 */     Objects.requireNonNull(random); getAttributeInstance(EntityAttributes.JUMP_STRENGTH).setBaseValue(getChildJumpStrengthBonus(random::nextDouble));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  57 */     super.initDataTracker(builder);
/*  58 */     builder.add(VARIANT, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  63 */     super.writeCustomData(view);
/*  64 */     view.putInt("Variant", getHorseVariant());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  69 */     super.readCustomData(view);
/*  70 */     setHorseVariant(view.getInt("Variant", 0));
/*     */   }
/*     */   
/*     */   private void setHorseVariant(int variant) {
/*  74 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant));
/*     */   }
/*     */   
/*     */   private int getHorseVariant() {
/*  78 */     return ((Integer)this.dataTracker.get(VARIANT)).intValue();
/*     */   }
/*     */   
/*     */   private void setHorseVariant(HorseColor color, HorseMarking marking) {
/*  82 */     setHorseVariant(color.getIndex() & 0xFF | marking.getIndex() << 8 & 0xFF00);
/*     */   }
/*     */   
/*     */   public HorseColor getHorseColor() {
/*  86 */     return HorseColor.byIndex(getHorseVariant() & 0xFF);
/*     */   }
/*     */   
/*     */   private void setHorseColor(HorseColor color) {
/*  90 */     setHorseVariant(color.getIndex() & 0xFF | getHorseVariant() & 0xFFFFFF00);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/*  96 */     return (T)((type == DataComponentTypes.HORSE_VARIANT) ? castComponentValue(type, getHorseColor()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 101 */     copyComponentFrom(from, DataComponentTypes.HORSE_VARIANT);
/* 102 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 107 */     if (type == DataComponentTypes.HORSE_VARIANT) {
/* 108 */       setHorseColor((HorseColor)castComponentValue(DataComponentTypes.HORSE_VARIANT, value));
/* 109 */       return true;
/*     */     } 
/* 111 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public HorseMarking getMarking() {
/* 116 */     return HorseMarking.byIndex((getHorseVariant() & 0xFF00) >> 8);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playWalkSound(BlockSoundGroup group) {
/* 121 */     super.playWalkSound(group);
/* 122 */     if (this.random.nextInt(10) == 0) {
/* 123 */       playSound(SoundEvents.ENTITY_HORSE_BREATHE, group.getVolume() * 0.6F, group.getPitch());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 129 */     return SoundEvents.ENTITY_HORSE_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 134 */     return SoundEvents.ENTITY_HORSE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getEatSound() {
/* 140 */     return SoundEvents.ENTITY_HORSE_EAT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 145 */     return SoundEvents.ENTITY_HORSE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAngrySound() {
/* 150 */     return SoundEvents.ENTITY_HORSE_ANGRY;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 155 */     boolean bl = (!isBaby() && isTame() && player.shouldCancelInteraction());
/* 156 */     if (hasPassengers() || bl)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 171 */       return super.interactMob(player, hand); }  ItemStack itemStack = player.getStackInHand(hand); if (!itemStack.isEmpty()) {
/*     */       if (isBreedingItem(itemStack))
/*     */         return interactHorse(player, itemStack);  if (!isTame()) {
/*     */         playAngrySound(); return (ActionResult)ActionResult.SUCCESS;
/*     */       } 
/*     */     } 
/* 177 */     return super.interactMob(player, hand); } public boolean canBreedWith(AnimalEntity other) { if (other == this) {
/* 178 */       return false;
/*     */     }
/* 180 */     return (other instanceof DonkeyEntity || other instanceof HorseEntity) ? ((canBreed() && ((AbstractHorseEntity)other).canBreed())) : false; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 187 */     if (entity instanceof DonkeyEntity) {
/* 188 */       MuleEntity muleEntity = (MuleEntity)EntityType.MULE.create((World)world, SpawnReason.BREEDING);
/* 189 */       if (muleEntity != null) {
/* 190 */         setChildAttributes(entity, muleEntity);
/*     */       }
/*     */       
/* 193 */       return muleEntity;
/*     */     } 
/* 195 */     HorseEntity horseEntity = (HorseEntity)entity;
/* 196 */     HorseEntity horseEntity2 = (HorseEntity)EntityType.HORSE.create((World)world, SpawnReason.BREEDING);
/* 197 */     if (horseEntity2 != null) {
/* 198 */       HorseColor horseColor; HorseMarking horseMarking; int i = this.random.nextInt(9);
/*     */       
/* 200 */       if (i < 4) {
/* 201 */         horseColor = getHorseColor();
/* 202 */       } else if (i < 8) {
/* 203 */         horseColor = horseEntity.getHorseColor();
/*     */       } else {
/* 205 */         horseColor = (HorseColor)Util.getRandom((Object[])HorseColor.values(), this.random);
/*     */       } 
/*     */       
/* 208 */       int j = this.random.nextInt(5);
/*     */       
/* 210 */       if (j < 2) {
/* 211 */         horseMarking = getMarking();
/* 212 */       } else if (j < 4) {
/* 213 */         horseMarking = horseEntity.getMarking();
/*     */       } else {
/* 215 */         horseMarking = (HorseMarking)Util.getRandom((Object[])HorseMarking.values(), this.random);
/*     */       } 
/*     */       
/* 218 */       horseEntity2.setHorseVariant(horseColor, horseMarking);
/* 219 */       setChildAttributes(entity, horseEntity2);
/*     */     } 
/*     */     
/* 222 */     return horseEntity2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canUseSlot(EquipmentSlot slot) {
/* 228 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void damageArmor(DamageSource source, float amount) {
/* 233 */     damageEquipment(source, amount, new EquipmentSlot[] { EquipmentSlot.BODY });
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*     */     HorseColor horseColor;
/* 239 */     Random random = world.getRandom();
/*     */     
/* 241 */     if (entityData instanceof HorseData) {
/* 242 */       horseColor = ((HorseData)entityData).color;
/*     */     } else {
/* 244 */       horseColor = (HorseColor)Util.getRandom((Object[])HorseColor.values(), random);
/* 245 */       entityData = new HorseData(horseColor);
/*     */     } 
/*     */     
/* 248 */     setHorseVariant(horseColor, (HorseMarking)Util.getRandom((Object[])HorseMarking.values(), random));
/* 249 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 254 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*     */   }
/*     */   
/*     */   public static class HorseData extends PassiveEntity.PassiveData {
/*     */     public final HorseColor color;
/*     */     
/*     */     public HorseData(HorseColor color) {
/* 261 */       super(true);
/* 262 */       this.color = color;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\HorseEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */