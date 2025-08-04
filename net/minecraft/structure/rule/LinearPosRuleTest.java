/*    */ package net.minecraft.structure.rule;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class LinearPosRuleTest extends PosRuleTest {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("min_chance").orElse(Float.valueOf(0.0F)).forGetter(()), (App)Codec.FLOAT.fieldOf("max_chance").orElse(Float.valueOf(0.0F)).forGetter(()), (App)Codec.INT.fieldOf("min_dist").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.INT.fieldOf("max_dist").orElse(Integer.valueOf(0)).forGetter(())).apply((Applicative)instance, LinearPosRuleTest::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<LinearPosRuleTest> CODEC;
/*    */   
/*    */   private final float minChance;
/*    */   
/*    */   private final float maxChance;
/*    */   
/*    */   private final int minDistance;
/*    */   private final int maxDistance;
/*    */   
/*    */   public LinearPosRuleTest(float minChance, float maxChance, int minDistance, int maxDistance) {
/* 26 */     if (minDistance >= maxDistance) {
/* 27 */       throw new IllegalArgumentException("Invalid range: [" + minDistance + "," + maxDistance + "]");
/*    */     }
/* 29 */     this.minChance = minChance;
/* 30 */     this.maxChance = maxChance;
/* 31 */     this.minDistance = minDistance;
/* 32 */     this.maxDistance = maxDistance;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(BlockPos originalPos, BlockPos currentPos, BlockPos pivot, Random random) {
/* 38 */     int i = currentPos.getManhattanDistance((Vec3i)pivot);
/* 39 */     float f = random.nextFloat();
/* 40 */     return (f <= MathHelper.clampedLerp(this.minChance, this.maxChance, MathHelper.getLerpProgress(i, this.minDistance, this.maxDistance)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected PosRuleTestType<?> getType() {
/* 45 */     return PosRuleTestType.LINEAR_POS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\LinearPosRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */