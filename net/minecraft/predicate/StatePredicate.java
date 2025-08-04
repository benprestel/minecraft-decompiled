/*     */ package net.minecraft.predicate;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.state.State;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class StatePredicate
/*     */   extends Record
/*     */ {
/*     */   private final List<Condition> conditions;
/*     */   private static final Codec<List<Condition>> CONDITION_LIST_CODEC;
/*     */   public static final Codec<StatePredicate> CODEC = CONDITION_LIST_CODEC.xmap(StatePredicate::new, StatePredicate::conditions);
/*     */   public static final PacketCodec<ByteBuf, StatePredicate> PACKET_CODEC = Condition.PACKET_CODEC.collect(PacketCodecs.toList()).xmap(StatePredicate::new, StatePredicate::conditions);
/*     */   
/*     */   public <S extends State<?, S>> boolean test(StateManager<?, S> stateManager, S container) {
/*  36 */     for (Condition condition : this.conditions) {
/*  37 */       if (!condition.test(stateManager, container)) {
/*  38 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  42 */     return true;
/*     */   }
/*     */   
/*     */   public boolean test(BlockState state) {
/*  46 */     return test(state.getBlock().getStateManager(), state);
/*     */   } public StatePredicate(List<Condition> conditions) { this.conditions = conditions; } public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/StatePredicate;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate;
/*     */   } public boolean test(FluidState state) {
/*  50 */     return test(state.getFluid().getStateManager(), state);
/*     */   } public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/StatePredicate;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate;
/*     */   } public Optional<String> findMissing(StateManager<?, ?> stateManager) {
/*  54 */     for (Condition condition : this.conditions) {
/*  55 */       Optional<String> optional = condition.reportMissing(stateManager);
/*  56 */       if (optional.isPresent()) {
/*  57 */         return optional;
/*     */       }
/*     */     } 
/*     */     
/*  61 */     return Optional.empty();
/*     */   } public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/StatePredicate;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/StatePredicate;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   } public List<Condition> conditions() {
/*     */     return this.conditions;
/*     */   } static {
/*     */     CONDITION_LIST_CODEC = Codec.unboundedMap((Codec)Codec.STRING, ValueMatcher.CODEC).xmap(states -> states.entrySet().stream().map(()).toList(), conditions -> (Map)conditions.stream().collect(Collectors.toMap(Condition::key, Condition::valueMatcher)));
/*  68 */   } public static class Builder { private final ImmutableList.Builder<StatePredicate.Condition> conditions = ImmutableList.builder();
/*     */     
/*     */     public static Builder create() {
/*  71 */       return new Builder();
/*     */     }
/*     */     
/*     */     public Builder exactMatch(Property<?> property, String valueName) {
/*  75 */       this.conditions.add(new StatePredicate.Condition(property.getName(), new StatePredicate.ExactValueMatcher(valueName)));
/*  76 */       return this;
/*     */     }
/*     */     
/*     */     public Builder exactMatch(Property<Integer> property, int value) {
/*  80 */       return exactMatch(property, Integer.toString(value));
/*     */     }
/*     */     
/*     */     public Builder exactMatch(Property<Boolean> property, boolean value) {
/*  84 */       return exactMatch(property, Boolean.toString(value));
/*     */     }
/*     */     
/*     */     public <T extends Comparable<T> & StringIdentifiable> Builder exactMatch(Property<T> property, T value) {
/*  88 */       return exactMatch(property, ((StringIdentifiable)value).asString());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Optional<StatePredicate> build() {
/* 187 */       return Optional.of(new StatePredicate((List<StatePredicate.Condition>)this.conditions.build()));
/*     */     } }
/*     */ 
/*     */   
/*     */   private static final class Condition extends Record {
/*     */     private final String key;
/*     */     private final StatePredicate.ValueMatcher valueMatcher;
/*     */     public static final PacketCodec<ByteBuf, Condition> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.STRING, Condition::key, StatePredicate.ValueMatcher.PACKET_CODEC, Condition::valueMatcher, Condition::new);
/*     */     
/*     */     Condition(String key, StatePredicate.ValueMatcher valueMatcher) {
/*     */       this.key = key;
/*     */       this.valueMatcher = valueMatcher;
/*     */     }
/*     */     
/*     */     public <S extends State<?, S>> boolean test(StateManager<?, S> stateManager, S state) {
/*     */       Property<?> property = stateManager.getProperty(this.key);
/*     */       return (property != null && this.valueMatcher.test((State<?, ?>)state, property));
/*     */     }
/*     */     
/*     */     public Optional<String> reportMissing(StateManager<?, ?> factory) {
/*     */       Property<?> property = factory.getProperty(this.key);
/*     */       return (property != null) ? Optional.<String>empty() : Optional.<String>of(this.key);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/StatePredicate$Condition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate$Condition;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/StatePredicate$Condition;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate$Condition;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/StatePredicate$Condition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/StatePredicate$Condition;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String key() {
/*     */       return this.key;
/*     */     }
/*     */     
/*     */     public StatePredicate.ValueMatcher valueMatcher() {
/*     */       return this.valueMatcher;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class ExactValueMatcher extends Record implements ValueMatcher {
/*     */     private final String value;
/*     */     public static final Codec<ExactValueMatcher> CODEC = Codec.STRING.xmap(ExactValueMatcher::new, ExactValueMatcher::value);
/*     */     public static final PacketCodec<ByteBuf, ExactValueMatcher> PACKET_CODEC = PacketCodecs.STRING.xmap(ExactValueMatcher::new, ExactValueMatcher::value);
/*     */     
/*     */     ExactValueMatcher(String key) {
/*     */       this.value = key;
/*     */     }
/*     */     
/*     */     public <T extends Comparable<T>> boolean test(State<?, ?> state, Property<T> property) {
/*     */       Comparable<Comparable> comparable = state.get(property);
/*     */       Optional<T> optional = property.parse(this.value);
/*     */       return (optional.isPresent() && comparable.compareTo((Comparable)optional.get()) == 0);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/StatePredicate$ExactValueMatcher;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate$ExactValueMatcher;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/StatePredicate$ExactValueMatcher;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate$ExactValueMatcher;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/StatePredicate$ExactValueMatcher;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/StatePredicate$ExactValueMatcher;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String value() {
/*     */       return this.value;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class RangedValueMatcher extends Record implements ValueMatcher {
/*     */     private final Optional<String> min;
/*     */     private final Optional<String> max;
/*     */     public static final Codec<RangedValueMatcher> CODEC;
/*     */     public static final PacketCodec<ByteBuf, RangedValueMatcher> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.optional(PacketCodecs.STRING), RangedValueMatcher::min, PacketCodecs.optional(PacketCodecs.STRING), RangedValueMatcher::max, RangedValueMatcher::new);
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.optionalFieldOf("min").forGetter(RangedValueMatcher::min), (App)Codec.STRING.optionalFieldOf("max").forGetter(RangedValueMatcher::max)).apply((Applicative)instance, RangedValueMatcher::new));
/*     */     }
/*     */     
/*     */     public Optional<String> max() {
/*     */       return this.max;
/*     */     }
/*     */     
/*     */     public Optional<String> min() {
/*     */       return this.min;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;
/*     */     }
/*     */     
/*     */     public <T extends Comparable<T>> boolean test(State<?, ?> state, Property<T> property) {
/*     */       Comparable<Comparable> comparable = state.get(property);
/*     */       if (this.min.isPresent()) {
/*     */         Optional<T> optional = property.parse(this.min.get());
/*     */         if (optional.isEmpty() || comparable.compareTo((Comparable)optional.get()) < 0)
/*     */           return false; 
/*     */       } 
/*     */       if (this.max.isPresent()) {
/*     */         Optional<T> optional = property.parse(this.max.get());
/*     */         if (optional.isEmpty() || comparable.compareTo((Comparable)optional.get()) > 0)
/*     */           return false; 
/*     */       } 
/*     */       return true;
/*     */     }
/*     */     
/*     */     private RangedValueMatcher(Optional<String> optional, Optional<String> optional2) {
/*     */       this.min = optional;
/*     */       this.max = optional2;
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface ValueMatcher {
/*     */     public static final Codec<ValueMatcher> CODEC;
/*     */     public static final PacketCodec<ByteBuf, ValueMatcher> PACKET_CODEC;
/*     */     
/*     */     static {
/*     */       CODEC = Codec.either(StatePredicate.ExactValueMatcher.CODEC, StatePredicate.RangedValueMatcher.CODEC).xmap(Either::unwrap, valueMatcher -> {
/*     */             if (valueMatcher instanceof StatePredicate.ExactValueMatcher) {
/*     */               StatePredicate.ExactValueMatcher exactValueMatcher = (StatePredicate.ExactValueMatcher)valueMatcher;
/*     */               return Either.left(exactValueMatcher);
/*     */             } 
/*     */             if (valueMatcher instanceof StatePredicate.RangedValueMatcher) {
/*     */               StatePredicate.RangedValueMatcher rangedValueMatcher = (StatePredicate.RangedValueMatcher)valueMatcher;
/*     */               return Either.right(rangedValueMatcher);
/*     */             } 
/*     */             throw new UnsupportedOperationException();
/*     */           });
/*     */       PACKET_CODEC = PacketCodecs.either(StatePredicate.ExactValueMatcher.PACKET_CODEC, StatePredicate.RangedValueMatcher.PACKET_CODEC).xmap(Either::unwrap, valueMatcher -> {
/*     */             if (valueMatcher instanceof StatePredicate.ExactValueMatcher) {
/*     */               StatePredicate.ExactValueMatcher exactValueMatcher = (StatePredicate.ExactValueMatcher)valueMatcher;
/*     */               return Either.left(exactValueMatcher);
/*     */             } 
/*     */             if (valueMatcher instanceof StatePredicate.RangedValueMatcher) {
/*     */               StatePredicate.RangedValueMatcher rangedValueMatcher = (StatePredicate.RangedValueMatcher)valueMatcher;
/*     */               return Either.right(rangedValueMatcher);
/*     */             } 
/*     */             throw new UnsupportedOperationException();
/*     */           });
/*     */     }
/*     */     
/*     */     <T extends Comparable<T>> boolean test(State<?, ?> param1State, Property<T> param1Property);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\StatePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */