/*    */ package net.minecraft.structure.rule;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface PosRuleTestType<P extends PosRuleTest> {
/*    */   public static final PosRuleTestType<AlwaysTruePosRuleTest> ALWAYS_TRUE = register("always_true", AlwaysTruePosRuleTest.CODEC);
/*    */   public static final PosRuleTestType<LinearPosRuleTest> LINEAR_POS = register("linear_pos", LinearPosRuleTest.CODEC);
/*    */   public static final PosRuleTestType<AxisAlignedLinearPosRuleTest> AXIS_ALIGNED_LINEAR_POS = register("axis_aligned_linear_pos", AxisAlignedLinearPosRuleTest.CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   static <P extends PosRuleTest> PosRuleTestType<P> register(String id, MapCodec<P> codec) {
/* 15 */     return (PosRuleTestType<P>)Registry.register(Registries.POS_RULE_TEST, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\PosRuleTestType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */