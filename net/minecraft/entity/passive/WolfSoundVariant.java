/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryFixedCodec;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WolfSoundVariant
/*    */   extends Record
/*    */ {
/*    */   private final RegistryEntry<SoundEvent> ambientSound;
/*    */   private final RegistryEntry<SoundEvent> deathSound;
/*    */   private final RegistryEntry<SoundEvent> growlSound;
/*    */   private final RegistryEntry<SoundEvent> hurtSound;
/*    */   private final RegistryEntry<SoundEvent> pantSound;
/*    */   
/*    */   private static Codec<WolfSoundVariant> createCodec() {
/* 28 */     return RecordCodecBuilder.create(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.fieldOf("ambient_sound").forGetter(WolfSoundVariant::ambientSound), (App)SoundEvent.ENTRY_CODEC.fieldOf("death_sound").forGetter(WolfSoundVariant::deathSound), (App)SoundEvent.ENTRY_CODEC.fieldOf("growl_sound").forGetter(WolfSoundVariant::growlSound), (App)SoundEvent.ENTRY_CODEC.fieldOf("hurt_sound").forGetter(WolfSoundVariant::hurtSound), (App)SoundEvent.ENTRY_CODEC.fieldOf("pant_sound").forGetter(WolfSoundVariant::pantSound), (App)SoundEvent.ENTRY_CODEC.fieldOf("whine_sound").forGetter(WolfSoundVariant::whineSound)).apply((Applicative)instance, WolfSoundVariant::new));
/*    */   }
/*    */   
/*    */   private final RegistryEntry<SoundEvent> whineSound;
/*    */   public static final Codec<WolfSoundVariant> CODEC = createCodec();
/*    */   public static final Codec<WolfSoundVariant> NETWORK_CODEC = createCodec();
/*    */   public static final Codec<RegistryEntry<WolfSoundVariant>> ENTRY_CODEC = (Codec<RegistryEntry<WolfSoundVariant>>)RegistryFixedCodec.of(RegistryKeys.WOLF_SOUND_VARIANT);
/*    */   public static final PacketCodec<RegistryByteBuf, RegistryEntry<WolfSoundVariant>> PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.WOLF_SOUND_VARIANT);
/*    */   
/*    */   public WolfSoundVariant(RegistryEntry<SoundEvent> registryEntry, RegistryEntry<SoundEvent> registryEntry2, RegistryEntry<SoundEvent> registryEntry3, RegistryEntry<SoundEvent> registryEntry4, RegistryEntry<SoundEvent> registryEntry5, RegistryEntry<SoundEvent> registryEntry6) {
/*    */     this.ambientSound = registryEntry;
/*    */     this.deathSound = registryEntry2;
/*    */     this.growlSound = registryEntry3;
/*    */     this.hurtSound = registryEntry4;
/*    */     this.pantSound = registryEntry5;
/*    */     this.whineSound = registryEntry6;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/passive/WolfSoundVariant;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/WolfSoundVariant;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/passive/WolfSoundVariant;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/WolfSoundVariant;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/passive/WolfSoundVariant;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/passive/WolfSoundVariant;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> ambientSound() {
/*    */     return this.ambientSound;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> deathSound() {
/*    */     return this.deathSound;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> growlSound() {
/*    */     return this.growlSound;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> hurtSound() {
/*    */     return this.hurtSound;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> pantSound() {
/*    */     return this.pantSound;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> whineSound() {
/*    */     return this.whineSound;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WolfSoundVariant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */