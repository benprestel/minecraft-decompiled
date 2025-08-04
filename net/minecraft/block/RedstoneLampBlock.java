/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class RedstoneLampBlock extends Block {
/*    */   public static final MapCodec<RedstoneLampBlock> CODEC = createCodec(RedstoneLampBlock::new);
/*    */   
/*    */   public MapCodec<RedstoneLampBlock> getCodec() {
/* 20 */     return CODEC;
/*    */   }
/*    */   public static final BooleanProperty LIT = RedstoneTorchBlock.LIT;
/*    */   public RedstoneLampBlock(AbstractBlock.Settings settings) {
/* 24 */     super(settings);
/* 25 */     setDefaultState((BlockState)getDefaultState().with((Property)LIT, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 31 */     return (BlockState)getDefaultState().with((Property)LIT, Boolean.valueOf(ctx.getWorld().isReceivingRedstonePower(ctx.getBlockPos())));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 36 */     if (world.isClient)
/* 37 */       return;  boolean bl = ((Boolean)state.get((Property)LIT)).booleanValue();
/* 38 */     if (bl != world.isReceivingRedstonePower(pos)) {
/* 39 */       if (bl) {
/* 40 */         world.scheduleBlockTick(pos, this, 4);
/*    */       } else {
/* 42 */         world.setBlockState(pos, (BlockState)state.cycle((Property)LIT), 2);
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 50 */     if (((Boolean)state.get((Property)LIT)).booleanValue() && !world.isReceivingRedstonePower(pos)) {
/* 51 */       world.setBlockState(pos, (BlockState)state.cycle((Property)LIT), 2);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 57 */     builder.add(new Property[] { (Property)LIT });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RedstoneLampBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */