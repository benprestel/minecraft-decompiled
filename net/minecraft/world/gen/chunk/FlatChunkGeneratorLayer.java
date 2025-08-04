/*    */ package net.minecraft.world.gen.chunk;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.world.dimension.DimensionType;
/*    */ 
/*    */ public class FlatChunkGeneratorLayer {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(0, DimensionType.MAX_HEIGHT).fieldOf("height").forGetter(FlatChunkGeneratorLayer::getThickness), (App)Registries.BLOCK.getCodec().fieldOf("block").orElse(Blocks.AIR).forGetter(())).apply((Applicative)instance, FlatChunkGeneratorLayer::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<FlatChunkGeneratorLayer> CODEC;
/*    */   
/*    */   private final Block block;
/*    */   private final int thickness;
/*    */   
/*    */   public FlatChunkGeneratorLayer(int thickness, Block block) {
/* 23 */     this.thickness = thickness;
/* 24 */     this.block = block;
/*    */   }
/*    */   
/*    */   public int getThickness() {
/* 28 */     return this.thickness;
/*    */   }
/*    */   
/*    */   public BlockState getBlockState() {
/* 32 */     return this.block.getDefaultState();
/*    */   }
/*    */   
/*    */   public FlatChunkGeneratorLayer withMaxThickness(int maxThickness) {
/* 36 */     return (this.thickness > maxThickness) ? new FlatChunkGeneratorLayer(maxThickness, this.block) : this;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 40 */     return ((this.thickness != 1) ? ("" + this.thickness + "*") : "") + ((this.thickness != 1) ? ("" + this.thickness + "*") : "");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\FlatChunkGeneratorLayer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */