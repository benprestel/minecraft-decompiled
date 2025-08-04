/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TntMinecartEntity
/*     */   extends AbstractMinecartEntity
/*     */ {
/*     */   private static final byte PRIME_TNT_STATUS = 10;
/*     */   private static final String EXPLOSION_POWER_NBT_KEY = "explosion_power";
/*     */   private static final String EXPLOSION_SPEED_FACTOR_NBT_KEY = "explosion_speed_factor";
/*     */   private static final String FUSE_NBT_KEY = "fuse";
/*     */   private static final float DEFAULT_EXPLOSION_POWER = 4.0F;
/*     */   
/*     */   public TntMinecartEntity(EntityType<? extends TntMinecartEntity> entityType, World world) {
/*  45 */     super(entityType, world); this.fuseTicks = -1; this.explosionPower = 4.0F; this.explosionSpeedFactor = 1.0F;
/*     */   }
/*     */   private static final float DEFAULT_EXPLOSION_SPEED_FACTOR = 1.0F; private static final int DEFAULT_FUSE_TICKS = -1; @Nullable
/*     */   private DamageSource damageSource; private int fuseTicks; private float explosionPower; private float explosionSpeedFactor;
/*     */   public BlockState getDefaultContainedBlock() {
/*  50 */     return Blocks.TNT.getDefaultState();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  55 */     super.tick();
/*  56 */     if (this.fuseTicks > 0) {
/*  57 */       this.fuseTicks--;
/*  58 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.SMOKE, getX(), getY() + 0.5D, getZ(), 0.0D, 0.0D, 0.0D);
/*  59 */     } else if (this.fuseTicks == 0) {
/*  60 */       explode(this.damageSource, getVelocity().horizontalLengthSquared());
/*     */     } 
/*     */     
/*  63 */     if (this.horizontalCollision) {
/*  64 */       double d = getVelocity().horizontalLengthSquared();
/*  65 */       if (d >= 0.009999999776482582D) {
/*  66 */         explode(d);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  73 */     Entity entity = source.getSource(); if (entity instanceof PersistentProjectileEntity) { PersistentProjectileEntity persistentProjectileEntity = (PersistentProjectileEntity)entity; if (persistentProjectileEntity.isOnFire()) {
/*  74 */         DamageSource damageSource = getDamageSources().explosion(this, source.getAttacker());
/*  75 */         explode(damageSource, persistentProjectileEntity.getVelocity().lengthSquared());
/*     */       }  }
/*     */     
/*  78 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void killAndDropSelf(ServerWorld world, DamageSource damageSource) {
/*  83 */     double d = getVelocity().horizontalLengthSquared();
/*  84 */     if (shouldDetonate(damageSource) || d >= 0.009999999776482582D) {
/*     */ 
/*     */       
/*  87 */       if (this.fuseTicks < 0) {
/*  88 */         prime(damageSource);
/*  89 */         this.fuseTicks = this.random.nextInt(20) + this.random.nextInt(20);
/*     */       } 
/*     */       return;
/*     */     } 
/*     */     killAndDropItem(world, asItem());
/*     */   }
/*     */   protected Item asItem() {
/*  96 */     return Items.TNT_MINECART;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/* 101 */     return new ItemStack((ItemConvertible)Items.TNT_MINECART);
/*     */   }
/*     */   
/*     */   protected void explode(double power) {
/* 105 */     explode((DamageSource)null, power);
/*     */   }
/*     */   
/*     */   protected void explode(@Nullable DamageSource damageSource, double power) {
/* 109 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 110 */       if (serverWorld.getGameRules().getBoolean(GameRules.TNT_EXPLODES)) {
/* 111 */         double d = Math.min(Math.sqrt(power), 5.0D);
/* 112 */         serverWorld.createExplosion(this, damageSource, null, getX(), getY(), getZ(), (float)(this.explosionPower + this.explosionSpeedFactor * this.random.nextDouble() * 1.5D * d), false, World.ExplosionSourceType.TNT);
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
/* 123 */         discard();
/* 124 */       } else if (isPrimed()) {
/* 125 */         discard();
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/* 132 */     if (fallDistance >= 3.0D) {
/* 133 */       double d = fallDistance / 10.0D;
/* 134 */       explode(d * d);
/*     */     } 
/*     */     
/* 137 */     return super.handleFallDamage(fallDistance, damagePerDistance, damageSource);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onActivatorRail(int x, int y, int z, boolean powered) {
/* 142 */     if (powered && this.fuseTicks < 0) {
/* 143 */       prime((DamageSource)null);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 149 */     if (status == 10) {
/* 150 */       prime((DamageSource)null);
/*     */     } else {
/* 152 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void prime(@Nullable DamageSource source) {
/* 157 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!serverWorld.getGameRules().getBoolean(GameRules.TNT_EXPLODES))
/* 158 */         return;  }  this.fuseTicks = 80;
/* 159 */     if (!(getWorld()).isClient) {
/* 160 */       if (source != null && this.damageSource == null) {
/* 161 */         this.damageSource = getDamageSources().explosion(this, source.getAttacker());
/*     */       }
/*     */       
/* 164 */       getWorld().sendEntityStatus(this, (byte)10);
/* 165 */       if (!isSilent()) {
/* 166 */         getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_TNT_PRIMED, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFuseTicks() {
/* 173 */     return this.fuseTicks;
/*     */   }
/*     */   
/*     */   public boolean isPrimed() {
/* 177 */     return (this.fuseTicks > -1);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getEffectiveExplosionResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState, float max) {
/* 182 */     if (isPrimed() && (blockState.isIn(BlockTags.RAILS) || world.getBlockState(pos.up()).isIn(BlockTags.RAILS)))
/*     */     {
/* 184 */       return 0.0F; } 
/*     */     return super.getEffectiveExplosionResistance(explosion, world, pos, blockState, fluidState, max);
/*     */   }
/*     */   
/*     */   public boolean canExplosionDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float explosionPower) {
/* 189 */     if (isPrimed() && (state.isIn(BlockTags.RAILS) || world.getBlockState(pos.up()).isIn(BlockTags.RAILS)))
/*     */     {
/* 191 */       return false; } 
/*     */     return super.canExplosionDestroyBlock(explosion, world, pos, state, explosionPower);
/*     */   }
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 196 */     super.readCustomData(view);
/* 197 */     this.fuseTicks = view.getInt("fuse", -1);
/* 198 */     this.explosionPower = MathHelper.clamp(view.getFloat("explosion_power", 4.0F), 0.0F, 128.0F);
/* 199 */     this.explosionSpeedFactor = MathHelper.clamp(view.getFloat("explosion_speed_factor", 1.0F), 0.0F, 128.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 204 */     super.writeCustomData(view);
/* 205 */     view.putInt("fuse", this.fuseTicks);
/* 206 */     if (this.explosionPower != 4.0F) {
/* 207 */       view.putFloat("explosion_power", this.explosionPower);
/*     */     }
/*     */     
/* 210 */     if (this.explosionSpeedFactor != 1.0F) {
/* 211 */       view.putFloat("explosion_speed_factor", this.explosionSpeedFactor);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   boolean shouldAlwaysKill(DamageSource source) {
/* 217 */     return shouldDetonate(source);
/*     */   }
/*     */   
/*     */   private static boolean shouldDetonate(DamageSource source) {
/* 221 */     Entity entity = source.getSource(); if (entity instanceof ProjectileEntity) { ProjectileEntity projectileEntity = (ProjectileEntity)entity;
/* 222 */       return projectileEntity.isOnFire(); }
/* 223 */      return (source.isIn(DamageTypeTags.IS_FIRE) || source.isIn(DamageTypeTags.IS_EXPLOSION));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\TntMinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */