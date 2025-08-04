/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class WritableBookItem extends Item {
/*    */   public WritableBookItem(Item.Settings settings) {
/* 11 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 16 */     ItemStack itemStack = user.getStackInHand(hand);
/* 17 */     user.useBook(itemStack, hand);
/* 18 */     user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 19 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\WritableBookItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */