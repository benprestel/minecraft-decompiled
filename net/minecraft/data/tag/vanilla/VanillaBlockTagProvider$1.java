/*    */ package net.minecraft.data.tag.vanilla;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.data.tag.ProvidedTagBuilder;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.registry.tag.TagKey;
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
/*    */ class null
/*    */   extends VanillaBlockItemTags
/*    */ {
/*    */   null(VanillaBlockTagProvider vanillaBlockTagProvider) {}
/*    */   
/*    */   protected ProvidedTagBuilder<Block, Block> builder(TagKey<Block> blockTag, TagKey<Item> itemTag) {
/* 26 */     return this.field_60486.builder(blockTag);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaBlockTagProvider$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */