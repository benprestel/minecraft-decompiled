/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.screen.CartographyTableScreenHandler;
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
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CartographyTableBlock extends Block {
/*    */   public static final MapCodec<CartographyTableBlock> CODEC = createCodec(CartographyTableBlock::new);
/*    */   
/*    */   public MapCodec<CartographyTableBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   private static final Text TITLE = (Text)Text.translatable("container.cartography_table");
/*    */   public CartographyTableBlock(AbstractBlock.Settings settings) {
/* 27 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 32 */     if (!world.isClient) {
/* 33 */       player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
/* 34 */       player.incrementStat(Stats.INTERACT_WITH_CARTOGRAPHY_TABLE);
/*    */     } 
/*    */     
/* 37 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/* 44 */     return (NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, inventory, player) -> new CartographyTableScreenHandler(syncId, inventory, ScreenHandlerContext.create(world, blockPos)), TITLE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CartographyTableBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */