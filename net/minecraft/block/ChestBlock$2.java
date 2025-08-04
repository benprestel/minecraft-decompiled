/*     */ package net.minecraft.block;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.entity.ChestBlockEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.DoubleInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.screen.GenericContainerScreenHandler;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.text.Text;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Optional<NamedScreenHandlerFactory>>
/*     */ {
/*     */   public Optional<NamedScreenHandlerFactory> getFromBoth(ChestBlockEntity chestBlockEntity, ChestBlockEntity chestBlockEntity2) {
/*  81 */     DoubleInventory doubleInventory = new DoubleInventory((Inventory)chestBlockEntity, (Inventory)chestBlockEntity2);
/*  82 */     return Optional.of(new NamedScreenHandlerFactory(this, chestBlockEntity, chestBlockEntity2, (Inventory)doubleInventory)
/*     */         {
/*     */           @Nullable
/*     */           public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/*  86 */             if (this.field_17358.checkUnlocked(playerEntity) && this.field_17359.checkUnlocked(playerEntity)) {
/*  87 */               this.field_17358.generateLoot(playerInventory.player);
/*  88 */               this.field_17359.generateLoot(playerInventory.player);
/*  89 */               return (ScreenHandler)GenericContainerScreenHandler.createGeneric9x6(i, playerInventory, this.field_17360);
/*     */             } 
/*  91 */             return null;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public Text getDisplayName() {
/*  97 */             if (this.field_17358.hasCustomName()) {
/*  98 */               return this.field_17358.getDisplayName();
/*     */             }
/* 100 */             return (Text)(this.field_17359.hasCustomName() ? this.field_17359.getDisplayName() : Text.translatable("container.chestDouble"));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<NamedScreenHandlerFactory> getFrom(ChestBlockEntity chestBlockEntity) {
/* 107 */     return (Optional)Optional.of(chestBlockEntity);
/*     */   }
/*     */   
/*     */   public Optional<NamedScreenHandlerFactory> getFallback() {
/* 111 */     return Optional.empty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ChestBlock$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */