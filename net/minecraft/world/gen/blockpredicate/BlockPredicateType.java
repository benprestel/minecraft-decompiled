/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface BlockPredicateType<P extends BlockPredicate> {
/*    */   public static final BlockPredicateType<MatchingBlocksBlockPredicate> MATCHING_BLOCKS = register("matching_blocks", MatchingBlocksBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<MatchingBlockTagPredicate> MATCHING_BLOCK_TAG = register("matching_block_tag", MatchingBlockTagPredicate.CODEC);
/*    */   public static final BlockPredicateType<MatchingFluidsBlockPredicate> MATCHING_FLUIDS = register("matching_fluids", MatchingFluidsBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<HasSturdyFacePredicate> HAS_STURDY_FACE = register("has_sturdy_face", HasSturdyFacePredicate.CODEC);
/*    */   public static final BlockPredicateType<SolidBlockPredicate> SOLID = register("solid", SolidBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<ReplaceableBlockPredicate> REPLACEABLE = register("replaceable", ReplaceableBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<WouldSurviveBlockPredicate> WOULD_SURVIVE = register("would_survive", WouldSurviveBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<InsideWorldBoundsBlockPredicate> INSIDE_WORLD_BOUNDS = register("inside_world_bounds", InsideWorldBoundsBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<AnyOfBlockPredicate> ANY_OF = register("any_of", AnyOfBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<AllOfBlockPredicate> ALL_OF = register("all_of", AllOfBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<NotBlockPredicate> NOT = register("not", NotBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<AlwaysTrueBlockPredicate> TRUE = register("true", AlwaysTrueBlockPredicate.CODEC);
/*    */   public static final BlockPredicateType<UnobstructedBlockPredicate> UNOBSTRUCTED = register("unobstructed", UnobstructedBlockPredicate.CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   private static <P extends BlockPredicate> BlockPredicateType<P> register(String id, MapCodec<P> codec) {
/* 25 */     return (BlockPredicateType<P>)Registry.register(Registries.BLOCK_PREDICATE_TYPE, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\BlockPredicateType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */