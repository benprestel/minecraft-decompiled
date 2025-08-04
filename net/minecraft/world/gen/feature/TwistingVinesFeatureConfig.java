/*   */ package net.minecraft.world.gen.feature;
/*   */ import com.mojang.datafixers.kinds.App;
/*   */ import com.mojang.datafixers.util.Function3;
/*   */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*   */ import net.minecraft.util.dynamic.Codecs;
/*   */ 
/*   */ public final class TwistingVinesFeatureConfig extends Record implements FeatureConfig {
/*   */   static {
/* 9 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.POSITIVE_INT.fieldOf("spread_width").forGetter(TwistingVinesFeatureConfig::spreadWidth), (App)Codecs.POSITIVE_INT.fieldOf("spread_height").forGetter(TwistingVinesFeatureConfig::spreadHeight), (App)Codecs.POSITIVE_INT.fieldOf("max_height").forGetter(TwistingVinesFeatureConfig::maxHeight)).apply((Applicative)instance, TwistingVinesFeatureConfig::new));
/*   */   }
/*   */   
/*   */   private final int spreadWidth;
/*   */   
/*   */   private final int spreadHeight;
/*   */   private final int maxHeight;
/*   */   public static final Codec<TwistingVinesFeatureConfig> CODEC;
/*   */   
/*   */   public TwistingVinesFeatureConfig(int i, int j, int k) {
/*   */     this.spreadWidth = i;
/*   */     this.spreadHeight = j;
/*   */     this.maxHeight = k;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/TwistingVinesFeatureConfig;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/TwistingVinesFeatureConfig;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/TwistingVinesFeatureConfig;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/TwistingVinesFeatureConfig;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/TwistingVinesFeatureConfig;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/TwistingVinesFeatureConfig;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public int spreadWidth() {
/*   */     return this.spreadWidth;
/*   */   }
/*   */   
/*   */   public int spreadHeight() {
/*   */     return this.spreadHeight;
/*   */   }
/*   */   
/*   */   public int maxHeight() {
/*   */     return this.maxHeight;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\TwistingVinesFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */