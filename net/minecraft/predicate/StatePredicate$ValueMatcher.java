package net.minecraft.predicate;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.state.State;
import net.minecraft.state.property.Property;

interface ValueMatcher {
  public static final Codec<ValueMatcher> CODEC;
  
  public static final PacketCodec<ByteBuf, ValueMatcher> PACKET_CODEC;
  
  static {
    CODEC = Codec.either(StatePredicate.ExactValueMatcher.CODEC, StatePredicate.RangedValueMatcher.CODEC).xmap(Either::unwrap, valueMatcher -> {
          if (valueMatcher instanceof StatePredicate.ExactValueMatcher) {
            StatePredicate.ExactValueMatcher exactValueMatcher = (StatePredicate.ExactValueMatcher)valueMatcher;
            return Either.left(exactValueMatcher);
          } 
          if (valueMatcher instanceof StatePredicate.RangedValueMatcher) {
            StatePredicate.RangedValueMatcher rangedValueMatcher = (StatePredicate.RangedValueMatcher)valueMatcher;
            return Either.right(rangedValueMatcher);
          } 
          throw new UnsupportedOperationException();
        });
    PACKET_CODEC = PacketCodecs.either(StatePredicate.ExactValueMatcher.PACKET_CODEC, StatePredicate.RangedValueMatcher.PACKET_CODEC).xmap(Either::unwrap, valueMatcher -> {
          if (valueMatcher instanceof StatePredicate.ExactValueMatcher) {
            StatePredicate.ExactValueMatcher exactValueMatcher = (StatePredicate.ExactValueMatcher)valueMatcher;
            return Either.left(exactValueMatcher);
          } 
          if (valueMatcher instanceof StatePredicate.RangedValueMatcher) {
            StatePredicate.RangedValueMatcher rangedValueMatcher = (StatePredicate.RangedValueMatcher)valueMatcher;
            return Either.right(rangedValueMatcher);
          } 
          throw new UnsupportedOperationException();
        });
  }
  
  <T extends Comparable<T>> boolean test(State<?, ?> paramState, Property<T> paramProperty);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\StatePredicate$ValueMatcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */