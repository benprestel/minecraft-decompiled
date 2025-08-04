/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class FletchingTableBlock extends CraftingTableBlock {
/*    */   public static final MapCodec<FletchingTableBlock> CODEC = createCodec(FletchingTableBlock::new);
/*    */   
/*    */   public MapCodec<FletchingTableBlock> getCodec() {
/* 15 */     return CODEC;
/*    */   }
/*    */   
/*    */   public FletchingTableBlock(AbstractBlock.Settings settings) {
/* 19 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 24 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FletchingTableBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */