/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ public final class EffectData
/*    */   extends Record
/*    */ {
/*    */   private final NumberRange.IntRange amplifier;
/*    */   private final NumberRange.IntRange duration;
/*    */   private final Optional<Boolean> ambient;
/*    */   private final Optional<Boolean> visible;
/*    */   public static final Codec<EffectData> CODEC;
/*    */   
/*    */   static {
/* 64 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("amplifier", NumberRange.IntRange.ANY).forGetter(EffectData::amplifier), (App)NumberRange.IntRange.CODEC.optionalFieldOf("duration", NumberRange.IntRange.ANY).forGetter(EffectData::duration), (App)Codec.BOOL.optionalFieldOf("ambient").forGetter(EffectData::ambient), (App)Codec.BOOL.optionalFieldOf("visible").forGetter(EffectData::visible)).apply((Applicative)instance, EffectData::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EffectData() {
/* 74 */     this(NumberRange.IntRange.ANY, NumberRange.IntRange.ANY, Optional.empty(), Optional.empty());
/*    */   }
/*    */   
/*    */   public boolean test(@Nullable StatusEffectInstance statusEffectInstance) {
/* 78 */     if (statusEffectInstance == null)
/* 79 */       return false; 
/* 80 */     if (!this.amplifier.test(statusEffectInstance.getAmplifier()))
/* 81 */       return false; 
/* 82 */     if (!this.duration.test(statusEffectInstance.getDuration())) {
/* 83 */       return false;
/*    */     }
/* 85 */     if (this.ambient.isPresent() && ((Boolean)this.ambient.get()).booleanValue() != statusEffectInstance.isAmbient())
/* 86 */       return false; 
/* 87 */     return !(this.visible.isPresent() && ((Boolean)this.visible.get()).booleanValue() != statusEffectInstance.shouldShowParticles());
/*    */   }
/*    */   
/*    */   public EffectData(NumberRange.IntRange amplifier, NumberRange.IntRange duration, Optional<Boolean> optional, Optional<Boolean> optional2) {
/*    */     this.amplifier = amplifier;
/*    */     this.duration = duration;
/*    */     this.ambient = optional;
/*    */     this.visible = optional2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange amplifier() {
/*    */     return this.amplifier;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange duration() {
/*    */     return this.duration;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> ambient() {
/*    */     return this.ambient;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> visible() {
/*    */     return this.visible;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityEffectPredicate$EffectData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */