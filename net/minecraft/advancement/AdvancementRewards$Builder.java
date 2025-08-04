/*     */ package net.minecraft.advancement;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   private int experience;
/*     */   private final ImmutableList.Builder<RegistryKey<LootTable>> loot = ImmutableList.builder();
/*     */   private final ImmutableList.Builder<RegistryKey<Recipe<?>>> recipes = ImmutableList.builder();
/*     */   private Optional<Identifier> function = Optional.empty();
/*     */   
/*     */   public static Builder experience(int experience) {
/*  90 */     return (new Builder()).setExperience(experience);
/*     */   }
/*     */   
/*     */   public Builder setExperience(int experience) {
/*  94 */     this.experience += experience;
/*  95 */     return this;
/*     */   }
/*     */   
/*     */   public static Builder loot(RegistryKey<LootTable> loot) {
/*  99 */     return (new Builder()).addLoot(loot);
/*     */   }
/*     */   
/*     */   public Builder addLoot(RegistryKey<LootTable> loot) {
/* 103 */     this.loot.add(loot);
/* 104 */     return this;
/*     */   }
/*     */   
/*     */   public static Builder recipe(RegistryKey<Recipe<?>> recipeKey) {
/* 108 */     return (new Builder()).addRecipe(recipeKey);
/*     */   }
/*     */   
/*     */   public Builder addRecipe(RegistryKey<Recipe<?>> recipeKey) {
/* 112 */     this.recipes.add(recipeKey);
/* 113 */     return this;
/*     */   }
/*     */   
/*     */   public static Builder function(Identifier function) {
/* 117 */     return (new Builder()).setFunction(function);
/*     */   }
/*     */   
/*     */   public Builder setFunction(Identifier function) {
/* 121 */     this.function = Optional.of(function);
/* 122 */     return this;
/*     */   }
/*     */   
/*     */   public AdvancementRewards build() {
/* 126 */     return new AdvancementRewards(this.experience, (List<RegistryKey<LootTable>>)this.loot.build(), (List<RegistryKey<Recipe<?>>>)this.recipes.build(), this.function.map(net.minecraft.server.function.LazyContainer::new));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementRewards$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */