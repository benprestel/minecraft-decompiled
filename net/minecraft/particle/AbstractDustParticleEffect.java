/*    */ package net.minecraft.particle;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public abstract class AbstractDustParticleEffect implements ParticleEffect {
/*    */   public static final float MIN_SCALE = 0.01F;
/*    */   public static final float MAX_SCALE = 4.0F;
/*    */   
/*    */   static {
/* 11 */     SCALE_CODEC = Codec.FLOAT.validate(scale -> (scale.floatValue() >= 0.01F && scale.floatValue() <= 4.0F) ? DataResult.success(scale) : DataResult.error(()));
/*    */   }
/*    */   protected static final Codec<Float> SCALE_CODEC; private final float scale;
/*    */   public AbstractDustParticleEffect(float scale) {
/* 15 */     this.scale = MathHelper.clamp(scale, 0.01F, 4.0F);
/*    */   }
/*    */   
/*    */   public float getScale() {
/* 19 */     return this.scale;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\AbstractDustParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */