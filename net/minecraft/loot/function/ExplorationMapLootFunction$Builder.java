/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import net.minecraft.item.map.MapDecorationType;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.TagKey;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   extends ConditionalLootFunction.Builder<ExplorationMapLootFunction.Builder>
/*     */ {
/*     */   private TagKey<Structure> destination = ExplorationMapLootFunction.DEFAULT_DESTINATION;
/*     */   private RegistryEntry<MapDecorationType> decoration = ExplorationMapLootFunction.DEFAULT_DECORATION;
/*     */   private byte zoom = 2;
/*     */   private int searchRadius = 50;
/*     */   private boolean skipExistingChunks = true;
/*     */   
/*     */   protected Builder getThisBuilder() {
/* 111 */     return this;
/*     */   }
/*     */   
/*     */   public Builder withDestination(TagKey<Structure> destination) {
/* 115 */     this.destination = destination;
/* 116 */     return this;
/*     */   }
/*     */   
/*     */   public Builder withDecoration(RegistryEntry<MapDecorationType> decoration) {
/* 120 */     this.decoration = decoration;
/* 121 */     return this;
/*     */   }
/*     */   
/*     */   public Builder withZoom(byte zoom) {
/* 125 */     this.zoom = zoom;
/* 126 */     return this;
/*     */   }
/*     */   
/*     */   public Builder searchRadius(int searchRadius) {
/* 130 */     this.searchRadius = searchRadius;
/* 131 */     return this;
/*     */   }
/*     */   
/*     */   public Builder withSkipExistingChunks(boolean skipExistingChunks) {
/* 135 */     this.skipExistingChunks = skipExistingChunks;
/* 136 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunction build() {
/* 141 */     return new ExplorationMapLootFunction(getConditions(), this.destination, this.decoration, this.zoom, this.searchRadius, this.skipExistingChunks);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ExplorationMapLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */