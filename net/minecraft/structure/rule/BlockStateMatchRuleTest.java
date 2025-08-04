/*    */ package net.minecraft.structure.rule;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ 
/*    */ public class BlockStateMatchRuleTest extends RuleTest {
/*    */   public static final MapCodec<BlockStateMatchRuleTest> CODEC;
/*    */   
/*    */   static {
/* 10 */     CODEC = BlockState.CODEC.fieldOf("block_state").xmap(BlockStateMatchRuleTest::new, ruleTest -> ruleTest.blockState);
/*    */   }
/*    */   private final BlockState blockState;
/*    */   public BlockStateMatchRuleTest(BlockState blockState) {
/* 14 */     this.blockState = blockState;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(BlockState state, Random random) {
/* 19 */     return (state == this.blockState);
/*    */   }
/*    */ 
/*    */   
/*    */   protected RuleTestType<?> getType() {
/* 24 */     return RuleTestType.BLOCKSTATE_MATCH;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\BlockStateMatchRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */