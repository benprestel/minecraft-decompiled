/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.MultifaceGrowthBlock;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class MultifaceGrowthFeatureConfig implements FeatureConfig {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("block").flatXmap(MultifaceGrowthFeatureConfig::validateBlock, DataResult::success).orElse(Blocks.GLOW_LICHEN).forGetter(()), (App)Codec.intRange(1, 64).fieldOf("search_range").orElse(Integer.valueOf(10)).forGetter(()), (App)Codec.BOOL.fieldOf("can_place_on_floor").orElse(Boolean.valueOf(false)).forGetter(()), (App)Codec.BOOL.fieldOf("can_place_on_ceiling").orElse(Boolean.valueOf(false)).forGetter(()), (App)Codec.BOOL.fieldOf("can_place_on_wall").orElse(Boolean.valueOf(false)).forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_spreading").orElse(Float.valueOf(0.5F)).forGetter(()), (App)RegistryCodecs.entryList(RegistryKeys.BLOCK).fieldOf("can_be_placed_on").forGetter(())).apply((Applicative)instance, MultifaceGrowthFeatureConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<MultifaceGrowthFeatureConfig> CODEC;
/*    */ 
/*    */   
/*    */   public final MultifaceGrowthBlock block;
/*    */   
/*    */   public final int searchRange;
/*    */   
/*    */   public final boolean placeOnFloor;
/*    */   
/*    */   public final boolean placeOnCeiling;
/*    */   
/*    */   public final boolean placeOnWalls;
/*    */   
/*    */   public final float spreadChance;
/*    */   
/*    */   public final RegistryEntryList<Block> canPlaceOn;
/*    */   
/*    */   private final ObjectArrayList<Direction> directions;
/*    */ 
/*    */   
/*    */   private static DataResult<MultifaceGrowthBlock> validateBlock(Block block) {
/* 47 */     MultifaceGrowthBlock multifaceGrowthBlock = (MultifaceGrowthBlock)block; return (block instanceof MultifaceGrowthBlock) ? 
/* 48 */       DataResult.success(multifaceGrowthBlock) : 
/* 49 */       DataResult.error(() -> "Growth block should be a multiface spreadeable block");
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
/*    */   public MultifaceGrowthFeatureConfig(MultifaceGrowthBlock block, int searchRange, boolean placeOnFloor, boolean placeOnCeiling, boolean placeOnWalls, float spreadChance, RegistryEntryList<Block> canPlaceOn) {
/* 61 */     this.block = block;
/* 62 */     this.searchRange = searchRange;
/* 63 */     this.placeOnFloor = placeOnFloor;
/* 64 */     this.placeOnCeiling = placeOnCeiling;
/* 65 */     this.placeOnWalls = placeOnWalls;
/* 66 */     this.spreadChance = spreadChance;
/* 67 */     this.canPlaceOn = canPlaceOn;
/* 68 */     this.directions = new ObjectArrayList(6);
/* 69 */     if (placeOnCeiling) {
/* 70 */       this.directions.add(Direction.UP);
/*    */     }
/*    */     
/* 73 */     if (placeOnFloor) {
/* 74 */       this.directions.add(Direction.DOWN);
/*    */     }
/*    */     
/* 77 */     if (placeOnWalls) {
/* 78 */       Objects.requireNonNull(this.directions); Direction.Type.HORIZONTAL.forEach(this.directions::add);
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Direction> shuffleDirections(Random random, Direction excluded) {
/* 83 */     return Util.copyShuffled(this.directions.stream().filter(direction -> (direction != direction2)), random);
/*    */   }
/*    */   
/*    */   public List<Direction> shuffleDirections(Random random) {
/* 87 */     return Util.copyShuffled(this.directions, random);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\MultifaceGrowthFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */