/*    */ package net.minecraft.entity.projectile;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SpectralArrowEntity extends PersistentProjectileEntity {
/*    */   private static final int DEFAULT_DURATION = 200;
/*    */   
/*    */   public SpectralArrowEntity(EntityType<? extends SpectralArrowEntity> entityType, World world) {
/* 20 */     super((EntityType)entityType, world); this.duration = 200;
/*    */   }
/*    */   private int duration;
/*    */   public SpectralArrowEntity(World world, LivingEntity owner, ItemStack stack, @Nullable ItemStack shotFrom) {
/* 24 */     super(EntityType.SPECTRAL_ARROW, owner, world, stack, shotFrom); this.duration = 200;
/*    */   }
/*    */   
/*    */   public SpectralArrowEntity(World world, double x, double y, double z, ItemStack stack, @Nullable ItemStack shotFrom) {
/* 28 */     super(EntityType.SPECTRAL_ARROW, x, y, z, world, stack, shotFrom); this.duration = 200;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 33 */     super.tick();
/* 34 */     if ((getWorld()).isClient && !isInGround()) {
/* 35 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.INSTANT_EFFECT, getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onHit(LivingEntity target) {
/* 41 */     super.onHit(target);
/* 42 */     StatusEffectInstance statusEffectInstance = new StatusEffectInstance(StatusEffects.GLOWING, this.duration, 0);
/* 43 */     target.addStatusEffect(statusEffectInstance, getEffectCause());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void readCustomData(ReadView view) {
/* 48 */     super.readCustomData(view);
/* 49 */     this.duration = view.getInt("Duration", 200);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeCustomData(WriteView view) {
/* 54 */     super.writeCustomData(view);
/* 55 */     view.putInt("Duration", this.duration);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack getDefaultItemStack() {
/* 60 */     return new ItemStack((ItemConvertible)Items.SPECTRAL_ARROW);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\SpectralArrowEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */