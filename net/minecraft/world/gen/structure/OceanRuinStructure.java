/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.structure.OceanRuinGenerator;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.structure.StructurePiecesHolder;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class OceanRuinStructure extends Structure {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)configCodecBuilder(instance), (App)BiomeTemperature.CODEC.fieldOf("biome_temp").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("large_probability").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("cluster_probability").forGetter(())).apply((Applicative)instance, OceanRuinStructure::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<OceanRuinStructure> CODEC;
/*    */   
/*    */   public final BiomeTemperature biomeTemperature;
/*    */   
/*    */   public final float largeProbability;
/*    */   
/*    */   public final float clusterProbability;
/*    */   
/*    */   public OceanRuinStructure(Structure.Config config, BiomeTemperature biomeTemperature, float largeProbability, float clusterProbability) {
/* 30 */     super(config);
/* 31 */     this.biomeTemperature = biomeTemperature;
/* 32 */     this.largeProbability = largeProbability;
/* 33 */     this.clusterProbability = clusterProbability;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 38 */     return getStructurePosition(context, Heightmap.Type.OCEAN_FLOOR_WG, collector -> addPieces(collector, context));
/*    */   }
/*    */   
/*    */   private void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/* 42 */     BlockPos blockPos = new BlockPos(context.chunkPos().getStartX(), 90, context.chunkPos().getStartZ());
/* 43 */     BlockRotation blockRotation = BlockRotation.random((Random)context.random());
/* 44 */     OceanRuinGenerator.addPieces(context.structureTemplateManager(), blockPos, blockRotation, (StructurePiecesHolder)collector, (Random)context.random(), this);
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 49 */     return StructureType.OCEAN_RUIN;
/*    */   }
/*    */   
/*    */   public enum BiomeTemperature
/*    */     implements StringIdentifiable {
/*    */     WARM("warm"),
/*    */     COLD("cold");
/*    */     public static final Codec<BiomeTemperature> CODEC = (Codec<BiomeTemperature>)StringIdentifiable.createCodec(BiomeTemperature::values);
/*    */     @Deprecated
/*    */     public static final Codec<BiomeTemperature> ENUM_NAME_CODEC = Codecs.enumByName(BiomeTemperature::valueOf);
/*    */     private final String name;
/*    */     
/*    */     BiomeTemperature(String name) {
/* 62 */       this.name = name;
/*    */     }
/*    */     
/*    */     public String getName() {
/* 66 */       return this.name;
/*    */     }
/*    */ 
/*    */     
/*    */     public String asString() {
/* 71 */       return this.name;
/*    */     }
/*    */     
/*    */     static {
/*    */     
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\OceanRuinStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */