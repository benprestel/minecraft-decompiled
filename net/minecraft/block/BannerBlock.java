/*    */ package net.minecraft.block;
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.RotationPropertyHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class BannerBlock extends AbstractBannerBlock {
/* 25 */   public static final IntProperty ROTATION = Properties.ROTATION; public static final MapCodec<BannerBlock> CODEC; private static final Map<DyeColor, Block> COLORED_BANNERS = Maps.newHashMap(); private static final VoxelShape SHAPE = Block.createColumnShape(8.0D, 0.0D, 16.0D); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DyeColor.CODEC.fieldOf("color").forGetter(AbstractBannerBlock::getColor), (App)createSettingsCodec()).apply((Applicative)instance, BannerBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<BannerBlock> getCodec() {
/* 33 */     return CODEC;
/*    */   }
/*    */   
/*    */   public BannerBlock(DyeColor dyeColor, AbstractBlock.Settings settings) {
/* 37 */     super(dyeColor, settings);
/* 38 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)ROTATION, Integer.valueOf(0)));
/* 39 */     COLORED_BANNERS.put(dyeColor, this);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 44 */     return world.getBlockState(pos.down()).isSolid();
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 49 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 54 */     return (BlockState)getDefaultState().with((Property)ROTATION, Integer.valueOf(RotationPropertyHelper.fromYaw(ctx.getPlayerYaw() + 180.0F)));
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
/*    */   
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 68 */     if (direction == Direction.DOWN && !state.canPlaceAt(world, pos))
/* 69 */       return Blocks.AIR.getDefaultState(); 
/* 70 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 75 */     return (BlockState)state.with((Property)ROTATION, Integer.valueOf(rotation.rotate(((Integer)state.get((Property)ROTATION)).intValue(), 16)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 80 */     return (BlockState)state.with((Property)ROTATION, Integer.valueOf(mirror.mirror(((Integer)state.get((Property)ROTATION)).intValue(), 16)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 85 */     builder.add(new Property[] { (Property)ROTATION });
/*    */   }
/*    */   
/*    */   public static Block getForColor(DyeColor color) {
/* 89 */     return COLORED_BANNERS.getOrDefault(color, Blocks.WHITE_BANNER);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BannerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */