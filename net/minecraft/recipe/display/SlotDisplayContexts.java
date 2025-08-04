/*    */ package net.minecraft.recipe.display;
/*    */ 
/*    */ import net.minecraft.item.FuelRegistry;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.context.ContextParameterMap;
/*    */ import net.minecraft.util.context.ContextType;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SlotDisplayContexts {
/*    */   public static final ContextParameter<FuelRegistry> FUEL_REGISTRY = ContextParameter.of("fuel_values");
/*    */   public static final ContextParameter<RegistryWrapper.WrapperLookup> REGISTRIES = ContextParameter.of("registries");
/*    */   public static final ContextType CONTEXT_TYPE = (new ContextType.Builder()).allow(FUEL_REGISTRY).allow(REGISTRIES).build();
/*    */   
/*    */   public static ContextParameterMap createParameters(World world) {
/* 16 */     return (new ContextParameterMap.Builder()).add(FUEL_REGISTRY, world.getFuelRegistry()).add(REGISTRIES, world.getRegistryManager()).build(CONTEXT_TYPE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\SlotDisplayContexts.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */