/*    */ package net.minecraft.world.gen.chunk;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.world.HeightLimitView;
/*    */ import net.minecraft.world.biome.source.BiomeCoords;
/*    */ import net.minecraft.world.dimension.DimensionType;
/*    */ 
/*    */ public final class GenerationShapeConfig extends Record {
/*    */   private final int minimumY;
/*    */   private final int height;
/*    */   private final int horizontalSize;
/*    */   private final int verticalSize;
/*    */   public static final Codec<GenerationShapeConfig> CODEC;
/* 19 */   protected static final GenerationShapeConfig SURFACE = create(-64, 384, 1, 2), NETHER = create(0, 128, 1, 2), END = create(0, 128, 2, 1), CAVES = create(-64, 192, 1, 2), FLOATING_ISLANDS = create(0, 256, 2, 1); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(DimensionType.MIN_HEIGHT, DimensionType.MAX_COLUMN_HEIGHT).fieldOf("min_y").forGetter(GenerationShapeConfig::minimumY), (App)Codec.intRange(0, DimensionType.MAX_HEIGHT).fieldOf("height").forGetter(GenerationShapeConfig::height), (App)Codec.intRange(1, 4).fieldOf("size_horizontal").forGetter(GenerationShapeConfig::horizontalSize), (App)Codec.intRange(1, 4).fieldOf("size_vertical").forGetter(GenerationShapeConfig::verticalSize)).apply((Applicative)instance, GenerationShapeConfig::new)).comapFlatMap(GenerationShapeConfig::checkHeight, Function.identity()); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static DataResult<GenerationShapeConfig> checkHeight(GenerationShapeConfig config) {
/* 29 */     if (config.minimumY() + config.height() > DimensionType.MAX_COLUMN_HEIGHT + 1)
/* 30 */       return DataResult.error(() -> "min_y + height cannot be higher than: " + DimensionType.MAX_COLUMN_HEIGHT + 1); 
/* 31 */     if (config.height() % 16 != 0) {
/* 32 */       return DataResult.error(() -> "height has to be a multiple of 16");
/*    */     }
/* 34 */     return (config.minimumY() % 16 != 0) ? DataResult.error(() -> "min_y has to be a multiple of 16") : DataResult.success(config);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GenerationShapeConfig create(int minimumY, int height, int horizontalSize, int verticalSize) {
/* 39 */     GenerationShapeConfig generationShapeConfig = new GenerationShapeConfig(minimumY, height, horizontalSize, verticalSize);
/* 40 */     checkHeight(generationShapeConfig).error().ifPresent(error -> {
/*    */           throw new IllegalStateException(error.message());
/*    */         });
/* 43 */     return generationShapeConfig;
/*    */   }
/*    */   
/*    */   public int verticalCellBlockCount() {
/* 47 */     return BiomeCoords.toBlock(verticalSize());
/*    */   }
/*    */   
/*    */   public int horizontalCellBlockCount() {
/* 51 */     return BiomeCoords.toBlock(horizontalSize());
/*    */   }
/*    */   
/*    */   public GenerationShapeConfig trimHeight(HeightLimitView world) {
/* 55 */     int i = Math.max(this.minimumY, world.getBottomY());
/* 56 */     int j = Math.min(this.minimumY + this.height, world.getTopYInclusive() + 1) - i;
/* 57 */     return new GenerationShapeConfig(i, j, this.horizontalSize, this.verticalSize);
/*    */   }
/*    */   
/*    */   public GenerationShapeConfig(int minimumY, int height, int i, int j) {
/*    */     this.minimumY = minimumY;
/*    */     this.height = height;
/*    */     this.horizontalSize = i;
/*    */     this.verticalSize = j;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/chunk/GenerationShapeConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/chunk/GenerationShapeConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/chunk/GenerationShapeConfig;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/chunk/GenerationShapeConfig;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/chunk/GenerationShapeConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/chunk/GenerationShapeConfig;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int minimumY() {
/*    */     return this.minimumY;
/*    */   }
/*    */   
/*    */   public int height() {
/*    */     return this.height;
/*    */   }
/*    */   
/*    */   public int horizontalSize() {
/*    */     return this.horizontalSize;
/*    */   }
/*    */   
/*    */   public int verticalSize() {
/*    */     return this.verticalSize;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\GenerationShapeConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */