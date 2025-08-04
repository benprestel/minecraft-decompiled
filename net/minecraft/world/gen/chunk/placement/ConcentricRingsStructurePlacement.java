/*    */ package net.minecraft.world.gen.chunk.placement;
/*    */ 
/*    */ import com.mojang.datafixers.Products;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function9;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public class ConcentricRingsStructurePlacement
/*    */   extends StructurePlacement {
/*    */   static {
/* 22 */     CODEC = RecordCodecBuilder.mapCodec(instance -> buildConcentricRingsCodec(instance).apply((Applicative)instance, ConcentricRingsStructurePlacement::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<ConcentricRingsStructurePlacement> CODEC;
/*    */   private final int distance;
/*    */   private final int spread;
/*    */   private final int count;
/*    */   private final RegistryEntryList<Biome> preferredBiomes;
/*    */   
/*    */   private static Products.P9<RecordCodecBuilder.Mu<ConcentricRingsStructurePlacement>, Vec3i, StructurePlacement.FrequencyReductionMethod, Float, Integer, Optional<StructurePlacement.ExclusionZone>, Integer, Integer, Integer, RegistryEntryList<Biome>> buildConcentricRingsCodec(RecordCodecBuilder.Instance<ConcentricRingsStructurePlacement> instance) {
/* 33 */     Products.P5<RecordCodecBuilder.Mu<ConcentricRingsStructurePlacement>, Vec3i, StructurePlacement.FrequencyReductionMethod, Float, Integer, Optional<StructurePlacement.ExclusionZone>> p5 = buildCodec(instance);
/*    */     
/* 35 */     Products.P4<RecordCodecBuilder.Mu<ConcentricRingsStructurePlacement>, Integer, Integer, Integer, RegistryEntryList<Biome>> p4 = instance.group(
/* 36 */         (App)Codec.intRange(0, 1023).fieldOf("distance").forGetter(ConcentricRingsStructurePlacement::getDistance), 
/* 37 */         (App)Codec.intRange(0, 1023).fieldOf("spread").forGetter(ConcentricRingsStructurePlacement::getSpread), 
/* 38 */         (App)Codec.intRange(1, 4095).fieldOf("count").forGetter(ConcentricRingsStructurePlacement::getCount), 
/* 39 */         (App)RegistryCodecs.entryList(RegistryKeys.BIOME).fieldOf("preferred_biomes").forGetter(ConcentricRingsStructurePlacement::getPreferredBiomes));
/*    */     
/* 41 */     return new Products.P9(p5.t1(), p5.t2(), p5.t3(), p5.t4(), p5.t5(), p4.t1(), p4.t2(), p4.t3(), p4.t4());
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
/*    */   public ConcentricRingsStructurePlacement(Vec3i locateOffset, StructurePlacement.FrequencyReductionMethod generationPredicateType, float frequency, int salt, Optional<StructurePlacement.ExclusionZone> exclusionZone, int distance, int spread, int structureCount, RegistryEntryList<Biome> preferredBiomes) {
/* 55 */     super(locateOffset, generationPredicateType, frequency, salt, exclusionZone);
/* 56 */     this.distance = distance;
/* 57 */     this.spread = spread;
/* 58 */     this.count = structureCount;
/* 59 */     this.preferredBiomes = preferredBiomes;
/*    */   }
/*    */   
/*    */   public ConcentricRingsStructurePlacement(int distance, int spread, int structureCount, RegistryEntryList<Biome> preferredBiomes) {
/* 63 */     this(Vec3i.ZERO, StructurePlacement.FrequencyReductionMethod.DEFAULT, 1.0F, 0, Optional.empty(), distance, spread, structureCount, preferredBiomes);
/*    */   }
/*    */   
/*    */   public int getDistance() {
/* 67 */     return this.distance;
/*    */   }
/*    */   
/*    */   public int getSpread() {
/* 71 */     return this.spread;
/*    */   }
/*    */   
/*    */   public int getCount() {
/* 75 */     return this.count;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<Biome> getPreferredBiomes() {
/* 79 */     return this.preferredBiomes;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isStartChunk(StructurePlacementCalculator calculator, int chunkX, int chunkZ) {
/* 84 */     List<ChunkPos> list = calculator.getPlacementPositions(this);
/* 85 */     return (list == null) ? false : list.contains(new ChunkPos(chunkX, chunkZ));
/*    */   }
/*    */ 
/*    */   
/*    */   public StructurePlacementType<?> getType() {
/* 90 */     return StructurePlacementType.CONCENTRIC_RINGS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\placement\ConcentricRingsStructurePlacement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */