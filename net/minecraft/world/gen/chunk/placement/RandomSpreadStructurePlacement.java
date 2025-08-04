/*    */ package net.minecraft.world.gen.chunk.placement;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function8;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.CheckedRandom;
/*    */ import net.minecraft.util.math.random.ChunkRandom;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class RandomSpreadStructurePlacement
/*    */   extends StructurePlacement {
/*    */   public static final MapCodec<RandomSpreadStructurePlacement> CODEC;
/*    */   private final int spacing;
/*    */   
/*    */   static {
/* 23 */     CODEC = RecordCodecBuilder.mapCodec(instance -> buildCodec(instance).and(instance.group((App)Codec.intRange(0, 4096).fieldOf("spacing").forGetter(RandomSpreadStructurePlacement::getSpacing), (App)Codec.intRange(0, 4096).fieldOf("separation").forGetter(RandomSpreadStructurePlacement::getSeparation), (App)SpreadType.CODEC.optionalFieldOf("spread_type", SpreadType.LINEAR).forGetter(RandomSpreadStructurePlacement::getSpreadType))).apply((Applicative)instance, RandomSpreadStructurePlacement::new)).validate(RandomSpreadStructurePlacement::validate);
/*    */   }
/*    */ 
/*    */   
/*    */   private final int separation;
/*    */   private final SpreadType spreadType;
/*    */   
/*    */   private static DataResult<RandomSpreadStructurePlacement> validate(RandomSpreadStructurePlacement structurePlacement) {
/* 31 */     if (structurePlacement.spacing <= structurePlacement.separation)
/* 32 */       return DataResult.error(() -> "Spacing has to be larger than separation"); 
/* 33 */     return DataResult.success(structurePlacement);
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
/*    */   public RandomSpreadStructurePlacement(Vec3i locateOffset, StructurePlacement.FrequencyReductionMethod frequencyReductionMethod, float frequency, int salt, Optional<StructurePlacement.ExclusionZone> exclusionZone, int spacing, int separation, SpreadType spreadType) {
/* 46 */     super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone);
/* 47 */     this.spacing = spacing;
/* 48 */     this.separation = separation;
/* 49 */     this.spreadType = spreadType;
/*    */   }
/*    */   
/*    */   public RandomSpreadStructurePlacement(int spacing, int separation, SpreadType spreadType, int salt) {
/* 53 */     this(Vec3i.ZERO, StructurePlacement.FrequencyReductionMethod.DEFAULT, 1.0F, salt, Optional.empty(), spacing, separation, spreadType);
/*    */   }
/*    */   
/*    */   public int getSpacing() {
/* 57 */     return this.spacing;
/*    */   }
/*    */   
/*    */   public int getSeparation() {
/* 61 */     return this.separation;
/*    */   }
/*    */   
/*    */   public SpreadType getSpreadType() {
/* 65 */     return this.spreadType;
/*    */   }
/*    */   
/*    */   public ChunkPos getStartChunk(long seed, int chunkX, int chunkZ) {
/* 69 */     int i = Math.floorDiv(chunkX, this.spacing);
/* 70 */     int j = Math.floorDiv(chunkZ, this.spacing);
/* 71 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(0L));
/* 72 */     chunkRandom.setRegionSeed(seed, i, j, getSalt());
/* 73 */     int k = this.spacing - this.separation;
/* 74 */     int l = this.spreadType.get((Random)chunkRandom, k);
/* 75 */     int m = this.spreadType.get((Random)chunkRandom, k);
/* 76 */     return new ChunkPos(i * this.spacing + l, j * this.spacing + m);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isStartChunk(StructurePlacementCalculator calculator, int chunkX, int chunkZ) {
/* 81 */     ChunkPos chunkPos = getStartChunk(calculator.getStructureSeed(), chunkX, chunkZ);
/* 82 */     return (chunkPos.x == chunkX && chunkPos.z == chunkZ);
/*    */   }
/*    */ 
/*    */   
/*    */   public StructurePlacementType<?> getType() {
/* 87 */     return StructurePlacementType.RANDOM_SPREAD;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\placement\RandomSpreadStructurePlacement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */