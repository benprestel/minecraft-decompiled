/*    */ package net.minecraft.structure.rule;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class AlwaysTruePosRuleTest
/*    */   extends PosRuleTest {
/*  9 */   public static final MapCodec<AlwaysTruePosRuleTest> CODEC = MapCodec.unit(() -> INSTANCE); public static final AlwaysTruePosRuleTest INSTANCE = new AlwaysTruePosRuleTest();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(BlockPos originalPos, BlockPos currentPos, BlockPos pivot, Random random) {
/* 17 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected PosRuleTestType<?> getType() {
/* 22 */     return PosRuleTestType.ALWAYS_TRUE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\AlwaysTruePosRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */