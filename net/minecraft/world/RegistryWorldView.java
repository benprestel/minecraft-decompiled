/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface RegistryWorldView
/*    */   extends EntityView, WorldView, ModifiableTestableWorld
/*    */ {
/*    */   default <T extends net.minecraft.block.entity.BlockEntity> Optional<T> getBlockEntity(BlockPos pos, BlockEntityType<T> type) {
/* 22 */     return super.getBlockEntity(pos, type);
/*    */   }
/*    */ 
/*    */   
/*    */   default List<VoxelShape> getEntityCollisions(@Nullable Entity entity, Box box) {
/* 27 */     return super.getEntityCollisions(entity, box);
/*    */   }
/*    */ 
/*    */   
/*    */   default boolean doesNotIntersectEntities(@Nullable Entity except, VoxelShape shape) {
/* 32 */     return super.doesNotIntersectEntities(except, shape);
/*    */   }
/*    */ 
/*    */   
/*    */   default BlockPos getTopPosition(Heightmap.Type heightmap, BlockPos pos) {
/* 37 */     return super.getTopPosition(heightmap, pos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\RegistryWorldView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */