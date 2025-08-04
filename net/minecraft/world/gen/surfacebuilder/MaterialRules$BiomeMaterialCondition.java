/*     */ package net.minecraft.world.gen.surfacebuilder;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.dynamic.CodecHolder;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class BiomeMaterialCondition
/*     */   implements MaterialRules.MaterialCondition
/*     */ {
/*     */   static final CodecHolder<BiomeMaterialCondition> CODEC;
/*     */   private final List<RegistryKey<Biome>> biomes;
/*     */   final Predicate<RegistryKey<Biome>> predicate;
/*     */   
/*     */   static {
/* 172 */     CODEC = CodecHolder.of(RegistryKey.createCodec(RegistryKeys.BIOME).listOf().fieldOf("biome_is").xmap(MaterialRules::biome, biomeMaterialCondition -> biomeMaterialCondition.biomes));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   BiomeMaterialCondition(List<RegistryKey<Biome>> biomes) {
/* 178 */     this.biomes = biomes;
/* 179 */     Objects.requireNonNull(Set.copyOf(biomes)); this.predicate = Set.copyOf(biomes)::contains;
/*     */   }
/*     */ 
/*     */   
/*     */   public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 184 */     return (CodecHolder)CODEC;
/*     */   }
/*     */   
/*     */   class BiomePredicate
/*     */     extends MaterialRules.FullLazyAbstractPredicate {
/*     */     BiomePredicate(MaterialRules.BiomeMaterialCondition biomeMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext) {
/* 190 */       super(materialRuleContext);
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean test() {
/* 195 */       return ((RegistryEntry)this.context.biomeSupplier.get()).matches(this.field_35230.predicate);
/*     */     } }
/*     */   
/*     */   public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 199 */     return new BiomePredicate(this, materialRuleContext);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 203 */     if (this == o) {
/* 204 */       return true;
/*     */     }
/* 206 */     if (o instanceof BiomeMaterialCondition) { BiomeMaterialCondition biomeMaterialCondition = (BiomeMaterialCondition)o; return this.biomes.equals(biomeMaterialCondition.biomes); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 211 */     return this.biomes.hashCode();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 215 */     return "BiomeConditionSource[biomes=" + String.valueOf(this.biomes) + "]";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\surfacebuilder\MaterialRules$BiomeMaterialCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */