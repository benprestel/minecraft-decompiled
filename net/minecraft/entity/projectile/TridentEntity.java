/*     */ package net.minecraft.entity.projectile;
/*     */ 
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ProjectileDeflection;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TridentEntity
/*     */   extends PersistentProjectileEntity
/*     */ {
/*     */   private static final TrackedData<Byte> LOYALTY = DataTracker.registerData(TridentEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final TrackedData<Boolean> ENCHANTED = DataTracker.registerData(TridentEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final float DRAG_IN_WATER = 0.99F;
/*     */   
/*     */   public TridentEntity(EntityType<? extends TridentEntity> entityType, World world) {
/*  37 */     super((EntityType)entityType, world); this.dealtDamage = false;
/*     */   }
/*     */   private static final boolean DEFAULT_DEALT_DAMAGE = false; private boolean dealtDamage; public int returnTimer;
/*     */   public TridentEntity(World world, LivingEntity owner, ItemStack stack) {
/*  41 */     super(EntityType.TRIDENT, owner, world, stack, (ItemStack)null); this.dealtDamage = false;
/*  42 */     this.dataTracker.set(LOYALTY, Byte.valueOf(getLoyalty(stack)));
/*  43 */     this.dataTracker.set(ENCHANTED, Boolean.valueOf(stack.hasGlint()));
/*     */   }
/*     */   
/*     */   public TridentEntity(World world, double x, double y, double z, ItemStack stack) {
/*  47 */     super(EntityType.TRIDENT, x, y, z, world, stack, stack); this.dealtDamage = false;
/*  48 */     this.dataTracker.set(LOYALTY, Byte.valueOf(getLoyalty(stack)));
/*  49 */     this.dataTracker.set(ENCHANTED, Boolean.valueOf(stack.hasGlint()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  54 */     super.initDataTracker(builder);
/*  55 */     builder.add(LOYALTY, Byte.valueOf((byte)0));
/*  56 */     builder.add(ENCHANTED, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  61 */     if (this.inGroundTime > 4) {
/*  62 */       this.dealtDamage = true;
/*     */     }
/*     */     
/*  65 */     Entity entity = getOwner();
/*  66 */     int i = ((Byte)this.dataTracker.get(LOYALTY)).byteValue();
/*  67 */     if (i > 0 && (this.dealtDamage || isNoClip()) && entity != null) {
/*  68 */       if (!isOwnerAlive()) {
/*  69 */         World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (this.pickupType == PersistentProjectileEntity.PickupPermission.ALLOWED) {
/*  70 */             dropStack(serverWorld, asItemStack(), 0.1F);
/*     */           } }
/*     */         
/*  73 */         discard();
/*     */       } else {
/*  75 */         if (!(entity instanceof PlayerEntity) && getPos().distanceTo(entity.getEyePos()) < entity.getWidth() + 1.0D) {
/*  76 */           discard();
/*     */           
/*     */           return;
/*     */         } 
/*  80 */         setNoClip(true);
/*  81 */         Vec3d vec3d = entity.getEyePos().subtract(getPos());
/*  82 */         setPos(getX(), getY() + vec3d.y * 0.015D * i, getZ());
/*  83 */         double d = 0.05D * i;
/*  84 */         setVelocity(getVelocity().multiply(0.95D).add(vec3d.normalize().multiply(d)));
/*  85 */         if (this.returnTimer == 0) {
/*  86 */           playSound(SoundEvents.ITEM_TRIDENT_RETURN, 10.0F, 1.0F);
/*     */         }
/*     */         
/*  89 */         this.returnTimer++;
/*     */       } 
/*     */     }
/*     */     
/*  93 */     super.tick();
/*     */   }
/*     */   
/*     */   private boolean isOwnerAlive() {
/*  97 */     Entity entity = getOwner();
/*  98 */     return (entity == null || !entity.isAlive()) ? false : (!(entity instanceof net.minecraft.server.network.ServerPlayerEntity && entity.isSpectator()));
/*     */   }
/*     */   
/*     */   public boolean isEnchanted() {
/* 102 */     return ((Boolean)this.dataTracker.get(ENCHANTED)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected EntityHitResult getEntityCollision(Vec3d currentPosition, Vec3d nextPosition) {
/* 108 */     return this.dealtDamage ? null : super.getEntityCollision(currentPosition, nextPosition);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {
/* 113 */     Entity entity = entityHitResult.getEntity();
/* 114 */     float f = 8.0F;
/* 115 */     Entity entity2 = getOwner();
/* 116 */     DamageSource damageSource = getDamageSources().trident(this, (entity2 == null) ? this : entity2);
/* 117 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 118 */       f = EnchantmentHelper.getDamage(serverWorld, getWeaponStack(), entity, damageSource, f); }
/*     */ 
/*     */     
/* 121 */     this.dealtDamage = true;
/* 122 */     if (entity.sidedDamage(damageSource, f)) {
/* 123 */       if (entity.getType() == EntityType.ENDERMAN) {
/*     */         return;
/*     */       }
/*     */       
/* 127 */       world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 128 */         EnchantmentHelper.onTargetDamaged(serverWorld, entity, damageSource, getWeaponStack(), item -> kill(serverWorld)); }
/*     */ 
/*     */       
/* 131 */       if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 132 */         knockback(livingEntity, damageSource);
/* 133 */         onHit(livingEntity); }
/*     */     
/*     */     } 
/*     */     
/* 137 */     deflect(ProjectileDeflection.SIMPLE, entity, getOwner(), false);
/* 138 */     setVelocity(getVelocity().multiply(0.02D, 0.2D, 0.02D));
/* 139 */     playSound(SoundEvents.ITEM_TRIDENT_HIT, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockHitEnchantmentEffects(ServerWorld world, BlockHitResult blockHitResult, ItemStack weaponStack) {
/* 144 */     Vec3d vec3d = blockHitResult.getBlockPos().clampToWithin(blockHitResult.getPos());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 153 */     Entity entity = getOwner(); LivingEntity livingEntity = (LivingEntity)entity; EnchantmentHelper.onHitBlock(world, weaponStack, (entity instanceof LivingEntity) ? livingEntity : null, this, null, vec3d, world.getBlockState(blockHitResult.getBlockPos()), item -> kill(serverWorld));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getWeaponStack() {
/* 159 */     return getItemStack();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean tryPickup(PlayerEntity player) {
/* 164 */     return (super.tryPickup(player) || (isNoClip() && isOwner((Entity)player) && player.getInventory().insertStack(asItemStack())));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getDefaultItemStack() {
/* 169 */     return new ItemStack((ItemConvertible)Items.TRIDENT);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHitSound() {
/* 174 */     return SoundEvents.ITEM_TRIDENT_HIT_GROUND;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlayerCollision(PlayerEntity player) {
/* 179 */     if (isOwner((Entity)player) || getOwner() == null) {
/* 180 */       super.onPlayerCollision(player);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 186 */     super.readCustomData(view);
/* 187 */     this.dealtDamage = view.getBoolean("DealtDamage", false);
/* 188 */     this.dataTracker.set(LOYALTY, Byte.valueOf(getLoyalty(getItemStack())));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 193 */     super.writeCustomData(view);
/* 194 */     view.putBoolean("DealtDamage", this.dealtDamage);
/*     */   }
/*     */   
/*     */   private byte getLoyalty(ItemStack stack) {
/* 198 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 199 */       return (byte)MathHelper.clamp(EnchantmentHelper.getTridentReturnAcceleration(serverWorld, stack, this), 0, 127); }
/* 200 */      return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void age() {
/* 205 */     int i = ((Byte)this.dataTracker.get(LOYALTY)).byteValue();
/* 206 */     if (this.pickupType != PersistentProjectileEntity.PickupPermission.ALLOWED || i <= 0) {
/* 207 */       super.age();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getDragInWater() {
/* 213 */     return 0.99F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double cameraX, double cameraY, double cameraZ) {
/* 218 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\TridentEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */