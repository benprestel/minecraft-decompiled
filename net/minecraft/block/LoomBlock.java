/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.screen.LoomScreenHandler;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.screen.ScreenHandlerContext;
/*    */ import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class LoomBlock extends HorizontalFacingBlock {
/*    */   public static final MapCodec<LoomBlock> CODEC = createCodec(LoomBlock::new);
/*    */   
/*    */   public MapCodec<LoomBlock> getCodec() {
/* 24 */     return CODEC;
/*    */   }
/*    */   private static final Text TITLE = (Text)Text.translatable("container.loom");
/*    */   public LoomBlock(AbstractBlock.Settings settings) {
/* 28 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 33 */     if (!world.isClient) {
/* 34 */       player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
/* 35 */       player.incrementStat(Stats.INTERACT_WITH_LOOM);
/*    */     } 
/*    */     
/* 38 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/* 44 */     return (NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, inventory, player) -> new LoomScreenHandler(syncId, inventory, ScreenHandlerContext.create(world, blockPos)), TITLE);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 50 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 55 */     builder.add(new Property[] { (Property)FACING });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LoomBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */