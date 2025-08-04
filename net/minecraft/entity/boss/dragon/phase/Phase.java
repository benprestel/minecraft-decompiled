package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

public interface Phase {
  boolean isSittingOrHovering();
  
  void clientTick();
  
  void serverTick(ServerWorld paramServerWorld);
  
  void crystalDestroyed(EndCrystalEntity paramEndCrystalEntity, BlockPos paramBlockPos, DamageSource paramDamageSource, @Nullable PlayerEntity paramPlayerEntity);
  
  void beginPhase();
  
  void endPhase();
  
  float getMaxYAcceleration();
  
  float getYawAcceleration();
  
  PhaseType<? extends Phase> getType();
  
  @Nullable
  Vec3d getPathTarget();
  
  float modifyDamageTaken(DamageSource paramDamageSource, float paramFloat);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\Phase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */