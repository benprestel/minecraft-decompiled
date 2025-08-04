/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class AmethystBlock extends Block {
/*    */   public static final MapCodec<AmethystBlock> CODEC = createCodec(AmethystBlock::new);
/*    */   
/*    */   public MapCodec<? extends AmethystBlock> getCodec() {
/* 16 */     return CODEC;
/*    */   }
/*    */   
/*    */   public AmethystBlock(AbstractBlock.Settings settings) {
/* 20 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 25 */     if (!world.isClient) {
/* 26 */       BlockPos blockPos = hit.getBlockPos();
/* 27 */       world.playSound(null, blockPos, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.BLOCKS, 1.0F, 0.5F + world.random.nextFloat() * 1.2F);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AmethystBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */