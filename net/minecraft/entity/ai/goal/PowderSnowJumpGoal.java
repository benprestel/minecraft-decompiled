/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.registry.tag.EntityTypeTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class PowderSnowJumpGoal extends Goal {
/*    */   private final MobEntity entity;
/*    */   
/*    */   public PowderSnowJumpGoal(MobEntity entity, World world) {
/* 17 */     this.entity = entity;
/* 18 */     this.world = world;
/* 19 */     setControls(EnumSet.of(Goal.Control.JUMP));
/*    */   }
/*    */   private final World world;
/*    */   
/*    */   public boolean canStart() {
/* 24 */     boolean bl = (this.entity.wasInPowderSnow || this.entity.inPowderSnow);
/* 25 */     if (!bl || !this.entity.getType().isIn(EntityTypeTags.POWDER_SNOW_WALKABLE_MOBS))
/*    */     {
/*    */ 
/*    */ 
/*    */       
/* 30 */       return false; } 
/*    */     BlockPos blockPos = this.entity.getBlockPos().up();
/*    */     BlockState blockState = this.world.getBlockState(blockPos);
/*    */     return (blockState.isOf(Blocks.POWDER_SNOW) || blockState.getCollisionShape((BlockView)this.world, blockPos) == VoxelShapes.empty());
/*    */   }
/*    */   public boolean shouldRunEveryTick() {
/* 36 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 41 */     this.entity.getJumpControl().setActive();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\PowderSnowJumpGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */