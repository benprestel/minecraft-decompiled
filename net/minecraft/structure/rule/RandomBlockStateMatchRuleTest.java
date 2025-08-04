/*    */ package net.minecraft.structure.rule;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class RandomBlockStateMatchRuleTest extends RuleTest {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockState.CODEC.fieldOf("block_state").forGetter(()), (App)Codec.FLOAT.fieldOf("probability").forGetter(())).apply((Applicative)instance, RandomBlockStateMatchRuleTest::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<RandomBlockStateMatchRuleTest> CODEC;
/*    */   
/*    */   private final BlockState blockState;
/*    */   private final float probability;
/*    */   
/*    */   public RandomBlockStateMatchRuleTest(BlockState blockState, float probability) {
/* 21 */     this.blockState = blockState;
/* 22 */     this.probability = probability;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(BlockState state, Random random) {
/* 27 */     return (state == this.blockState && random.nextFloat() < this.probability);
/*    */   }
/*    */ 
/*    */   
/*    */   protected RuleTestType<?> getType() {
/* 32 */     return RuleTestType.RANDOM_BLOCKSTATE_MATCH;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\RandomBlockStateMatchRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */