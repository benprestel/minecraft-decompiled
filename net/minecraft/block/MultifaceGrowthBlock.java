/*   */ package net.minecraft.block;
/*   */ 
/*   */ import com.mojang.serialization.MapCodec;
/*   */ 
/*   */ public abstract class MultifaceGrowthBlock extends MultifaceBlock {
/*   */   public MultifaceGrowthBlock(AbstractBlock.Settings settings) {
/* 7 */     super(settings);
/*   */   }
/*   */   
/*   */   public abstract MapCodec<? extends MultifaceGrowthBlock> getCodec();
/*   */   
/*   */   public abstract MultifaceGrower getGrower();
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MultifaceGrowthBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */