/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum FluidHandling
/*    */ {
/* 52 */   NONE(state -> false), SOURCE_ONLY(FluidState::isStill), ANY(FluidState::isStill), WATER(FluidState::isStill);
/*    */   static {
/* 54 */     ANY = new FluidHandling("ANY", 2, state -> !state.isEmpty());
/* 55 */     WATER = new FluidHandling("WATER", 3, state -> state.isIn(FluidTags.WATER));
/*    */   }
/*    */   private final Predicate<FluidState> predicate;
/*    */   
/*    */   FluidHandling(Predicate<FluidState> predicate) {
/* 60 */     this.predicate = predicate;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean handled(FluidState state) {
/* 86 */     return this.predicate.test(state);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\RaycastContext$FluidHandling.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */