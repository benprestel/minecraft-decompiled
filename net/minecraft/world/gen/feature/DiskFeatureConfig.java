/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ import net.minecraft.world.gen.stateprovider.PredicatedStateProvider;
/*    */ 
/*    */ public final class DiskFeatureConfig extends Record implements FeatureConfig {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)PredicatedStateProvider.CODEC.fieldOf("state_provider").forGetter(DiskFeatureConfig::stateProvider), (App)BlockPredicate.BASE_CODEC.fieldOf("target").forGetter(DiskFeatureConfig::target), (App)IntProvider.createValidatingCodec(0, 8).fieldOf("radius").forGetter(DiskFeatureConfig::radius), (App)Codec.intRange(0, 4).fieldOf("half_height").forGetter(DiskFeatureConfig::halfHeight)).apply((Applicative)instance, DiskFeatureConfig::new));
/*    */   }
/*    */   
/*    */   private final PredicatedStateProvider stateProvider;
/*    */   
/*    */   private final BlockPredicate target;
/*    */   private final IntProvider radius;
/*    */   private final int halfHeight;
/*    */   public static final Codec<DiskFeatureConfig> CODEC;
/*    */   
/*    */   public DiskFeatureConfig(PredicatedStateProvider predicatedStateProvider, BlockPredicate blockPredicate, IntProvider intProvider, int i) {
/*    */     this.stateProvider = predicatedStateProvider;
/*    */     this.target = blockPredicate;
/*    */     this.radius = intProvider;
/*    */     this.halfHeight = i;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/DiskFeatureConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/DiskFeatureConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/DiskFeatureConfig;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/DiskFeatureConfig;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/DiskFeatureConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/DiskFeatureConfig;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public PredicatedStateProvider stateProvider() {
/*    */     return this.stateProvider;
/*    */   }
/*    */   
/*    */   public BlockPredicate target() {
/*    */     return this.target;
/*    */   }
/*    */   
/*    */   public IntProvider radius() {
/*    */     return this.radius;
/*    */   }
/*    */   
/*    */   public int halfHeight() {
/*    */     return this.halfHeight;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DiskFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */