/*    */ package net.minecraft.entity.projectile.thrown;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityDimensions;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.passive.ChickenEntity;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.particle.ItemStackParticleEffect;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.LazyRegistryEntryReference;
/*    */ import net.minecraft.util.hit.EntityHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class EggEntity extends ThrownItemEntity {
/*    */   public EggEntity(EntityType<? extends EggEntity> entityType, World world) {
/* 24 */     super((EntityType)entityType, world);
/*    */   }
/*    */   private static final EntityDimensions EMPTY_DIMENSIONS = EntityDimensions.fixed(0.0F, 0.0F);
/*    */   public EggEntity(World world, LivingEntity owner, ItemStack stack) {
/* 28 */     super(EntityType.EGG, owner, world, stack);
/*    */   }
/*    */   
/*    */   public EggEntity(World world, double x, double y, double z, ItemStack stack) {
/* 32 */     super(EntityType.EGG, x, y, z, world, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handleStatus(byte status) {
/* 37 */     if (status == 3) {
/* 38 */       double d = 0.08D;
/*    */       
/* 40 */       for (int i = 0; i < 8; i++) {
/* 41 */         getWorld().addParticleClient((ParticleEffect)new ItemStackParticleEffect(ParticleTypes.ITEM, getStack()), getX(), getY(), getZ(), (this.random.nextFloat() - 0.5D) * 0.08D, (this.random.nextFloat() - 0.5D) * 0.08D, (this.random.nextFloat() - 0.5D) * 0.08D);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void onEntityHit(EntityHitResult entityHitResult) {
/* 57 */     super.onEntityHit(entityHitResult);
/* 58 */     entityHitResult.getEntity().serverDamage(getDamageSources().thrown((Entity)this, getOwner()), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCollision(HitResult hitResult) {
/* 63 */     super.onCollision(hitResult);
/* 64 */     if (!(getWorld()).isClient) {
/* 65 */       if (this.random.nextInt(8) == 0) {
/* 66 */         int i = 1;
/* 67 */         if (this.random.nextInt(32) == 0) {
/* 68 */           i = 4;
/*    */         }
/*    */         
/* 71 */         for (int j = 0; j < i; j++) {
/* 72 */           ChickenEntity chickenEntity = (ChickenEntity)EntityType.CHICKEN.create(getWorld(), SpawnReason.TRIGGERED);
/* 73 */           if (chickenEntity != null) {
/* 74 */             chickenEntity.setBreedingAge(-24000);
/* 75 */             chickenEntity.refreshPositionAndAngles(getX(), getY(), getZ(), getYaw(), 0.0F);
/*    */ 
/*    */             
/* 78 */             Objects.requireNonNull(chickenEntity); Optional.<LazyRegistryEntryReference>ofNullable((LazyRegistryEntryReference)getStack().get(DataComponentTypes.CHICKEN_VARIANT)).flatMap(variant -> variant.resolveEntry((RegistryWrapper.WrapperLookup)getRegistryManager())).ifPresent(chickenEntity::setVariant);
/* 79 */             if (!chickenEntity.recalculateDimensions(EMPTY_DIMENSIONS)) {
/*    */               break;
/*    */             }
/*    */             
/* 83 */             getWorld().spawnEntity((Entity)chickenEntity);
/*    */           } 
/*    */         } 
/*    */       } 
/*    */       
/* 88 */       getWorld().sendEntityStatus((Entity)this, (byte)3);
/* 89 */       discard();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected Item getDefaultItem() {
/* 95 */     return Items.EGG;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\EggEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */