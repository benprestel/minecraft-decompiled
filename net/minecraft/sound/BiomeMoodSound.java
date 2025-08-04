/*    */ package net.minecraft.sound;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class BiomeMoodSound {
/*  9 */   public static final BiomeMoodSound CAVE = new BiomeMoodSound((RegistryEntry<SoundEvent>)SoundEvents.AMBIENT_CAVE, 6000, 8, 2.0D); public static final Codec<BiomeMoodSound> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.fieldOf("sound").forGetter(()), (App)Codec.INT.fieldOf("tick_delay").forGetter(()), (App)Codec.INT.fieldOf("block_search_extent").forGetter(()), (App)Codec.DOUBLE.fieldOf("offset").forGetter(())).apply((Applicative)instance, BiomeMoodSound::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final RegistryEntry<SoundEvent> sound;
/*    */   
/*    */   private final int cultivationTicks;
/*    */   
/*    */   private final int spawnRange;
/*    */   
/*    */   private final double extraDistance;
/*    */ 
/*    */   
/*    */   public BiomeMoodSound(RegistryEntry<SoundEvent> sound, int cultivationTicks, int spawnRange, double extraDistance) {
/* 24 */     this.sound = sound;
/* 25 */     this.cultivationTicks = cultivationTicks;
/* 26 */     this.spawnRange = spawnRange;
/* 27 */     this.extraDistance = extraDistance;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> getSound() {
/* 31 */     return this.sound;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getCultivationTicks() {
/* 39 */     return this.cultivationTicks;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getSpawnRange() {
/* 47 */     return this.spawnRange;
/*    */   }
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
/*    */   public double getExtraDistance() {
/* 60 */     return this.extraDistance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\sound\BiomeMoodSound.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */