/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class WallWitherSkullBlock extends WallSkullBlock {
/*    */   public static final MapCodec<WallWitherSkullBlock> CODEC = createCodec(WallWitherSkullBlock::new);
/*    */   
/*    */   public MapCodec<WallWitherSkullBlock> getCodec() {
/* 15 */     return CODEC;
/*    */   }
/*    */   
/*    */   public WallWitherSkullBlock(AbstractBlock.Settings settings) {
/* 19 */     super(SkullBlock.Type.WITHER_SKELETON, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
/* 24 */     WitherSkullBlock.onPlaced(world, pos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallWitherSkullBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */