/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.block.entity.BannerBlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public abstract class AbstractBannerBlock extends BlockWithEntity {
/*    */   private final DyeColor color;
/*    */   
/*    */   protected AbstractBannerBlock(DyeColor color, AbstractBlock.Settings settings) {
/* 15 */     super(settings);
/* 16 */     this.color = color;
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends AbstractBannerBlock> getCodec();
/*    */ 
/*    */   
/*    */   public boolean canMobSpawnInside(BlockState state) {
/* 24 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 29 */     return (BlockEntity)new BannerBlockEntity(pos, state, this.color);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 34 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BannerBlockEntity) { BannerBlockEntity bannerBlockEntity = (BannerBlockEntity)blockEntity;
/* 35 */       return bannerBlockEntity.getPickStack(); }
/* 36 */      return super.getPickStack(world, pos, state, includeData);
/*    */   }
/*    */   
/*    */   public DyeColor getColor() {
/* 40 */     return this.color;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractBannerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */