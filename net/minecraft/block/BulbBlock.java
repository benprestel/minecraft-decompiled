/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BulbBlock
/*    */   extends Block {
/*    */   public static final MapCodec<BulbBlock> CODEC = createCodec(BulbBlock::new);
/*    */   
/*    */   protected MapCodec<? extends BulbBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   public static final BooleanProperty POWERED = Properties.POWERED; public static final BooleanProperty LIT = Properties.LIT;
/*    */   public BulbBlock(AbstractBlock.Settings settings) {
/* 26 */     super(settings);
/* 27 */     setDefaultState((BlockState)((BlockState)getDefaultState().with((Property)LIT, Boolean.valueOf(false))).with((Property)POWERED, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 32 */     if (oldState.getBlock() != state.getBlock() && world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 33 */       update(state, serverWorld, pos); }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 39 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 40 */       update(state, serverWorld, pos); }
/*    */   
/*    */   }
/*    */   
/*    */   public void update(BlockState state, ServerWorld world, BlockPos pos) {
/* 45 */     boolean bl = world.isReceivingRedstonePower(pos);
/* 46 */     if (bl == ((Boolean)state.get((Property)POWERED)).booleanValue())
/* 47 */       return;  BlockState blockState = state;
/* 48 */     if (!((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 49 */       blockState = (BlockState)blockState.cycle((Property)LIT);
/* 50 */       world.playSound(null, pos, ((Boolean)blockState.get((Property)LIT)).booleanValue() ? SoundEvents.BLOCK_COPPER_BULB_TURN_ON : SoundEvents.BLOCK_COPPER_BULB_TURN_OFF, SoundCategory.BLOCKS);
/*    */     } 
/*    */     
/* 53 */     world.setBlockState(pos, (BlockState)blockState.with((Property)POWERED, Boolean.valueOf(bl)), 3);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 59 */     builder.add(new Property[] { (Property)LIT, (Property)POWERED });
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean hasComparatorOutput(BlockState state) {
/* 64 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 69 */     return ((Boolean)world.getBlockState(pos).get((Property)LIT)).booleanValue() ? 15 : 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BulbBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */