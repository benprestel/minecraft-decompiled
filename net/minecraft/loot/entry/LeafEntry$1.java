/*    */ package net.minecraft.loot.entry;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.function.LootFunction;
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
/*    */ class null
/*    */   extends LeafEntry.Choice
/*    */ {
/*    */   null(LeafEntry leafEntry) {
/*    */     super(leafEntry);
/*    */   }
/*    */   
/*    */   public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) {
/* 32 */     this.field_1002.generateLoot(LootFunction.apply(this.field_1002.compiledFunctions, lootConsumer, context), context);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\LeafEntry$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */