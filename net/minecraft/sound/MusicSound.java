/*   */ package net.minecraft.sound;
/*   */ import com.mojang.datafixers.kinds.App;
/*   */ import com.mojang.serialization.Codec;
/*   */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*   */ import net.minecraft.registry.entry.RegistryEntry;
/*   */ 
/*   */ public final class MusicSound extends Record {
/*   */   static {
/* 9 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.fieldOf("sound").forGetter(()), (App)Codec.INT.fieldOf("min_delay").forGetter(()), (App)Codec.INT.fieldOf("max_delay").forGetter(()), (App)Codec.BOOL.fieldOf("replace_current_music").forGetter(())).apply((Applicative)instance, MusicSound::new));
/*   */   }
/*   */   
/*   */   private final RegistryEntry<SoundEvent> sound;
/*   */   private final int minDelay;
/*   */   private final int maxDelay;
/*   */   private final boolean replaceCurrentMusic;
/*   */   public static final Codec<MusicSound> CODEC;
/*   */   
/*   */   public MusicSound(RegistryEntry<SoundEvent> sound, int minDelay, int maxDelay, boolean replaceCurrentMusic) {
/*   */     this.sound = sound;
/*   */     this.minDelay = minDelay;
/*   */     this.maxDelay = maxDelay;
/*   */     this.replaceCurrentMusic = replaceCurrentMusic;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/sound/MusicSound;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/sound/MusicSound;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/sound/MusicSound;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/sound/MusicSound;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/sound/MusicSound;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/sound/MusicSound;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public RegistryEntry<SoundEvent> sound() {
/*   */     return this.sound;
/*   */   }
/*   */   
/*   */   public int minDelay() {
/*   */     return this.minDelay;
/*   */   }
/*   */   
/*   */   public int maxDelay() {
/*   */     return this.maxDelay;
/*   */   }
/*   */   
/*   */   public boolean replaceCurrentMusic() {
/*   */     return this.replaceCurrentMusic;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\sound\MusicSound.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */