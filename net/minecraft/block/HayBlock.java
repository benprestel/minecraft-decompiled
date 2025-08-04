/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class HayBlock
/*    */   extends PillarBlock {
/*    */   public MapCodec<HayBlock> getCodec() {
/* 14 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<HayBlock> CODEC = createCodec(HayBlock::new);
/*    */   public HayBlock(AbstractBlock.Settings settings) {
/* 18 */     super(settings);
/* 19 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AXIS, (Comparable)Direction.Axis.Y));
/*    */   }
/*    */ 
/*    */   
/*    */   public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/* 24 */     entity.handleFallDamage(fallDistance, 0.2F, world.getDamageSources().fall());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\HayBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */