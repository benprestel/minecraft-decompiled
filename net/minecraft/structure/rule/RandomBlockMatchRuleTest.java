/*    */ package net.minecraft.structure.rule;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class RandomBlockMatchRuleTest extends RuleTest {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("block").forGetter(()), (App)Codec.FLOAT.fieldOf("probability").forGetter(())).apply((Applicative)instance, RandomBlockMatchRuleTest::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<RandomBlockMatchRuleTest> CODEC;
/*    */   
/*    */   private final Block block;
/*    */   private final float probability;
/*    */   
/*    */   public RandomBlockMatchRuleTest(Block block, float probability) {
/* 23 */     this.block = block;
/* 24 */     this.probability = probability;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(BlockState state, Random random) {
/* 29 */     return (state.isOf(this.block) && random.nextFloat() < this.probability);
/*    */   }
/*    */ 
/*    */   
/*    */   protected RuleTestType<?> getType() {
/* 34 */     return RuleTestType.RANDOM_BLOCK_MATCH;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\RandomBlockMatchRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */