/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.entity.SignBlockEntity;
/*    */ import net.minecraft.block.entity.SignText;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public interface SignChangingItem {
/*    */   boolean useOnSign(World paramWorld, SignBlockEntity paramSignBlockEntity, boolean paramBoolean, PlayerEntity paramPlayerEntity);
/*    */   
/*    */   default boolean canUseOnSignText(SignText signText, PlayerEntity player) {
/* 12 */     return signText.hasText(player);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\SignChangingItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */