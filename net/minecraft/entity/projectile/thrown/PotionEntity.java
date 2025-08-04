/*     */ package net.minecraft.entity.projectile.thrown;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.AbstractCandleBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.CampfireBlock;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.passive.AxolotlEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.potion.Potion;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ 
/*     */ public abstract class PotionEntity extends ThrownItemEntity {
/*     */   public static final double field_30667 = 4.0D;
/*     */   
/*     */   public PotionEntity(EntityType<? extends PotionEntity> entityType, World world) {
/*  34 */     super((EntityType)entityType, world);
/*     */   }
/*     */   protected static final double WATER_POTION_EXPLOSION_SQUARED_RADIUS = 16.0D; public static final Predicate<LivingEntity> AFFECTED_BY_WATER;
/*     */   public PotionEntity(EntityType<? extends PotionEntity> type, World world, LivingEntity owner, ItemStack stack) {
/*  38 */     super((EntityType)type, owner, world, stack);
/*     */   }
/*     */   
/*     */   public PotionEntity(EntityType<? extends PotionEntity> type, World world, double x, double y, double z, ItemStack stack) {
/*  42 */     super((EntityType)type, x, y, z, world, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/*  47 */     return 0.05D;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockHit(BlockHitResult blockHitResult) {
/*  52 */     super.onBlockHit(blockHitResult);
/*  53 */     if ((getWorld()).isClient)
/*  54 */       return;  ItemStack itemStack = getStack();
/*  55 */     Direction direction = blockHitResult.getSide();
/*  56 */     BlockPos blockPos = blockHitResult.getBlockPos();
/*  57 */     BlockPos blockPos2 = blockPos.offset(direction);
/*  58 */     PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
/*  59 */     if (potionContentsComponent.matches(Potions.WATER)) {
/*  60 */       extinguishFire(blockPos2);
/*  61 */       extinguishFire(blockPos2.offset(direction.getOpposite()));
/*     */       
/*  63 */       for (Direction direction2 : Direction.Type.HORIZONTAL) {
/*  64 */         extinguishFire(blockPos2.offset(direction2));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onCollision(HitResult hitResult) {
/*     */     ServerWorld serverWorld;
/*  72 */     super.onCollision(hitResult);
/*  73 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/*  74 */      ItemStack itemStack = getStack();
/*  75 */     PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
/*  76 */     if (potionContentsComponent.matches(Potions.WATER)) {
/*  77 */       explodeWaterPotion(serverWorld);
/*  78 */     } else if (potionContentsComponent.hasEffects()) {
/*  79 */       spawnAreaEffectCloud(serverWorld, itemStack, hitResult);
/*     */     } 
/*     */     
/*  82 */     int i = (potionContentsComponent.potion().isPresent() && ((Potion)((RegistryEntry)potionContentsComponent.potion().get()).value()).hasInstantEffect()) ? 2007 : 2002;
/*     */ 
/*     */     
/*  85 */     serverWorld.syncWorldEvent(i, getBlockPos(), potionContentsComponent.getColor());
/*  86 */     discard();
/*     */   }
/*     */ 
/*     */   
/*     */   private void explodeWaterPotion(ServerWorld world) {
/*  91 */     Box box = getBoundingBox().expand(4.0D, 2.0D, 4.0D);
/*     */     
/*  93 */     List<LivingEntity> list = getWorld().getEntitiesByClass(LivingEntity.class, box, AFFECTED_BY_WATER); for (LivingEntity livingEntity : list) {
/*  94 */       double d = squaredDistanceTo((Entity)livingEntity);
/*  95 */       if (d < 16.0D) {
/*  96 */         if (livingEntity.hurtByWater()) {
/*  97 */           livingEntity.damage(world, getDamageSources().indirectMagic((Entity)this, getOwner()), 1.0F);
/*     */         }
/*     */         
/* 100 */         if (livingEntity.isOnFire() && livingEntity.isAlive()) {
/* 101 */           livingEntity.extinguishWithSound();
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 106 */     List<AxolotlEntity> list2 = getWorld().getNonSpectatingEntities(AxolotlEntity.class, box); for (AxolotlEntity axolotlEntity : list2) {
/* 107 */       axolotlEntity.hydrateFromPotion();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void extinguishFire(BlockPos pos) {
/* 114 */     BlockState blockState = getWorld().getBlockState(pos);
/* 115 */     if (blockState.isIn(BlockTags.FIRE)) {
/* 116 */       getWorld().breakBlock(pos, false, (Entity)this);
/* 117 */     } else if (AbstractCandleBlock.isLitCandle(blockState)) {
/* 118 */       AbstractCandleBlock.extinguish(null, blockState, (WorldAccess)getWorld(), pos);
/* 119 */     } else if (CampfireBlock.isLitCampfire(blockState)) {
/* 120 */       getWorld().syncWorldEvent(null, 1009, pos, 0);
/* 121 */       CampfireBlock.extinguish(getOwner(), (WorldAccess)getWorld(), pos, blockState);
/* 122 */       getWorld().setBlockState(pos, (BlockState)blockState.with((Property)CampfireBlock.LIT, Boolean.valueOf(false)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public DoubleDoubleImmutablePair getKnockback(LivingEntity target, DamageSource source) {
/* 128 */     double d = (target.getPos()).x - (getPos()).x;
/* 129 */     double e = (target.getPos()).z - (getPos()).z;
/* 130 */     return DoubleDoubleImmutablePair.of(d, e);
/*     */   }
/*     */   
/*     */   protected abstract void spawnAreaEffectCloud(ServerWorld paramServerWorld, ItemStack paramItemStack, HitResult paramHitResult);
/*     */   
/*     */   static {
/*     */     AFFECTED_BY_WATER = (entity -> (entity.hurtByWater() || entity.isOnFire()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\PotionEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */