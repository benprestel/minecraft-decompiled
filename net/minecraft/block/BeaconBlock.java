/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BeaconBlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BeaconBlock
/*    */   extends BlockWithEntity implements Stainable {
/*    */   public MapCodec<BeaconBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<BeaconBlock> CODEC = createCodec(BeaconBlock::new);
/*    */   public BeaconBlock(AbstractBlock.Settings settings) {
/* 26 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public DyeColor getColor() {
/* 31 */     return DyeColor.WHITE;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 36 */     return (BlockEntity)new BeaconBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 42 */     return validateTicker(type, BlockEntityType.BEACON, BeaconBlockEntity::tick);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 47 */     if (!world.isClient) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BeaconBlockEntity) { BeaconBlockEntity beaconBlockEntity = (BeaconBlockEntity)blockEntity;
/* 48 */         player.openHandledScreen((NamedScreenHandlerFactory)beaconBlockEntity);
/* 49 */         player.incrementStat(Stats.INTERACT_WITH_BEACON); }
/*    */        }
/*    */     
/* 52 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BeaconBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */