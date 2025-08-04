/*    */ package net.minecraft.data.tag.vanilla;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.WorldPresetTags;
/*    */ import net.minecraft.world.gen.WorldPreset;
/*    */ import net.minecraft.world.gen.WorldPresets;
/*    */ 
/*    */ public class VanillaWorldPresetTagProvider extends SimpleTagProvider<WorldPreset> {
/*    */   public VanillaWorldPresetTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 14 */     super(output, RegistryKeys.WORLD_PRESET, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 19 */     builder(WorldPresetTags.NORMAL)
/* 20 */       .add(WorldPresets.DEFAULT)
/* 21 */       .add(WorldPresets.FLAT)
/* 22 */       .add(WorldPresets.LARGE_BIOMES)
/* 23 */       .add(WorldPresets.AMPLIFIED)
/* 24 */       .add(WorldPresets.SINGLE_BIOME_SURFACE);
/* 25 */     builder(WorldPresetTags.EXTENDED).addTag(WorldPresetTags.NORMAL).add(WorldPresets.DEBUG_ALL_BLOCK_STATES);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaWorldPresetTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */