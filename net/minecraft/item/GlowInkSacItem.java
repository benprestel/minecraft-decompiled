/*    */ package net.minecraft.item;
/*    */ import net.minecraft.block.entity.SignBlockEntity;
/*    */ import net.minecraft.block.entity.SignText;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class GlowInkSacItem extends Item implements SignChangingItem {
/*    */   public GlowInkSacItem(Item.Settings settings) {
/* 11 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean useOnSign(World world, SignBlockEntity signBlockEntity, boolean front, PlayerEntity player) {
/* 16 */     if (signBlockEntity.changeText(text -> text.withGlowing(true), front)) {
/* 17 */       world.playSound(null, signBlockEntity.getPos(), SoundEvents.ITEM_GLOW_INK_SAC_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 18 */       return true;
/*    */     } 
/* 20 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\GlowInkSacItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */