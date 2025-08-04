/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.entity.SkullBlockEntity;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ProfileComponent;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class PlayerHeadItem extends VerticallyAttachableBlockItem {
/*    */   public PlayerHeadItem(Block block, Block wallBlock, Item.Settings settings) {
/* 12 */     super(block, wallBlock, Direction.DOWN, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getName(ItemStack stack) {
/* 17 */     ProfileComponent profileComponent = (ProfileComponent)stack.get(DataComponentTypes.PROFILE);
/* 18 */     if (profileComponent != null && profileComponent.name().isPresent())
/* 19 */       return (Text)Text.translatable(this.translationKey + ".named", new Object[] { profileComponent.name().get() }); 
/* 20 */     return super.getName(stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public void postProcessComponents(ItemStack stack) {
/* 25 */     ProfileComponent profileComponent = (ProfileComponent)stack.get(DataComponentTypes.PROFILE);
/* 26 */     if (profileComponent != null && !profileComponent.isCompleted())
/* 27 */       profileComponent.getFuture().thenAcceptAsync(profile -> itemStack.set(DataComponentTypes.PROFILE, profile), SkullBlockEntity.EXECUTOR); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\PlayerHeadItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */