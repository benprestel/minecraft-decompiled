/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.SkullBlockEntity;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class AbstractSkullBlock extends BlockWithEntity {
/*    */   public static final BooleanProperty POWERED = Properties.POWERED;
/*    */   
/*    */   public AbstractSkullBlock(SkullBlock.SkullType type, AbstractBlock.Settings settings) {
/* 23 */     super(settings);
/* 24 */     this.type = type;
/* 25 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)POWERED, Boolean.valueOf(false)));
/*    */   }
/*    */   
/*    */   private final SkullBlock.SkullType type;
/*    */   
/*    */   protected abstract MapCodec<? extends AbstractSkullBlock> getCodec();
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 33 */     return (BlockEntity)new SkullBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 39 */     if (world.isClient) {
/* 40 */       boolean bl = (state.isOf(Blocks.DRAGON_HEAD) || state.isOf(Blocks.DRAGON_WALL_HEAD) || state.isOf(Blocks.PIGLIN_HEAD) || state.isOf(Blocks.PIGLIN_WALL_HEAD));
/* 41 */       if (bl) {
/* 42 */         return validateTicker(type, BlockEntityType.SKULL, SkullBlockEntity::tick);
/*    */       }
/*    */     } 
/*    */     
/* 46 */     return null;
/*    */   }
/*    */   
/*    */   public SkullBlock.SkullType getSkullType() {
/* 50 */     return this.type;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 55 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 60 */     builder.add(new Property[] { (Property)POWERED });
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 65 */     return (BlockState)getDefaultState().with((Property)POWERED, Boolean.valueOf(ctx.getWorld().isReceivingRedstonePower(ctx.getBlockPos())));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 70 */     if (world.isClient)
/* 71 */       return;  boolean bl = world.isReceivingRedstonePower(pos);
/* 72 */     if (bl != ((Boolean)state.get((Property)POWERED)).booleanValue())
/* 73 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(bl)), 2); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractSkullBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */