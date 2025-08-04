/*     */ package net.minecraft.entity.decoration;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.AbstractFireBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.boss.dragon.EnderDragonFight;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EndCrystalEntity
/*     */   extends Entity {
/*     */   private static final TrackedData<Optional<BlockPos>> BEAM_TARGET = DataTracker.registerData(EndCrystalEntity.class, TrackedDataHandlerRegistry.OPTIONAL_BLOCK_POS);
/*     */   private static final TrackedData<Boolean> SHOW_BOTTOM = DataTracker.registerData(EndCrystalEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final boolean DEFAULT_SHOW_BOTTOM = true;
/*     */   public int endCrystalAge;
/*     */   
/*     */   public EndCrystalEntity(EntityType<? extends EndCrystalEntity> entityType, World world) {
/*  32 */     super(entityType, world);
/*  33 */     this.intersectionChecked = true;
/*  34 */     this.endCrystalAge = this.random.nextInt(100000);
/*     */   }
/*     */   
/*     */   public EndCrystalEntity(World world, double x, double y, double z) {
/*  38 */     this(EntityType.END_CRYSTAL, world);
/*  39 */     setPosition(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/*  44 */     return Entity.MoveEffect.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  49 */     builder.add(BEAM_TARGET, Optional.empty());
/*  50 */     builder.add(SHOW_BOTTOM, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  55 */     this.endCrystalAge++;
/*  56 */     tickBlockCollision();
/*  57 */     tickPortalTeleportation();
/*  58 */     if (getWorld() instanceof ServerWorld) {
/*  59 */       BlockPos blockPos = getBlockPos();
/*  60 */       if (((ServerWorld)getWorld()).getEnderDragonFight() != null && getWorld().getBlockState(blockPos).isAir()) {
/*  61 */         getWorld().setBlockState(blockPos, AbstractFireBlock.getState((BlockView)getWorld(), blockPos));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  68 */     view.putNullable("beam_target", BlockPos.CODEC, getBeamTarget());
/*  69 */     view.putBoolean("ShowBottom", shouldShowBottom());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  74 */     setBeamTarget(view.read("beam_target", BlockPos.CODEC).orElse(null));
/*  75 */     setShowBottom(view.getBoolean("ShowBottom", true));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/*  80 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean clientDamage(DamageSource source) {
/*  85 */     return isAlwaysInvulnerableTo(source) ? false : (!(source.getAttacker() instanceof net.minecraft.entity.boss.dragon.EnderDragonEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  90 */     if (isAlwaysInvulnerableTo(source))
/*  91 */       return false; 
/*  92 */     if (source.getAttacker() instanceof net.minecraft.entity.boss.dragon.EnderDragonEntity) {
/*  93 */       return false;
/*     */     }
/*  95 */     if (!isRemoved()) {
/*  96 */       remove(Entity.RemovalReason.KILLED);
/*  97 */       if (!source.isIn(DamageTypeTags.IS_EXPLOSION)) {
/*  98 */         DamageSource damageSource = (source.getAttacker() != null) ? getDamageSources().explosion(this, source.getAttacker()) : null;
/*  99 */         world.createExplosion(this, damageSource, null, getX(), getY(), getZ(), 6.0F, false, World.ExplosionSourceType.BLOCK);
/*     */       } 
/*     */       
/* 102 */       crystalDestroyed(world, source);
/*     */     } 
/*     */     
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void kill(ServerWorld world) {
/* 111 */     crystalDestroyed(world, getDamageSources().generic());
/* 112 */     super.kill(world);
/*     */   }
/*     */   
/*     */   private void crystalDestroyed(ServerWorld world, DamageSource source) {
/* 116 */     EnderDragonFight enderDragonFight = world.getEnderDragonFight();
/* 117 */     if (enderDragonFight != null) {
/* 118 */       enderDragonFight.crystalDestroyed(this, source);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setBeamTarget(@Nullable BlockPos beamTarget) {
/* 123 */     getDataTracker().set(BEAM_TARGET, Optional.ofNullable(beamTarget));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockPos getBeamTarget() {
/* 128 */     return ((Optional<BlockPos>)getDataTracker().get(BEAM_TARGET)).orElse(null);
/*     */   }
/*     */   
/*     */   public void setShowBottom(boolean showBottom) {
/* 132 */     getDataTracker().set(SHOW_BOTTOM, Boolean.valueOf(showBottom));
/*     */   }
/*     */   
/*     */   public boolean shouldShowBottom() {
/* 136 */     return ((Boolean)getDataTracker().get(SHOW_BOTTOM)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 141 */     return (super.shouldRender(distance) || getBeamTarget() != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/* 146 */     return new ItemStack((ItemConvertible)Items.END_CRYSTAL);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\EndCrystalEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */