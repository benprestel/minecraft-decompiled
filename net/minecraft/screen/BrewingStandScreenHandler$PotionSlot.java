/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.potion.Potion;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.Identifier;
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
/*     */ class PotionSlot
/*     */   extends Slot
/*     */ {
/*     */   public PotionSlot(Inventory inventory, int i, int j, int k) {
/* 162 */     super(inventory, i, j, k);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canInsert(ItemStack stack) {
/* 167 */     return matches(stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxItemCount() {
/* 172 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/* 177 */     Optional<RegistryEntry<Potion>> optional = ((PotionContentsComponent)stack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)).potion();
/* 178 */     if (optional.isPresent() && player instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player;
/* 179 */       Criteria.BREWED_POTION.trigger(serverPlayerEntity, optional.get()); }
/*     */ 
/*     */     
/* 182 */     super.onTakeItem(player, stack);
/*     */   }
/*     */   
/*     */   public static boolean matches(ItemStack stack) {
/* 186 */     return (stack.isOf(Items.POTION) || stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION) || stack.isOf(Items.GLASS_BOTTLE));
/*     */   }
/*     */ 
/*     */   
/*     */   public Identifier getBackgroundSprite() {
/* 191 */     return BrewingStandScreenHandler.EMPTY_POTION_SLOT_TEXTURE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\BrewingStandScreenHandler$PotionSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */