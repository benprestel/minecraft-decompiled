/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.CalibratedSculkSensorBlockEntity;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.Vibrations;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CalibratedSculkSensorBlock extends SculkSensorBlock {
/*    */   public static final MapCodec<CalibratedSculkSensorBlock> CODEC = createCodec(CalibratedSculkSensorBlock::new);
/*    */   
/*    */   public MapCodec<CalibratedSculkSensorBlock> getCodec() {
/* 27 */     return CODEC;
/*    */   }
/*    */   public static final EnumProperty<Direction> FACING = Properties.HORIZONTAL_FACING;
/*    */   public CalibratedSculkSensorBlock(AbstractBlock.Settings settings) {
/* 31 */     super(settings);
/* 32 */     setDefaultState((BlockState)getDefaultState().with((Property)FACING, (Comparable)Direction.NORTH));
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 38 */     return (BlockEntity)new CalibratedSculkSensorBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 44 */     if (!world.isClient)
/*    */     {
/*    */ 
/*    */       
/* 48 */       return validateTicker(type, BlockEntityType.CALIBRATED_SCULK_SENSOR, (worldx, pos, statex, blockEntity) -> Vibrations.Ticker.tick(worldx, blockEntity.getVibrationListenerData(), blockEntity.getVibrationCallback()));
/*    */     }
/* 50 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 56 */     return (BlockState)super.getPlacementState(ctx).with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing());
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 61 */     return (direction != state.get((Property)FACING)) ? super.getWeakRedstonePower(state, world, pos, direction) : 0;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 66 */     super.appendProperties(builder);
/* 67 */     builder.add(new Property[] { (Property)FACING });
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState rotate(BlockState state, BlockRotation rotation) {
/* 72 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState mirror(BlockState state, BlockMirror mirror) {
/* 77 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCooldownTime() {
/* 82 */     return 10;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CalibratedSculkSensorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */