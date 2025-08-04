/*    */ package net.minecraft.data.tag.vanilla;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.ValueLookupTagProvider;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ 
/*    */ public class VanillaFluidTagProvider extends ValueLookupTagProvider<Fluid> {
/*    */   public VanillaFluidTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 14 */     super(output, RegistryKeys.FLUID, registriesFuture, fluid -> fluid.getRegistryEntry().registryKey());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 19 */     builder(FluidTags.WATER).add((Object[])new Fluid[] { (Fluid)Fluids.WATER, (Fluid)Fluids.FLOWING_WATER });
/* 20 */     builder(FluidTags.LAVA).add((Object[])new Fluid[] { (Fluid)Fluids.LAVA, (Fluid)Fluids.FLOWING_LAVA });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaFluidTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */