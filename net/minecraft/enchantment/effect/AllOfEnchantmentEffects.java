/*    */ package net.minecraft.enchantment.effect;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public interface AllOfEnchantmentEffects {
/*    */   static <T, A extends T> MapCodec<A> buildCodec(Codec<T> baseCodec, Function<List<T>, A> fromList, Function<A, List<T>> toList) {
/* 16 */     return RecordCodecBuilder.mapCodec(instance -> instance.group((App)codec.listOf().fieldOf("effects").forGetter(function)).apply((Applicative)instance, function2));
/*    */   }
/*    */   
/*    */   static EntityEffects allOf(EnchantmentEntityEffect... entityEffects) {
/* 20 */     return new EntityEffects(List.of(entityEffects));
/*    */   }
/*    */   
/*    */   static LocationBasedEffects allOf(EnchantmentLocationBasedEffect... locationBasedEffects) {
/* 24 */     return new LocationBasedEffects(List.of(locationBasedEffects));
/*    */   }
/*    */   
/*    */   static ValueEffects allOf(EnchantmentValueEffect... valueEffects) {
/* 28 */     return new ValueEffects(List.of(valueEffects));
/*    */   }
/*    */   public static final class EntityEffects extends Record implements EnchantmentEntityEffect { private final List<EnchantmentEntityEffect> effects;
/*    */     public static final MapCodec<EntityEffects> CODEC = AllOfEnchantmentEffects.buildCodec(EnchantmentEntityEffect.CODEC, EntityEffects::new, EntityEffects::effects);
/*    */     
/*    */     public EntityEffects(List<EnchantmentEntityEffect> list) {
/*    */       this.effects = list;
/*    */     }
/*    */     
/*    */     public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 38 */       for (EnchantmentEntityEffect enchantmentEntityEffect : this.effects) {
/* 39 */         enchantmentEntityEffect.apply(world, level, context, user, pos);
/*    */       }
/*    */     }
/*    */     
/*    */     public MapCodec<EntityEffects> getCodec()
/*    */     {
/* 45 */       return CODEC;
/*    */     } public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$EntityEffects;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$EntityEffects;
/*    */     } public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$EntityEffects;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$EntityEffects;
/*    */     } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$EntityEffects;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$EntityEffects;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     } public List<EnchantmentEntityEffect> effects() {
/*    */       return this.effects;
/*    */     } } public static final class LocationBasedEffects extends Record implements EnchantmentLocationBasedEffect { private final List<EnchantmentLocationBasedEffect> effects;
/*    */     public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos, boolean newlyApplied) {
/* 56 */       for (EnchantmentLocationBasedEffect enchantmentLocationBasedEffect : this.effects)
/* 57 */         enchantmentLocationBasedEffect.apply(world, level, context, user, pos, newlyApplied); 
/*    */     } public static final MapCodec<LocationBasedEffects> CODEC = AllOfEnchantmentEffects.buildCodec(EnchantmentLocationBasedEffect.CODEC, LocationBasedEffects::new, LocationBasedEffects::effects);
/*    */     public LocationBasedEffects(List<EnchantmentLocationBasedEffect> list) {
/*    */       this.effects = list;
/*    */     }
/*    */     public void remove(EnchantmentEffectContext context, Entity user, Vec3d pos, int level) {
/* 63 */       for (EnchantmentLocationBasedEffect enchantmentLocationBasedEffect : this.effects) {
/* 64 */         enchantmentLocationBasedEffect.remove(context, user, pos, level);
/*    */       }
/*    */     }
/*    */     
/*    */     public MapCodec<LocationBasedEffects> getCodec()
/*    */     {
/* 70 */       return CODEC;
/*    */     } public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$LocationBasedEffects;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$LocationBasedEffects;
/*    */     } public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$LocationBasedEffects;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$LocationBasedEffects;
/*    */     } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$LocationBasedEffects;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$LocationBasedEffects;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     } public List<EnchantmentLocationBasedEffect> effects() {
/*    */       return this.effects;
/*    */     } } public static final class ValueEffects extends Record implements EnchantmentValueEffect { private final List<EnchantmentValueEffect> effects;
/*    */     public float apply(int level, Random random, float inputValue) {
/* 81 */       for (EnchantmentValueEffect enchantmentValueEffect : this.effects) {
/* 82 */         inputValue = enchantmentValueEffect.apply(level, random, inputValue);
/*    */       }
/*    */       
/* 85 */       return inputValue;
/*    */     } public static final MapCodec<ValueEffects> CODEC = AllOfEnchantmentEffects.buildCodec(EnchantmentValueEffect.CODEC, ValueEffects::new, ValueEffects::effects); public ValueEffects(List<EnchantmentValueEffect> list) {
/*    */       this.effects = list;
/*    */     }
/*    */     public MapCodec<ValueEffects> getCodec() {
/* 90 */       return CODEC;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$ValueEffects;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$ValueEffects;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$ValueEffects;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$ValueEffects;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$ValueEffects;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/enchantment/effect/AllOfEnchantmentEffects$ValueEffects;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public List<EnchantmentValueEffect> effects() {
/*    */       return this.effects;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\AllOfEnchantmentEffects.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */