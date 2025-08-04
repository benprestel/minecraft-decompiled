/*    */ package net.minecraft.item;
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Map;
/*    */ import net.minecraft.block.entity.SignBlockEntity;
/*    */ import net.minecraft.block.entity.SignText;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.passive.SheepEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class DyeItem extends Item implements SignChangingItem {
/*    */   private static final Map<DyeColor, DyeItem> DYES = Maps.newEnumMap(DyeColor.class);
/*    */   
/*    */   public DyeItem(DyeColor color, Item.Settings settings) {
/* 21 */     super(settings);
/* 22 */     this.color = color;
/* 23 */     DYES.put(color, this);
/*    */   }
/*    */   private final DyeColor color;
/*    */   
/*    */   public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
/* 28 */     if (entity instanceof SheepEntity) { SheepEntity sheepEntity = (SheepEntity)entity; if (sheepEntity.isAlive() && !sheepEntity.isSheared() && sheepEntity.getColor() != this.color) {
/* 29 */         sheepEntity.getWorld().playSoundFromEntity((Entity)user, (Entity)sheepEntity, SoundEvents.ITEM_DYE_USE, SoundCategory.PLAYERS, 1.0F, 1.0F);
/* 30 */         if (!(user.getWorld()).isClient) {
/* 31 */           sheepEntity.setColor(this.color);
/* 32 */           stack.decrement(1);
/*    */         } 
/*    */         
/* 35 */         return (ActionResult)ActionResult.SUCCESS;
/*    */       }  }
/* 37 */      return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ 
/*    */   
/*    */   public DyeColor getColor() {
/* 42 */     return this.color;
/*    */   }
/*    */   
/*    */   public static DyeItem byColor(DyeColor color) {
/* 46 */     return DYES.get(color);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean useOnSign(World world, SignBlockEntity signBlockEntity, boolean front, PlayerEntity player) {
/* 51 */     if (signBlockEntity.changeText(text -> text.withColor(getColor()), front)) {
/* 52 */       world.playSound(null, signBlockEntity.getPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 53 */       return true;
/*    */     } 
/* 55 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\DyeItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */