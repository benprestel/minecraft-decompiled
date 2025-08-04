/*    */ package net.minecraft.sound;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class BiomeAdditionsSound {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.fieldOf("sound").forGetter(()), (App)Codec.DOUBLE.fieldOf("tick_chance").forGetter(())).apply((Applicative)instance, BiomeAdditionsSound::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<BiomeAdditionsSound> CODEC;
/*    */   private final RegistryEntry<SoundEvent> sound;
/*    */   private final double chance;
/*    */   
/*    */   public BiomeAdditionsSound(RegistryEntry<SoundEvent> sound, double chance) {
/* 21 */     this.sound = sound;
/* 22 */     this.chance = chance;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> getSound() {
/* 26 */     return this.sound;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public double getChance() {
/* 33 */     return this.chance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\sound\BiomeAdditionsSound.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */