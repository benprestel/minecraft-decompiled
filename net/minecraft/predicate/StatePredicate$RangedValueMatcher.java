/*     */ package net.minecraft.predicate;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.state.State;
/*     */ import net.minecraft.state.property.Property;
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
/*     */ final class RangedValueMatcher
/*     */   extends Record
/*     */   implements StatePredicate.ValueMatcher
/*     */ {
/*     */   private final Optional<String> min;
/*     */   private final Optional<String> max;
/*     */   public static final Codec<RangedValueMatcher> CODEC;
/* 132 */   public static final PacketCodec<ByteBuf, RangedValueMatcher> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.optional(PacketCodecs.STRING), RangedValueMatcher::min, PacketCodecs.optional(PacketCodecs.STRING), RangedValueMatcher::max, RangedValueMatcher::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.optionalFieldOf("min").forGetter(RangedValueMatcher::min), (App)Codec.STRING.optionalFieldOf("max").forGetter(RangedValueMatcher::max)).apply((Applicative)instance, RangedValueMatcher::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<String> max() {
/*     */     return this.max;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<String> min() {
/*     */     return this.min;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T extends Comparable<T>> boolean test(State<?, ?> state, Property<T> property) {
/* 148 */     Comparable<Comparable> comparable = state.get(property);
/* 149 */     if (this.min.isPresent()) {
/* 150 */       Optional<T> optional = property.parse(this.min.get());
/* 151 */       if (optional.isEmpty() || comparable.compareTo((Comparable)optional.get()) < 0) {
/* 152 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 156 */     if (this.max.isPresent()) {
/* 157 */       Optional<T> optional = property.parse(this.max.get());
/* 158 */       if (optional.isEmpty() || comparable.compareTo((Comparable)optional.get()) > 0) {
/* 159 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 163 */     return true;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/StatePredicate$RangedValueMatcher;
/*     */   }
/*     */   
/*     */   private RangedValueMatcher(Optional<String> optional, Optional<String> optional2) {
/*     */     this.min = optional;
/*     */     this.max = optional2;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\StatePredicate$RangedValueMatcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */