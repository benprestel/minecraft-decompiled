/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import net.minecraft.block.entity.BannerPattern;
/*    */ import net.minecraft.component.type.BannerPatternsComponent;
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
/*    */   extends ConditionalLootFunction.Builder<SetBannerPatternLootFunction.Builder>
/*    */ {
/*    */   private final BannerPatternsComponent.Builder patterns;
/*    */   private final boolean append;
/*    */   
/*    */   Builder(boolean append) {
/* 66 */     this.patterns = new BannerPatternsComponent.Builder(); this.append = append;
/*    */   }
/*    */   
/*    */   protected Builder getThisBuilder() {
/* 70 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunction build() {
/* 75 */     return new SetBannerPatternLootFunction(getConditions(), this.patterns.build(), this.append);
/*    */   }
/*    */   
/*    */   public Builder pattern(RegistryEntry<BannerPattern> pattern, DyeColor color) {
/* 79 */     this.patterns.add(pattern, color);
/* 80 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetBannerPatternLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */