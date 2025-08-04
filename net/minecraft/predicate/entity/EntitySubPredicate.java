package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.function.Function;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

public interface EntitySubPredicate {
  public static final Codec<EntitySubPredicate> CODEC = Registries.ENTITY_SUB_PREDICATE_TYPE.getCodec().dispatch(EntitySubPredicate::getCodec, Function.identity());
  
  MapCodec<? extends EntitySubPredicate> getCodec();
  
  boolean test(Entity paramEntity, ServerWorld paramServerWorld, @Nullable Vec3d paramVec3d);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntitySubPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */