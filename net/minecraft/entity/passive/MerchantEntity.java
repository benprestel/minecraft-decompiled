/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.ArrayList;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.InventoryOwner;
/*     */ import net.minecraft.entity.Npc;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.village.Merchant;
/*     */ import net.minecraft.village.TradeOffer;
/*     */ import net.minecraft.village.TradeOfferList;
/*     */ import net.minecraft.village.TradeOffers;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public abstract class MerchantEntity
/*     */   extends PassiveEntity
/*     */   implements InventoryOwner, Npc, Merchant
/*     */ {
/*     */   private static final TrackedData<Integer> HEAD_ROLLING_TIME_LEFT = DataTracker.registerData(MerchantEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   public static final int field_30599 = 300;
/*     */   private static final int INVENTORY_SIZE = 8;
/*     */   
/*     */   public MerchantEntity(EntityType<? extends MerchantEntity> entityType, World world) {
/*  50 */     super((EntityType)entityType, world); this.inventory = new SimpleInventory(8);
/*  51 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, 16.0F);
/*  52 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, -1.0F);
/*     */   } @Nullable
/*     */   private PlayerEntity customer; @Nullable
/*     */   protected TradeOfferList offers; private final SimpleInventory inventory;
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  57 */     if (entityData == null) {
/*  58 */       entityData = new PassiveEntity.PassiveData(false);
/*     */     }
/*     */     
/*  61 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   public int getHeadRollingTimeLeft() {
/*  65 */     return ((Integer)this.dataTracker.get(HEAD_ROLLING_TIME_LEFT)).intValue();
/*     */   }
/*     */   
/*     */   public void setHeadRollingTimeLeft(int ticks) {
/*  69 */     this.dataTracker.set(HEAD_ROLLING_TIME_LEFT, Integer.valueOf(ticks));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getExperience() {
/*  74 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  79 */     super.initDataTracker(builder);
/*  80 */     builder.add(HEAD_ROLLING_TIME_LEFT, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCustomer(@Nullable PlayerEntity customer) {
/*  85 */     this.customer = customer;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PlayerEntity getCustomer() {
/*  91 */     return this.customer;
/*     */   }
/*     */   
/*     */   public boolean hasCustomer() {
/*  95 */     return (this.customer != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public TradeOfferList getOffers() {
/* 100 */     if ((getWorld()).isClient) {
/* 101 */       throw new IllegalStateException("Cannot load Villager offers on the client");
/*     */     }
/* 103 */     if (this.offers == null) {
/* 104 */       this.offers = new TradeOfferList();
/* 105 */       fillRecipes();
/*     */     } 
/*     */     
/* 108 */     return this.offers;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOffersFromServer(@Nullable TradeOfferList offers) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setExperienceFromServer(int experience) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void trade(TradeOffer offer) {
/* 122 */     offer.use();
/* 123 */     this.ambientSoundChance = -getMinAmbientSoundDelay();
/* 124 */     afterUsing(offer);
/* 125 */     if (this.customer instanceof ServerPlayerEntity) {
/* 126 */       Criteria.VILLAGER_TRADE.trigger((ServerPlayerEntity)this.customer, this, offer.getSellItem());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract void afterUsing(TradeOffer paramTradeOffer);
/*     */   
/*     */   public boolean isLeveledMerchant() {
/* 134 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSellingItem(ItemStack stack) {
/* 139 */     if (!(getWorld()).isClient && this.ambientSoundChance > -getMinAmbientSoundDelay() + 20) {
/* 140 */       this.ambientSoundChance = -getMinAmbientSoundDelay();
/* 141 */       playSound(getTradingSound(!stack.isEmpty()));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getYesSound() {
/* 147 */     return SoundEvents.ENTITY_VILLAGER_YES;
/*     */   }
/*     */   
/*     */   protected SoundEvent getTradingSound(boolean sold) {
/* 151 */     return sold ? SoundEvents.ENTITY_VILLAGER_YES : SoundEvents.ENTITY_VILLAGER_NO;
/*     */   }
/*     */   
/*     */   public void playCelebrateSound() {
/* 155 */     playSound(SoundEvents.ENTITY_VILLAGER_CELEBRATE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 160 */     super.writeCustomData(view);
/* 161 */     if (!(getWorld()).isClient) {
/* 162 */       TradeOfferList tradeOfferList = getOffers();
/* 163 */       if (!tradeOfferList.isEmpty()) {
/* 164 */         view.put("Offers", TradeOfferList.CODEC, tradeOfferList);
/*     */       }
/*     */     } 
/*     */     
/* 168 */     writeInventory(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 173 */     super.readCustomData(view);
/* 174 */     this.offers = view.read("Offers", TradeOfferList.CODEC).orElse(null);
/* 175 */     readInventory(view);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity teleportTo(TeleportTarget teleportTarget) {
/* 181 */     resetCustomer();
/* 182 */     return super.teleportTo(teleportTarget);
/*     */   }
/*     */   
/*     */   protected void resetCustomer() {
/* 186 */     setCustomer((PlayerEntity)null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDeath(DamageSource damageSource) {
/* 191 */     super.onDeath(damageSource);
/* 192 */     resetCustomer();
/*     */   }
/*     */   
/*     */   protected void produceParticles(ParticleEffect parameters) {
/* 196 */     for (int i = 0; i < 5; i++) {
/* 197 */       double d = this.random.nextGaussian() * 0.02D;
/* 198 */       double e = this.random.nextGaussian() * 0.02D;
/* 199 */       double f = this.random.nextGaussian() * 0.02D;
/* 200 */       getWorld().addParticleClient(parameters, getParticleX(1.0D), getRandomBodyY() + 1.0D, getParticleZ(1.0D), d, e, f);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeLeashed() {
/* 206 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleInventory getInventory() {
/* 211 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public StackReference getStackReference(int mappedIndex) {
/* 216 */     int i = mappedIndex - 300;
/* 217 */     return (i >= 0 && i < this.inventory.size()) ? StackReference.of((Inventory)this.inventory, i) : super.getStackReference(mappedIndex);
/*     */   }
/*     */   
/*     */   protected abstract void fillRecipes();
/*     */   
/*     */   protected void fillRecipesFromPool(TradeOfferList recipeList, TradeOffers.Factory[] pool, int count) {
/* 223 */     ArrayList<TradeOffers.Factory> arrayList = Lists.newArrayList((Object[])pool);
/* 224 */     int i = 0;
/*     */     
/* 226 */     while (i < count && !arrayList.isEmpty()) {
/* 227 */       TradeOffer tradeOffer = ((TradeOffers.Factory)arrayList.remove(this.random.nextInt(arrayList.size()))).create((Entity)this, this.random);
/* 228 */       if (tradeOffer != null) {
/* 229 */         recipeList.add(tradeOffer);
/* 230 */         i++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashPos(float tickProgress) {
/* 237 */     float f = MathHelper.lerp(tickProgress, this.lastBodyYaw, this.bodyYaw) * 0.017453292F;
/* 238 */     Vec3d vec3d = new Vec3d(0.0D, getBoundingBox().getLengthY() - 1.0D, 0.2D);
/* 239 */     return getLerpedPos(tickProgress).add(vec3d.rotateY(-f));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isClient() {
/* 244 */     return (getWorld()).isClient;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canInteract(PlayerEntity player) {
/* 249 */     return (getCustomer() == player && isAlive() && player.canInteractWithEntity((Entity)this, 4.0D));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\MerchantEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */