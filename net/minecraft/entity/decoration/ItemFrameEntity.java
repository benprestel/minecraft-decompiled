/*     */ package net.minecraft.entity.decoration;
/*     */ import net.minecraft.block.AbstractRedstoneGateBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.MapIdComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.FilledMapItem;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.map.MapState;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.apache.commons.lang3.Validate;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ItemFrameEntity extends AbstractDecorationEntity {
/*     */   private static final TrackedData<ItemStack> ITEM_STACK = DataTracker.registerData(ItemFrameEntity.class, TrackedDataHandlerRegistry.ITEM_STACK);
/*     */   private static final TrackedData<Integer> ROTATION = DataTracker.registerData(ItemFrameEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   public static final int field_30454 = 8;
/*     */   private static final float field_51592 = 0.0625F;
/*     */   private static final float field_51593 = 0.75F;
/*     */   private static final float field_51594 = 0.75F;
/*     */   private static final byte DEFAULT_ITEM_ROTATION = 0;
/*     */   private static final float DEFAULT_ITEM_DROP_CHANCE = 1.0F;
/*     */   private static final boolean DEFAULT_INVISIBLE = false;
/*     */   private static final boolean DEFAULT_FIXED = false;
/*     */   private float itemDropChance;
/*     */   private boolean fixed;
/*     */   
/*     */   public ItemFrameEntity(EntityType<? extends ItemFrameEntity> entityType, World world) {
/*  59 */     super((EntityType)entityType, world); this.itemDropChance = 1.0F; this.fixed = false;
/*  60 */     setInvisible(false);
/*     */   }
/*     */   
/*     */   public ItemFrameEntity(World world, BlockPos pos, Direction facing) {
/*  64 */     this(EntityType.ITEM_FRAME, world, pos, facing);
/*     */   }
/*     */   
/*     */   public ItemFrameEntity(EntityType<? extends ItemFrameEntity> type, World world, BlockPos pos, Direction facing) {
/*  68 */     super((EntityType)type, world, pos); this.itemDropChance = 1.0F; this.fixed = false;
/*  69 */     setFacing(facing);
/*  70 */     setInvisible(false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  75 */     super.initDataTracker(builder);
/*  76 */     builder.add(ITEM_STACK, ItemStack.EMPTY);
/*  77 */     builder.add(ROTATION, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setFacing(Direction facing) {
/*  82 */     Validate.notNull(facing);
/*  83 */     setFacingInternal(facing);
/*  84 */     if (facing.getAxis().isHorizontal()) {
/*  85 */       setPitch(0.0F);
/*  86 */       setYaw((facing.getHorizontalQuarterTurns() * 90));
/*     */     } else {
/*  88 */       setPitch((-90 * facing.getDirection().offset()));
/*  89 */       setYaw(0.0F);
/*     */     } 
/*     */     
/*  92 */     this.lastPitch = getPitch();
/*  93 */     this.lastYaw = getYaw();
/*  94 */     updateAttachmentPosition();
/*     */   }
/*     */ 
/*     */   
/*     */   protected final void updateAttachmentPosition() {
/*  99 */     super.updateAttachmentPosition();
/* 100 */     updateTrackedPosition(getX(), getY(), getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   protected Box calculateBoundingBox(BlockPos pos, Direction side) {
/* 105 */     float f = 0.46875F;
/* 106 */     Vec3d vec3d = Vec3d.ofCenter((Vec3i)pos).offset(side, -0.46875D);
/* 107 */     Direction.Axis axis = side.getAxis();
/* 108 */     double d = (axis == Direction.Axis.X) ? 0.0625D : 0.75D;
/* 109 */     double e = (axis == Direction.Axis.Y) ? 0.0625D : 0.75D;
/* 110 */     double g = (axis == Direction.Axis.Z) ? 0.0625D : 0.75D;
/* 111 */     return Box.of(vec3d, d, e, g);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStayAttached() {
/* 116 */     if (this.fixed)
/* 117 */       return true; 
/* 118 */     if (!getWorld().isSpaceEmpty(this)) {
/* 119 */       return false;
/*     */     }
/* 121 */     BlockState blockState = getWorld().getBlockState(this.attachedBlockPos.offset(getHorizontalFacing().getOpposite()));
/* 122 */     if (!blockState.isSolid() && (!getHorizontalFacing().getAxis().isHorizontal() || !AbstractRedstoneGateBlock.isRedstoneGate(blockState)))
/*     */     {
/* 124 */       return false;
/*     */     }
/*     */     return getWorld().getOtherEntities(this, getBoundingBox(), PREDICATE).isEmpty();
/*     */   }
/*     */   
/*     */   public void move(MovementType type, Vec3d movement) {
/* 130 */     if (!this.fixed) {
/* 131 */       super.move(type, movement);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addVelocity(double deltaX, double deltaY, double deltaZ) {
/* 137 */     if (!this.fixed) {
/* 138 */       super.addVelocity(deltaX, deltaY, deltaZ);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void kill(ServerWorld world) {
/* 144 */     removeFromFrame(getHeldItemStack());
/* 145 */     super.kill(world);
/*     */   }
/*     */   
/*     */   private boolean shouldDropHeldStackWhenDamaged(DamageSource damageSource) {
/* 149 */     return (!damageSource.isIn(DamageTypeTags.IS_EXPLOSION) && !getHeldItemStack().isEmpty());
/*     */   }
/*     */   
/*     */   private static boolean canDamageWhenFixed(DamageSource damageSource) {
/* 153 */     return (damageSource.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY) || damageSource.isSourceCreativePlayer());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean clientDamage(DamageSource source) {
/* 158 */     return (this.fixed && !canDamageWhenFixed(source)) ? false : (!isAlwaysInvulnerableTo(source));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 163 */     if (this.fixed)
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
/* 175 */       return (canDamageWhenFixed(source) && super.damage(world, source, amount)); }  if (isAlwaysInvulnerableTo(source))
/*     */       return false;  if (shouldDropHeldStackWhenDamaged(source)) {
/*     */       dropHeldStack(world, source.getAttacker(), false); emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, source.getAttacker()); playSound(getRemoveItemSound(), 1.0F, 1.0F);
/*     */       return true;
/*     */     } 
/* 180 */     return super.damage(world, source, amount); } public SoundEvent getRemoveItemSound() { return SoundEvents.ENTITY_ITEM_FRAME_REMOVE_ITEM; }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 185 */     double d = 16.0D;
/* 186 */     d *= 64.0D * getRenderDistanceMultiplier();
/* 187 */     return (distance < d * d);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBreak(ServerWorld world, @Nullable Entity breaker) {
/* 192 */     playSound(getBreakSound(), 1.0F, 1.0F);
/* 193 */     dropHeldStack(world, breaker, true);
/* 194 */     emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, breaker);
/*     */   }
/*     */   
/*     */   public SoundEvent getBreakSound() {
/* 198 */     return SoundEvents.ENTITY_ITEM_FRAME_BREAK;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlace() {
/* 203 */     playSound(getPlaceSound(), 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public SoundEvent getPlaceSound() {
/* 207 */     return SoundEvents.ENTITY_ITEM_FRAME_PLACE;
/*     */   }
/*     */   
/*     */   private void dropHeldStack(ServerWorld world, @Nullable Entity entity, boolean dropSelf) {
/* 211 */     if (this.fixed)
/* 212 */       return;  ItemStack itemStack = getHeldItemStack();
/* 213 */     setHeldItemStack(ItemStack.EMPTY);
/* 214 */     if (!world.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS)) {
/* 215 */       if (entity == null)
/* 216 */         removeFromFrame(itemStack);  return;
/*     */     } 
/* 218 */     if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (playerEntity.isInCreativeMode()) {
/* 219 */         removeFromFrame(itemStack); return;
/*     */       }  }
/* 221 */      if (dropSelf) {
/* 222 */       dropStack(world, getAsItemStack());
/*     */     }
/*     */     
/* 225 */     if (!itemStack.isEmpty()) {
/* 226 */       itemStack = itemStack.copy();
/* 227 */       removeFromFrame(itemStack);
/* 228 */       if (this.random.nextFloat() < this.itemDropChance) {
/* 229 */         dropStack(world, itemStack);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void removeFromFrame(ItemStack stack) {
/* 237 */     MapIdComponent mapIdComponent = getMapId(stack);
/* 238 */     if (mapIdComponent != null) {
/* 239 */       MapState mapState = FilledMapItem.getMapState(mapIdComponent, getWorld());
/* 240 */       if (mapState != null) {
/* 241 */         mapState.removeFrame(this.attachedBlockPos, getId());
/*     */       }
/*     */     } 
/*     */     
/* 245 */     stack.setHolder(null);
/*     */   }
/*     */   
/*     */   public ItemStack getHeldItemStack() {
/* 249 */     return (ItemStack)getDataTracker().get(ITEM_STACK);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public MapIdComponent getMapId(ItemStack stack) {
/* 254 */     return (MapIdComponent)stack.get(DataComponentTypes.MAP_ID);
/*     */   }
/*     */   
/*     */   public boolean containsMap() {
/* 258 */     return getHeldItemStack().contains(DataComponentTypes.MAP_ID);
/*     */   }
/*     */   
/*     */   public void setHeldItemStack(ItemStack stack) {
/* 262 */     setHeldItemStack(stack, true);
/*     */   }
/*     */   
/*     */   public void setHeldItemStack(ItemStack value, boolean update) {
/* 266 */     if (!value.isEmpty()) {
/* 267 */       value = value.copyWithCount(1);
/*     */     }
/*     */     
/* 270 */     setAsStackHolder(value);
/* 271 */     getDataTracker().set(ITEM_STACK, value);
/* 272 */     if (!value.isEmpty()) {
/* 273 */       playSound(getAddItemSound(), 1.0F, 1.0F);
/*     */     }
/*     */     
/* 276 */     if (update && this.attachedBlockPos != null) {
/* 277 */       getWorld().updateComparators(this.attachedBlockPos, Blocks.AIR);
/*     */     }
/*     */   }
/*     */   
/*     */   public SoundEvent getAddItemSound() {
/* 282 */     return SoundEvents.ENTITY_ITEM_FRAME_ADD_ITEM;
/*     */   }
/*     */ 
/*     */   
/*     */   public StackReference getStackReference(int mappedIndex) {
/* 287 */     return (mappedIndex == 0) ? StackReference.of(this::getHeldItemStack, this::setHeldItemStack) : super.getStackReference(mappedIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 292 */     super.onTrackedDataSet(data);
/* 293 */     if (data.equals(ITEM_STACK)) {
/* 294 */       setAsStackHolder(getHeldItemStack());
/*     */     }
/*     */   }
/*     */   
/*     */   private void setAsStackHolder(ItemStack stack) {
/* 299 */     if (!stack.isEmpty() && stack.getFrame() != this) {
/* 300 */       stack.setHolder(this);
/*     */     }
/*     */     
/* 303 */     updateAttachmentPosition();
/*     */   }
/*     */   
/*     */   public int getRotation() {
/* 307 */     return ((Integer)getDataTracker().get(ROTATION)).intValue();
/*     */   }
/*     */   
/*     */   public void setRotation(int value) {
/* 311 */     setRotation(value, true);
/*     */   }
/*     */   
/*     */   private void setRotation(int value, boolean updateComparators) {
/* 315 */     getDataTracker().set(ROTATION, Integer.valueOf(value % 8));
/* 316 */     if (updateComparators && this.attachedBlockPos != null) {
/* 317 */       getWorld().updateComparators(this.attachedBlockPos, Blocks.AIR);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 323 */     super.writeCustomData(view);
/* 324 */     ItemStack itemStack = getHeldItemStack();
/* 325 */     if (!itemStack.isEmpty()) {
/* 326 */       view.put("Item", ItemStack.CODEC, itemStack);
/*     */     }
/*     */     
/* 329 */     view.putByte("ItemRotation", (byte)getRotation());
/* 330 */     view.putFloat("ItemDropChance", this.itemDropChance);
/* 331 */     view.put("Facing", Direction.INDEX_CODEC, getHorizontalFacing());
/* 332 */     view.putBoolean("Invisible", isInvisible());
/* 333 */     view.putBoolean("Fixed", this.fixed);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 338 */     super.readCustomData(view);
/* 339 */     ItemStack itemStack = view.read("Item", ItemStack.CODEC).orElse(ItemStack.EMPTY);
/* 340 */     ItemStack itemStack2 = getHeldItemStack();
/* 341 */     if (!itemStack2.isEmpty() && !ItemStack.areEqual(itemStack, itemStack2)) {
/* 342 */       removeFromFrame(itemStack2);
/*     */     }
/*     */     
/* 345 */     setHeldItemStack(itemStack, false);
/* 346 */     setRotation(view.getByte("ItemRotation", (byte)0), false);
/* 347 */     this.itemDropChance = view.getFloat("ItemDropChance", 1.0F);
/* 348 */     setFacing(view.read("Facing", Direction.INDEX_CODEC).orElse(Direction.DOWN));
/* 349 */     setInvisible(view.getBoolean("Invisible", false));
/* 350 */     this.fixed = view.getBoolean("Fixed", false);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interact(PlayerEntity player, Hand hand) {
/* 355 */     ItemStack itemStack = player.getStackInHand(hand);
/* 356 */     boolean bl = !getHeldItemStack().isEmpty();
/* 357 */     boolean bl2 = !itemStack.isEmpty();
/* 358 */     if (this.fixed)
/* 359 */       return (ActionResult)ActionResult.PASS; 
/* 360 */     if ((player.getWorld()).isClient)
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 382 */       return (bl || bl2) ? (ActionResult)ActionResult.SUCCESS : (ActionResult)ActionResult.PASS; }  if (!bl) {
/*     */       if (bl2 && !isRemoved()) {
/*     */         MapState mapState = FilledMapItem.getMapState(itemStack, getWorld()); if (mapState != null && mapState.decorationCountNotLessThan(256))
/*     */           return (ActionResult)ActionResult.FAIL;  setHeldItemStack(itemStack); emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, (Entity)player); itemStack.decrementUnlessCreative(1, (LivingEntity)player); return (ActionResult)ActionResult.SUCCESS;
/*     */       }  return (ActionResult)ActionResult.PASS;
/* 387 */     }  playSound(getRotateItemSound(), 1.0F, 1.0F); setRotation(getRotation() + 1); emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, (Entity)player); return (ActionResult)ActionResult.SUCCESS; } public SoundEvent getRotateItemSound() { return SoundEvents.ENTITY_ITEM_FRAME_ROTATE_ITEM; }
/*     */ 
/*     */   
/*     */   public int getComparatorPower() {
/* 391 */     return getHeldItemStack().isEmpty() ? 0 : (getRotation() % 8 + 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 396 */     return (Packet<ClientPlayPacketListener>)new EntitySpawnS2CPacket(this, getHorizontalFacing().getIndex(), getAttachedBlockPos());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 401 */     super.onSpawnPacket(packet);
/* 402 */     setFacing(Direction.byIndex(packet.getEntityData()));
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/* 407 */     ItemStack itemStack = getHeldItemStack();
/* 408 */     return itemStack.isEmpty() ? getAsItemStack() : itemStack.copy();
/*     */   }
/*     */   
/*     */   protected ItemStack getAsItemStack() {
/* 412 */     return new ItemStack((ItemConvertible)Items.ITEM_FRAME);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBodyYaw() {
/* 417 */     Direction direction = getHorizontalFacing();
/* 418 */     int i = direction.getAxis().isVertical() ? (90 * direction.getDirection().offset()) : 0;
/* 419 */     return MathHelper.wrapDegrees(180 + direction.getHorizontalQuarterTurns() * 90 + getRotation() * 45 + i);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\ItemFrameEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */