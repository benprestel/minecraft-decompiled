/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.ItemSteerable;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class OnAStickItem<T extends Entity & ItemSteerable> extends Item {
/*    */   private final EntityType<T> target;
/*    */   private final int damagePerUse;
/*    */   
/*    */   public OnAStickItem(EntityType<T> target, int damagePerUse, Item.Settings settings) {
/* 19 */     super(settings);
/* 20 */     this.target = target;
/* 21 */     this.damagePerUse = damagePerUse;
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 26 */     ItemStack itemStack = user.getStackInHand(hand);
/* 27 */     if (world.isClient) {
/* 28 */       return (ActionResult)ActionResult.PASS;
/*    */     }
/* 30 */     Entity entity = user.getControllingVehicle();
/* 31 */     if (user.hasVehicle() && entity instanceof ItemSteerable) { ItemSteerable itemSteerable = (ItemSteerable)entity; if (entity.getType() == this.target && itemSteerable.consumeOnAStickItem()) {
/* 32 */         EquipmentSlot equipmentSlot = LivingEntity.getSlotForHand(hand);
/* 33 */         ItemStack itemStack2 = itemStack.damage(this.damagePerUse, Items.FISHING_ROD, (LivingEntity)user, equipmentSlot);
/* 34 */         return (ActionResult)ActionResult.SUCCESS_SERVER.withNewHandStack(itemStack2);
/*    */       }  }
/* 36 */      user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 37 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\OnAStickItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */