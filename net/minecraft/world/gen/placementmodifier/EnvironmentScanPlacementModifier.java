/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ public class EnvironmentScanPlacementModifier
/*    */   extends PlacementModifier {
/*    */   static {
/* 20 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Direction.VERTICAL_CODEC.fieldOf("direction_of_search").forGetter(()), (App)BlockPredicate.BASE_CODEC.fieldOf("target_condition").forGetter(()), (App)BlockPredicate.BASE_CODEC.optionalFieldOf("allowed_search_condition", BlockPredicate.alwaysTrue()).forGetter(()), (App)Codec.intRange(1, 32).fieldOf("max_steps").forGetter(())).apply((Applicative)instance, EnvironmentScanPlacementModifier::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Direction direction;
/*    */   
/*    */   private final BlockPredicate targetPredicate;
/*    */   private final BlockPredicate allowedSearchPredicate;
/*    */   private final int maxSteps;
/*    */   public static final MapCodec<EnvironmentScanPlacementModifier> MODIFIER_CODEC;
/*    */   
/*    */   private EnvironmentScanPlacementModifier(Direction direction, BlockPredicate targetPredicate, BlockPredicate allowedSearchPredicate, int maxSteps) {
/* 32 */     this.direction = direction;
/* 33 */     this.targetPredicate = targetPredicate;
/* 34 */     this.allowedSearchPredicate = allowedSearchPredicate;
/* 35 */     this.maxSteps = maxSteps;
/*    */   }
/*    */   
/*    */   public static EnvironmentScanPlacementModifier of(Direction direction, BlockPredicate targetPredicate, BlockPredicate allowedSearchPredicate, int maxSteps) {
/* 39 */     return new EnvironmentScanPlacementModifier(direction, targetPredicate, allowedSearchPredicate, maxSteps);
/*    */   }
/*    */   
/*    */   public static EnvironmentScanPlacementModifier of(Direction direction, BlockPredicate targetPredicate, int maxSteps) {
/* 43 */     return of(direction, targetPredicate, BlockPredicate.alwaysTrue(), maxSteps);
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 48 */     BlockPos.Mutable mutable = pos.mutableCopy();
/* 49 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 50 */     if (!this.allowedSearchPredicate.test(structureWorldAccess, mutable)) {
/* 51 */       return Stream.of(new BlockPos[0]);
/*    */     }
/* 53 */     for (int i = 0; i < this.maxSteps; i++) {
/* 54 */       if (this.targetPredicate.test(structureWorldAccess, mutable)) {
/* 55 */         return (Stream)Stream.of(mutable);
/*    */       }
/*    */       
/* 58 */       mutable.move(this.direction);
/* 59 */       if (structureWorldAccess.isOutOfHeightLimit(mutable.getY())) {
/* 60 */         return Stream.of(new BlockPos[0]);
/*    */       }
/*    */       
/* 63 */       if (!this.allowedSearchPredicate.test(structureWorldAccess, mutable)) {
/*    */         break;
/*    */       }
/*    */     } 
/*    */     
/* 68 */     return (Stream)(this.targetPredicate.test(structureWorldAccess, mutable) ? Stream.of(mutable) : Stream.of(new BlockPos[0]));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 74 */     return PlacementModifierType.ENVIRONMENT_SCAN;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\EnvironmentScanPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */