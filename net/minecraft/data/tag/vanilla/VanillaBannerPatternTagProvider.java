/*    */ package net.minecraft.data.tag.vanilla;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.block.entity.BannerPattern;
/*    */ import net.minecraft.block.entity.BannerPatterns;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.BannerPatternTags;
/*    */ 
/*    */ public class VanillaBannerPatternTagProvider extends SimpleTagProvider<BannerPattern> {
/*    */   public VanillaBannerPatternTagProvider(DataOutput dataGenerator, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 14 */     super(dataGenerator, RegistryKeys.BANNER_PATTERN, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 19 */     builder(BannerPatternTags.NO_ITEM_REQUIRED)
/* 20 */       .add((Object[])new RegistryKey[] { 
/*    */           BannerPatterns.SQUARE_BOTTOM_LEFT, BannerPatterns.SQUARE_BOTTOM_RIGHT, BannerPatterns.SQUARE_TOP_LEFT, BannerPatterns.SQUARE_TOP_RIGHT, BannerPatterns.STRIPE_BOTTOM, BannerPatterns.STRIPE_TOP, BannerPatterns.STRIPE_LEFT, BannerPatterns.STRIPE_RIGHT, BannerPatterns.STRIPE_CENTER, BannerPatterns.STRIPE_MIDDLE, 
/*    */           BannerPatterns.STRIPE_DOWNRIGHT, BannerPatterns.STRIPE_DOWNLEFT, BannerPatterns.SMALL_STRIPES, BannerPatterns.CROSS, BannerPatterns.STRAIGHT_CROSS, BannerPatterns.TRIANGLE_BOTTOM, BannerPatterns.TRIANGLE_TOP, BannerPatterns.TRIANGLES_BOTTOM, BannerPatterns.TRIANGLES_TOP, BannerPatterns.DIAGONAL_LEFT, 
/*    */           BannerPatterns.DIAGONAL_UP_RIGHT, BannerPatterns.DIAGONAL_UP_LEFT, BannerPatterns.DIAGONAL_RIGHT, BannerPatterns.CIRCLE, BannerPatterns.RHOMBUS, BannerPatterns.HALF_VERTICAL, BannerPatterns.HALF_HORIZONTAL, BannerPatterns.HALF_VERTICAL_RIGHT, BannerPatterns.HALF_HORIZONTAL_BOTTOM, BannerPatterns.BORDER, 
/*    */           BannerPatterns.GRADIENT, BannerPatterns.GRADIENT_UP });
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
/* 54 */     builder(BannerPatternTags.FLOWER_PATTERN_ITEM).add(BannerPatterns.FLOWER);
/* 55 */     builder(BannerPatternTags.CREEPER_PATTERN_ITEM).add(BannerPatterns.CREEPER);
/* 56 */     builder(BannerPatternTags.SKULL_PATTERN_ITEM).add(BannerPatterns.SKULL);
/* 57 */     builder(BannerPatternTags.MOJANG_PATTERN_ITEM).add(BannerPatterns.MOJANG);
/* 58 */     builder(BannerPatternTags.GLOBE_PATTERN_ITEM).add(BannerPatterns.GLOBE);
/* 59 */     builder(BannerPatternTags.PIGLIN_PATTERN_ITEM).add(BannerPatterns.PIGLIN);
/* 60 */     builder(BannerPatternTags.FLOW_PATTERN_ITEM).add(BannerPatterns.FLOW);
/* 61 */     builder(BannerPatternTags.GUSTER_PATTERN_ITEM).add(BannerPatterns.GUSTER);
/* 62 */     builder(BannerPatternTags.FIELD_MASONED_PATTERN_ITEM).add(BannerPatterns.BRICKS);
/* 63 */     builder(BannerPatternTags.BORDURE_INDENTED_PATTERN_ITEM).add(BannerPatterns.CURLY_BORDER);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaBannerPatternTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */