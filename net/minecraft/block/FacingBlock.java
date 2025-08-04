/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public abstract class FacingBlock extends Block {
/*    */   public static final EnumProperty<Direction> FACING = Properties.FACING;
/*    */   
/*    */   protected FacingBlock(AbstractBlock.Settings settings) {
/* 12 */     super(settings);
/*    */   }
/*    */   
/*    */   protected abstract MapCodec<? extends FacingBlock> getCodec();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FacingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */