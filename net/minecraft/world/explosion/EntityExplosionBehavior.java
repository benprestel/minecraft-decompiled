/*    */ package net.minecraft.world.explosion;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class EntityExplosionBehavior extends ExplosionBehavior {
/*    */   private final Entity entity;
/*    */   
/*    */   public EntityExplosionBehavior(Entity entity) {
/* 14 */     this.entity = entity;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Optional<Float> getBlastResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState) {
/* 20 */     return super.getBlastResistance(explosion, world, pos, blockState, fluidState).map(max -> Float.valueOf(this.entity.getEffectiveExplosionResistance(explosion, blockView, blockPos, blockState, fluidState, max.floatValue())));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float power) {
/* 25 */     return this.entity.canExplosionDestroyBlock(explosion, world, pos, state, power);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\explosion\EntityExplosionBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */