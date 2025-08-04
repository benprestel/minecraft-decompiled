/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface StructureWorldAccess
/*    */   extends ServerWorldAccess
/*    */ {
/*    */   long getSeed();
/*    */   
/*    */   default boolean isValidForSetBlock(BlockPos pos) {
/* 15 */     return true;
/*    */   }
/*    */   
/*    */   default void setCurrentlyGeneratingStructureName(@Nullable Supplier<String> structureName) {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\StructureWorldAccess.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */