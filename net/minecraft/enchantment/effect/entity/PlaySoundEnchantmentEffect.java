/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public final class PlaySoundEnchantmentEffect extends Record implements EnchantmentEntityEffect {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.fieldOf("sound").forGetter(PlaySoundEnchantmentEffect::soundEvent), (App)FloatProvider.createValidatedCodec(1.0E-5F, 10.0F).fieldOf("volume").forGetter(PlaySoundEnchantmentEffect::volume), (App)FloatProvider.createValidatedCodec(1.0E-5F, 2.0F).fieldOf("pitch").forGetter(PlaySoundEnchantmentEffect::pitch)).apply((Applicative)instance, PlaySoundEnchantmentEffect::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final RegistryEntry<SoundEvent> soundEvent;
/*    */   private final FloatProvider volume;
/*    */   private final FloatProvider pitch;
/*    */   public static final MapCodec<PlaySoundEnchantmentEffect> CODEC;
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 27 */     Random random = user.getRandom();
/* 28 */     if (!user.isSilent()) {
/* 29 */       world.playSound(null, pos.getX(), pos.getY(), pos.getZ(), this.soundEvent, user.getSoundCategory(), this.volume.get(random), this.pitch.get(random));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<PlaySoundEnchantmentEffect> getCodec() {
/* 35 */     return CODEC;
/*    */   }
/*    */   
/*    */   public PlaySoundEnchantmentEffect(RegistryEntry<SoundEvent> registryEntry, FloatProvider floatProvider, FloatProvider floatProvider2) {
/*    */     this.soundEvent = registryEntry;
/*    */     this.volume = floatProvider;
/*    */     this.pitch = floatProvider2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/PlaySoundEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/PlaySoundEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/PlaySoundEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/PlaySoundEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/PlaySoundEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/PlaySoundEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> soundEvent() {
/*    */     return this.soundEvent;
/*    */   }
/*    */   
/*    */   public FloatProvider volume() {
/*    */     return this.volume;
/*    */   }
/*    */   
/*    */   public FloatProvider pitch() {
/*    */     return this.pitch;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\PlaySoundEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */