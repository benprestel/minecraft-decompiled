/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class BlockStateRaycastContext {
/*    */   private final Vec3d start;
/*    */   private final Vec3d end;
/*    */   private final Predicate<BlockState> statePredicate;
/*    */   
/*    */   public BlockStateRaycastContext(Vec3d start, Vec3d end, Predicate<BlockState> statePredicate) {
/* 13 */     this.start = start;
/* 14 */     this.end = end;
/* 15 */     this.statePredicate = statePredicate;
/*    */   }
/*    */   
/*    */   public Vec3d getEnd() {
/* 19 */     return this.end;
/*    */   }
/*    */   
/*    */   public Vec3d getStart() {
/* 23 */     return this.start;
/*    */   }
/*    */   
/*    */   public Predicate<BlockState> getStatePredicate() {
/* 27 */     return this.statePredicate;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\BlockStateRaycastContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */