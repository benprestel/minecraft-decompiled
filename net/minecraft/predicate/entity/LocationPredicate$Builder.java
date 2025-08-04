/*     */ package net.minecraft.predicate.entity;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.predicate.BlockPredicate;
/*     */ import net.minecraft.predicate.FluidPredicate;
/*     */ import net.minecraft.predicate.LightPredicate;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.gen.structure.Structure;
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
/*     */ public class Builder
/*     */ {
/*     */   private NumberRange.DoubleRange x = NumberRange.DoubleRange.ANY;
/*     */   private NumberRange.DoubleRange y = NumberRange.DoubleRange.ANY;
/*     */   private NumberRange.DoubleRange z = NumberRange.DoubleRange.ANY;
/*     */   private Optional<RegistryEntryList<Biome>> biome = Optional.empty();
/*     */   private Optional<RegistryEntryList<Structure>> feature = Optional.empty();
/*     */   private Optional<RegistryKey<World>> dimension = Optional.empty();
/*     */   private Optional<Boolean> smokey = Optional.empty();
/*     */   private Optional<LightPredicate> light = Optional.empty();
/*     */   private Optional<BlockPredicate> block = Optional.empty();
/*     */   private Optional<FluidPredicate> fluid = Optional.empty();
/*     */   private Optional<Boolean> canSeeSky = Optional.empty();
/*     */   
/*     */   public static Builder create() {
/*  95 */     return new Builder();
/*     */   }
/*     */   
/*     */   public static Builder createBiome(RegistryEntry<Biome> biome) {
/*  99 */     return create().biome((RegistryEntryList<Biome>)RegistryEntryList.of(new RegistryEntry[] { biome }));
/*     */   }
/*     */   
/*     */   public static Builder createDimension(RegistryKey<World> dimension) {
/* 103 */     return create().dimension(dimension);
/*     */   }
/*     */   
/*     */   public static Builder createStructure(RegistryEntry<Structure> structure) {
/* 107 */     return create().structure((RegistryEntryList<Structure>)RegistryEntryList.of(new RegistryEntry[] { structure }));
/*     */   }
/*     */   
/*     */   public static Builder createY(NumberRange.DoubleRange y) {
/* 111 */     return create().y(y);
/*     */   }
/*     */   
/*     */   public Builder x(NumberRange.DoubleRange x) {
/* 115 */     this.x = x;
/* 116 */     return this;
/*     */   }
/*     */   
/*     */   public Builder y(NumberRange.DoubleRange y) {
/* 120 */     this.y = y;
/* 121 */     return this;
/*     */   }
/*     */   
/*     */   public Builder z(NumberRange.DoubleRange z) {
/* 125 */     this.z = z;
/* 126 */     return this;
/*     */   }
/*     */   
/*     */   public Builder biome(RegistryEntryList<Biome> biome) {
/* 130 */     this.biome = Optional.of(biome);
/* 131 */     return this;
/*     */   }
/*     */   
/*     */   public Builder structure(RegistryEntryList<Structure> structure) {
/* 135 */     this.feature = Optional.of(structure);
/* 136 */     return this;
/*     */   }
/*     */   
/*     */   public Builder dimension(RegistryKey<World> dimension) {
/* 140 */     this.dimension = Optional.of(dimension);
/* 141 */     return this;
/*     */   }
/*     */   
/*     */   public Builder light(LightPredicate.Builder light) {
/* 145 */     this.light = Optional.of(light.build());
/* 146 */     return this;
/*     */   }
/*     */   
/*     */   public Builder block(BlockPredicate.Builder block) {
/* 150 */     this.block = Optional.of(block.build());
/* 151 */     return this;
/*     */   }
/*     */   
/*     */   public Builder fluid(FluidPredicate.Builder fluid) {
/* 155 */     this.fluid = Optional.of(fluid.build());
/* 156 */     return this;
/*     */   }
/*     */   
/*     */   public Builder smokey(boolean smokey) {
/* 160 */     this.smokey = Optional.of(Boolean.valueOf(smokey));
/* 161 */     return this;
/*     */   }
/*     */   
/*     */   public Builder canSeeSky(boolean canSeeSky) {
/* 165 */     this.canSeeSky = Optional.of(Boolean.valueOf(canSeeSky));
/* 166 */     return this;
/*     */   }
/*     */   
/*     */   public LocationPredicate build() {
/* 170 */     Optional<LocationPredicate.PositionRange> optional = LocationPredicate.PositionRange.create(this.x, this.y, this.z);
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
/* 190 */     return new LocationPredicate(optional, this.biome, this.feature, this.dimension, this.smokey, this.light, this.block, this.fluid, this.canSeeSky);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\LocationPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */