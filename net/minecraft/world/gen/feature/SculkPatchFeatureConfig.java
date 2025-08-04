/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public final class SculkPatchFeatureConfig extends Record implements FeatureConfig {
/*    */   private final int chargeCount;
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(1, 32).fieldOf("charge_count").forGetter(SculkPatchFeatureConfig::chargeCount), (App)Codec.intRange(1, 500).fieldOf("amount_per_charge").forGetter(SculkPatchFeatureConfig::amountPerCharge), (App)Codec.intRange(1, 64).fieldOf("spread_attempts").forGetter(SculkPatchFeatureConfig::spreadAttempts), (App)Codec.intRange(0, 8).fieldOf("growth_rounds").forGetter(SculkPatchFeatureConfig::growthRounds), (App)Codec.intRange(0, 8).fieldOf("spread_rounds").forGetter(SculkPatchFeatureConfig::spreadRounds), (App)IntProvider.VALUE_CODEC.fieldOf("extra_rare_growths").forGetter(SculkPatchFeatureConfig::extraRareGrowths), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("catalyst_chance").forGetter(SculkPatchFeatureConfig::catalystChance)).apply((Applicative)instance, SculkPatchFeatureConfig::new));
/*    */   }
/*    */   
/*    */   private final int amountPerCharge;
/*    */   
/*    */   private final int spreadAttempts;
/*    */   private final int growthRounds;
/*    */   private final int spreadRounds;
/*    */   private final IntProvider extraRareGrowths;
/*    */   private final float catalystChance;
/*    */   public static final Codec<SculkPatchFeatureConfig> CODEC;
/*    */   
/*    */   public SculkPatchFeatureConfig(int i, int j, int k, int l, int m, IntProvider intProvider, float f) {
/*    */     this.chargeCount = i;
/*    */     this.amountPerCharge = j;
/*    */     this.spreadAttempts = k;
/*    */     this.growthRounds = l;
/*    */     this.spreadRounds = m;
/*    */     this.extraRareGrowths = intProvider;
/*    */     this.catalystChance = f;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/SculkPatchFeatureConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/SculkPatchFeatureConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/SculkPatchFeatureConfig;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/SculkPatchFeatureConfig;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/SculkPatchFeatureConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/SculkPatchFeatureConfig;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int chargeCount() {
/*    */     return this.chargeCount;
/*    */   }
/*    */   
/*    */   public int amountPerCharge() {
/*    */     return this.amountPerCharge;
/*    */   }
/*    */   
/*    */   public int spreadAttempts() {
/*    */     return this.spreadAttempts;
/*    */   }
/*    */   
/*    */   public int growthRounds() {
/*    */     return this.growthRounds;
/*    */   }
/*    */   
/*    */   public int spreadRounds() {
/*    */     return this.spreadRounds;
/*    */   }
/*    */   
/*    */   public IntProvider extraRareGrowths() {
/*    */     return this.extraRareGrowths;
/*    */   }
/*    */   
/*    */   public float catalystChance() {
/*    */     return this.catalystChance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SculkPatchFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */