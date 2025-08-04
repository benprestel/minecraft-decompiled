/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.EnchantmentTags;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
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
/*     */   extends Slot
/*     */ {
/*     */   null(GrindstoneScreenHandler grindstoneScreenHandler, Inventory inventory, int i, int j, int k, ScreenHandlerContext screenHandlerContext) {
/*  63 */     super(inventory, i, j, k);
/*     */   }
/*     */   public boolean canInsert(ItemStack stack) {
/*  66 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  71 */     this.field_16779.run((world, pos) -> {
/*     */           if (world instanceof ServerWorld) {
/*     */             ExperienceOrbEntity.spawn((ServerWorld)world, Vec3d.ofCenter((Vec3i)pos), getExperience(world));
/*     */           }
/*     */           
/*     */           world.syncWorldEvent(1042, pos, 0);
/*     */         });
/*  78 */     this.field_16780.input.setStack(0, ItemStack.EMPTY);
/*  79 */     this.field_16780.input.setStack(1, ItemStack.EMPTY);
/*     */   }
/*     */   
/*     */   private int getExperience(World world) {
/*  83 */     int i = 0;
/*  84 */     i += getExperience(this.field_16780.input.getStack(0));
/*  85 */     i += getExperience(this.field_16780.input.getStack(1));
/*  86 */     if (i > 0) {
/*  87 */       int j = (int)Math.ceil(i / 2.0D);
/*  88 */       return j + world.random.nextInt(j);
/*     */     } 
/*  90 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getExperience(ItemStack stack) {
/*  95 */     int i = 0;
/*  96 */     ItemEnchantmentsComponent itemEnchantmentsComponent = EnchantmentHelper.getEnchantments(stack);
/*     */     
/*  98 */     for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)itemEnchantmentsComponent.getEnchantmentEntries()) {
/*  99 */       RegistryEntry<Enchantment> registryEntry = (RegistryEntry<Enchantment>)entry.getKey();
/* 100 */       int j = entry.getIntValue();
/* 101 */       if (!registryEntry.isIn(EnchantmentTags.CURSE)) {
/* 102 */         i += ((Enchantment)registryEntry.value()).getMinPower(j);
/*     */       }
/*     */     } 
/*     */     
/* 106 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\GrindstoneScreenHandler$4.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */