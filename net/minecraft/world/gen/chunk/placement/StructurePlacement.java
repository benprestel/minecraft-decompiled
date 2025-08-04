/*     */ package net.minecraft.world.gen.chunk.placement;
/*     */ 
/*     */ import com.mojang.datafixers.Products;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.CheckedRandom;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ 
/*     */ public abstract class StructurePlacement
/*     */ {
/*     */   public static final Codec<StructurePlacement> TYPE_CODEC = Registries.STRUCTURE_PLACEMENT.getCodec().dispatch(StructurePlacement::getType, StructurePlacementType::codec);
/*     */   private static final int ARBITRARY_SALT = 10387320;
/*     */   private final Vec3i locateOffset;
/*     */   private final FrequencyReductionMethod frequencyReductionMethod;
/*     */   private final float frequency;
/*     */   private final int salt;
/*     */   private final Optional<ExclusionZone> exclusionZone;
/*     */   
/*     */   protected static <S extends StructurePlacement> Products.P5<RecordCodecBuilder.Mu<S>, Vec3i, FrequencyReductionMethod, Float, Integer, Optional<ExclusionZone>> buildCodec(RecordCodecBuilder.Instance<S> instance) {
/*  36 */     return instance.group(
/*  37 */         (App)Vec3i.createOffsetCodec(16).optionalFieldOf("locate_offset", Vec3i.ZERO).forGetter(StructurePlacement::getLocateOffset), (App)FrequencyReductionMethod.CODEC
/*     */         
/*  39 */         .optionalFieldOf("frequency_reduction_method", FrequencyReductionMethod.DEFAULT).forGetter(StructurePlacement::getFrequencyReductionMethod), 
/*     */         
/*  41 */         (App)Codec.floatRange(0.0F, 1.0F).optionalFieldOf("frequency", Float.valueOf(1.0F)).forGetter(StructurePlacement::getFrequency), (App)Codecs.NON_NEGATIVE_INT
/*  42 */         .fieldOf("salt").forGetter(StructurePlacement::getSalt), (App)ExclusionZone.CODEC
/*  43 */         .optionalFieldOf("exclusion_zone").forGetter(StructurePlacement::getExclusionZone));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected StructurePlacement(Vec3i locateOffset, FrequencyReductionMethod frequencyReductionMethod, float frequency, int salt, Optional<ExclusionZone> exclusionZone) {
/*  54 */     this.locateOffset = locateOffset;
/*  55 */     this.frequencyReductionMethod = frequencyReductionMethod;
/*  56 */     this.frequency = frequency;
/*  57 */     this.salt = salt;
/*  58 */     this.exclusionZone = exclusionZone;
/*     */   }
/*     */   
/*     */   protected Vec3i getLocateOffset() {
/*  62 */     return this.locateOffset;
/*     */   }
/*     */   
/*     */   protected FrequencyReductionMethod getFrequencyReductionMethod() {
/*  66 */     return this.frequencyReductionMethod;
/*     */   }
/*     */   
/*     */   protected float getFrequency() {
/*  70 */     return this.frequency;
/*     */   }
/*     */   
/*     */   protected int getSalt() {
/*  74 */     return this.salt;
/*     */   }
/*     */   
/*     */   protected Optional<ExclusionZone> getExclusionZone() {
/*  78 */     return this.exclusionZone;
/*     */   }
/*     */   
/*     */   public boolean shouldGenerate(StructurePlacementCalculator calculator, int chunkX, int chunkZ) {
/*  82 */     return (isStartChunk(calculator, chunkX, chunkZ) && 
/*  83 */       applyFrequencyReduction(chunkX, chunkZ, calculator.getStructureSeed()) && 
/*  84 */       applyExclusionZone(calculator, chunkX, chunkZ));
/*     */   }
/*     */   
/*     */   public boolean applyFrequencyReduction(int chunkX, int chunkZ, long seed) {
/*  88 */     return !(this.frequency < 1.0F && !this.frequencyReductionMethod.shouldGenerate(seed, this.salt, chunkX, chunkZ, this.frequency));
/*     */   }
/*     */   
/*     */   public boolean applyExclusionZone(StructurePlacementCalculator calculator, int centerChunkX, int centerChunkZ) {
/*  92 */     return !(this.exclusionZone.isPresent() && ((ExclusionZone)this.exclusionZone.get()).shouldExclude(calculator, centerChunkX, centerChunkZ));
/*     */   }
/*     */   
/*     */   protected abstract boolean isStartChunk(StructurePlacementCalculator paramStructurePlacementCalculator, int paramInt1, int paramInt2);
/*     */   
/*     */   public BlockPos getLocatePos(ChunkPos chunkPos) {
/*  98 */     return (new BlockPos(chunkPos.getStartX(), 0, chunkPos.getStartZ())).add(getLocateOffset());
/*     */   }
/*     */   
/*     */   public abstract StructurePlacementType<?> getType();
/*     */   
/*     */   private static boolean defaultShouldGenerate(long seed, int salt, int chunkX, int chunkZ, float frequency) {
/* 104 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(0L));
/* 105 */     chunkRandom.setRegionSeed(seed, salt, chunkX, chunkZ);
/* 106 */     return (chunkRandom.nextFloat() < frequency);
/*     */   }
/*     */   
/*     */   private static boolean legacyType3ShouldGenerate(long seed, int salt, int chunkX, int chunkZ, float frequency) {
/* 110 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(0L));
/* 111 */     chunkRandom.setCarverSeed(seed, chunkX, chunkZ);
/* 112 */     return (chunkRandom.nextDouble() < frequency);
/*     */   }
/*     */   
/*     */   private static boolean legacyType2ShouldGenerate(long seed, int salt, int chunkX, int chunkZ, float frequency) {
/* 116 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(0L));
/* 117 */     chunkRandom.setRegionSeed(seed, chunkX, chunkZ, 10387320);
/* 118 */     return (chunkRandom.nextFloat() < frequency);
/*     */   }
/*     */   
/*     */   private static boolean legacyType1ShouldGenerate(long seed, int salt, int chunkX, int chunkZ, float frequency) {
/* 122 */     int i = chunkX >> 4;
/* 123 */     int j = chunkZ >> 4;
/* 124 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(0L));
/* 125 */     chunkRandom.setSeed((i ^ j << 4) ^ seed);
/* 126 */     chunkRandom.nextInt();
/* 127 */     return (chunkRandom.nextInt((int)(1.0F / frequency)) == 0);
/*     */   } @FunctionalInterface
/*     */   public static interface GenerationPredicate {
/*     */     boolean shouldGenerate(long param1Long, int param1Int1, int param1Int2, int param1Int3, float param1Float); }
/*     */   @Deprecated
/*     */   public static final class ExclusionZone extends Record { private final RegistryEntry<StructureSet> otherSet; private final int chunkCount; public static final Codec<ExclusionZone> CODEC;
/* 133 */     static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryElementCodec.of(RegistryKeys.STRUCTURE_SET, StructureSet.CODEC, false).fieldOf("other_set").forGetter(ExclusionZone::otherSet), (App)Codec.intRange(1, 16).fieldOf("chunk_count").forGetter(ExclusionZone::chunkCount)).apply((Applicative)instance, ExclusionZone::new)); }
/*     */      public int chunkCount() {
/*     */       return this.chunkCount;
/*     */     }
/*     */     public RegistryEntry<StructureSet> otherSet() {
/*     */       return this.otherSet;
/*     */     }
/*     */     boolean shouldExclude(StructurePlacementCalculator calculator, int centerChunkX, int centerChunkZ) {
/* 141 */       return calculator.canGenerate(this.otherSet, centerChunkX, centerChunkZ, this.chunkCount);
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/chunk/placement/StructurePlacement$ExclusionZone;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/chunk/placement/StructurePlacement$ExclusionZone;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/chunk/placement/StructurePlacement$ExclusionZone;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/chunk/placement/StructurePlacement$ExclusionZone;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/chunk/placement/StructurePlacement$ExclusionZone;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/chunk/placement/StructurePlacement$ExclusionZone;
/*     */     }
/*     */     public ExclusionZone(RegistryEntry<StructureSet> registryEntry, int i) {
/*     */       this.otherSet = registryEntry;
/*     */       this.chunkCount = i;
/*     */     } }
/*     */   public enum FrequencyReductionMethod implements StringIdentifiable { DEFAULT("default", StructurePlacement::defaultShouldGenerate),
/*     */     LEGACY_TYPE_1("legacy_type_1", StructurePlacement::legacyType1ShouldGenerate),
/*     */     LEGACY_TYPE_2("legacy_type_2", StructurePlacement::legacyType2ShouldGenerate),
/*     */     LEGACY_TYPE_3("legacy_type_3", StructurePlacement::legacyType3ShouldGenerate); public static final Codec<FrequencyReductionMethod> CODEC = (Codec<FrequencyReductionMethod>)StringIdentifiable.createCodec(FrequencyReductionMethod::values);
/*     */     FrequencyReductionMethod(String name, StructurePlacement.GenerationPredicate generationPredicate) {
/* 158 */       this.name = name;
/* 159 */       this.generationPredicate = generationPredicate;
/*     */     }
/*     */     private final String name; private final StructurePlacement.GenerationPredicate generationPredicate;
/*     */     public boolean shouldGenerate(long seed, int salt, int chunkX, int chunkZ, float chance) {
/* 163 */       return this.generationPredicate.shouldGenerate(seed, salt, chunkX, chunkZ, chance);
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 168 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\placement\StructurePlacement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */