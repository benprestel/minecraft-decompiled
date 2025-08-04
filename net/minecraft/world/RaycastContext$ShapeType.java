/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.ShapeContext;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum ShapeType
/*    */   implements RaycastContext.ShapeProvider
/*    */ {
/*    */   COLLIDER(AbstractBlock.AbstractBlockState::getCollisionShape),
/*    */   OUTLINE(AbstractBlock.AbstractBlockState::getOutlineShape),
/*    */   VISUAL(AbstractBlock.AbstractBlockState::getCameraCollisionShape),
/*    */   FALLDAMAGE_RESETTING(AbstractBlock.AbstractBlockState::getCameraCollisionShape);
/*    */   private final RaycastContext.ShapeProvider provider;
/*    */   
/*    */   ShapeType(RaycastContext.ShapeProvider provider) {
/* 81 */     this.provider = provider;
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape get(BlockState blockState, BlockView blockView, BlockPos blockPos, ShapeContext shapeContext) {
/* 86 */     return this.provider.get(blockState, blockView, blockPos, shapeContext);
/*    */   }
/*    */   
/*    */   static {
/*    */     FALLDAMAGE_RESETTING = new ShapeType("FALLDAMAGE_RESETTING", 3, (state, world, pos, context) -> state.isIn(BlockTags.FALL_DAMAGE_RESETTING) ? VoxelShapes.fullCube() : VoxelShapes.empty());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\RaycastContext$ShapeType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */