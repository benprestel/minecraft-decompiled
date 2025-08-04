/*     */ package net.minecraft.entity.decoration;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function6;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.piston.PistonBehavior;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LightningEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.vehicle.AbstractMinecartEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.BlockStateParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Arm;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.EulerAngle;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArmorStandEntity
/*     */   extends LivingEntity
/*     */ {
/*     */   public static final int field_30443 = 5;
/*     */   private static final boolean field_30445 = true;
/*  79 */   public static final EulerAngle DEFAULT_HEAD_ROTATION = new EulerAngle(0.0F, 0.0F, 0.0F); public static final EulerAngle DEFAULT_BODY_ROTATION = new EulerAngle(0.0F, 0.0F, 0.0F); public static final EulerAngle DEFAULT_LEFT_ARM_ROTATION = new EulerAngle(-10.0F, 0.0F, -10.0F); public static final EulerAngle DEFAULT_RIGHT_ARM_ROTATION = new EulerAngle(-15.0F, 0.0F, 10.0F); public static final EulerAngle DEFAULT_LEFT_LEG_ROTATION = new EulerAngle(-1.0F, 0.0F, -1.0F); public static final EulerAngle DEFAULT_RIGHT_LEG_ROTATION = new EulerAngle(1.0F, 0.0F, 1.0F); private static final EntityDimensions MARKER_DIMENSIONS = EntityDimensions.fixed(0.0F, 0.0F); private static final EntityDimensions SMALL_DIMENSIONS = EntityType.ARMOR_STAND.getDimensions().scaled(0.5F).withEyeHeight(0.9875F); private static final double field_30447 = 0.1D; private static final double field_30448 = 0.9D; private static final double field_30449 = 0.4D; private static final double field_30450 = 1.6D; public static final int field_30446 = 8; public static final TrackedData<Byte> ARMOR_STAND_FLAGS = DataTracker.registerData(ArmorStandEntity.class, TrackedDataHandlerRegistry.BYTE); public static final int field_30451 = 16; public static final int SMALL_FLAG = 1; public static final int SHOW_ARMS_FLAG = 4; public static final int HIDE_BASE_PLATE_FLAG = 8; public static final int MARKER_FLAG = 16; public static final TrackedData<EulerAngle> TRACKER_HEAD_ROTATION = DataTracker.registerData(ArmorStandEntity.class, TrackedDataHandlerRegistry.ROTATION); public static final TrackedData<EulerAngle> TRACKER_BODY_ROTATION = DataTracker.registerData(ArmorStandEntity.class, TrackedDataHandlerRegistry.ROTATION); public static final TrackedData<EulerAngle> TRACKER_LEFT_ARM_ROTATION = DataTracker.registerData(ArmorStandEntity.class, TrackedDataHandlerRegistry.ROTATION); public static final TrackedData<EulerAngle> TRACKER_RIGHT_ARM_ROTATION = DataTracker.registerData(ArmorStandEntity.class, TrackedDataHandlerRegistry.ROTATION); public static final TrackedData<EulerAngle> TRACKER_LEFT_LEG_ROTATION = DataTracker.registerData(ArmorStandEntity.class, TrackedDataHandlerRegistry.ROTATION); public static final TrackedData<EulerAngle> TRACKER_RIGHT_LEG_ROTATION = DataTracker.registerData(ArmorStandEntity.class, TrackedDataHandlerRegistry.ROTATION); private static final Predicate<Entity> RIDEABLE_MINECART_PREDICATE; private static final boolean field_57644 = false; private static final int DEFAULT_DISABLED_SLOTS = 0; private static final boolean field_57646 = false; private static final boolean field_57647 = false; static { RIDEABLE_MINECART_PREDICATE = (entity -> {
/*     */         if (entity instanceof AbstractMinecartEntity) {
/*     */           AbstractMinecartEntity abstractMinecartEntity = (AbstractMinecartEntity)entity;
/*     */           if (abstractMinecartEntity.isRideable());
/*     */         } 
/*     */         return false;
/*     */       }); }
/*     */   
/*     */   private static final boolean field_57648 = false; private static final boolean field_57649 = false; private boolean invisible;
/*     */   public long lastHitTime;
/*     */   private int disabledSlots;
/*     */   
/*     */   public ArmorStandEntity(EntityType<? extends ArmorStandEntity> entityType, World world) {
/*  92 */     super(entityType, world); this.invisible = false; this.disabledSlots = 0;
/*     */   }
/*     */   
/*     */   public ArmorStandEntity(World world, double x, double y, double z) {
/*  96 */     this(EntityType.ARMOR_STAND, world);
/*  97 */     setPosition(x, y, z);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createArmorStandAttributes() {
/* 101 */     return createLivingAttributes().add(EntityAttributes.STEP_HEIGHT, 0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateDimensions() {
/* 106 */     double d = getX();
/* 107 */     double e = getY();
/* 108 */     double f = getZ();
/* 109 */     super.calculateDimensions();
/* 110 */     setPosition(d, e, f);
/*     */   }
/*     */   
/*     */   private boolean canClip() {
/* 114 */     return (!isMarker() && !hasNoGravity());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canActVoluntarily() {
/* 119 */     return (super.canActVoluntarily() && canClip());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 124 */     super.initDataTracker(builder);
/* 125 */     builder.add(ARMOR_STAND_FLAGS, Byte.valueOf((byte)0));
/* 126 */     builder.add(TRACKER_HEAD_ROTATION, DEFAULT_HEAD_ROTATION);
/* 127 */     builder.add(TRACKER_BODY_ROTATION, DEFAULT_BODY_ROTATION);
/* 128 */     builder.add(TRACKER_LEFT_ARM_ROTATION, DEFAULT_LEFT_ARM_ROTATION);
/* 129 */     builder.add(TRACKER_RIGHT_ARM_ROTATION, DEFAULT_RIGHT_ARM_ROTATION);
/* 130 */     builder.add(TRACKER_LEFT_LEG_ROTATION, DEFAULT_LEFT_LEG_ROTATION);
/* 131 */     builder.add(TRACKER_RIGHT_LEG_ROTATION, DEFAULT_RIGHT_LEG_ROTATION);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseSlot(EquipmentSlot slot) {
/* 136 */     return (slot != EquipmentSlot.BODY && slot != EquipmentSlot.SADDLE && !isSlotDisabled(slot));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 141 */     super.writeCustomData(view);
/* 142 */     view.putBoolean("Invisible", isInvisible());
/* 143 */     view.putBoolean("Small", isSmall());
/* 144 */     view.putBoolean("ShowArms", shouldShowArms());
/* 145 */     view.putInt("DisabledSlots", this.disabledSlots);
/* 146 */     view.putBoolean("NoBasePlate", !shouldShowBasePlate());
/* 147 */     if (isMarker()) {
/* 148 */       view.putBoolean("Marker", isMarker());
/*     */     }
/*     */     
/* 151 */     view.put("Pose", PackedRotation.CODEC, packRotation());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 156 */     super.readCustomData(view);
/* 157 */     setInvisible(view.getBoolean("Invisible", false));
/* 158 */     setSmall(view.getBoolean("Small", false));
/* 159 */     setShowArms(view.getBoolean("ShowArms", false));
/* 160 */     this.disabledSlots = view.getInt("DisabledSlots", 0);
/* 161 */     setHideBasePlate(view.getBoolean("NoBasePlate", false));
/* 162 */     setMarker(view.getBoolean("Marker", false));
/* 163 */     this.noClip = !canClip();
/* 164 */     view.read("Pose", PackedRotation.CODEC).ifPresent(this::unpackRotation);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushable() {
/* 169 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void pushAway(Entity entity) {}
/*     */ 
/*     */   
/*     */   protected void tickCramming() {
/* 178 */     List<Entity> list = getWorld().getOtherEntities((Entity)this, getBoundingBox(), RIDEABLE_MINECART_PREDICATE); for (Entity entity : list) {
/* 179 */       if (squaredDistanceTo(entity) <= 0.2D) {
/* 180 */         entity.pushAwayFrom((Entity)this);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactAt(PlayerEntity player, Vec3d hitPos, Hand hand) {
/* 187 */     ItemStack itemStack = player.getStackInHand(hand);
/* 188 */     if (isMarker() || itemStack.isOf(Items.NAME_TAG))
/* 189 */       return (ActionResult)ActionResult.PASS; 
/* 190 */     if (player.isSpectator())
/* 191 */       return (ActionResult)ActionResult.SUCCESS; 
/* 192 */     if ((player.getWorld()).isClient) {
/* 193 */       return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */     }
/* 195 */     EquipmentSlot equipmentSlot = getPreferredEquipmentSlot(itemStack);
/* 196 */     if (itemStack.isEmpty()) {
/* 197 */       EquipmentSlot equipmentSlot2 = getSlotFromPosition(hitPos);
/* 198 */       EquipmentSlot equipmentSlot3 = isSlotDisabled(equipmentSlot2) ? equipmentSlot : equipmentSlot2;
/* 199 */       if (hasStackEquipped(equipmentSlot3) && equip(player, equipmentSlot3, itemStack, hand)) {
/* 200 */         return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */       }
/*     */     } else {
/* 203 */       if (isSlotDisabled(equipmentSlot)) {
/* 204 */         return (ActionResult)ActionResult.FAIL;
/*     */       }
/*     */       
/* 207 */       if (equipmentSlot.getType() == EquipmentSlot.Type.HAND && !shouldShowArms()) {
/* 208 */         return (ActionResult)ActionResult.FAIL;
/*     */       }
/*     */       
/* 211 */       if (equip(player, equipmentSlot, itemStack, hand)) {
/* 212 */         return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */       }
/*     */     } 
/*     */     
/* 216 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */   
/*     */   private EquipmentSlot getSlotFromPosition(Vec3d hitPos) {
/* 221 */     EquipmentSlot equipmentSlot = EquipmentSlot.MAINHAND;
/* 222 */     boolean bl = isSmall();
/* 223 */     double d = hitPos.y / (getScale() * getScaleFactor());
/* 224 */     EquipmentSlot equipmentSlot2 = EquipmentSlot.FEET;
/* 225 */     if (d >= 0.1D && d < 0.1D + (bl ? 0.8D : 0.45D) && hasStackEquipped(equipmentSlot2)) {
/* 226 */       equipmentSlot = EquipmentSlot.FEET;
/* 227 */     } else if (d >= 0.9D + (bl ? 0.3D : 0.0D) && d < 0.9D + (bl ? 1.0D : 0.7D) && hasStackEquipped(EquipmentSlot.CHEST)) {
/* 228 */       equipmentSlot = EquipmentSlot.CHEST;
/* 229 */     } else if (d >= 0.4D && d < 0.4D + (bl ? 1.0D : 0.8D) && hasStackEquipped(EquipmentSlot.LEGS)) {
/* 230 */       equipmentSlot = EquipmentSlot.LEGS;
/* 231 */     } else if (d >= 1.6D && hasStackEquipped(EquipmentSlot.HEAD)) {
/* 232 */       equipmentSlot = EquipmentSlot.HEAD;
/* 233 */     } else if (!hasStackEquipped(EquipmentSlot.MAINHAND) && hasStackEquipped(EquipmentSlot.OFFHAND)) {
/* 234 */       equipmentSlot = EquipmentSlot.OFFHAND;
/*     */     } 
/*     */     
/* 237 */     return equipmentSlot;
/*     */   }
/*     */   
/*     */   private boolean isSlotDisabled(EquipmentSlot slot) {
/* 241 */     return ((this.disabledSlots & 1 << slot.getOffsetIndex(0)) != 0 || (slot.getType() == EquipmentSlot.Type.HAND && !shouldShowArms()));
/*     */   }
/*     */   
/*     */   private boolean equip(PlayerEntity player, EquipmentSlot slot, ItemStack stack, Hand hand) {
/* 245 */     ItemStack itemStack = getEquippedStack(slot);
/* 246 */     if (!itemStack.isEmpty() && (this.disabledSlots & 1 << slot.getOffsetIndex(8)) != 0)
/* 247 */       return false; 
/* 248 */     if (itemStack.isEmpty() && (this.disabledSlots & 1 << slot.getOffsetIndex(16)) != 0)
/* 249 */       return false; 
/* 250 */     if (player.isInCreativeMode() && itemStack.isEmpty() && !stack.isEmpty()) {
/* 251 */       equipStack(slot, stack.copyWithCount(1));
/* 252 */       return true;
/* 253 */     }  if (!stack.isEmpty() && stack.getCount() > 1) {
/*     */ 
/*     */ 
/*     */       
/* 257 */       if (!itemStack.isEmpty()) {
/* 258 */         return false;
/*     */       }
/* 260 */       equipStack(slot, stack.split(1));
/* 261 */       return true;
/*     */     } 
/*     */     equipStack(slot, stack);
/*     */     player.setStackInHand(hand, itemStack);
/*     */     return true;
/*     */   } public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 267 */     if (isRemoved())
/* 268 */       return false; 
/* 269 */     if (!world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) && source.getAttacker() instanceof net.minecraft.entity.mob.MobEntity)
/* 270 */       return false; 
/* 271 */     if (source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
/* 272 */       kill(world);
/* 273 */       return false;
/* 274 */     }  if (isInvulnerableTo(world, source) || this.invisible || isMarker())
/* 275 */       return false; 
/* 276 */     if (source.isIn(DamageTypeTags.IS_EXPLOSION)) {
/* 277 */       onBreak(world, source);
/* 278 */       kill(world);
/* 279 */       return false;
/* 280 */     }  if (source.isIn(DamageTypeTags.IGNITES_ARMOR_STANDS)) {
/* 281 */       if (isOnFire()) {
/* 282 */         updateHealth(world, source, 0.15F);
/*     */       } else {
/* 284 */         setOnFireFor(5.0F);
/*     */       } 
/*     */       
/* 287 */       return false;
/* 288 */     }  if (source.isIn(DamageTypeTags.BURNS_ARMOR_STANDS) && getHealth() > 0.5F) {
/* 289 */       updateHealth(world, source, 4.0F);
/* 290 */       return false;
/*     */     } 
/* 292 */     boolean bl = source.isIn(DamageTypeTags.CAN_BREAK_ARMOR_STAND);
/* 293 */     boolean bl2 = source.isIn(DamageTypeTags.ALWAYS_KILLS_ARMOR_STANDS);
/* 294 */     if (!bl && !bl2)
/* 295 */       return false; 
/* 296 */     Entity entity = source.getAttacker(); if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (!(playerEntity.getAbilities()).allowModifyWorld)
/* 297 */         return false;  }
/* 298 */      if (source.isSourceCreativePlayer()) {
/* 299 */       playBreakSound();
/* 300 */       spawnBreakParticles();
/* 301 */       kill(world);
/* 302 */       return true;
/*     */     } 
/* 304 */     long l = world.getTime();
/* 305 */     if (l - this.lastHitTime <= 5L || bl2) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 310 */       breakAndDropItem(world, source);
/* 311 */       spawnBreakParticles();
/* 312 */       kill(world);
/*     */     } else {
/*     */       world.sendEntityStatus((Entity)this, (byte)32); emitGameEvent((RegistryEntry)GameEvent.ENTITY_DAMAGE, source.getAttacker()); this.lastHitTime = l;
/* 315 */     }  return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 322 */     if (status == 32) {
/* 323 */       if ((getWorld()).isClient) {
/* 324 */         getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_ARMOR_STAND_HIT, getSoundCategory(), 0.3F, 1.0F, false);
/* 325 */         this.lastHitTime = getWorld().getTime();
/*     */       } 
/*     */     } else {
/* 328 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 334 */     double d = getBoundingBox().getAverageSideLength() * 4.0D;
/* 335 */     if (Double.isNaN(d) || d == 0.0D) {
/* 336 */       d = 4.0D;
/*     */     }
/*     */     
/* 339 */     d *= 64.0D;
/* 340 */     return (distance < d * d);
/*     */   }
/*     */   
/*     */   private void spawnBreakParticles() {
/* 344 */     if (getWorld() instanceof ServerWorld) {
/* 345 */       ((ServerWorld)getWorld()).spawnParticles((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, Blocks.OAK_PLANKS.getDefaultState()), getX(), getBodyY(0.6666666666666666D), getZ(), 10, (getWidth() / 4.0F), (getHeight() / 4.0F), (getWidth() / 4.0F), 0.05D);
/*     */     }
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
/*     */   private void updateHealth(ServerWorld world, DamageSource damageSource, float amount) {
/* 361 */     float f = getHealth();
/* 362 */     f -= amount;
/* 363 */     if (f <= 0.5F) {
/* 364 */       onBreak(world, damageSource);
/* 365 */       kill(world);
/*     */     } else {
/* 367 */       setHealth(f);
/* 368 */       emitGameEvent((RegistryEntry)GameEvent.ENTITY_DAMAGE, damageSource.getAttacker());
/*     */     } 
/*     */   }
/*     */   
/*     */   private void breakAndDropItem(ServerWorld world, DamageSource damageSource) {
/* 373 */     ItemStack itemStack = new ItemStack((ItemConvertible)Items.ARMOR_STAND);
/* 374 */     itemStack.set(DataComponentTypes.CUSTOM_NAME, getCustomName());
/* 375 */     Block.dropStack(getWorld(), getBlockPos(), itemStack);
/* 376 */     onBreak(world, damageSource);
/*     */   }
/*     */   
/*     */   private void onBreak(ServerWorld world, DamageSource damageSource) {
/* 380 */     playBreakSound();
/* 381 */     drop(world, damageSource);
/*     */     
/* 383 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 384 */       ItemStack itemStack = this.equipment.put(equipmentSlot, ItemStack.EMPTY);
/* 385 */       if (!itemStack.isEmpty()) {
/* 386 */         Block.dropStack(getWorld(), getBlockPos().up(), itemStack);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void playBreakSound() {
/* 392 */     getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_ARMOR_STAND_BREAK, getSoundCategory(), 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void turnHead(float bodyRotation) {
/* 397 */     this.lastBodyYaw = this.lastYaw;
/* 398 */     this.bodyYaw = getYaw();
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 403 */     if (!canClip())
/* 404 */       return;  super.travel(movementInput);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBodyYaw(float bodyYaw) {
/* 410 */     this.lastBodyYaw = this.lastYaw = bodyYaw;
/* 411 */     this.lastHeadYaw = this.headYaw = bodyYaw;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHeadYaw(float headYaw) {
/* 416 */     this.lastBodyYaw = this.lastYaw = headYaw;
/* 417 */     this.lastHeadYaw = this.headYaw = headYaw;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updatePotionVisibility() {
/* 422 */     setInvisible(this.invisible);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInvisible(boolean invisible) {
/* 427 */     this.invisible = invisible;
/* 428 */     super.setInvisible(invisible);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBaby() {
/* 433 */     return isSmall();
/*     */   }
/*     */ 
/*     */   
/*     */   public void kill(ServerWorld world) {
/* 438 */     remove(Entity.RemovalReason.KILLED);
/* 439 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_DIE);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isImmuneToExplosion(Explosion explosion) {
/* 444 */     return explosion.preservesDecorativeEntities() ? isInvisible() : true;
/*     */   }
/*     */ 
/*     */   
/*     */   public PistonBehavior getPistonBehavior() {
/* 449 */     return isMarker() ? PistonBehavior.IGNORE : super.getPistonBehavior();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canAvoidTraps() {
/* 454 */     return isMarker();
/*     */   }
/*     */   
/*     */   private void setSmall(boolean small) {
/* 458 */     this.dataTracker.set(ARMOR_STAND_FLAGS, Byte.valueOf(setBitField(((Byte)this.dataTracker.get(ARMOR_STAND_FLAGS)).byteValue(), 1, small)));
/*     */   }
/*     */   
/*     */   public boolean isSmall() {
/* 462 */     return ((((Byte)this.dataTracker.get(ARMOR_STAND_FLAGS)).byteValue() & 0x1) != 0);
/*     */   }
/*     */   
/*     */   public void setShowArms(boolean showArms) {
/* 466 */     this.dataTracker.set(ARMOR_STAND_FLAGS, Byte.valueOf(setBitField(((Byte)this.dataTracker.get(ARMOR_STAND_FLAGS)).byteValue(), 4, showArms)));
/*     */   }
/*     */   
/*     */   public boolean shouldShowArms() {
/* 470 */     return ((((Byte)this.dataTracker.get(ARMOR_STAND_FLAGS)).byteValue() & 0x4) != 0);
/*     */   }
/*     */   
/*     */   public void setHideBasePlate(boolean hideBasePlate) {
/* 474 */     this.dataTracker.set(ARMOR_STAND_FLAGS, Byte.valueOf(setBitField(((Byte)this.dataTracker.get(ARMOR_STAND_FLAGS)).byteValue(), 8, hideBasePlate)));
/*     */   }
/*     */   
/*     */   public boolean shouldShowBasePlate() {
/* 478 */     return ((((Byte)this.dataTracker.get(ARMOR_STAND_FLAGS)).byteValue() & 0x8) == 0);
/*     */   }
/*     */   
/*     */   private void setMarker(boolean marker) {
/* 482 */     this.dataTracker.set(ARMOR_STAND_FLAGS, Byte.valueOf(setBitField(((Byte)this.dataTracker.get(ARMOR_STAND_FLAGS)).byteValue(), 16, marker)));
/*     */   }
/*     */   
/*     */   public boolean isMarker() {
/* 486 */     return ((((Byte)this.dataTracker.get(ARMOR_STAND_FLAGS)).byteValue() & 0x10) != 0);
/*     */   }
/*     */   
/*     */   private byte setBitField(byte value, int bitField, boolean set) {
/* 490 */     if (set) {
/* 491 */       value = (byte)(value | bitField);
/*     */     } else {
/* 493 */       value = (byte)(value & (bitField ^ 0xFFFFFFFF));
/*     */     } 
/*     */     
/* 496 */     return value;
/*     */   }
/*     */   
/*     */   public void setHeadRotation(EulerAngle angle) {
/* 500 */     this.dataTracker.set(TRACKER_HEAD_ROTATION, angle);
/*     */   }
/*     */   
/*     */   public void setBodyRotation(EulerAngle angle) {
/* 504 */     this.dataTracker.set(TRACKER_BODY_ROTATION, angle);
/*     */   }
/*     */   
/*     */   public void setLeftArmRotation(EulerAngle angle) {
/* 508 */     this.dataTracker.set(TRACKER_LEFT_ARM_ROTATION, angle);
/*     */   }
/*     */   
/*     */   public void setRightArmRotation(EulerAngle angle) {
/* 512 */     this.dataTracker.set(TRACKER_RIGHT_ARM_ROTATION, angle);
/*     */   }
/*     */   
/*     */   public void setLeftLegRotation(EulerAngle angle) {
/* 516 */     this.dataTracker.set(TRACKER_LEFT_LEG_ROTATION, angle);
/*     */   }
/*     */   
/*     */   public void setRightLegRotation(EulerAngle angle) {
/* 520 */     this.dataTracker.set(TRACKER_RIGHT_LEG_ROTATION, angle);
/*     */   }
/*     */   
/*     */   public EulerAngle getHeadRotation() {
/* 524 */     return (EulerAngle)this.dataTracker.get(TRACKER_HEAD_ROTATION);
/*     */   }
/*     */   
/*     */   public EulerAngle getBodyRotation() {
/* 528 */     return (EulerAngle)this.dataTracker.get(TRACKER_BODY_ROTATION);
/*     */   }
/*     */   
/*     */   public EulerAngle getLeftArmRotation() {
/* 532 */     return (EulerAngle)this.dataTracker.get(TRACKER_LEFT_ARM_ROTATION);
/*     */   }
/*     */   
/*     */   public EulerAngle getRightArmRotation() {
/* 536 */     return (EulerAngle)this.dataTracker.get(TRACKER_RIGHT_ARM_ROTATION);
/*     */   }
/*     */   
/*     */   public EulerAngle getLeftLegRotation() {
/* 540 */     return (EulerAngle)this.dataTracker.get(TRACKER_LEFT_LEG_ROTATION);
/*     */   }
/*     */   
/*     */   public EulerAngle getRightLegRotation() {
/* 544 */     return (EulerAngle)this.dataTracker.get(TRACKER_RIGHT_LEG_ROTATION);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/* 549 */     return (super.canHit() && !isMarker());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleAttack(Entity attacker) {
/* 554 */     if (attacker instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)attacker; if (!getWorld().canEntityModifyAt((Entity)playerEntity, getBlockPos())); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Arm getMainArm() {
/* 559 */     return Arm.RIGHT;
/*     */   }
/*     */ 
/*     */   
/*     */   public LivingEntity.FallSounds getFallSounds() {
/* 564 */     return new LivingEntity.FallSounds(SoundEvents.ENTITY_ARMOR_STAND_FALL, SoundEvents.ENTITY_ARMOR_STAND_FALL);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 570 */     return SoundEvents.ENTITY_ARMOR_STAND_HIT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getDeathSound() {
/* 576 */     return SoundEvents.ENTITY_ARMOR_STAND_BREAK;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {}
/*     */ 
/*     */   
/*     */   public boolean isAffectedBySplashPotions() {
/* 585 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 590 */     if (ARMOR_STAND_FLAGS.equals(data)) {
/* 591 */       calculateDimensions();
/* 592 */       this.intersectionChecked = !isMarker();
/*     */     } 
/*     */     
/* 595 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isMobOrPlayer() {
/* 600 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 605 */     return getDimensions(isMarker());
/*     */   }
/*     */   
/*     */   private EntityDimensions getDimensions(boolean marker) {
/* 609 */     if (marker) {
/* 610 */       return MARKER_DIMENSIONS;
/*     */     }
/* 612 */     return isBaby() ? SMALL_DIMENSIONS : getType().getDimensions();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d getClientCameraPosVec(float tickProgress) {
/* 618 */     if (isMarker()) {
/* 619 */       Box box = getDimensions(false).getBoxAt(getPos());
/* 620 */       BlockPos blockPos = getBlockPos();
/* 621 */       int i = Integer.MIN_VALUE;
/*     */       
/* 623 */       for (BlockPos blockPos2 : BlockPos.iterate(BlockPos.ofFloored(box.minX, box.minY, box.minZ), BlockPos.ofFloored(box.maxX, box.maxY, box.maxZ))) {
/* 624 */         int j = Math.max(getWorld().getLightLevel(LightType.BLOCK, blockPos2), getWorld().getLightLevel(LightType.SKY, blockPos2));
/* 625 */         if (j == 15) {
/* 626 */           return Vec3d.ofCenter((Vec3i)blockPos2);
/*     */         }
/*     */         
/* 629 */         if (j > i) {
/* 630 */           i = j;
/* 631 */           blockPos = blockPos2.toImmutable();
/*     */         } 
/*     */       } 
/*     */       
/* 635 */       return Vec3d.ofCenter((Vec3i)blockPos);
/*     */     } 
/* 637 */     return super.getClientCameraPosVec(tickProgress);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/* 643 */     return new ItemStack((ItemConvertible)Items.ARMOR_STAND);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPartOfGame() {
/* 648 */     return (!isInvisible() && !isMarker());
/*     */   }
/*     */   
/*     */   public void unpackRotation(PackedRotation packedRotation) {
/* 652 */     setHeadRotation(packedRotation.head());
/* 653 */     setBodyRotation(packedRotation.body());
/* 654 */     setLeftArmRotation(packedRotation.leftArm());
/* 655 */     setRightArmRotation(packedRotation.rightArm());
/* 656 */     setLeftLegRotation(packedRotation.leftLeg());
/* 657 */     setRightLegRotation(packedRotation.rightLeg());
/*     */   }
/*     */   
/*     */   public PackedRotation packRotation() {
/* 661 */     return new PackedRotation(
/* 662 */         getHeadRotation(), getBodyRotation(), getLeftArmRotation(), getRightArmRotation(), getLeftLegRotation(), getRightLegRotation());
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class PackedRotation
/*     */     extends Record
/*     */   {
/*     */     private final EulerAngle head;
/*     */     
/*     */     private final EulerAngle body;
/*     */     private final EulerAngle leftArm;
/*     */     private final EulerAngle rightArm;
/*     */     private final EulerAngle leftLeg;
/*     */     private final EulerAngle rightLeg;
/* 676 */     public static final PackedRotation DEFAULT = new PackedRotation(ArmorStandEntity.DEFAULT_HEAD_ROTATION, ArmorStandEntity.DEFAULT_BODY_ROTATION, ArmorStandEntity.DEFAULT_LEFT_ARM_ROTATION, ArmorStandEntity.DEFAULT_RIGHT_ARM_ROTATION, ArmorStandEntity.DEFAULT_LEFT_LEG_ROTATION, ArmorStandEntity.DEFAULT_RIGHT_LEG_ROTATION); public static final Codec<PackedRotation> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EulerAngle.CODEC.optionalFieldOf("Head", ArmorStandEntity.DEFAULT_HEAD_ROTATION).forGetter(PackedRotation::head), (App)EulerAngle.CODEC.optionalFieldOf("Body", ArmorStandEntity.DEFAULT_BODY_ROTATION).forGetter(PackedRotation::body), (App)EulerAngle.CODEC.optionalFieldOf("LeftArm", ArmorStandEntity.DEFAULT_LEFT_ARM_ROTATION).forGetter(PackedRotation::leftArm), (App)EulerAngle.CODEC.optionalFieldOf("RightArm", ArmorStandEntity.DEFAULT_RIGHT_ARM_ROTATION).forGetter(PackedRotation::rightArm), (App)EulerAngle.CODEC.optionalFieldOf("LeftLeg", ArmorStandEntity.DEFAULT_LEFT_LEG_ROTATION).forGetter(PackedRotation::leftLeg), (App)EulerAngle.CODEC.optionalFieldOf("RightLeg", ArmorStandEntity.DEFAULT_RIGHT_LEG_ROTATION).forGetter(PackedRotation::rightLeg)).apply((Applicative)instance, PackedRotation::new)); }
/*     */ 
/*     */     
/*     */     public PackedRotation(EulerAngle eulerAngle, EulerAngle eulerAngle2, EulerAngle eulerAngle3, EulerAngle eulerAngle4, EulerAngle eulerAngle5, EulerAngle eulerAngle6) {
/*     */       this.head = eulerAngle;
/*     */       this.body = eulerAngle2;
/*     */       this.leftArm = eulerAngle3;
/*     */       this.rightArm = eulerAngle4;
/*     */       this.leftLeg = eulerAngle5;
/*     */       this.rightLeg = eulerAngle6;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/ArmorStandEntity$PackedRotation;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/ArmorStandEntity$PackedRotation;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/ArmorStandEntity$PackedRotation;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/ArmorStandEntity$PackedRotation;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/ArmorStandEntity$PackedRotation;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/ArmorStandEntity$PackedRotation;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public EulerAngle head() {
/*     */       return this.head;
/*     */     }
/*     */     
/*     */     public EulerAngle body() {
/*     */       return this.body;
/*     */     }
/*     */     
/*     */     public EulerAngle leftArm() {
/*     */       return this.leftArm;
/*     */     }
/*     */     
/*     */     public EulerAngle rightArm() {
/*     */       return this.rightArm;
/*     */     }
/*     */     
/*     */     public EulerAngle leftLeg() {
/*     */       return this.leftLeg;
/*     */     }
/*     */     
/*     */     public EulerAngle rightLeg() {
/*     */       return this.rightLeg;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\ArmorStandEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */