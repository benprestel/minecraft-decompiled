/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.component.ComponentType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   extends ConditionalLootFunction.Builder<CopyComponentsLootFunction.Builder>
/*     */ {
/*     */   private final CopyComponentsLootFunction.Source source;
/*     */   private Optional<ImmutableList.Builder<ComponentType<?>>> include;
/*     */   private Optional<ImmutableList.Builder<ComponentType<?>>> exclude;
/*     */   
/*     */   Builder(CopyComponentsLootFunction.Source source) {
/*  80 */     this.include = Optional.empty(); this.exclude = Optional.empty(); this.source = source;
/*     */   }
/*     */   
/*     */   public Builder include(ComponentType<?> type) {
/*  84 */     if (this.include.isEmpty()) {
/*  85 */       this.include = Optional.of(ImmutableList.builder());
/*     */     }
/*     */     
/*  88 */     ((ImmutableList.Builder)this.include.get()).add(type);
/*  89 */     return this;
/*     */   }
/*     */   
/*     */   public Builder exclude(ComponentType<?> type) {
/*  93 */     if (this.exclude.isEmpty()) {
/*  94 */       this.exclude = Optional.of(ImmutableList.builder());
/*     */     }
/*     */     
/*  97 */     ((ImmutableList.Builder)this.exclude.get()).add(type);
/*  98 */     return this;
/*     */   }
/*     */   
/*     */   protected Builder getThisBuilder() {
/* 102 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunction build() {
/* 107 */     return new CopyComponentsLootFunction(
/* 108 */         getConditions(), this.source, this.include.map(ImmutableList.Builder::build), this.exclude.map(ImmutableList.Builder::build));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyComponentsLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */