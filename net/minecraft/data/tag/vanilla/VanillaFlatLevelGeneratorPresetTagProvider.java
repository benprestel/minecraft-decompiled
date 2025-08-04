/*    */ package net.minecraft.data.tag.vanilla;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.FlatLevelGeneratorPresetTags;
/*    */ import net.minecraft.world.gen.FlatLevelGeneratorPreset;
/*    */ import net.minecraft.world.gen.FlatLevelGeneratorPresets;
/*    */ 
/*    */ public class VanillaFlatLevelGeneratorPresetTagProvider extends SimpleTagProvider<FlatLevelGeneratorPreset> {
/*    */   public VanillaFlatLevelGeneratorPresetTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 14 */     super(output, RegistryKeys.FLAT_LEVEL_GENERATOR_PRESET, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 19 */     builder(FlatLevelGeneratorPresetTags.VISIBLE)
/* 20 */       .add(FlatLevelGeneratorPresets.CLASSIC_FLAT)
/* 21 */       .add(FlatLevelGeneratorPresets.TUNNELERS_DREAM)
/* 22 */       .add(FlatLevelGeneratorPresets.WATER_WORLD)
/* 23 */       .add(FlatLevelGeneratorPresets.OVERWORLD)
/* 24 */       .add(FlatLevelGeneratorPresets.SNOWY_KINGDOM)
/* 25 */       .add(FlatLevelGeneratorPresets.BOTTOMLESS_PIT)
/* 26 */       .add(FlatLevelGeneratorPresets.DESERT)
/* 27 */       .add(FlatLevelGeneratorPresets.REDSTONE_READY)
/* 28 */       .add(FlatLevelGeneratorPresets.THE_VOID);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaFlatLevelGeneratorPresetTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */