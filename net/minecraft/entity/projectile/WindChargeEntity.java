/*    */ package net.minecraft.entity.projectile;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.ProjectileDeflection;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.explosion.AdvancedExplosionBehavior;
/*    */ import net.minecraft.world.explosion.ExplosionBehavior;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class WindChargeEntity extends AbstractWindChargeEntity {
/*    */   private static final ExplosionBehavior EXPLOSION_BEHAVIOR = (ExplosionBehavior)new AdvancedExplosionBehavior(true, false, Optional.of(Float.valueOf(1.22F)), Registries.BLOCK.getOptional(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS).map(Function.identity()));
/*    */   private static final float EXPLOSION_POWER = 1.2F;
/*    */   private static final float MAX_RENDER_DISTANCE_WHEN_NEWLY_SPAWNED = MathHelper.square(3.5F);
/*    */   private int deflectCooldown;
/*    */   
/*    */   public WindChargeEntity(EntityType<? extends AbstractWindChargeEntity> entityType, World world) {
/* 29 */     super(entityType, world); this.deflectCooldown = 5;
/*    */   }
/*    */   
/*    */   public WindChargeEntity(PlayerEntity player, World world, double x, double y, double z) {
/* 33 */     super(EntityType.WIND_CHARGE, world, (Entity)player, x, y, z); this.deflectCooldown = 5;
/*    */   }
/*    */   
/*    */   public WindChargeEntity(World world, double x, double y, double z, Vec3d velocity) {
/* 37 */     super(EntityType.WIND_CHARGE, x, y, z, velocity, world); this.deflectCooldown = 5;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 42 */     super.tick();
/* 43 */     if (this.deflectCooldown > 0) {
/* 44 */       this.deflectCooldown--;
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean deflect(ProjectileDeflection deflection, @Nullable Entity deflector, @Nullable Entity owner, boolean fromAttack) {
/* 50 */     return (this.deflectCooldown > 0) ? false : super.deflect(deflection, deflector, owner, fromAttack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void createExplosion(Vec3d pos) {
/* 55 */     getWorld().createExplosion(this, null, EXPLOSION_BEHAVIOR, pos.getX(), pos.getY(), pos.getZ(), 1.2F, false, World.ExplosionSourceType.TRIGGER, (ParticleEffect)ParticleTypes.GUST_EMITTER_SMALL, (ParticleEffect)ParticleTypes.GUST_EMITTER_LARGE, (RegistryEntry)SoundEvents.ENTITY_WIND_CHARGE_WIND_BURST);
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldRender(double distance) {
/* 74 */     return (this.age < 2 && distance < MAX_RENDER_DISTANCE_WHEN_NEWLY_SPAWNED) ? false : super.shouldRender(distance);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\WindChargeEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */