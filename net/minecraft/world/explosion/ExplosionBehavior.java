/*    */ package net.minecraft.world.explosion;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class ExplosionBehavior {
/*    */   public Optional<Float> getBlastResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState) {
/* 13 */     if (blockState.isAir() && fluidState.isEmpty())
/* 14 */       return Optional.empty(); 
/* 15 */     return Optional.of(Float.valueOf(Math.max(blockState.getBlock().getBlastResistance(), fluidState.getBlastResistance())));
/*    */   }
/*    */   
/*    */   public boolean canDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float power) {
/* 19 */     return true;
/*    */   }
/*    */   
/*    */   public boolean shouldDamage(Explosion explosion, Entity entity) {
/* 23 */     return true;
/*    */   }
/*    */   
/*    */   public float getKnockbackModifier(Entity entity) {
/* 27 */     return 1.0F;
/*    */   }
/*    */   
/*    */   public float calculateDamage(Explosion explosion, Entity entity, float amount) {
/* 31 */     float f = explosion.getPower() * 2.0F;
/* 32 */     Vec3d vec3d = explosion.getPosition();
/* 33 */     double d = Math.sqrt(entity.squaredDistanceTo(vec3d)) / f;
/* 34 */     double e = (1.0D - d) * amount;
/* 35 */     return (float)((e * e + e) / 2.0D * 7.0D * f + 1.0D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\explosion\ExplosionBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */