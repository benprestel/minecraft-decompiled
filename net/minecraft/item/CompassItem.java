/*    */ package net.minecraft.item;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.LodestoneTrackerComponent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CompassItem
/*    */   extends Item {
/*    */   public CompassItem(Item.Settings settings) {
/* 24 */     super(settings);
/*    */   }
/*    */   private static final Text LODESTONE_COMPASS_NAME = (Text)Text.translatable("item.minecraft.lodestone_compass");
/*    */   
/*    */   public boolean hasGlint(ItemStack stack) {
/* 29 */     return (stack.contains(DataComponentTypes.LODESTONE_TRACKER) || super.hasGlint(stack));
/*    */   }
/*    */ 
/*    */   
/*    */   public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
/* 34 */     LodestoneTrackerComponent lodestoneTrackerComponent = (LodestoneTrackerComponent)stack.get(DataComponentTypes.LODESTONE_TRACKER);
/* 35 */     if (lodestoneTrackerComponent != null) {
/* 36 */       LodestoneTrackerComponent lodestoneTrackerComponent2 = lodestoneTrackerComponent.forWorld(world);
/* 37 */       if (lodestoneTrackerComponent2 != lodestoneTrackerComponent) {
/* 38 */         stack.set(DataComponentTypes.LODESTONE_TRACKER, lodestoneTrackerComponent2);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 45 */     BlockPos blockPos = context.getBlockPos();
/* 46 */     World world = context.getWorld();
/* 47 */     if (world.getBlockState(blockPos).isOf(Blocks.LODESTONE)) {
/*    */ 
/*    */       
/* 50 */       world.playSound(null, blockPos, SoundEvents.ITEM_LODESTONE_COMPASS_LOCK, SoundCategory.PLAYERS, 1.0F, 1.0F);
/* 51 */       PlayerEntity playerEntity = context.getPlayer();
/* 52 */       ItemStack itemStack = context.getStack();
/* 53 */       boolean bl = (!playerEntity.isInCreativeMode() && itemStack.getCount() == 1);
/* 54 */       LodestoneTrackerComponent lodestoneTrackerComponent = new LodestoneTrackerComponent(Optional.of(GlobalPos.create(world.getRegistryKey(), blockPos)), true);
/* 55 */       if (bl) {
/* 56 */         itemStack.set(DataComponentTypes.LODESTONE_TRACKER, lodestoneTrackerComponent);
/*    */       } else {
/* 58 */         ItemStack itemStack2 = itemStack.copyComponentsToNewStack(Items.COMPASS, 1);
/* 59 */         itemStack.decrementUnlessCreative(1, (LivingEntity)playerEntity);
/* 60 */         itemStack2.set(DataComponentTypes.LODESTONE_TRACKER, lodestoneTrackerComponent);
/* 61 */         if (!playerEntity.getInventory().insertStack(itemStack2)) {
/* 62 */           playerEntity.dropItem(itemStack2, false);
/*    */         }
/*    */       } 
/*    */       
/* 66 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/*    */     return super.useOnBlock(context);
/*    */   }
/*    */   
/*    */   public Text getName(ItemStack stack) {
/* 72 */     return stack.contains(DataComponentTypes.LODESTONE_TRACKER) ? LODESTONE_COMPASS_NAME : super.getName(stack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\CompassItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */