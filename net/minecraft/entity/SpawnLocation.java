/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface SpawnLocation {
/*    */   boolean isSpawnPositionOk(WorldView paramWorldView, BlockPos paramBlockPos, @Nullable EntityType<?> paramEntityType);
/*    */   
/*    */   default BlockPos adjustPosition(WorldView world, BlockPos pos) {
/* 11 */     return pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\SpawnLocation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */