/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.ChestBlockEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class AbstractChestBlock<E extends BlockEntity> extends BlockWithEntity {
/*    */   protected final Supplier<BlockEntityType<? extends E>> entityTypeRetriever;
/*    */   
/*    */   protected AbstractChestBlock(AbstractBlock.Settings settings, Supplier<BlockEntityType<? extends E>> entityTypeRetriever) {
/* 15 */     super(settings);
/* 16 */     this.entityTypeRetriever = entityTypeRetriever;
/*    */   }
/*    */   
/*    */   protected abstract MapCodec<? extends AbstractChestBlock<E>> getCodec();
/*    */   
/*    */   public abstract DoubleBlockProperties.PropertySource<? extends ChestBlockEntity> getBlockEntitySource(BlockState paramBlockState, World paramWorld, BlockPos paramBlockPos, boolean paramBoolean);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractChestBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */