/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class MudBlock extends Block {
/*    */   public static final MapCodec<MudBlock> CODEC = createCodec(MudBlock::new);
/*    */   private static final VoxelShape COLLISION_SHAPE = Block.createColumnShape(16.0D, 0.0D, 14.0D);
/*    */   
/*    */   public MapCodec<MudBlock> getCodec() {
/* 16 */     return CODEC;
/*    */   }
/*    */   
/*    */   public MudBlock(AbstractBlock.Settings settings) {
/* 20 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 25 */     return COLLISION_SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/* 30 */     return VoxelShapes.fullCube();
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 35 */     return VoxelShapes.fullCube();
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 40 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
/* 45 */     return 0.2F;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MudBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */