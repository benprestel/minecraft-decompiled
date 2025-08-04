package net.minecraft.predicate.entity;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.advancement.AdvancementProgress;

interface AdvancementPredicate extends Predicate<AdvancementProgress> {
  public static final Codec<AdvancementPredicate> CODEC;
  
  static {
    CODEC = Codec.either(PlayerPredicate.CompletedAdvancementPredicate.CODEC, PlayerPredicate.AdvancementCriteriaPredicate.CODEC).xmap(Either::unwrap, predicate -> {
          if (predicate instanceof PlayerPredicate.CompletedAdvancementPredicate) {
            PlayerPredicate.CompletedAdvancementPredicate completedAdvancementPredicate = (PlayerPredicate.CompletedAdvancementPredicate)predicate;
            return (Function)Either.left(completedAdvancementPredicate);
          } 
          if (predicate instanceof PlayerPredicate.AdvancementCriteriaPredicate) {
            PlayerPredicate.AdvancementCriteriaPredicate advancementCriteriaPredicate = (PlayerPredicate.AdvancementCriteriaPredicate)predicate;
            return (Function)Either.right(advancementCriteriaPredicate);
          } 
          throw new UnsupportedOperationException();
        });
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\PlayerPredicate$AdvancementPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */