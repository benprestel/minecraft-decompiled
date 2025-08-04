/*    */ package net.minecraft.structure.rule;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ public class TagMatchRuleTest extends RuleTest {
/*    */   public static final MapCodec<TagMatchRuleTest> CODEC;
/*    */   
/*    */   static {
/* 13 */     CODEC = TagKey.unprefixedCodec(RegistryKeys.BLOCK).fieldOf("tag").xmap(TagMatchRuleTest::new, ruleTest -> ruleTest.tag);
/*    */   }
/*    */   private final TagKey<Block> tag;
/*    */   public TagMatchRuleTest(TagKey<Block> tag) {
/* 17 */     this.tag = tag;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(BlockState state, Random random) {
/* 22 */     return state.isIn(this.tag);
/*    */   }
/*    */ 
/*    */   
/*    */   protected RuleTestType<?> getType() {
/* 27 */     return RuleTestType.TAG_MATCH;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\TagMatchRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */