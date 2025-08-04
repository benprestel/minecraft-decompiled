/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.cauldron.CauldronBehavior;
/*    */ import net.minecraft.entity.CollisionEvent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityCollisionHandler;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ public class LavaCauldronBlock
/*    */   extends AbstractCauldronBlock
/*    */ {
/*    */   public static final MapCodec<LavaCauldronBlock> CODEC = createCodec(LavaCauldronBlock::new);
/*    */   private static final VoxelShape LAVA_SHAPE = Block.createColumnShape(12.0D, 4.0D, 15.0D);
/*    */   private static final VoxelShape INSIDE_COLLISION_SHAPE = VoxelShapes.union(AbstractCauldronBlock.OUTLINE_SHAPE, LAVA_SHAPE);
/*    */   
/*    */   public MapCodec<LavaCauldronBlock> getCodec() {
/* 24 */     return CODEC;
/*    */   }
/*    */   
/*    */   public LavaCauldronBlock(AbstractBlock.Settings settings) {
/* 28 */     super(settings, CauldronBehavior.LAVA_CAULDRON_BEHAVIOR);
/*    */   }
/*    */ 
/*    */   
/*    */   protected double getFluidHeight(BlockState state) {
/* 33 */     return 0.9375D;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFull(BlockState state) {
/* 38 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) {
/* 43 */     return INSIDE_COLLISION_SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 48 */     handler.addEvent(CollisionEvent.LAVA_IGNITE);
/* 49 */     handler.addPostCallback(CollisionEvent.LAVA_IGNITE, Entity::setOnFireFromLava);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 54 */     return 3;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LavaCauldronBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */