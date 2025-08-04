/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ public class MatchingBlockTagPredicate extends OffsetPredicate {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> registerOffsetField(instance).and((App)TagKey.unprefixedCodec(RegistryKeys.BLOCK).fieldOf("tag").forGetter(())).apply((Applicative)instance, MatchingBlockTagPredicate::new));
/*    */   }
/*    */   final TagKey<Block> tag;
/*    */   public static final MapCodec<MatchingBlockTagPredicate> CODEC;
/*    */   
/*    */   protected MatchingBlockTagPredicate(Vec3i offset, TagKey<Block> tag) {
/* 20 */     super(offset);
/* 21 */     this.tag = tag;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean test(BlockState state) {
/* 26 */     return state.isIn(this.tag);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 31 */     return BlockPredicateType.MATCHING_BLOCK_TAG;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\MatchingBlockTagPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */