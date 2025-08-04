/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BiomeTags;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.biome.Biome;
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
/*    */ public class SheepColors
/*    */ {
/*    */   private static final SpawnConfig TEMPERATE = new SpawnConfig(createCombinedSelector(poolBuilder().add(createSingleSelector(DyeColor.BLACK), 5).add(createSingleSelector(DyeColor.GRAY), 5).add(createSingleSelector(DyeColor.LIGHT_GRAY), 5).add(createSingleSelector(DyeColor.BROWN), 3).add(createDefaultSelector(DyeColor.WHITE), 82).build()));
/*    */   private static final SpawnConfig WARM = new SpawnConfig(createCombinedSelector(poolBuilder().add(createSingleSelector(DyeColor.GRAY), 5).add(createSingleSelector(DyeColor.LIGHT_GRAY), 5).add(createSingleSelector(DyeColor.WHITE), 5).add(createSingleSelector(DyeColor.BLACK), 3).add(createDefaultSelector(DyeColor.BROWN), 82).build()));
/*    */   private static final SpawnConfig COLD = new SpawnConfig(createCombinedSelector(poolBuilder().add(createSingleSelector(DyeColor.LIGHT_GRAY), 5).add(createSingleSelector(DyeColor.GRAY), 5).add(createSingleSelector(DyeColor.WHITE), 5).add(createSingleSelector(DyeColor.BROWN), 3).add(createDefaultSelector(DyeColor.BLACK), 82).build()));
/*    */   
/*    */   private static ColorSelector createDefaultSelector(DyeColor color) {
/* 46 */     return createCombinedSelector(poolBuilder().add(createSingleSelector(color), 499).add(createSingleSelector(DyeColor.PINK), 1).build());
/*    */   }
/*    */   
/*    */   public static DyeColor select(RegistryEntry<Biome> biome, Random random) {
/* 50 */     SpawnConfig spawnConfig = getSpawnConfig(biome);
/* 51 */     return spawnConfig.colors().get(random);
/*    */   }
/*    */   
/*    */   private static SpawnConfig getSpawnConfig(RegistryEntry<Biome> biome) {
/* 55 */     if (biome.isIn(BiomeTags.SPAWNS_WARM_VARIANT_FARM_ANIMALS)) {
/* 56 */       return WARM;
/*    */     }
/* 58 */     return biome.isIn(BiomeTags.SPAWNS_COLD_VARIANT_FARM_ANIMALS) ? COLD : TEMPERATE;
/*    */   }
/*    */ 
/*    */   
/*    */   private static ColorSelector createCombinedSelector(Pool<ColorSelector> pool) {
/* 63 */     if (pool.isEmpty()) {
/* 64 */       throw new IllegalArgumentException("List must be non-empty");
/*    */     }
/* 66 */     return random -> ((ColorSelector)pool.get(random)).get(random);
/*    */   }
/*    */ 
/*    */   
/*    */   private static ColorSelector createSingleSelector(DyeColor color) {
/* 71 */     return random -> dyeColor;
/*    */   }
/*    */   
/*    */   private static Pool.Builder<ColorSelector> poolBuilder() {
/* 75 */     return Pool.builder();
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   private static interface ColorSelector {
/*    */     DyeColor get(Random param1Random);
/*    */   }
/*    */   
/*    */   private static final class SpawnConfig extends Record {
/*    */     private final SheepColors.ColorSelector colors;
/*    */     
/*    */     SpawnConfig(SheepColors.ColorSelector colorSelector) {
/*    */       this.colors = colorSelector;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/passive/SheepColors$SpawnConfig;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/passive/SheepColors$SpawnConfig;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/passive/SheepColors$SpawnConfig;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/passive/SheepColors$SpawnConfig;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/passive/SheepColors$SpawnConfig;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/entity/passive/SheepColors$SpawnConfig;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public SheepColors.ColorSelector colors() {
/*    */       return this.colors;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SheepColors.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */