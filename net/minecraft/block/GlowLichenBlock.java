/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.ToIntFunction;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class GlowLichenBlock extends MultifaceGrowthBlock implements Fertilizable {
/*    */   public static final MapCodec<GlowLichenBlock> CODEC = createCodec(GlowLichenBlock::new);
/*    */   
/*    */   public MapCodec<GlowLichenBlock> getCodec() {
/* 18 */     return CODEC;
/*    */   }
/*    */   private final MultifaceGrower grower;
/*    */   public GlowLichenBlock(AbstractBlock.Settings settings) {
/* 22 */     super(settings); this.grower = new MultifaceGrower(this);
/*    */   }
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
/*    */   public static ToIntFunction<BlockState> getLuminanceSupplier(int luminance) {
/* 35 */     return state -> MultifaceBlock.hasAnyDirection(state) ? i : 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 40 */     return Direction.stream().anyMatch(direction -> this.grower.canGrow(blockState, (BlockView)worldView, blockPos, direction.getOpposite()));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 45 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 50 */     this.grower.grow(state, (WorldAccess)world, pos, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTransparent(BlockState state) {
/* 55 */     return state.getFluidState().isEmpty();
/*    */   }
/*    */ 
/*    */   
/*    */   public MultifaceGrower getGrower() {
/* 60 */     return this.grower;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\GlowLichenBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */