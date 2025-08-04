/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public final class SimpleBlockFeatureConfig extends Record implements FeatureConfig {
/*    */   static {
/*  9 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("to_place").forGetter(()), (App)Codec.BOOL.optionalFieldOf("schedule_tick", Boolean.valueOf(false)).forGetter(())).apply((Applicative)instance, SimpleBlockFeatureConfig::new));
/*    */   }
/*    */   
/*    */   private final BlockStateProvider toPlace;
/*    */   private final boolean scheduleTick;
/*    */   public static final Codec<SimpleBlockFeatureConfig> CODEC;
/*    */   
/*    */   public SimpleBlockFeatureConfig(BlockStateProvider toPlace) {
/* 17 */     this(toPlace, false);
/*    */   }
/*    */   
/*    */   public SimpleBlockFeatureConfig(BlockStateProvider blockStateProvider, boolean bl) {
/*    */     this.toPlace = blockStateProvider;
/*    */     this.scheduleTick = bl;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/SimpleBlockFeatureConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/SimpleBlockFeatureConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/SimpleBlockFeatureConfig;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/SimpleBlockFeatureConfig;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/SimpleBlockFeatureConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/SimpleBlockFeatureConfig;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockStateProvider toPlace() {
/*    */     return this.toPlace;
/*    */   }
/*    */   
/*    */   public boolean scheduleTick() {
/*    */     return this.scheduleTick;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SimpleBlockFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */