/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityInteraction;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.InteractionObserver;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.village.TradeOfferList;
/*     */ import net.minecraft.village.VillagerData;
/*     */ import net.minecraft.village.VillagerDataContainer;
/*     */ import net.minecraft.village.VillagerGossips;
/*     */ import net.minecraft.village.VillagerProfession;
/*     */ import net.minecraft.village.VillagerType;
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
/*     */ public class ZombieVillagerEntity
/*     */   extends ZombieEntity
/*     */   implements VillagerDataContainer
/*     */ {
/*     */   private static final TrackedData<Boolean> CONVERTING = DataTracker.registerData(ZombieVillagerEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<VillagerData> VILLAGER_DATA = DataTracker.registerData(ZombieVillagerEntity.class, TrackedDataHandlerRegistry.VILLAGER_DATA);
/*     */   private static final int BASE_CONVERSION_DELAY = 3600;
/*     */   private static final int field_30520 = 6000;
/*     */   private static final int field_30521 = 14;
/*     */   private static final int field_30522 = 4;
/*     */   
/*     */   public ZombieVillagerEntity(EntityType<? extends ZombieVillagerEntity> entityType, World world) {
/*  76 */     super((EntityType)entityType, world); this.experience = 0;
/*     */   } private static final int DEFAULT_CONVERSION_TIME = -1; private static final int DEFAULT_EXPERIENCE = 0; private int conversionTimer; @Nullable
/*     */   private UUID converter; @Nullable
/*     */   private VillagerGossips gossip; @Nullable
/*     */   private TradeOfferList offerData; private int experience; protected void initDataTracker(DataTracker.Builder builder) {
/*  81 */     super.initDataTracker(builder);
/*  82 */     builder.add(CONVERTING, Boolean.valueOf(false));
/*  83 */     builder.add(VILLAGER_DATA, VillagerEntity.createVillagerData());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  88 */     super.writeCustomData(view);
/*  89 */     view.put("VillagerData", VillagerData.CODEC, getVillagerData());
/*  90 */     view.putNullable("Offers", TradeOfferList.CODEC, this.offerData);
/*  91 */     view.putNullable("Gossips", VillagerGossips.CODEC, this.gossip);
/*  92 */     view.putInt("ConversionTime", isConverting() ? this.conversionTimer : -1);
/*  93 */     view.putNullable("ConversionPlayer", Uuids.INT_STREAM_CODEC, this.converter);
/*  94 */     view.putInt("Xp", this.experience);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  99 */     super.readCustomData(view);
/* 100 */     this.dataTracker.set(VILLAGER_DATA, view.read("VillagerData", VillagerData.CODEC).orElseGet(VillagerEntity::createVillagerData));
/* 101 */     this.offerData = view.read("Offers", TradeOfferList.CODEC).orElse(null);
/* 102 */     this.gossip = view.read("Gossips", VillagerGossips.CODEC).orElse(null);
/* 103 */     int i = view.getInt("ConversionTime", -1);
/* 104 */     if (i != -1) {
/* 105 */       UUID uUID = view.read("ConversionPlayer", Uuids.INT_STREAM_CODEC).orElse(null);
/* 106 */       setConverting(uUID, i);
/*     */     } else {
/* 108 */       getDataTracker().set(CONVERTING, Boolean.valueOf(false));
/* 109 */       this.conversionTimer = -1;
/*     */     } 
/*     */     
/* 112 */     this.experience = view.getInt("Xp", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 117 */     if (!(getWorld()).isClient && isAlive() && isConverting()) {
/* 118 */       int i = getConversionRate();
/* 119 */       this.conversionTimer -= i;
/* 120 */       if (this.conversionTimer <= 0) {
/* 121 */         finishConversion((ServerWorld)getWorld());
/*     */       }
/*     */     } 
/*     */     
/* 125 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 130 */     ItemStack itemStack = player.getStackInHand(hand);
/* 131 */     if (itemStack.isOf(Items.GOLDEN_APPLE)) {
/* 132 */       if (hasStatusEffect(StatusEffects.WEAKNESS)) {
/* 133 */         itemStack.decrementUnlessCreative(1, (LivingEntity)player);
/* 134 */         if (!(getWorld()).isClient) {
/* 135 */           setConverting(player.getUuid(), this.random.nextInt(2401) + 3600);
/*     */         }
/*     */         
/* 138 */         return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */       } 
/* 140 */       return (ActionResult)ActionResult.CONSUME;
/*     */     } 
/*     */     
/* 143 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canConvertInWater() {
/* 149 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 154 */     return (!isConverting() && this.experience == 0);
/*     */   }
/*     */   
/*     */   public boolean isConverting() {
/* 158 */     return ((Boolean)getDataTracker().get(CONVERTING)).booleanValue();
/*     */   }
/*     */   
/*     */   private void setConverting(@Nullable UUID uuid, int delay) {
/* 162 */     this.converter = uuid;
/* 163 */     this.conversionTimer = delay;
/* 164 */     getDataTracker().set(CONVERTING, Boolean.valueOf(true));
/* 165 */     removeStatusEffect(StatusEffects.WEAKNESS);
/* 166 */     addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, delay, Math.min(getWorld().getDifficulty().getId() - 1, 0)));
/* 167 */     getWorld().sendEntityStatus((Entity)this, (byte)16);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 172 */     if (status == 16) {
/* 173 */       if (!isSilent()) {
/* 174 */         getWorld().playSoundClient(getX(), getEyeY(), getZ(), SoundEvents.ENTITY_ZOMBIE_VILLAGER_CURE, getSoundCategory(), 1.0F + this.random.nextFloat(), this.random.nextFloat() * 0.7F + 0.3F, false);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 187 */     super.handleStatus(status);
/*     */   }
/*     */ 
/*     */   
/*     */   private void finishConversion(ServerWorld world) {
/* 192 */     convertTo(EntityType.VILLAGER, EntityConversionContext.create(this, false, false), villager -> {
/*     */           for (EquipmentSlot equipmentSlot : dropForeignEquipment(serverWorld, ())) {
/*     */             StackReference stackReference = villager.getStackReference(equipmentSlot.getEntitySlotId() + 300);
/*     */             stackReference.set(getEquippedStack(equipmentSlot));
/*     */           } 
/*     */           villager.setVillagerData(getVillagerData());
/*     */           if (this.gossip != null) {
/*     */             villager.readGossipData(this.gossip);
/*     */           }
/*     */           if (this.offerData != null) {
/*     */             villager.setOffers(this.offerData.copy());
/*     */           }
/*     */           villager.setExperience(this.experience);
/*     */           villager.initialize((ServerWorldAccess)serverWorld, serverWorld.getLocalDifficulty(villager.getBlockPos()), SpawnReason.CONVERSION, null);
/*     */           villager.reinitializeBrain(serverWorld);
/*     */           if (this.converter != null) {
/*     */             PlayerEntity playerEntity = serverWorld.getPlayerByUuid(this.converter);
/*     */             if (playerEntity instanceof ServerPlayerEntity) {
/*     */               Criteria.CURED_ZOMBIE_VILLAGER.trigger((ServerPlayerEntity)playerEntity, this, villager);
/*     */               serverWorld.handleInteraction(EntityInteraction.ZOMBIE_VILLAGER_CURED, (Entity)playerEntity, (InteractionObserver)villager);
/*     */             } 
/*     */           } 
/*     */           villager.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 0));
/*     */           if (!isSilent()) {
/*     */             serverWorld.syncWorldEvent(null, 1027, getBlockPos(), 0);
/*     */           }
/*     */         });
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
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setConversionTimer(int conversionTimer) {
/* 233 */     this.conversionTimer = conversionTimer;
/*     */   }
/*     */   
/*     */   private int getConversionRate() {
/* 237 */     int i = 1;
/* 238 */     if (this.random.nextFloat() < 0.01F) {
/* 239 */       int j = 0;
/* 240 */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */       
/* 242 */       for (int k = (int)getX() - 4; k < (int)getX() + 4 && j < 14; k++) {
/* 243 */         for (int l = (int)getY() - 4; l < (int)getY() + 4 && j < 14; l++) {
/* 244 */           for (int m = (int)getZ() - 4; m < (int)getZ() + 4 && j < 14; m++) {
/* 245 */             BlockState blockState = getWorld().getBlockState((BlockPos)mutable.set(k, l, m));
/* 246 */             if (blockState.isOf(Blocks.IRON_BARS) || blockState.getBlock() instanceof net.minecraft.block.BedBlock) {
/* 247 */               if (this.random.nextFloat() < 0.3F) {
/* 248 */                 i++;
/*     */               }
/*     */               
/* 251 */               j++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 258 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSoundPitch() {
/* 263 */     return isBaby() ? ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 2.0F) : ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getAmbientSound() {
/* 268 */     return SoundEvents.ENTITY_ZOMBIE_VILLAGER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getHurtSound(DamageSource source) {
/* 273 */     return SoundEvents.ENTITY_ZOMBIE_VILLAGER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getDeathSound() {
/* 278 */     return SoundEvents.ENTITY_ZOMBIE_VILLAGER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getStepSound() {
/* 283 */     return SoundEvents.ENTITY_ZOMBIE_VILLAGER_STEP;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getSkull() {
/* 288 */     return ItemStack.EMPTY;
/*     */   }
/*     */   
/*     */   public void setOfferData(TradeOfferList offerData) {
/* 292 */     this.offerData = offerData;
/*     */   }
/*     */   
/*     */   public void setGossip(VillagerGossips gossip) {
/* 296 */     this.gossip = gossip;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 302 */     VillagerData villagerData = getVillagerData().withType((RegistryEntryLookup.RegistryLookup)world.getRegistryManager(), VillagerType.forBiome(world.getBiome(getBlockPos())));
/* 303 */     Optional<RegistryEntry.Reference<VillagerProfession>> optional = Registries.VILLAGER_PROFESSION.getRandom(this.random);
/* 304 */     if (optional.isPresent()) {
/* 305 */       villagerData = villagerData.withProfession((RegistryEntry)optional.get());
/*     */     }
/*     */     
/* 308 */     setVillagerData(villagerData);
/* 309 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVillagerData(VillagerData villagerData) {
/* 314 */     VillagerData villagerData2 = getVillagerData();
/* 315 */     if (!villagerData2.profession().equals(villagerData.profession())) {
/* 316 */       this.offerData = null;
/*     */     }
/*     */     
/* 319 */     this.dataTracker.set(VILLAGER_DATA, villagerData);
/*     */   }
/*     */ 
/*     */   
/*     */   public VillagerData getVillagerData() {
/* 324 */     return (VillagerData)this.dataTracker.get(VILLAGER_DATA);
/*     */   }
/*     */   
/*     */   public int getExperience() {
/* 328 */     return this.experience;
/*     */   }
/*     */   
/*     */   public void setExperience(int experience) {
/* 332 */     this.experience = experience;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 338 */     return (T)((type == DataComponentTypes.VILLAGER_VARIANT) ? castComponentValue(type, getVillagerData().type()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 343 */     copyComponentFrom(from, DataComponentTypes.VILLAGER_VARIANT);
/* 344 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 349 */     if (type == DataComponentTypes.VILLAGER_VARIANT) {
/* 350 */       RegistryEntry<VillagerType> registryEntry = (RegistryEntry<VillagerType>)castComponentValue(DataComponentTypes.VILLAGER_VARIANT, value);
/* 351 */       setVillagerData(getVillagerData().withType(registryEntry));
/* 352 */       return true;
/*     */     } 
/* 354 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\ZombieVillagerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */