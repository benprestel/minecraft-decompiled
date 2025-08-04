/*    */ package net.minecraft.structure.rule;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class AlwaysTrueRuleTest
/*    */   extends RuleTest {
/*  9 */   public static final MapCodec<AlwaysTrueRuleTest> CODEC = MapCodec.unit(() -> INSTANCE); public static final AlwaysTrueRuleTest INSTANCE = new AlwaysTrueRuleTest();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(BlockState state, Random random) {
/* 17 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected RuleTestType<?> getType() {
/* 22 */     return RuleTestType.ALWAYS_TRUE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\AlwaysTrueRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */