/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.screen.CraftingScreenHandler;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.screen.ScreenHandlerContext;
/*    */ import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class CraftingTableBlock extends Block {
/*    */   public static final MapCodec<CraftingTableBlock> CODEC = createCodec(CraftingTableBlock::new);
/*    */   
/*    */   public MapCodec<? extends CraftingTableBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   private static final Text TITLE = (Text)Text.translatable("container.crafting");
/*    */   public CraftingTableBlock(AbstractBlock.Settings settings) {
/* 26 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 31 */     if (!world.isClient) {
/* 32 */       player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
/* 33 */       player.incrementStat(Stats.INTERACT_WITH_CRAFTING_TABLE);
/*    */     } 
/*    */     
/* 36 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/* 42 */     return (NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, inventory, player) -> new CraftingScreenHandler(syncId, inventory, ScreenHandlerContext.create(world, blockPos)), TITLE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CraftingTableBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */