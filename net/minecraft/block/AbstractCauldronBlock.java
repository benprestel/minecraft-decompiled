/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.block.cauldron.CauldronBehavior;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractCauldronBlock
/*     */   extends Block
/*     */ {
/*     */   protected static final int field_30988 = 4;
/*     */   private static final VoxelShape RAYCAST_SHAPE = Block.createColumnShape(12.0D, 4.0D, 16.0D);
/*     */   protected static final VoxelShape OUTLINE_SHAPE = (VoxelShape)Util.make(() -> {
/*     */         int i = 4;
/*     */         int j = 3;
/*     */         int k = 2;
/*     */         return VoxelShapes.combineAndSimplify(VoxelShapes.fullCube(), VoxelShapes.union(Block.createColumnShape(16.0D, 8.0D, 0.0D, 3.0D), new VoxelShape[] { Block.createColumnShape(8.0D, 16.0D, 0.0D, 3.0D), Block.createColumnShape(12.0D, 0.0D, 3.0D), RAYCAST_SHAPE }), BooleanBiFunction.ONLY_FIRST);
/*     */       });
/*     */   protected final CauldronBehavior.CauldronBehaviorMap behaviorMap;
/*     */   
/*     */   public AbstractCauldronBlock(AbstractBlock.Settings settings, CauldronBehavior.CauldronBehaviorMap behaviorMap) {
/*  62 */     super(settings);
/*  63 */     this.behaviorMap = behaviorMap;
/*     */   }
/*     */   
/*     */   protected double getFluidHeight(BlockState state) {
/*  67 */     return 0.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  72 */     CauldronBehavior cauldronBehavior = (CauldronBehavior)this.behaviorMap.map().get(stack.getItem());
/*  73 */     return cauldronBehavior.interact(state, world, pos, player, hand, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  78 */     return OUTLINE_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) {
/*  83 */     return RAYCAST_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/*  88 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/*  93 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 106 */     BlockPos blockPos = PointedDripstoneBlock.getDripPos((World)world, pos);
/* 107 */     if (blockPos == null)
/* 108 */       return;  Fluid fluid = PointedDripstoneBlock.getDripFluid(world, blockPos);
/* 109 */     if (fluid != Fluids.EMPTY && canBeFilledByDripstone(fluid)) {
/* 110 */       fillFromDripstone(state, (World)world, pos, fluid);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canBeFilledByDripstone(Fluid fluid) {
/* 123 */     return false;
/*     */   }
/*     */   
/*     */   protected void fillFromDripstone(BlockState state, World world, BlockPos pos, Fluid fluid) {}
/*     */   
/*     */   protected abstract MapCodec<? extends AbstractCauldronBlock> getCodec();
/*     */   
/*     */   public abstract boolean isFull(BlockState paramBlockState);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractCauldronBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */