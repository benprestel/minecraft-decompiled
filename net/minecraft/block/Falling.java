/*    */ package net.minecraft.block;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.FallingBlockEntity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ public interface Falling
/*    */ {
/*    */   default void onLanding(World world, BlockPos pos, BlockState fallingBlockState, BlockState currentStateInPos, FallingBlockEntity fallingBlockEntity) {}
/*    */   
/*    */   default void onDestroyedOnLanding(World world, BlockPos pos, FallingBlockEntity fallingBlockEntity) {}
/*    */   
/*    */   default DamageSource getDamageSource(Entity attacker) {
/* 17 */     return attacker.getDamageSources().fallingBlock(attacker);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Falling.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */