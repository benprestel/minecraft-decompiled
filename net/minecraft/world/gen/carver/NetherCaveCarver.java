/*    */ package net.minecraft.world.gen.carver;
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.chunk.Chunk;
/*    */ import net.minecraft.world.gen.chunk.AquiferSampler;
/*    */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*    */ 
/*    */ public class NetherCaveCarver extends CaveCarver {
/*    */   public NetherCaveCarver(Codec<CaveCarverConfig> codec) {
/* 18 */     super(codec);
/* 19 */     this.carvableFluids = (Set<Fluid>)ImmutableSet.of(Fluids.LAVA, Fluids.WATER);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getMaxCaveCount() {
/* 24 */     return 10;
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getTunnelSystemWidth(Random random) {
/* 29 */     return (random.nextFloat() * 2.0F + random.nextFloat()) * 2.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected double getTunnelSystemHeightWidthRatio() {
/* 34 */     return 5.0D;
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
/*    */   
/*    */   protected boolean carveAtPoint(CarverContext carverContext, CaveCarverConfig caveCarverConfig, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> function, CarvingMask carvingMask, BlockPos.Mutable mutable, BlockPos.Mutable mutable2, AquiferSampler aquiferSampler, MutableBoolean mutableBoolean) {
/* 48 */     if (canAlwaysCarveBlock(caveCarverConfig, chunk.getBlockState((BlockPos)mutable))) {
/*    */       BlockState blockState;
/* 50 */       if (mutable.getY() <= carverContext.getMinY() + 31) {
/* 51 */         blockState = LAVA.getBlockState();
/*    */       } else {
/* 53 */         blockState = CAVE_AIR;
/*    */       } 
/*    */       
/* 56 */       chunk.setBlockState((BlockPos)mutable, blockState);
/* 57 */       return true;
/*    */     } 
/* 59 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\NetherCaveCarver.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */