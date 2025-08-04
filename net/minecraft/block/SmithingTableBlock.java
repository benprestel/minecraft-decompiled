/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.screen.ScreenHandlerContext;
/*    */ import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
/*    */ import net.minecraft.screen.SmithingScreenHandler;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SmithingTableBlock extends CraftingTableBlock {
/*    */   public static final MapCodec<SmithingTableBlock> CODEC = createCodec(SmithingTableBlock::new);
/*    */   
/*    */   public MapCodec<SmithingTableBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   private static final Text SCREEN_TITLE = (Text)Text.translatable("container.upgrade");
/*    */   public SmithingTableBlock(AbstractBlock.Settings settings) {
/* 26 */     super(settings);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/* 32 */     return (NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, inventory, player) -> new SmithingScreenHandler(syncId, inventory, ScreenHandlerContext.create(world, blockPos)), SCREEN_TITLE);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 38 */     if (!world.isClient) {
/* 39 */       player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
/* 40 */       player.incrementStat(Stats.INTERACT_WITH_SMITHING_TABLE);
/*    */     } 
/*    */     
/* 43 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SmithingTableBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */