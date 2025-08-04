/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class SimpleNamedScreenHandlerFactory
/*    */   implements NamedScreenHandlerFactory
/*    */ {
/*    */   private final Text name;
/*    */   private final ScreenHandlerFactory baseFactory;
/*    */   
/*    */   public SimpleNamedScreenHandlerFactory(ScreenHandlerFactory baseFactory, Text name) {
/* 20 */     this.baseFactory = baseFactory;
/* 21 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getDisplayName() {
/* 26 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/* 31 */     return this.baseFactory.createMenu(i, playerInventory, playerEntity);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\SimpleNamedScreenHandlerFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */