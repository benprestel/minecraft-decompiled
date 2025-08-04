/*    */ package net.minecraft.world.chunk;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.BitSet;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.LongStream;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.HeightLimitView;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.biome.BiomeKeys;
/*    */ import net.minecraft.world.biome.source.BiomeSupplier;
/*    */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*    */ 
/*    */ public final class BelowZeroRetrogen {
/* 25 */   private static final BitSet EMPTY_MISSING_BEDROCK_BIT_SET = new BitSet(0); private static final Codec<BitSet> MISSING_BEDROCK_CODEC; static { MISSING_BEDROCK_CODEC = Codec.LONG_STREAM.xmap(serializedBedrockBitSet -> BitSet.valueOf(serializedBedrockBitSet.toArray()), bedrockBitSet -> LongStream.of(bedrockBitSet.toLongArray())); STATUS_CODEC = Registries.CHUNK_STATUS.getCodec().comapFlatMap(status -> (status == ChunkStatus.EMPTY) ? DataResult.error(()) : DataResult.success(status), Function.identity());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 32 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)STATUS_CODEC.fieldOf("target_status").forGetter(BelowZeroRetrogen::getTargetStatus), (App)MISSING_BEDROCK_CODEC.lenientOptionalFieldOf("missing_bedrock").forGetter(())).apply((Applicative)instance, BelowZeroRetrogen::new)); } private static final Codec<ChunkStatus> STATUS_CODEC; public static final Codec<BelowZeroRetrogen> CODEC; private static final Set<RegistryKey<Biome>> CAVE_BIOMES = Set.of(BiomeKeys.LUSH_CAVES, BiomeKeys.DRIPSTONE_CAVES, BiomeKeys.DEEP_DARK); public static final HeightLimitView BELOW_ZERO_VIEW = new HeightLimitView()
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       public int getHeight()
/*    */       {
/* 43 */         return 64;
/*    */       }
/*    */ 
/*    */       
/*    */       public int getBottomY() {
/* 48 */         return -64;
/*    */       }
/*    */     };
/*    */   private final ChunkStatus targetStatus;
/*    */   private final BitSet missingBedrock;
/*    */   
/*    */   private BelowZeroRetrogen(ChunkStatus targetStatus, Optional<BitSet> missingBedrock) {
/* 55 */     this.targetStatus = targetStatus;
/* 56 */     this.missingBedrock = missingBedrock.orElse(EMPTY_MISSING_BEDROCK_BIT_SET);
/*    */   }
/*    */   
/*    */   public static void replaceOldBedrock(ProtoChunk chunk) {
/* 60 */     int i = 4;
/* 61 */     BlockPos.iterate(0, 0, 0, 15, 4, 15).forEach(pos -> {
/*    */           if (protoChunk.getBlockState(pos).isOf(Blocks.BEDROCK)) {
/*    */             protoChunk.setBlockState(pos, Blocks.DEEPSLATE.getDefaultState());
/*    */           }
/*    */         });
/*    */   }
/*    */   
/*    */   public void fillColumnsWithAirIfMissingBedrock(ProtoChunk chunk) {
/* 69 */     HeightLimitView heightLimitView = chunk.getHeightLimitView();
/* 70 */     int i = heightLimitView.getBottomY();
/* 71 */     int j = heightLimitView.getTopYInclusive();
/*    */     
/* 73 */     for (int k = 0; k < 16; k++) {
/* 74 */       for (int l = 0; l < 16; l++) {
/* 75 */         if (isColumnMissingBedrock(k, l)) {
/* 76 */           BlockPos.iterate(k, i, l, k, j, l).forEach(pos -> protoChunk.setBlockState(pos, Blocks.AIR.getDefaultState()));
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public ChunkStatus getTargetStatus() {
/* 83 */     return this.targetStatus;
/*    */   }
/*    */   
/*    */   public boolean hasMissingBedrock() {
/* 87 */     return !this.missingBedrock.isEmpty();
/*    */   }
/*    */   
/*    */   public boolean isColumnMissingBedrock(int x, int z) {
/* 91 */     return this.missingBedrock.get((z & 0xF) * 16 + (x & 0xF));
/*    */   }
/*    */   
/*    */   public static BiomeSupplier getBiomeSupplier(BiomeSupplier biomeSupplier, Chunk chunk) {
/* 95 */     if (!chunk.hasBelowZeroRetrogen()) {
/* 96 */       return biomeSupplier;
/*    */     }
/* 98 */     Objects.requireNonNull(CAVE_BIOMES); Predicate<RegistryKey<Biome>> predicate = CAVE_BIOMES::contains;
/* 99 */     return (x, y, z, noise) -> {
/*    */         RegistryEntry<Biome> registryEntry = biomeSupplier.getBiome(x, y, z, noise);
/*    */         return registryEntry.matches(predicate) ? registryEntry : chunk.getBiomeForNoiseGen(x, 0, z);
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\BelowZeroRetrogen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */