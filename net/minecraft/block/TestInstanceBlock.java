/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.TestInstanceBlockEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class TestInstanceBlock extends BlockWithEntity implements OperatorBlock {
/*    */   public static final MapCodec<TestInstanceBlock> CODEC = createCodec(TestInstanceBlock::new);
/*    */   
/*    */   public TestInstanceBlock(AbstractBlock.Settings settings) {
/* 17 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 23 */     return (BlockEntity)new TestInstanceBlockEntity(pos, state);
/*    */   }
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*    */     TestInstanceBlockEntity testInstanceBlockEntity;
/* 28 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof TestInstanceBlockEntity) { testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity;
/*    */ 
/*    */ 
/*    */       
/*    */        }
/*    */     
/*    */     else
/*    */     
/*    */     { 
/*    */ 
/*    */       
/* 39 */       return (ActionResult)ActionResult.PASS; }
/*    */     
/*    */     if (!player.isCreativeLevelTwoOp())
/*    */       return (ActionResult)ActionResult.PASS; 
/*    */     if ((player.getWorld()).isClient)
/*    */       player.openTestInstanceBlockScreen(testInstanceBlockEntity); 
/* 45 */     return (ActionResult)ActionResult.SUCCESS; } protected MapCodec<TestInstanceBlock> getCodec() { return CODEC; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TestInstanceBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */