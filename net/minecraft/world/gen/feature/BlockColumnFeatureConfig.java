/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public final class BlockColumnFeatureConfig extends Record implements FeatureConfig {
/*    */   private final List<Layer> layers;
/*    */   private final Direction direction;
/*    */   private final BlockPredicate allowedPlacement;
/*    */   private final boolean prioritizeTip;
/*    */   public static final Codec<BlockColumnFeatureConfig> CODEC;
/*    */   
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Layer.CODEC.listOf().fieldOf("layers").forGetter(BlockColumnFeatureConfig::layers), (App)Direction.CODEC.fieldOf("direction").forGetter(BlockColumnFeatureConfig::direction), (App)BlockPredicate.BASE_CODEC.fieldOf("allowed_placement").forGetter(BlockColumnFeatureConfig::allowedPlacement), (App)Codec.BOOL.fieldOf("prioritize_tip").forGetter(BlockColumnFeatureConfig::prioritizeTip)).apply((Applicative)instance, BlockColumnFeatureConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Layer createLayer(IntProvider height, BlockStateProvider state) {
/* 24 */     return new Layer(height, state);
/*    */   }
/*    */   public static final class Layer extends Record {
/*    */     private final IntProvider height; private final BlockStateProvider state; public static final Codec<Layer> CODEC;
/*    */     public Layer(IntProvider intProvider, BlockStateProvider blockStateProvider) {
/*    */       this.height = intProvider;
/*    */       this.state = blockStateProvider;
/*    */     }
/*    */     
/* 33 */     static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)IntProvider.NON_NEGATIVE_CODEC.fieldOf("height").forGetter(Layer::height), (App)BlockStateProvider.TYPE_CODEC.fieldOf("provider").forGetter(Layer::state)).apply((Applicative)instance, Layer::new)); }
/*    */     public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig$Layer;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig$Layer; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig$Layer;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig$Layer; }
/*    */     public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig$Layer;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig$Layer;
/*    */       //   0	8	1	object	Ljava/lang/Object; } public IntProvider height() { return this.height; } public BlockStateProvider state() { return this.state; }
/* 37 */   } public static BlockColumnFeatureConfig create(IntProvider height, BlockStateProvider state) { return new BlockColumnFeatureConfig(List.of(createLayer(height, state)), Direction.UP, BlockPredicate.IS_AIR, false); }
/*    */ 
/*    */   
/*    */   public BlockColumnFeatureConfig(List<Layer> list, Direction direction, BlockPredicate blockPredicate, boolean bl) {
/*    */     this.layers = list;
/*    */     this.direction = direction;
/*    */     this.allowedPlacement = blockPredicate;
/*    */     this.prioritizeTip = bl;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/BlockColumnFeatureConfig;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<Layer> layers() {
/*    */     return this.layers;
/*    */   }
/*    */   
/*    */   public Direction direction() {
/*    */     return this.direction;
/*    */   }
/*    */   
/*    */   public BlockPredicate allowedPlacement() {
/*    */     return this.allowedPlacement;
/*    */   }
/*    */   
/*    */   public boolean prioritizeTip() {
/*    */     return this.prioritizeTip;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BlockColumnFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */