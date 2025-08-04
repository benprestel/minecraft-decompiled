/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityCollisionHandler;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class LilyPadBlock
/*    */   extends PlantBlock {
/*    */   public static final MapCodec<LilyPadBlock> CODEC = createCodec(LilyPadBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 1.5D);
/*    */   
/*    */   public MapCodec<LilyPadBlock> getCodec() {
/* 21 */     return CODEC;
/*    */   }
/*    */   
/*    */   public LilyPadBlock(AbstractBlock.Settings settings) {
/* 25 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 30 */     super.onEntityCollision(state, world, pos, entity, handler);
/* 31 */     if (world instanceof net.minecraft.server.world.ServerWorld && entity instanceof net.minecraft.entity.vehicle.AbstractBoatEntity) {
/* 32 */       world.breakBlock(new BlockPos((Vec3i)pos), true, entity);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 38 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 43 */     FluidState fluidState = world.getFluidState(pos);
/* 44 */     FluidState fluidState2 = world.getFluidState(pos.up());
/* 45 */     return ((fluidState.getFluid() == Fluids.WATER || floor.getBlock() instanceof IceBlock) && fluidState2.getFluid() == Fluids.EMPTY);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LilyPadBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */