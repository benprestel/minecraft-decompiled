/*     */ package net.minecraft.enchantment.effect.entity;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum PositionSourceType
/*     */   implements StringIdentifiable
/*     */ {
/*     */   ENTITY_POSITION, BOUNDING_BOX;
/*     */   public static final Codec<PositionSourceType> CODEC;
/*     */   private final String id;
/*     */   private final CoordinateSource coordinateSource;
/*     */   
/*     */   static {
/* 101 */     ENTITY_POSITION = new PositionSourceType("ENTITY_POSITION", 0, "entity_position", (entityPosition, boundingBoxCenter, boundingBoxSize, random) -> entityPosition);
/*     */     
/* 103 */     BOUNDING_BOX = new PositionSourceType("BOUNDING_BOX", 1, "in_bounding_box", (entityPosition, boundingBoxCenter, boundingBoxSize, random) -> boundingBoxCenter + (random.nextDouble() - 0.5D) * boundingBoxSize); } static { CODEC = (Codec<PositionSourceType>)StringIdentifiable.createCodec(PositionSourceType::values); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   PositionSourceType(String id, CoordinateSource coordinateSource) {
/* 113 */     this.id = id;
/* 114 */     this.coordinateSource = coordinateSource;
/*     */   }
/*     */   
/*     */   public double getCoordinate(double entityPosition, double boundingBoxCenter, float boundingBoxSize, Random random) {
/* 118 */     return this.coordinateSource.getCoordinate(entityPosition, boundingBoxCenter, boundingBoxSize, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 123 */     return this.id;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface CoordinateSource {
/*     */     double getCoordinate(double param2Double1, double param2Double2, float param2Float, Random param2Random);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\SpawnParticlesEnchantmentEffect$PositionSourceType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */