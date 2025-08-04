/*     */ package net.minecraft.block.dispenser;
/*     */ 
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.block.DispenserBlock;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.decoration.ArmorStandEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPointer;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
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
/*     */   extends ItemDispenserBehavior
/*     */ {
/*     */   public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 111 */     Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 112 */     BlockPos blockPos = pointer.pos().offset(direction);
/* 113 */     ServerWorld serverWorld = pointer.world();
/*     */     
/* 115 */     Consumer<ArmorStandEntity> consumer = EntityType.copier(armorStand -> armorStand.setYaw(direction.getPositiveHorizontalDegrees()), (World)serverWorld, stack, null);
/*     */     
/* 117 */     ArmorStandEntity armorStandEntity = (ArmorStandEntity)EntityType.ARMOR_STAND.spawn(serverWorld, consumer, blockPos, SpawnReason.DISPENSER, false, false);
/* 118 */     if (armorStandEntity != null) {
/* 119 */       stack.decrement(1);
/*     */     }
/*     */     
/* 122 */     return stack;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\DispenserBehavior$8.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */