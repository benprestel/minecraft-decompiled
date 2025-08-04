/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.ChestBlockEntity;
/*    */ import net.minecraft.block.entity.TrappedChestBlockEntity;
/*    */ import net.minecraft.stat.Stat;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class TrappedChestBlock extends ChestBlock {
/*    */   public static final MapCodec<TrappedChestBlock> CODEC = createCodec(TrappedChestBlock::new);
/*    */   
/*    */   public MapCodec<TrappedChestBlock> getCodec() {
/* 21 */     return CODEC;
/*    */   }
/*    */   
/*    */   public TrappedChestBlock(AbstractBlock.Settings settings) {
/* 25 */     super(() -> BlockEntityType.TRAPPED_CHEST, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 30 */     return (BlockEntity)new TrappedChestBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Stat<Identifier> getOpenStat() {
/* 35 */     return Stats.CUSTOM.getOrCreateStat(Stats.TRIGGER_TRAPPED_CHEST);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean emitsRedstonePower(BlockState state) {
/* 40 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 45 */     return MathHelper.clamp(ChestBlockEntity.getPlayersLookingInChestCount(world, pos), 0, 15);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 50 */     return (direction == Direction.UP) ? state.getWeakRedstonePower(world, pos, direction) : 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TrappedChestBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */