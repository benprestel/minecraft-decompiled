/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.entity.BannerPattern;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.DyeColor;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Builder
/*    */ {
/*    */   private final ImmutableList.Builder<BannerPatternsComponent.Layer> entries = ImmutableList.builder();
/*    */   
/*    */   @Deprecated
/*    */   public Builder add(RegistryEntryLookup<BannerPattern> patternLookup, RegistryKey<BannerPattern> pattern, DyeColor color) {
/* 53 */     Optional<RegistryEntry.Reference<BannerPattern>> optional = patternLookup.getOptional(pattern);
/* 54 */     if (optional.isEmpty()) {
/* 55 */       BannerPatternsComponent.LOGGER.warn("Unable to find banner pattern with id: '{}'", pattern.getValue());
/* 56 */       return this;
/*    */     } 
/* 58 */     return add((RegistryEntry<BannerPattern>)optional.get(), color);
/*    */   }
/*    */ 
/*    */   
/*    */   public Builder add(RegistryEntry<BannerPattern> pattern, DyeColor color) {
/* 63 */     return add(new BannerPatternsComponent.Layer(pattern, color));
/*    */   }
/*    */   
/*    */   public Builder add(BannerPatternsComponent.Layer layer) {
/* 67 */     this.entries.add(layer);
/* 68 */     return this;
/*    */   }
/*    */   
/*    */   public Builder addAll(BannerPatternsComponent patterns) {
/* 72 */     this.entries.addAll(patterns.layers);
/* 73 */     return this;
/*    */   }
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
/*    */   public BannerPatternsComponent build() {
/* 99 */     return new BannerPatternsComponent((List<BannerPatternsComponent.Layer>)this.entries.build());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BannerPatternsComponent$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */