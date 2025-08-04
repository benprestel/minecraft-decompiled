/*    */ package net.minecraft.structure.rule;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class BlockMatchRuleTest extends RuleTest {
/*    */   public static final MapCodec<BlockMatchRuleTest> CODEC;
/*    */   
/*    */   static {
/* 13 */     CODEC = Registries.BLOCK.getCodec().fieldOf("block").xmap(BlockMatchRuleTest::new, ruleTest -> ruleTest.block);
/*    */   }
/*    */   private final Block block;
/*    */   public BlockMatchRuleTest(Block block) {
/* 17 */     this.block = block;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(BlockState state, Random random) {
/* 22 */     return state.isOf(this.block);
/*    */   }
/*    */ 
/*    */   
/*    */   protected RuleTestType<?> getType() {
/* 27 */     return RuleTestType.BLOCK_MATCH;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\BlockMatchRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */