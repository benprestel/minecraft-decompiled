/*     */ package net.minecraft.world.gen.chunk.placement;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.util.StringIdentifiable;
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
/*     */ public enum FrequencyReductionMethod
/*     */   implements StringIdentifiable
/*     */ {
/*     */   DEFAULT("default", StructurePlacement::defaultShouldGenerate),
/*     */   LEGACY_TYPE_1("legacy_type_1", StructurePlacement::legacyType1ShouldGenerate),
/*     */   LEGACY_TYPE_2("legacy_type_2", StructurePlacement::legacyType2ShouldGenerate),
/*     */   LEGACY_TYPE_3("legacy_type_3", StructurePlacement::legacyType3ShouldGenerate);
/*     */   public static final Codec<FrequencyReductionMethod> CODEC;
/*     */   private final String name;
/*     */   private final StructurePlacement.GenerationPredicate generationPredicate;
/*     */   
/*     */   FrequencyReductionMethod(String name, StructurePlacement.GenerationPredicate generationPredicate) {
/* 158 */     this.name = name;
/* 159 */     this.generationPredicate = generationPredicate;
/*     */   }
/*     */   
/*     */   public boolean shouldGenerate(long seed, int salt, int chunkX, int chunkZ, float chance) {
/* 163 */     return this.generationPredicate.shouldGenerate(seed, salt, chunkX, chunkZ, chance);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 168 */     return this.name;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = (Codec<FrequencyReductionMethod>)StringIdentifiable.createCodec(FrequencyReductionMethod::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\placement\StructurePlacement$FrequencyReductionMethod.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */