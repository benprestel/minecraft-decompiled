/*    */ package net.minecraft.structure.rule;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class AxisAlignedLinearPosRuleTest extends PosRuleTest {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("min_chance").orElse(Float.valueOf(0.0F)).forGetter(()), (App)Codec.FLOAT.fieldOf("max_chance").orElse(Float.valueOf(0.0F)).forGetter(()), (App)Codec.INT.fieldOf("min_dist").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.INT.fieldOf("max_dist").orElse(Integer.valueOf(0)).forGetter(()), (App)Direction.Axis.CODEC.fieldOf("axis").orElse(Direction.Axis.Y).forGetter(())).apply((Applicative)instance, AxisAlignedLinearPosRuleTest::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<AxisAlignedLinearPosRuleTest> CODEC;
/*    */   
/*    */   private final float minChance;
/*    */   
/*    */   private final float maxChance;
/*    */   
/*    */   private final int minDistance;
/*    */   
/*    */   private final int maxDistance;
/*    */   private final Direction.Axis axis;
/*    */   
/*    */   public AxisAlignedLinearPosRuleTest(float minChance, float maxChance, int minDistance, int maxDistance, Direction.Axis axis) {
/* 29 */     if (minDistance >= maxDistance) {
/* 30 */       throw new IllegalArgumentException("Invalid range: [" + minDistance + "," + maxDistance + "]");
/*    */     }
/* 32 */     this.minChance = minChance;
/* 33 */     this.maxChance = maxChance;
/* 34 */     this.minDistance = minDistance;
/* 35 */     this.maxDistance = maxDistance;
/* 36 */     this.axis = axis;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(BlockPos originalPos, BlockPos currentPos, BlockPos pivot, Random random) {
/* 42 */     Direction direction = Direction.get(Direction.AxisDirection.POSITIVE, this.axis);
/* 43 */     float f = Math.abs((currentPos.getX() - pivot.getX()) * direction.getOffsetX());
/* 44 */     float g = Math.abs((currentPos.getY() - pivot.getY()) * direction.getOffsetY());
/* 45 */     float h = Math.abs((currentPos.getZ() - pivot.getZ()) * direction.getOffsetZ());
/* 46 */     int i = (int)(f + g + h);
/* 47 */     float j = random.nextFloat();
/* 48 */     return (j <= MathHelper.clampedLerp(this.minChance, this.maxChance, MathHelper.getLerpProgress(i, this.minDistance, this.maxDistance)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected PosRuleTestType<?> getType() {
/* 53 */     return PosRuleTestType.AXIS_ALIGNED_LINEAR_POS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\AxisAlignedLinearPosRuleTest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */