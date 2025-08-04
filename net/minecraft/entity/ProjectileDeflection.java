package net.minecraft.entity;

import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface ProjectileDeflection {
  public static final ProjectileDeflection NONE = (projectile, hitEntity, random) -> {
    
    };
  
  public static final ProjectileDeflection SIMPLE;
  
  public static final ProjectileDeflection REDIRECTED;
  
  public static final ProjectileDeflection TRANSFER_VELOCITY_DIRECTION;
  
  static {
    SIMPLE = ((projectile, hitEntity, random) -> {
        float f = 170.0F + random.nextFloat() * 20.0F;
        projectile.setVelocity(projectile.getVelocity().multiply(-0.5D));
        projectile.setYaw(projectile.getYaw() + f);
        projectile.lastYaw += f;
        projectile.velocityDirty = true;
      });
    REDIRECTED = ((projectile, hitEntity, random) -> {
        if (hitEntity != null) {
          Vec3d vec3d = hitEntity.getRotationVector().normalize();
          projectile.setVelocity(vec3d);
          projectile.velocityDirty = true;
        } 
      });
    TRANSFER_VELOCITY_DIRECTION = ((projectile, hitEntity, random) -> {
        if (hitEntity != null) {
          Vec3d vec3d = hitEntity.getVelocity().normalize();
          projectile.setVelocity(vec3d);
          projectile.velocityDirty = true;
        } 
      });
  }
  
  void deflect(ProjectileEntity paramProjectileEntity, @Nullable Entity paramEntity, Random paramRandom);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ProjectileDeflection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */