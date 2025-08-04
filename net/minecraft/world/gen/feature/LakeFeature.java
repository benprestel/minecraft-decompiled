/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*     */ 
/*     */ @Deprecated
/*     */ public class LakeFeature extends Feature<LakeFeature.Config> {
/*     */   private static final BlockState CAVE_AIR = Blocks.CAVE_AIR.getDefaultState();
/*     */   
/*     */   public LakeFeature(Codec<Config> codec) {
/*  21 */     super(codec);
/*     */   }
/*     */   
/*     */   public boolean generate(FeatureContext<Config> context)
/*     */   {
/*  26 */     BlockPos blockPos = context.getOrigin();
/*  27 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  28 */     Random random = context.getRandom();
/*  29 */     Config config = (Config)context.getConfig();
/*  30 */     if (blockPos.getY() <= structureWorldAccess.getBottomY() + 4) {
/*  31 */       return false;
/*     */     }
/*  33 */     blockPos = blockPos.down(4);
/*  34 */     boolean[] bls = new boolean[2048];
/*  35 */     int i = random.nextInt(4) + 4;
/*     */     
/*  37 */     for (int j = 0; j < i; j++) {
/*  38 */       double d = random.nextDouble() * 6.0D + 3.0D;
/*  39 */       double e = random.nextDouble() * 4.0D + 2.0D;
/*  40 */       double f = random.nextDouble() * 6.0D + 3.0D;
/*  41 */       double g = random.nextDouble() * (16.0D - d - 2.0D) + 1.0D + d / 2.0D;
/*  42 */       double h = random.nextDouble() * (8.0D - e - 4.0D) + 2.0D + e / 2.0D;
/*  43 */       double k = random.nextDouble() * (16.0D - f - 2.0D) + 1.0D + f / 2.0D;
/*     */       
/*  45 */       for (int l = 1; l < 15; l++) {
/*  46 */         for (int m = 1; m < 15; m++) {
/*  47 */           for (int n = 1; n < 7; n++) {
/*  48 */             double o = (l - g) / d / 2.0D;
/*  49 */             double p = (n - h) / e / 2.0D;
/*  50 */             double q = (m - k) / f / 2.0D;
/*  51 */             double r = o * o + p * p + q * q;
/*  52 */             if (r < 1.0D) {
/*  53 */               bls[(l * 16 + m) * 8 + n] = true;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  60 */     BlockState blockState = config.fluid().get(random, blockPos);
/*     */     int s;
/*  62 */     for (s = 0; s < 16; s++) {
/*  63 */       for (int t = 0; t < 16; t++) {
/*  64 */         for (int u = 0; u < 8; u++) {
/*  65 */           boolean bl = (!bls[(s * 16 + t) * 8 + u] && ((s < 15 && bls[((s + 1) * 16 + t) * 8 + u]) || (s > 0 && bls[((s - 1) * 16 + t) * 8 + u]) || (t < 15 && bls[(s * 16 + t + 1) * 8 + u]) || (t > 0 && bls[(s * 16 + t - 1) * 8 + u]) || (u < 7 && bls[(s * 16 + t) * 8 + u + 1]) || (u > 0 && bls[(s * 16 + t) * 8 + u - 1])));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  74 */           if (bl) {
/*  75 */             BlockState blockState2 = structureWorldAccess.getBlockState(blockPos.add(s, u, t));
/*  76 */             if (u >= 4 && blockState2.isLiquid()) {
/*  77 */               return false;
/*     */             }
/*     */             
/*  80 */             if (u < 4 && !blockState2.isSolid() && structureWorldAccess.getBlockState(blockPos.add(s, u, t)) != blockState) {
/*  81 */               return false;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  88 */     for (s = 0; s < 16; s++) {
/*  89 */       for (int t = 0; t < 16; t++) {
/*  90 */         for (int u = 0; u < 8; u++) {
/*  91 */           if (bls[(s * 16 + t) * 8 + u]) {
/*  92 */             BlockPos blockPos2 = blockPos.add(s, u, t);
/*  93 */             if (canReplace(structureWorldAccess.getBlockState(blockPos2))) {
/*  94 */               boolean bl2 = (u >= 4);
/*  95 */               structureWorldAccess.setBlockState(blockPos2, bl2 ? CAVE_AIR : blockState, 2);
/*  96 */               if (bl2) {
/*  97 */                 structureWorldAccess.scheduleBlockTick(blockPos2, CAVE_AIR.getBlock(), 0);
/*  98 */                 markBlocksAboveForPostProcessing(structureWorldAccess, blockPos2);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 106 */     BlockState blockState3 = config.barrier().get(random, blockPos);
/* 107 */     if (!blockState3.isAir()) {
/* 108 */       for (int t = 0; t < 16; t++) {
/* 109 */         for (int u = 0; u < 16; u++) {
/* 110 */           for (int v = 0; v < 8; v++) {
/* 111 */             boolean bl2 = (!bls[(t * 16 + u) * 8 + v] && ((t < 15 && bls[((t + 1) * 16 + u) * 8 + v]) || (t > 0 && bls[((t - 1) * 16 + u) * 8 + v]) || (u < 15 && bls[(t * 16 + u + 1) * 8 + v]) || (u > 0 && bls[(t * 16 + u - 1) * 8 + v]) || (v < 7 && bls[(t * 16 + u) * 8 + v + 1]) || (v > 0 && bls[(t * 16 + u) * 8 + v - 1])));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 120 */             if (bl2 && (v < 4 || random.nextInt(2) != 0)) {
/* 121 */               BlockState blockState4 = structureWorldAccess.getBlockState(blockPos.add(t, v, u));
/* 122 */               if (blockState4.isSolid() && !blockState4.isIn(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE)) {
/* 123 */                 BlockPos blockPos3 = blockPos.add(t, v, u);
/* 124 */                 structureWorldAccess.setBlockState(blockPos3, blockState3, 2);
/* 125 */                 markBlocksAboveForPostProcessing(structureWorldAccess, blockPos3);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 133 */     if (blockState.getFluidState().isIn(FluidTags.WATER)) {
/* 134 */       for (int t = 0; t < 16; t++) {
/* 135 */         for (int u = 0; u < 16; u++) {
/* 136 */           int v = 4;
/* 137 */           BlockPos blockPos4 = blockPos.add(t, 4, u);
/* 138 */           if (((Biome)structureWorldAccess.getBiome(blockPos4).value()).canSetIce((WorldView)structureWorldAccess, blockPos4, false) && canReplace(structureWorldAccess.getBlockState(blockPos4)))
/*     */           {
/* 140 */             structureWorldAccess.setBlockState(blockPos4, Blocks.ICE.getDefaultState(), 2);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 146 */     return true;
/*     */   } public static final class Config extends Record implements FeatureConfig { private final BlockStateProvider fluid; private final BlockStateProvider barrier; public static final Codec<Config> CODEC; public Config(BlockStateProvider blockStateProvider, BlockStateProvider blockStateProvider2) {
/*     */       this.fluid = blockStateProvider;
/*     */       this.barrier = blockStateProvider2;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/LakeFeature$Config;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/LakeFeature$Config;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/LakeFeature$Config;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/LakeFeature$Config;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/LakeFeature$Config;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/feature/LakeFeature$Config;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/* 156 */     } static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("fluid").forGetter(Config::fluid), (App)BlockStateProvider.TYPE_CODEC.fieldOf("barrier").forGetter(Config::barrier)).apply((Applicative)instance, Config::new)); } public BlockStateProvider fluid() { return this.fluid; } public BlockStateProvider barrier() {
/*     */       return this.barrier;
/*     */     } }
/*     */    private boolean canReplace(BlockState state) {
/* 160 */     return !state.isIn(BlockTags.FEATURES_CANNOT_REPLACE);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\LakeFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */