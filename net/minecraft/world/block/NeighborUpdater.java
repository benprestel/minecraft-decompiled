/*    */ package net.minecraft.world.block;
/*    */ 
/*    */ import java.util.Locale;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.crash.CrashException;
/*    */ import net.minecraft.util.crash.CrashReport;
/*    */ import net.minecraft.util.crash.CrashReportSection;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.HeightLimitView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public interface NeighborUpdater
/*    */ {
/*    */   public static final Direction[] UPDATE_ORDER = new Direction[] { Direction.WEST, Direction.EAST, Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH };
/*    */   
/*    */   void replaceWithStateForNeighborUpdate(Direction paramDirection, BlockState paramBlockState, BlockPos paramBlockPos1, BlockPos paramBlockPos2, int paramInt1, int paramInt2);
/*    */   
/*    */   default void updateNeighbors(BlockPos pos, Block sourceBlock, @Nullable Direction except, @Nullable WireOrientation orientation) {
/* 28 */     for (Direction direction : UPDATE_ORDER) {
/* 29 */       if (direction != except) {
/* 30 */         updateNeighbor(pos.offset(direction), sourceBlock, null);
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   void updateNeighbor(BlockPos paramBlockPos, Block paramBlock, @Nullable WireOrientation paramWireOrientation);
/*    */   
/*    */   static void replaceWithStateForNeighborUpdate(WorldAccess world, Direction direction, BlockPos pos, BlockPos neighborPos, BlockState neighborState, int flags, int maxUpdateDepth) {
/* 38 */     BlockState blockState = world.getBlockState(pos);
/* 39 */     if ((flags & 0x80) != 0 && blockState.isOf(Blocks.REDSTONE_WIRE))
/* 40 */       return;  BlockState blockState2 = blockState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, pos, direction, neighborPos, neighborState, world.getRandom());
/* 41 */     Block.replace(blockState, blockState2, world, pos, flags, maxUpdateDepth);
/*    */   }
/*    */   void updateNeighbor(BlockState paramBlockState, BlockPos paramBlockPos, Block paramBlock, @Nullable WireOrientation paramWireOrientation, boolean paramBoolean);
/*    */   
/*    */   static void tryNeighborUpdate(World world, BlockState state, BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation, boolean notify) {
/*    */     try {
/* 47 */       state.neighborUpdate(world, pos, sourceBlock, orientation, notify);
/* 48 */     } catch (Throwable throwable) {
/* 49 */       CrashReport crashReport = CrashReport.create(throwable, "Exception while updating neighbours");
/* 50 */       CrashReportSection crashReportSection = crashReport.addElement("Block being updated");
/* 51 */       crashReportSection.add("Source block type", () -> {
/*    */ 
/*    */ 
/*    */             
/*    */             try {
/*    */               
/*    */               return String.format(Locale.ROOT, "ID #%s (%s // %s)", new Object[] { Registries.BLOCK.getId(block), block.getTranslationKey(), block.getClass().getCanonicalName() });
/* 58 */             } catch (Throwable throwable) {
/*    */               return "ID #" + String.valueOf(Registries.BLOCK.getId(block));
/*    */             } 
/*    */           });
/*    */       
/* 63 */       CrashReportSection.addBlockInfo(crashReportSection, (HeightLimitView)world, pos, state);
/* 64 */       throw new CrashException(crashReport);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\NeighborUpdater.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */