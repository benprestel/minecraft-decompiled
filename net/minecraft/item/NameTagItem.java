/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ 
/*    */ public class NameTagItem extends Item {
/*    */   public NameTagItem(Item.Settings settings) {
/* 13 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
/* 18 */     Text text = (Text)stack.get(DataComponentTypes.CUSTOM_NAME);
/* 19 */     if (text != null && entity.getType().isSaveable()) {
/* 20 */       if (!(user.getWorld()).isClient && entity.isAlive()) {
/* 21 */         entity.setCustomName(text);
/* 22 */         if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 23 */           mobEntity.setPersistent(); }
/*    */ 
/*    */         
/* 26 */         stack.decrement(1);
/*    */       } 
/*    */       
/* 29 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/* 31 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\NameTagItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */