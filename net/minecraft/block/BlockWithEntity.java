/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BlockWithEntity
/*    */   extends Block
/*    */   implements BlockEntityProvider
/*    */ {
/*    */   protected BlockWithEntity(AbstractBlock.Settings settings) {
/* 24 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends BlockWithEntity> getCodec();
/*    */ 
/*    */   
/*    */   protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) {
/* 32 */     super.onSyncedBlockEvent(state, world, pos, type, data);
/* 33 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 34 */     return (blockEntity == null) ? false : blockEntity.onSyncedBlockEvent(type, data);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/* 40 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 41 */     return (blockEntity instanceof NamedScreenHandlerFactory) ? (NamedScreenHandlerFactory)blockEntity : null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected static <E extends BlockEntity, A extends BlockEntity> BlockEntityTicker<A> validateTicker(BlockEntityType<A> givenType, BlockEntityType<E> expectedType, BlockEntityTicker<? super E> ticker) {
/* 51 */     return (expectedType == givenType) ? (BlockEntityTicker)ticker : null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BlockWithEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */