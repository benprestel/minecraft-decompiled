/*    */ package net.minecraft.entity;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.SpawnHelper;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface SpawnLocationTypes {
/* 12 */   public static final SpawnLocation UNRESTRICTED = (world, pos, entityType) -> true, IN_WATER, IN_LAVA, ON_GROUND = new SpawnLocation()
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       public boolean isSpawnPositionOk(WorldView worldView, BlockPos blockPos, @Nullable EntityType<?> entityType)
/*    */       {
/* 27 */         if (entityType == null || !worldView.getWorldBorder().contains(blockPos))
/*    */         {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 35 */           return false; }  BlockPos blockPos2 = blockPos.up();
/*    */         BlockPos blockPos3 = blockPos.down();
/*    */         BlockState blockState = worldView.getBlockState(blockPos3);
/*    */         if (!blockState.allowsSpawning((BlockView)worldView, blockPos3, entityType))
/*    */           return false; 
/* 40 */         return (isClearForSpawn(worldView, blockPos, entityType) && isClearForSpawn(worldView, blockPos2, entityType)); } private boolean isClearForSpawn(WorldView world, BlockPos pos, EntityType<?> entityType) { BlockState blockState = world.getBlockState(pos);
/* 41 */         return SpawnHelper.isClearForSpawn((BlockView)world, pos, blockState, blockState.getFluidState(), entityType); }
/*    */ 
/*    */ 
/*    */       
/*    */       public BlockPos adjustPosition(WorldView world, BlockPos pos) {
/* 46 */         BlockPos blockPos = pos.down();
/* 47 */         return world.getBlockState(blockPos).canPathfindThrough(NavigationType.LAND) ? blockPos : pos;
/*    */       }
/*    */     };
/*    */   
/*    */   static {
/*    */     IN_WATER = ((world, pos, entityType) -> {
/*    */         if (entityType == null || !world.getWorldBorder().contains(pos))
/*    */           return false; 
/*    */         BlockPos blockPos = pos.up();
/*    */         return (world.getFluidState(pos).isIn(FluidTags.WATER) && !world.getBlockState(blockPos).isSolidBlock((BlockView)world, blockPos));
/*    */       });
/*    */     IN_LAVA = ((world, pos, entityType) -> (entityType == null || !world.getWorldBorder().contains(pos)) ? false : world.getFluidState(pos).isIn(FluidTags.LAVA));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\SpawnLocationTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */