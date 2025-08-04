/*    */ package net.minecraft.block.dispenser;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class EquippableDispenserBehavior
/*    */   extends ItemDispenserBehavior {
/*    */   protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 18 */     return dispense(pointer, stack) ? stack : super.dispenseSilently(pointer, stack);
/*    */   }
/*    */   public static final EquippableDispenserBehavior INSTANCE = new EquippableDispenserBehavior();
/*    */   public static boolean dispense(BlockPointer pointer, ItemStack stack) {
/* 22 */     BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 23 */     List<LivingEntity> list = pointer.world().getEntitiesByClass(LivingEntity.class, new Box(blockPos), entity -> entity.canEquipFromDispenser(itemStack));
/* 24 */     if (list.isEmpty()) {
/* 25 */       return false;
/*    */     }
/* 27 */     LivingEntity livingEntity = (LivingEntity)list.getFirst();
/* 28 */     EquipmentSlot equipmentSlot = livingEntity.getPreferredEquipmentSlot(stack);
/* 29 */     ItemStack itemStack = stack.split(1);
/* 30 */     livingEntity.equipStack(equipmentSlot, itemStack);
/* 31 */     if (livingEntity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)livingEntity;
/* 32 */       mobEntity.setDropGuaranteed(equipmentSlot);
/* 33 */       mobEntity.setPersistent(); }
/*    */ 
/*    */     
/* 36 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\EquippableDispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */