/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class ItemEntity
/*     */   extends Entity
/*     */   implements Ownable
/*     */ {
/*     */   private static final TrackedData<ItemStack> STACK = DataTracker.registerData(ItemEntity.class, TrackedDataHandlerRegistry.ITEM_STACK);
/*     */   private static final float field_48703 = 0.1F;
/*     */   public static final float field_48702 = 0.2125F;
/*     */   private static final int DESPAWN_AGE = 6000;
/*     */   private static final int CANNOT_PICK_UP_DELAY = 32767;
/*     */   private static final int NEVER_DESPAWN_AGE = -32768;
/*     */   private static final int DEFAULT_HEALTH = 5;
/*     */   private static final short DEFAULT_AGE = 0;
/*     */   private static final short DEFAULT_PICKUP_DELAY = 0;
/*     */   private int itemAge;
/*     */   private int pickupDelay;
/*     */   private int health;
/*     */   @Nullable
/*     */   private LazyEntityReference<Entity> thrower;
/*     */   @Nullable
/*     */   private UUID owner;
/*     */   public final float uniqueOffset;
/*     */   
/*     */   public ItemEntity(EntityType<? extends ItemEntity> entityType, World world) {
/*  59 */     super(entityType, world); this.itemAge = 0; this.pickupDelay = 0; this.health = 5;
/*  60 */     this.uniqueOffset = this.random.nextFloat() * 3.1415927F * 2.0F;
/*  61 */     setYaw(this.random.nextFloat() * 360.0F);
/*     */   }
/*     */   
/*     */   public ItemEntity(World world, double x, double y, double z, ItemStack stack) {
/*  65 */     this(world, x, y, z, stack, world.random.nextDouble() * 0.2D - 0.1D, 0.2D, world.random.nextDouble() * 0.2D - 0.1D);
/*     */   }
/*     */   
/*     */   public ItemEntity(World world, double x, double y, double z, ItemStack stack, double velocityX, double velocityY, double velocityZ) {
/*  69 */     this(EntityType.ITEM, world);
/*  70 */     setPosition(x, y, z);
/*  71 */     setVelocity(velocityX, velocityY, velocityZ);
/*  72 */     setStack(stack);
/*     */   }
/*     */   
/*     */   private ItemEntity(ItemEntity entity) {
/*  76 */     super(entity.getType(), entity.getWorld()); this.itemAge = 0; this.pickupDelay = 0; this.health = 5;
/*  77 */     setStack(entity.getStack().copy());
/*  78 */     copyPositionAndRotation(entity);
/*  79 */     this.itemAge = entity.itemAge;
/*  80 */     this.uniqueOffset = entity.uniqueOffset;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean occludeVibrationSignals() {
/*  85 */     return getStack().isIn(ItemTags.DAMPENS_VIBRATIONS);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity getOwner() {
/*  91 */     return LazyEntityReference.<Entity>resolve(this.thrower, (EntityQueriable<? super Entity>)getWorld(), Entity.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyFrom(Entity original) {
/*  96 */     super.copyFrom(original);
/*  97 */     if (original instanceof ItemEntity) { ItemEntity itemEntity = (ItemEntity)original;
/*  98 */       this.thrower = itemEntity.thrower; }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 104 */     return Entity.MoveEffect.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 109 */     builder.add(STACK, ItemStack.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/* 114 */     return 0.04D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 119 */     if (getStack().isEmpty()) {
/* 120 */       discard(); return;
/*     */     } 
/* 122 */     super.tick();
/* 123 */     if (this.pickupDelay > 0 && this.pickupDelay != 32767) {
/* 124 */       this.pickupDelay--;
/*     */     }
/*     */     
/* 127 */     this.lastX = getX();
/* 128 */     this.lastY = getY();
/* 129 */     this.lastZ = getZ();
/* 130 */     Vec3d vec3d = getVelocity();
/* 131 */     if (isTouchingWater() && getFluidHeight(FluidTags.WATER) > 0.10000000149011612D) {
/* 132 */       applyWaterBuoyancy();
/* 133 */     } else if (isInLava() && getFluidHeight(FluidTags.LAVA) > 0.10000000149011612D) {
/* 134 */       applyLavaBuoyancy();
/*     */     } else {
/* 136 */       applyGravity();
/*     */     } 
/*     */     
/* 139 */     if ((getWorld()).isClient) {
/* 140 */       this.noClip = false;
/*     */     } else {
/* 142 */       this.noClip = !getWorld().isSpaceEmpty(this, getBoundingBox().contract(1.0E-7D));
/* 143 */       if (this.noClip) {
/* 144 */         pushOutOfBlocks(getX(), ((getBoundingBox()).minY + (getBoundingBox()).maxY) / 2.0D, getZ());
/*     */       }
/*     */     } 
/*     */     
/* 148 */     if (!isOnGround() || getVelocity().horizontalLengthSquared() > 9.999999747378752E-6D || (this.age + getId()) % 4 == 0) {
/* 149 */       move(MovementType.SELF, getVelocity());
/* 150 */       tickBlockCollision();
/* 151 */       float f = 0.98F;
/* 152 */       if (isOnGround()) {
/* 153 */         f = getWorld().getBlockState(getVelocityAffectingPos()).getBlock().getSlipperiness() * 0.98F;
/*     */       }
/*     */       
/* 156 */       setVelocity(getVelocity().multiply(f, 0.98D, f));
/* 157 */       if (isOnGround()) {
/* 158 */         Vec3d vec3d2 = getVelocity();
/* 159 */         if (vec3d2.y < 0.0D) {
/* 160 */           setVelocity(vec3d2.multiply(1.0D, -0.5D, 1.0D));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 165 */     boolean bl = (MathHelper.floor(this.lastX) != MathHelper.floor(getX()) || MathHelper.floor(this.lastY) != MathHelper.floor(getY()) || MathHelper.floor(this.lastZ) != MathHelper.floor(getZ()));
/*     */ 
/*     */     
/* 168 */     int i = bl ? 2 : 40;
/* 169 */     if (this.age % i == 0 && !(getWorld()).isClient && canMerge()) {
/* 170 */       tryMerge();
/*     */     }
/*     */     
/* 173 */     if (this.itemAge != -32768) {
/* 174 */       this.itemAge++;
/*     */     }
/*     */     
/* 177 */     this.velocityDirty |= updateWaterState();
/* 178 */     if (!(getWorld()).isClient) {
/* 179 */       double d = getVelocity().subtract(vec3d).lengthSquared();
/* 180 */       if (d > 0.01D) {
/* 181 */         this.velocityDirty = true;
/*     */       }
/*     */     } 
/*     */     
/* 185 */     if (!(getWorld()).isClient && this.itemAge >= 6000) {
/* 186 */       discard();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockPos getVelocityAffectingPos() {
/* 193 */     return getPosWithYOffset(0.999999F);
/*     */   }
/*     */   
/*     */   private void applyWaterBuoyancy() {
/* 197 */     applyBuoyancy(0.9900000095367432D);
/*     */   }
/*     */   
/*     */   private void applyLavaBuoyancy() {
/* 201 */     applyBuoyancy(0.949999988079071D);
/*     */   }
/*     */   
/*     */   private void applyBuoyancy(double horizontalMultiplier) {
/* 205 */     Vec3d vec3d = getVelocity();
/* 206 */     setVelocity(vec3d.x * horizontalMultiplier, vec3d.y + ((vec3d.y < 0.05999999865889549D) ? 5.0E-4F : 0.0F), vec3d.z * horizontalMultiplier);
/*     */   }
/*     */   
/*     */   private void tryMerge() {
/* 210 */     if (!canMerge())
/*     */       return; 
/* 212 */     List<ItemEntity> list = getWorld().getEntitiesByClass(ItemEntity.class, getBoundingBox().expand(0.5D, 0.0D, 0.5D), otherItemEntity -> (otherItemEntity != this && otherItemEntity.canMerge())); for (ItemEntity itemEntity : list) {
/* 213 */       if (itemEntity.canMerge()) {
/* 214 */         tryMerge(itemEntity);
/* 215 */         if (isRemoved()) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canMerge() {
/* 224 */     ItemStack itemStack = getStack();
/* 225 */     return (isAlive() && this.pickupDelay != 32767 && this.itemAge != -32768 && this.itemAge < 6000 && itemStack.getCount() < itemStack.getMaxCount());
/*     */   }
/*     */   
/*     */   private void tryMerge(ItemEntity other) {
/* 229 */     ItemStack itemStack = getStack();
/* 230 */     ItemStack itemStack2 = other.getStack();
/* 231 */     if (!Objects.equals(this.owner, other.owner) || !canMerge(itemStack, itemStack2))
/* 232 */       return;  if (itemStack2.getCount() < itemStack.getCount()) {
/* 233 */       merge(this, itemStack, other, itemStack2);
/*     */     } else {
/* 235 */       merge(other, itemStack2, this, itemStack);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canMerge(ItemStack stack1, ItemStack stack2) {
/* 241 */     return (stack2.getCount() + stack1.getCount() > stack2.getMaxCount()) ? false : ItemStack.areItemsAndComponentsEqual(stack1, stack2);
/*     */   }
/*     */   
/*     */   public static ItemStack merge(ItemStack stack1, ItemStack stack2, int maxCount) {
/* 245 */     int i = Math.min(Math.min(stack1.getMaxCount(), maxCount) - stack1.getCount(), stack2.getCount());
/* 246 */     ItemStack itemStack = stack1.copyWithCount(stack1.getCount() + i);
/* 247 */     stack2.decrement(i);
/* 248 */     return itemStack;
/*     */   }
/*     */   
/*     */   private static void merge(ItemEntity targetEntity, ItemStack stack1, ItemStack stack2) {
/* 252 */     ItemStack itemStack = merge(stack1, stack2, 64);
/* 253 */     targetEntity.setStack(itemStack);
/*     */   }
/*     */   
/*     */   private static void merge(ItemEntity targetEntity, ItemStack targetStack, ItemEntity sourceEntity, ItemStack sourceStack) {
/* 257 */     merge(targetEntity, targetStack, sourceStack);
/* 258 */     targetEntity.pickupDelay = Math.max(targetEntity.pickupDelay, sourceEntity.pickupDelay);
/* 259 */     targetEntity.itemAge = Math.min(targetEntity.itemAge, sourceEntity.itemAge);
/* 260 */     if (sourceStack.isEmpty()) {
/* 261 */       sourceEntity.discard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFireImmune() {
/* 267 */     return (!getStack().takesDamageFrom(getDamageSources().inFire()) || super.isFireImmune());
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldPlayBurnSoundInLava() {
/* 272 */     return (this.health <= 0) ? true : ((this.age % 10 == 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean clientDamage(DamageSource source) {
/* 277 */     return isAlwaysInvulnerableTo(source) ? false : getStack().takesDamageFrom(source);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 282 */     if (isAlwaysInvulnerableTo(source))
/* 283 */       return false; 
/* 284 */     if (!world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) && source.getAttacker() instanceof net.minecraft.entity.mob.MobEntity)
/* 285 */       return false; 
/* 286 */     if (!getStack().takesDamageFrom(source)) {
/* 287 */       return false;
/*     */     }
/* 289 */     scheduleVelocityUpdate();
/* 290 */     this.health = (int)(this.health - amount);
/* 291 */     emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ENTITY_DAMAGE, source.getAttacker());
/* 292 */     if (this.health <= 0) {
/* 293 */       getStack().onItemEntityDestroyed(this);
/* 294 */       discard();
/*     */     } 
/*     */     
/* 297 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isImmuneToExplosion(Explosion explosion) {
/* 303 */     return explosion.preservesDecorativeEntities() ? super.isImmuneToExplosion(explosion) : true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 308 */     view.putShort("Health", (short)this.health);
/* 309 */     view.putShort("Age", (short)this.itemAge);
/* 310 */     view.putShort("PickupDelay", (short)this.pickupDelay);
/* 311 */     LazyEntityReference.writeData(this.thrower, view, "Thrower");
/* 312 */     view.putNullable("Owner", Uuids.INT_STREAM_CODEC, this.owner);
/* 313 */     if (!getStack().isEmpty()) {
/* 314 */       view.put("Item", ItemStack.CODEC, getStack());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 320 */     this.health = view.getShort("Health", (short)5);
/* 321 */     this.itemAge = view.getShort("Age", (short)0);
/* 322 */     this.pickupDelay = view.getShort("PickupDelay", (short)0);
/* 323 */     this.owner = view.read("Owner", Uuids.INT_STREAM_CODEC).orElse(null);
/* 324 */     this.thrower = LazyEntityReference.fromData(view, "Thrower");
/* 325 */     setStack(view.read("Item", ItemStack.CODEC).orElse(ItemStack.EMPTY));
/* 326 */     if (getStack().isEmpty()) {
/* 327 */       discard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlayerCollision(PlayerEntity player) {
/* 333 */     if ((getWorld()).isClient)
/* 334 */       return;  ItemStack itemStack = getStack();
/* 335 */     Item item = itemStack.getItem();
/* 336 */     int i = itemStack.getCount();
/* 337 */     if (this.pickupDelay == 0 && (this.owner == null || this.owner.equals(player.getUuid())) && player.getInventory().insertStack(itemStack)) {
/* 338 */       player.sendPickup(this, i);
/* 339 */       if (itemStack.isEmpty()) {
/* 340 */         discard();
/* 341 */         itemStack.setCount(i);
/*     */       } 
/*     */       
/* 344 */       player.increaseStat(Stats.PICKED_UP.getOrCreateStat(item), i);
/* 345 */       player.triggerItemPickedUpByEntityCriteria(this);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Text getName() {
/* 352 */     Text text = getCustomName();
/* 353 */     return (text != null) ? text : getStack().getItemName();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAttackable() {
/* 358 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity teleportTo(TeleportTarget teleportTarget) {
/* 364 */     Entity entity = super.teleportTo(teleportTarget);
/* 365 */     if (!(getWorld()).isClient && entity instanceof ItemEntity) { ItemEntity itemEntity = (ItemEntity)entity;
/* 366 */       itemEntity.tryMerge(); }
/*     */ 
/*     */     
/* 369 */     return entity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getStack() {
/* 376 */     return (ItemStack)getDataTracker().get(STACK);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStack(ItemStack stack) {
/* 383 */     getDataTracker().set(STACK, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 388 */     super.onTrackedDataSet(data);
/* 389 */     if (STACK.equals(data)) {
/* 390 */       getStack().setHolder(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setOwner(@Nullable UUID owner) {
/* 395 */     this.owner = owner;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setThrower(Entity thrower) {
/* 402 */     this.thrower = new LazyEntityReference<>(thrower);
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
/*     */   
/*     */   public int getItemAge() {
/* 417 */     return this.itemAge;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setToDefaultPickupDelay() {
/* 425 */     this.pickupDelay = 10;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetPickupDelay() {
/* 433 */     this.pickupDelay = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPickupDelayInfinite() {
/* 441 */     this.pickupDelay = 32767;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPickupDelay(int pickupDelay) {
/* 449 */     this.pickupDelay = pickupDelay;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean cannotPickup() {
/* 457 */     return (this.pickupDelay > 0);
/*     */   }
/*     */   
/*     */   public void setNeverDespawn() {
/* 461 */     this.itemAge = -32768;
/*     */   }
/*     */   
/*     */   public void setCovetedItem() {
/* 465 */     this.itemAge = -6000;
/*     */   }
/*     */   
/*     */   public void setDespawnImmediately() {
/* 469 */     setPickupDelayInfinite();
/* 470 */     this.itemAge = 5999;
/*     */   }
/*     */   
/*     */   public static float getRotation(float f, float g) {
/* 474 */     return f / 20.0F + g;
/*     */   }
/*     */   
/*     */   public ItemEntity copy() {
/* 478 */     return new ItemEntity(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 483 */     return SoundCategory.AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBodyYaw() {
/* 488 */     return 180.0F - getRotation(getItemAge() + 0.5F, this.uniqueOffset) / 6.2831855F * 360.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public StackReference getStackReference(int mappedIndex) {
/* 493 */     return (mappedIndex == 0) ? StackReference.of(this::getStack, this::setStack) : super.getStackReference(mappedIndex);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ItemEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */