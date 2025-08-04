/*    */ package net.minecraft.fluid;
/*    */ 
/*    */ import com.google.common.collect.UnmodifiableIterator;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Fluids
/*    */ {
/*    */   private static <T extends Fluid> T register(String id, T value) {
/* 14 */     return (T)Registry.register((Registry)Registries.FLUID, id, value);
/*    */   }
/*    */ 
/*    */   
/* 18 */   public static final Fluid EMPTY = register("empty", new EmptyFluid()); public static final FlowableFluid FLOWING_WATER = register("flowing_water", new WaterFluid.Flowing()), WATER = register("water", new WaterFluid.Still()), FLOWING_LAVA = register("flowing_lava", new LavaFluid.Flowing()), LAVA = register("lava", new LavaFluid.Still()); static { for (Fluid fluid : Registries.FLUID) {
/* 19 */       for (UnmodifiableIterator<FluidState> unmodifiableIterator = fluid.getStateManager().getStates().iterator(); unmodifiableIterator.hasNext(); ) { FluidState fluidState = unmodifiableIterator.next();
/* 20 */         Fluid.STATE_IDS.add(fluidState); }
/*    */     
/*    */     }  }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\fluid\Fluids.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */