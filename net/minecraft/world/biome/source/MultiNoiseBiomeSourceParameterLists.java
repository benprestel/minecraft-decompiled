/*    */ package net.minecraft.world.biome.source;
/*    */ 
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public class MultiNoiseBiomeSourceParameterLists {
/*    */   public static final RegistryKey<MultiNoiseBiomeSourceParameterList> NETHER = of("nether");
/*    */   public static final RegistryKey<MultiNoiseBiomeSourceParameterList> OVERWORLD = of("overworld");
/*    */   
/*    */   public static void bootstrap(Registerable<MultiNoiseBiomeSourceParameterList> registry) {
/* 15 */     RegistryEntryLookup<Biome> registryEntryLookup = registry.getRegistryLookup(RegistryKeys.BIOME);
/* 16 */     registry.register(NETHER, new MultiNoiseBiomeSourceParameterList(MultiNoiseBiomeSourceParameterList.Preset.NETHER, registryEntryLookup));
/* 17 */     registry.register(OVERWORLD, new MultiNoiseBiomeSourceParameterList(MultiNoiseBiomeSourceParameterList.Preset.OVERWORLD, registryEntryLookup));
/*    */   }
/*    */   
/*    */   private static RegistryKey<MultiNoiseBiomeSourceParameterList> of(String id) {
/* 21 */     return RegistryKey.of(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\MultiNoiseBiomeSourceParameterLists.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */