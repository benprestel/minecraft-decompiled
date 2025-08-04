/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ public class BlockFilterPlacementModifier extends AbstractConditionalPlacementModifier {
/*    */   static {
/* 12 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockPredicate.BASE_CODEC.fieldOf("predicate").forGetter(())).apply((Applicative)instance, BlockFilterPlacementModifier::new));
/*    */   }
/*    */   public static final MapCodec<BlockFilterPlacementModifier> MODIFIER_CODEC;
/*    */   private final BlockPredicate predicate;
/*    */   
/*    */   private BlockFilterPlacementModifier(BlockPredicate predicate) {
/* 18 */     this.predicate = predicate;
/*    */   }
/*    */   
/*    */   public static BlockFilterPlacementModifier of(BlockPredicate predicate) {
/* 22 */     return new BlockFilterPlacementModifier(predicate);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 27 */     return this.predicate.test(context.getWorld(), pos);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 32 */     return PlacementModifierType.BLOCK_PREDICATE_FILTER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\BlockFilterPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */