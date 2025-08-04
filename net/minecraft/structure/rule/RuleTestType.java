/*    */ package net.minecraft.structure.rule;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface RuleTestType<P extends RuleTest> {
/*    */   public static final RuleTestType<AlwaysTrueRuleTest> ALWAYS_TRUE = register("always_true", AlwaysTrueRuleTest.CODEC);
/*    */   public static final RuleTestType<BlockMatchRuleTest> BLOCK_MATCH = register("block_match", BlockMatchRuleTest.CODEC);
/*    */   public static final RuleTestType<BlockStateMatchRuleTest> BLOCKSTATE_MATCH = register("blockstate_match", BlockStateMatchRuleTest.CODEC);
/*    */   public static final RuleTestType<TagMatchRuleTest> TAG_MATCH = register("tag_match", TagMatchRuleTest.CODEC);
/*    */   public static final RuleTestType<RandomBlockMatchRuleTest> RANDOM_BLOCK_MATCH = register("random_block_match", RandomBlockMatchRuleTest.CODEC);
/*    */   public static final RuleTestType<RandomBlockStateMatchRuleTest> RANDOM_BLOCKSTATE_MATCH = register("random_blockstate_match", RandomBlockStateMatchRuleTest.CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   static <P extends RuleTest> RuleTestType<P> register(String id, MapCodec<P> codec) {
/* 18 */     return (RuleTestType<P>)Registry.register(Registries.RULE_TEST, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\RuleTestType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */