/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class CaveVinesBodyBlock extends AbstractPlantBlock implements CaveVines {
/*    */   public MapCodec<CaveVinesBodyBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<CaveVinesBodyBlock> CODEC = createCodec(CaveVinesBodyBlock::new);
/*    */   public CaveVinesBodyBlock(AbstractBlock.Settings settings) {
/* 26 */     super(settings, Direction.DOWN, SHAPE, false);
/* 27 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)BERRIES, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected AbstractPlantStemBlock getStem() {
/* 32 */     return (AbstractPlantStemBlock)Blocks.CAVE_VINES;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState copyState(BlockState from, BlockState to) {
/* 37 */     return (BlockState)to.with((Property)BERRIES, from.get((Property)BERRIES));
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 42 */     return new ItemStack((ItemConvertible)Items.GLOW_BERRIES);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 47 */     return CaveVines.pickBerries((Entity)player, state, world, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 52 */     builder.add(new Property[] { (Property)BERRIES });
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 57 */     return !((Boolean)state.get((Property)BERRIES)).booleanValue();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 62 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 67 */     world.setBlockState(pos, (BlockState)state.with((Property)BERRIES, Boolean.valueOf(true)), 2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CaveVinesBodyBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */