package net.minecraft.world.entity;

import java.util.stream.Stream;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public interface EntityLike extends UniquelyIdentifiable {
  int getId();
  
  BlockPos getBlockPos();
  
  Box getBoundingBox();
  
  void setChangeListener(EntityChangeListener paramEntityChangeListener);
  
  Stream<? extends EntityLike> streamSelfAndPassengers();
  
  Stream<? extends EntityLike> streamPassengersAndSelf();
  
  void setRemoved(Entity.RemovalReason paramRemovalReason);
  
  boolean shouldSave();
  
  boolean isPlayer();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\EntityLike.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */