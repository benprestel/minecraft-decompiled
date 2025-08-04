/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.tag.EnchantmentTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.LightType;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class IceBlock extends TranslucentBlock {
/*    */   public static final MapCodec<IceBlock> CODEC = createCodec(IceBlock::new);
/*    */   
/*    */   public MapCodec<? extends IceBlock> getCodec() {
/* 21 */     return CODEC;
/*    */   }
/*    */   
/*    */   public IceBlock(AbstractBlock.Settings settings) {
/* 25 */     super(settings);
/*    */   }
/*    */   
/*    */   public static BlockState getMeltedState() {
/* 29 */     return Blocks.WATER.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
/* 34 */     super.afterBreak(world, player, pos, state, blockEntity, tool);
/* 35 */     if (!EnchantmentHelper.hasAnyEnchantmentsIn(tool, EnchantmentTags.PREVENTS_ICE_MELTING)) {
/* 36 */       if (world.getDimension().ultrawarm()) {
/* 37 */         world.removeBlock(pos, false);
/*    */         
/*    */         return;
/*    */       } 
/* 41 */       BlockState blockState = world.getBlockState(pos.down());
/* 42 */       if (blockState.blocksMovement() || blockState.isLiquid()) {
/* 43 */         world.setBlockState(pos, getMeltedState());
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 50 */     if (world.getLightLevel(LightType.BLOCK, pos) > 11 - state.getOpacity()) {
/* 51 */       melt(state, (World)world, pos);
/*    */     }
/*    */   }
/*    */   
/*    */   protected void melt(BlockState state, World world, BlockPos pos) {
/* 56 */     if (world.getDimension().ultrawarm()) {
/* 57 */       world.removeBlock(pos, false); return;
/*    */     } 
/* 59 */     world.setBlockState(pos, getMeltedState());
/* 60 */     world.updateNeighbor(pos, getMeltedState().getBlock(), null);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\IceBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */