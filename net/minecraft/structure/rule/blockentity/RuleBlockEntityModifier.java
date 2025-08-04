package net.minecraft.structure.rule.blockentity;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;

public interface RuleBlockEntityModifier {
  public static final Codec<RuleBlockEntityModifier> TYPE_CODEC = Registries.RULE_BLOCK_ENTITY_MODIFIER.getCodec().dispatch(RuleBlockEntityModifier::getType, RuleBlockEntityModifierType::codec);
  
  @Nullable
  NbtCompound modifyBlockEntityNbt(Random paramRandom, @Nullable NbtCompound paramNbtCompound);
  
  RuleBlockEntityModifierType<?> getType();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\blockentity\RuleBlockEntityModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */