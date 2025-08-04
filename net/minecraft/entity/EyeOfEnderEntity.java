/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class EyeOfEnderEntity
/*     */   extends Entity
/*     */   implements FlyingItemEntity
/*     */ {
/*     */   private static final float field_52507 = 12.25F;
/*     */   private static final float field_60555 = 8.0F;
/*     */   private static final float field_60556 = 12.0F;
/*     */   
/*     */   public EyeOfEnderEntity(EntityType<? extends EyeOfEnderEntity> entityType, World world) {
/*  31 */     super(entityType, world);
/*     */   } private static final TrackedData<ItemStack> ITEM = DataTracker.registerData(EyeOfEnderEntity.class, TrackedDataHandlerRegistry.ITEM_STACK); @Nullable
/*     */   private Vec3d targetPos; private int lifespan; private boolean dropsItem;
/*     */   public EyeOfEnderEntity(World world, double x, double y, double z) {
/*  35 */     this(EntityType.EYE_OF_ENDER, world);
/*  36 */     setPosition(x, y, z);
/*     */   }
/*     */   
/*     */   public void setItem(ItemStack stack) {
/*  40 */     if (stack.isEmpty()) {
/*  41 */       getDataTracker().set(ITEM, getItem());
/*     */     } else {
/*  43 */       getDataTracker().set(ITEM, stack.copyWithCount(1));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack() {
/*  49 */     return (ItemStack)getDataTracker().get(ITEM);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  54 */     builder.add(ITEM, getItem());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/*  59 */     if (this.age < 2 && distance < 12.25D) {
/*  60 */       return false;
/*     */     }
/*  62 */     double d = getBoundingBox().getAverageSideLength() * 4.0D;
/*  63 */     if (Double.isNaN(d)) {
/*  64 */       d = 4.0D;
/*     */     }
/*     */     
/*  67 */     d *= 64.0D;
/*  68 */     return (distance < d * d);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initTargetPos(Vec3d pos) {
/*  77 */     Vec3d vec3d = pos.subtract(getPos());
/*  78 */     double d = vec3d.horizontalLength();
/*  79 */     if (d > 12.0D) {
/*  80 */       this.targetPos = getPos().add(vec3d.x / d * 12.0D, 8.0D, vec3d.z / d * 12.0D);
/*     */     } else {
/*  82 */       this.targetPos = pos;
/*     */     } 
/*     */     
/*  85 */     this.lifespan = 0;
/*  86 */     this.dropsItem = (this.random.nextInt(5) > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  91 */     super.tick();
/*  92 */     Vec3d vec3d = getPos().add(getVelocity());
/*  93 */     if (!getWorld().isClient() && this.targetPos != null) {
/*  94 */       setVelocity(updateVelocity(getVelocity(), vec3d, this.targetPos));
/*     */     }
/*     */     
/*  97 */     if (getWorld().isClient()) {
/*  98 */       Vec3d vec3d2 = vec3d.subtract(getVelocity().multiply(0.25D));
/*  99 */       addParticles(vec3d2, getVelocity());
/*     */     } 
/*     */     
/* 102 */     setPosition(vec3d);
/* 103 */     if (!getWorld().isClient()) {
/* 104 */       this.lifespan++;
/* 105 */       if (this.lifespan > 80 && !(getWorld()).isClient) {
/* 106 */         playSound(SoundEvents.ENTITY_ENDER_EYE_DEATH, 1.0F, 1.0F);
/* 107 */         discard();
/* 108 */         if (this.dropsItem) {
/* 109 */           getWorld().spawnEntity(new ItemEntity(getWorld(), getX(), getY(), getZ(), getStack()));
/*     */         } else {
/* 111 */           getWorld().syncWorldEvent(2003, getBlockPos(), 0);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addParticles(Vec3d pos, Vec3d velocity) {
/* 118 */     if (isTouchingWater()) {
/* 119 */       for (int i = 0; i < 4; i++) {
/* 120 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, pos.x, pos.y, pos.z, velocity.x, velocity.y, velocity.z);
/*     */       }
/*     */     } else {
/*     */       
/* 124 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.PORTAL, pos.x + this.random
/*     */           
/* 126 */           .nextDouble() * 0.6D - 0.3D, pos.y - 0.5D, pos.z + this.random
/*     */           
/* 128 */           .nextDouble() * 0.6D - 0.3D, velocity.x, velocity.y, velocity.z);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Vec3d updateVelocity(Vec3d velocity, Vec3d currentPos, Vec3d targetPos) {
/* 137 */     Vec3d vec3d = new Vec3d(targetPos.x - currentPos.x, 0.0D, targetPos.z - currentPos.z);
/* 138 */     double d = vec3d.length();
/* 139 */     double e = MathHelper.lerp(0.0025D, velocity.horizontalLength(), d);
/* 140 */     double f = velocity.y;
/* 141 */     if (d < 1.0D) {
/* 142 */       e *= 0.8D;
/* 143 */       f *= 0.8D;
/*     */     } 
/*     */     
/* 146 */     double g = (currentPos.y - velocity.y < targetPos.y) ? 1.0D : -1.0D;
/* 147 */     return vec3d.multiply(e / d).add(0.0D, f + (g - f) * 0.015D, 0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 152 */     view.put("Item", ItemStack.CODEC, getStack());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 157 */     setItem(view.read("Item", ItemStack.CODEC).orElse(getItem()));
/*     */   }
/*     */   
/*     */   private ItemStack getItem() {
/* 161 */     return new ItemStack((ItemConvertible)Items.ENDER_EYE);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBrightnessAtEyes() {
/* 166 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAttackable() {
/* 171 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 176 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EyeOfEnderEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */