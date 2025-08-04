/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.decoration.LeashKnotEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntityAttachS2CPacket;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Leashable
/*     */ {
/*     */   public static final String LEASH_NBT_KEY = "leash";
/*     */   public static final double DEFAULT_SNAPPING_DISTANCE = 12.0D;
/*     */   public static final double DEFAULT_ELASTIC_DISTANCE = 6.0D;
/*     */   public static final double field_60003 = 16.0D;
/*     */   public static final Vec3d ELASTICITY_MULTIPLIER = new Vec3d(0.8D, 0.2D, 0.8D);
/*     */   public static final float field_59997 = 0.7F;
/*     */   public static final double field_59998 = 10.0D;
/*     */   public static final double field_59999 = 0.11D;
/*     */   public static final List<Vec3d> HELD_ENTITY_ATTACHMENT_POINT = (List<Vec3d>)ImmutableList.of(new Vec3d(0.0D, 0.5D, 0.5D));
/*     */   public static final List<Vec3d> LEASH_HOLDER_ATTACHMENT_POINT = (List<Vec3d>)ImmutableList.of(new Vec3d(0.0D, 0.5D, 0.0D));
/*     */   public static final List<Vec3d> QUAD_LEASH_ATTACHMENT_POINTS = (List<Vec3d>)ImmutableList.of(new Vec3d(-0.5D, 0.5D, 0.5D), new Vec3d(-0.5D, 0.5D, -0.5D), new Vec3d(0.5D, 0.5D, -0.5D), new Vec3d(0.5D, 0.5D, 0.5D));
/*     */   
/*     */   default boolean isLeashed() {
/*  50 */     return (getLeashData() != null && (getLeashData()).leashHolder != null);
/*     */   }
/*     */   
/*     */   default boolean mightBeLeashed() {
/*  54 */     return (getLeashData() != null);
/*     */   }
/*     */   
/*     */   default boolean canBeLeashedTo(Entity entity) {
/*  58 */     if (this == entity) {
/*  59 */       return false;
/*     */     }
/*  61 */     return (getDistanceToCenter(entity) > getLeashSnappingDistance()) ? false : canBeLeashed();
/*     */   }
/*     */ 
/*     */   
/*     */   default double getDistanceToCenter(Entity entity) {
/*  66 */     return entity.getBoundingBox().getCenter().distanceTo(((Entity)this).getBoundingBox().getCenter());
/*     */   }
/*     */   
/*     */   default boolean canBeLeashed() {
/*  70 */     return true;
/*     */   }
/*     */   
/*     */   default void setUnresolvedLeashHolderId(int unresolvedLeashHolderId) {
/*  74 */     setLeashData(new LeashData(unresolvedLeashHolderId));
/*  75 */     detachLeash((Entity)this, false, false);
/*     */   }
/*     */   
/*     */   default void readLeashData(ReadView view) {
/*  79 */     LeashData leashData = view.read("leash", LeashData.CODEC).orElse(null);
/*  80 */     if (getLeashData() != null && leashData == null) {
/*  81 */       detachLeashWithoutDrop();
/*     */     }
/*     */     
/*  84 */     setLeashData(leashData);
/*     */   }
/*     */   
/*     */   default void writeLeashData(WriteView view, @Nullable LeashData leashData) {
/*  88 */     view.putNullable("leash", LeashData.CODEC, leashData);
/*     */   }
/*     */   
/*     */   private static <E extends Entity & Leashable> void resolveLeashData(E entity, LeashData leashData) {
/*  92 */     if (leashData.unresolvedLeashData != null) { World world = entity.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  93 */         Optional<UUID> optional = leashData.unresolvedLeashData.left();
/*  94 */         Optional<BlockPos> optional2 = leashData.unresolvedLeashData.right();
/*  95 */         if (optional.isPresent()) {
/*  96 */           Entity entity2 = serverWorld.getEntity(optional.get());
/*  97 */           if (entity2 != null) {
/*  98 */             attachLeash(entity, entity2, true);
/*     */             return;
/*     */           } 
/* 101 */         } else if (optional2.isPresent()) {
/* 102 */           attachLeash(entity, (Entity)LeashKnotEntity.getOrCreate((World)serverWorld, optional2.get()), true);
/*     */           
/*     */           return;
/*     */         } 
/* 106 */         if (((Entity)entity).age > 100) {
/* 107 */           entity.dropItem(serverWorld, (ItemConvertible)Items.LEAD);
/* 108 */           ((Leashable)entity).setLeashData(null);
/*     */         }  }
/*     */        }
/*     */   
/*     */   }
/*     */   default void detachLeash() {
/* 114 */     detachLeash((Entity)this, true, true);
/*     */   }
/*     */   
/*     */   default void detachLeashWithoutDrop() {
/* 118 */     detachLeash((Entity)this, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   default void onLeashRemoved() {}
/*     */   
/*     */   private static <E extends Entity & Leashable> void detachLeash(E entity, boolean sendPacket, boolean dropItem) {
/* 125 */     LeashData leashData = ((Leashable)entity).getLeashData();
/* 126 */     if (leashData != null && leashData.leashHolder != null) {
/* 127 */       ((Leashable)entity).setLeashData(null);
/* 128 */       ((Leashable)entity).onLeashRemoved();
/* 129 */       World world = entity.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 130 */         if (dropItem) {
/* 131 */           entity.dropItem(serverWorld, (ItemConvertible)Items.LEAD);
/*     */         }
/*     */         
/* 134 */         if (sendPacket) {
/* 135 */           serverWorld.getChunkManager().sendToOtherNearbyPlayers((Entity)entity, (Packet)new EntityAttachS2CPacket((Entity)entity, null));
/*     */         }
/*     */         
/* 138 */         leashData.leashHolder.onHeldLeashUpdate((Leashable)entity); }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   static <E extends Entity & Leashable> void tickLeash(ServerWorld world, E entity) {
/* 144 */     LeashData leashData = ((Leashable)entity).getLeashData();
/* 145 */     if (leashData != null && leashData.unresolvedLeashData != null) {
/* 146 */       resolveLeashData(entity, leashData);
/*     */     }
/*     */     
/* 149 */     if (leashData == null || leashData.leashHolder == null)
/* 150 */       return;  if (!entity.isAlive() || !leashData.leashHolder.isAlive()) {
/* 151 */       if (world.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS)) {
/* 152 */         ((Leashable)entity).detachLeash();
/*     */       } else {
/* 154 */         ((Leashable)entity).detachLeashWithoutDrop();
/*     */       } 
/*     */     }
/*     */     
/* 158 */     Entity entity2 = ((Leashable)entity).getLeashHolder();
/* 159 */     if (entity2 != null && entity2.getWorld() == entity.getWorld()) {
/* 160 */       double d = ((Leashable)entity).getDistanceToCenter(entity2);
/* 161 */       ((Leashable)entity).beforeLeashTick(entity2);
/* 162 */       if (d > ((Leashable)entity).getLeashSnappingDistance()) {
/* 163 */         world.playSound(null, entity2.getX(), entity2.getY(), entity2.getZ(), SoundEvents.ITEM_LEAD_BREAK, SoundCategory.NEUTRAL, 1.0F, 1.0F);
/* 164 */         ((Leashable)entity).snapLongLeash();
/* 165 */       } else if (d > ((Leashable)entity).getElasticLeashDistance() - entity2.getWidth() - entity.getWidth() && ((Leashable)entity).applyElasticity(entity2, leashData)) {
/* 166 */         ((Leashable)entity).onLongLeashTick();
/*     */       } else {
/* 168 */         ((Leashable)entity).onShortLeashTick(entity2);
/*     */       } 
/*     */       
/* 171 */       entity.setYaw((float)(entity.getYaw() - leashData.momentum));
/* 172 */       leashData.momentum *= getSlipperiness(entity);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   default void onLongLeashTick() {
/* 178 */     Entity entity = (Entity)this;
/* 179 */     entity.limitFallDistance();
/*     */   }
/*     */   
/*     */   default double getLeashSnappingDistance() {
/* 183 */     return 12.0D;
/*     */   }
/*     */   
/*     */   default double getElasticLeashDistance() {
/* 187 */     return 6.0D;
/*     */   }
/*     */   
/*     */   static <E extends Entity & Leashable> float getSlipperiness(E entity) {
/* 191 */     if (entity.isOnGround()) {
/* 192 */       return entity.getWorld().getBlockState(entity.getVelocityAffectingPos()).getBlock().getSlipperiness() * 0.91F;
/*     */     }
/* 194 */     return entity.isInFluid() ? 0.8F : 0.91F;
/*     */   }
/*     */ 
/*     */   
/*     */   default void beforeLeashTick(Entity leashHolder) {
/* 199 */     leashHolder.tickHeldLeash(this);
/*     */   }
/*     */   
/*     */   default void snapLongLeash() {
/* 203 */     detachLeash();
/*     */   }
/*     */ 
/*     */   
/*     */   default void onShortLeashTick(Entity entity) {}
/*     */   
/*     */   default boolean applyElasticity(Entity leashHolder, LeashData leashData) {
/* 210 */     boolean bl = (leashHolder.hasQuadLeashAttachmentPoints() && canUseQuadLeashAttachmentPoint());
/* 211 */     List<Elasticity> list = calculateLeashElasticities((Entity)this, leashHolder, 
/*     */ 
/*     */         
/* 214 */         bl ? QUAD_LEASH_ATTACHMENT_POINTS : HELD_ENTITY_ATTACHMENT_POINT, 
/* 215 */         bl ? QUAD_LEASH_ATTACHMENT_POINTS : LEASH_HOLDER_ATTACHMENT_POINT);
/*     */     
/* 217 */     if (list.isEmpty()) {
/* 218 */       return false;
/*     */     }
/* 220 */     Elasticity elasticity = Elasticity.sumOf(list).multiply(bl ? 0.25D : 1.0D);
/* 221 */     leashData.momentum += 10.0D * elasticity.torque();
/* 222 */     Vec3d vec3d = getLeashHolderMovement(leashHolder).subtract(((Entity)this).getMovement());
/* 223 */     ((Entity)this).addVelocityInternal(elasticity.force().multiply(ELASTICITY_MULTIPLIER).add(vec3d.multiply(0.11D)));
/* 224 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Vec3d getLeashHolderMovement(Entity leashHolder) {
/* 229 */     if (leashHolder instanceof MobEntity) { MobEntity mobEntity = (MobEntity)leashHolder; if (mobEntity.isAiDisabled()) return Vec3d.ZERO;  }  return leashHolder.getMovement();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <E extends Entity & Leashable> List<Elasticity> calculateLeashElasticities(E heldEntity, Entity leashHolder, List<Vec3d> heldEntityAttachmentPoints, List<Vec3d> leashHolderAttachmentPoints) {
/* 235 */     double d = ((Leashable)heldEntity).getElasticLeashDistance();
/* 236 */     Vec3d vec3d = getLeashHolderMovement((Entity)heldEntity);
/* 237 */     float f = heldEntity.getYaw() * 0.017453292F;
/* 238 */     Vec3d vec3d2 = new Vec3d(heldEntity.getWidth(), heldEntity.getHeight(), heldEntity.getWidth());
/* 239 */     float g = leashHolder.getYaw() * 0.017453292F;
/* 240 */     Vec3d vec3d3 = new Vec3d(leashHolder.getWidth(), leashHolder.getHeight(), leashHolder.getWidth());
/* 241 */     List<Elasticity> list = new ArrayList<>();
/*     */     
/* 243 */     for (int i = 0; i < heldEntityAttachmentPoints.size(); i++) {
/* 244 */       Vec3d vec3d4 = ((Vec3d)heldEntityAttachmentPoints.get(i)).multiply(vec3d2).rotateY(-f);
/* 245 */       Vec3d vec3d5 = heldEntity.getPos().add(vec3d4);
/* 246 */       Vec3d vec3d6 = ((Vec3d)leashHolderAttachmentPoints.get(i)).multiply(vec3d3).rotateY(-g);
/* 247 */       Vec3d vec3d7 = leashHolder.getPos().add(vec3d6);
/* 248 */       Objects.requireNonNull(list); calculateLeashElasticity(vec3d7, vec3d5, d, vec3d, vec3d4).ifPresent(list::add);
/*     */     } 
/*     */     
/* 251 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<Elasticity> calculateLeashElasticity(Vec3d leashHolderAttachmentPos, Vec3d heldEntityAttachmentPos, double elasticDistance, Vec3d heldEntityMovement, Vec3d heldEntityAttachmentPoint) {
/* 257 */     double d = heldEntityAttachmentPos.distanceTo(leashHolderAttachmentPos);
/* 258 */     if (d < elasticDistance) {
/* 259 */       return Optional.empty();
/*     */     }
/* 261 */     Vec3d vec3d = leashHolderAttachmentPos.subtract(heldEntityAttachmentPos).normalize().multiply(d - elasticDistance);
/* 262 */     double e = Elasticity.calculateTorque(heldEntityAttachmentPoint, vec3d);
/* 263 */     boolean bl = (heldEntityMovement.dotProduct(vec3d) >= 0.0D);
/* 264 */     if (bl) {
/* 265 */       vec3d = vec3d.multiply(0.30000001192092896D);
/*     */     }
/*     */     
/* 268 */     return Optional.of(new Elasticity(vec3d, e));
/*     */   }
/*     */ 
/*     */   
/*     */   default boolean canUseQuadLeashAttachmentPoint() {
/* 273 */     return false;
/*     */   }
/*     */   
/*     */   default Vec3d[] getQuadLeashOffsets() {
/* 277 */     return createQuadLeashOffsets((Entity)this, 0.0D, 0.5D, 0.5D, 0.5D);
/*     */   }
/*     */   
/*     */   static Vec3d[] createQuadLeashOffsets(Entity leashedEntity, double addedZOffset, double zOffset, double xOffset, double yOffset) {
/* 281 */     float f = leashedEntity.getWidth();
/* 282 */     double d = addedZOffset * f;
/* 283 */     double e = zOffset * f;
/* 284 */     double g = xOffset * f;
/* 285 */     double h = yOffset * leashedEntity.getHeight();
/* 286 */     return new Vec3d[] { new Vec3d(-g, h, e + d), new Vec3d(-g, h, -e + d), new Vec3d(g, h, -e + d), new Vec3d(g, h, e + d) };
/*     */   }
/*     */   
/*     */   default Vec3d getLeashOffset(float tickProgress) {
/* 290 */     return getLeashOffset();
/*     */   }
/*     */   
/*     */   default Vec3d getLeashOffset() {
/* 294 */     Entity entity = (Entity)this;
/* 295 */     return new Vec3d(0.0D, entity.getStandingEyeHeight(), (entity.getWidth() * 0.4F));
/*     */   }
/*     */   
/*     */   default void attachLeash(Entity leashHolder, boolean sendPacket) {
/* 299 */     if (this == leashHolder)
/* 300 */       return;  attachLeash((Entity)this, leashHolder, sendPacket);
/*     */   }
/*     */ 
/*     */   
/*     */   private static <E extends Entity & Leashable> void attachLeash(E entity, Entity leashHolder, boolean sendPacket) {
/* 305 */     LeashData leashData = ((Leashable)entity).getLeashData();
/* 306 */     if (leashData == null) {
/* 307 */       leashData = new LeashData(leashHolder);
/* 308 */       ((Leashable)entity).setLeashData(leashData);
/*     */     } else {
/* 310 */       Entity entity2 = leashData.leashHolder;
/* 311 */       leashData.setLeashHolder(leashHolder);
/* 312 */       if (entity2 != null && entity2 != leashHolder) {
/* 313 */         entity2.onHeldLeashUpdate((Leashable)entity);
/*     */       }
/*     */     } 
/*     */     
/* 317 */     if (sendPacket) { World world = entity.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 318 */         serverWorld.getChunkManager().sendToOtherNearbyPlayers((Entity)entity, (Packet)new EntityAttachS2CPacket((Entity)entity, leashHolder)); }
/*     */        }
/*     */     
/* 321 */     if (entity.hasVehicle()) {
/* 322 */       entity.stopRiding();
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   default Entity getLeashHolder() {
/* 328 */     return getLeashHolder((Entity)this);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static <E extends Entity & Leashable> Entity getLeashHolder(E entity) {
/* 333 */     LeashData leashData = ((Leashable)entity).getLeashData();
/* 334 */     if (leashData == null) {
/* 335 */       return null;
/*     */     }
/* 337 */     if (leashData.unresolvedLeashHolderId != 0 && (entity.getWorld()).isClient) { Entity entity1 = entity.getWorld().getEntityById(leashData.unresolvedLeashHolderId); if (entity1 instanceof Entity) { Entity entity2 = entity1;
/*     */ 
/*     */         
/* 340 */         leashData.setLeashHolder(entity2); }
/*     */        }
/*     */ 
/*     */     
/* 344 */     return leashData.leashHolder;
/*     */   }
/*     */ 
/*     */   
/*     */   static List<Leashable> collectLeashablesHeldBy(Entity leashHolder) {
/* 349 */     return collectLeashablesAround(leashHolder, leashable -> (leashable.getLeashHolder() == entity));
/*     */   }
/*     */   
/*     */   static List<Leashable> collectLeashablesAround(Entity entity, Predicate<Leashable> leashablePredicate) {
/* 353 */     return collectLeashablesAround(entity.getWorld(), entity.getBoundingBox().getCenter(), leashablePredicate);
/*     */   }
/*     */   
/*     */   static List<Leashable> collectLeashablesAround(World world, Vec3d pos, Predicate<Leashable> leashablePredicate) {
/* 357 */     double d = 32.0D;
/* 358 */     Box box = Box.of(pos, 32.0D, 32.0D, 32.0D);
/* 359 */     Objects.requireNonNull(Leashable.class); return world.getEntitiesByClass(Entity.class, box, entity -> { if (entity instanceof Leashable) { Leashable leashable = (Leashable)entity; if (predicate.test(leashable)); }  return false; }).stream().map(Leashable.class::cast).toList();
/*     */   }
/*     */   @Nullable
/*     */   LeashData getLeashData();
/*     */   void setLeashData(@Nullable LeashData paramLeashData);
/*     */   
/*     */   public static final class Elasticity extends Record {
/*     */     private final Vec3d force;
/*     */     private final double torque;
/*     */     
/* 369 */     static double calculateTorque(Vec3d force, Vec3d force2) { return force.z * force2.x - force.x * force2.z; } static Elasticity ZERO = new Elasticity(Vec3d.ZERO, 0.0D); public Elasticity(Vec3d vec3d, double d) {
/*     */       this.force = vec3d;
/*     */       this.torque = d;
/*     */     } static Elasticity sumOf(List<Elasticity> elasticities) {
/* 373 */       if (elasticities.isEmpty()) {
/* 374 */         return ZERO;
/*     */       }
/* 376 */       double d = 0.0D;
/* 377 */       double e = 0.0D;
/* 378 */       double f = 0.0D;
/* 379 */       double g = 0.0D;
/*     */       
/* 381 */       for (Elasticity elasticity : elasticities) {
/* 382 */         Vec3d vec3d = elasticity.force;
/* 383 */         d += vec3d.x;
/* 384 */         e += vec3d.y;
/* 385 */         f += vec3d.z;
/* 386 */         g += elasticity.torque;
/*     */       } 
/*     */       
/* 389 */       return new Elasticity(new Vec3d(d, e, f), g);
/*     */     }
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
/*     */ 
/*     */ 
/*     */     
/*     */     public Elasticity multiply(double value) {
/* 435 */       return new Elasticity(this.force.multiply(value), this.torque * value);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/Leashable$Elasticity;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/Leashable$Elasticity;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/Leashable$Elasticity;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/Leashable$Elasticity;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/Leashable$Elasticity;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/Leashable$Elasticity;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Vec3d force() {
/*     */       return this.force;
/*     */     }
/*     */     
/*     */     public double torque() {
/*     */       return this.torque;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class LeashData {
/*     */     public static final Codec<LeashData> CODEC;
/*     */     int unresolvedLeashHolderId;
/*     */     @Nullable
/*     */     public Entity leashHolder;
/*     */     @Nullable
/*     */     public Either<UUID, BlockPos> unresolvedLeashData;
/*     */     public double momentum;
/*     */     
/*     */     private LeashData(Either<UUID, BlockPos> unresolvedLeashData) {
/*     */       this.unresolvedLeashData = unresolvedLeashData;
/*     */     }
/*     */     
/*     */     LeashData(Entity leashHolder) {
/*     */       this.leashHolder = leashHolder;
/*     */     }
/*     */     
/*     */     LeashData(int unresolvedLeashHolderId) {
/*     */       this.unresolvedLeashHolderId = unresolvedLeashHolderId;
/*     */     }
/*     */     
/*     */     public void setLeashHolder(Entity leashHolder) {
/*     */       this.leashHolder = leashHolder;
/*     */       this.unresolvedLeashData = null;
/*     */       this.unresolvedLeashHolderId = 0;
/*     */     }
/*     */     
/*     */     static {
/*     */       CODEC = Codec.xor(Uuids.INT_STREAM_CODEC.fieldOf("UUID").codec(), BlockPos.CODEC).xmap(LeashData::new, data -> {
/*     */             Entity entity = data.leashHolder;
/*     */             if (entity instanceof LeashKnotEntity) {
/*     */               LeashKnotEntity leashKnotEntity = (LeashKnotEntity)entity;
/*     */               return (Function)Either.right(leashKnotEntity.getAttachedBlockPos());
/*     */             } 
/*     */             return (Function)((data.leashHolder != null) ? Either.left(data.leashHolder.getUuid()) : Objects.<Either>requireNonNull(data.unresolvedLeashData, "Invalid LeashData had no attachment"));
/*     */           });
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\Leashable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */