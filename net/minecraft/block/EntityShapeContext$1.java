/*    */ package net.minecraft.block;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends EntityShapeContext
/*    */ {
/*    */   null(boolean bl, boolean bl2, double d, ItemStack itemStack, Predicate<FluidState> predicate, Entity entity) {
/* 16 */     super(bl, bl2, d, itemStack, predicate, entity);
/*    */   }
/*    */   public boolean isAbove(VoxelShape shape, BlockPos pos, boolean defaultValue) {
/* 19 */     return defaultValue;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EntityShapeContext$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */