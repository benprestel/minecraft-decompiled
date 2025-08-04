/*    */ package net.minecraft.block.dispenser;
/*    */ 
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.ProjectileItem;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class ProjectileDispenserBehavior extends ItemDispenserBehavior {
/*    */   private final ProjectileItem projectile;
/*    */   private final ProjectileItem.Settings projectileSettings;
/*    */   
/*    */   public ProjectileDispenserBehavior(Item item) {
/*    */     ProjectileItem projectileItem;
/* 21 */     if (item instanceof ProjectileItem) { projectileItem = (ProjectileItem)item; }
/*    */     
/*    */     else
/*    */     
/* 25 */     { throw new IllegalArgumentException(String.valueOf(item) + " not instance of " + String.valueOf(item)); }
/*    */     
/*    */     this.projectile = projectileItem;
/*    */     this.projectileSettings = projectileItem.getProjectileSettings();
/*    */   }
/*    */   public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 31 */     ServerWorld serverWorld = pointer.world();
/* 32 */     Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 33 */     Position position = this.projectileSettings.positionFunction().getDispensePosition(pointer, direction);
/* 34 */     ProjectileEntity.spawnWithVelocity(this.projectile
/* 35 */         .createEntity((World)serverWorld, position, stack, direction), serverWorld, stack, direction
/*    */ 
/*    */         
/* 38 */         .getOffsetX(), direction.getOffsetY(), direction.getOffsetZ(), this.projectileSettings
/*    */ 
/*    */         
/* 41 */         .power(), this.projectileSettings.uncertainty());
/*    */ 
/*    */     
/* 44 */     stack.decrement(1);
/* 45 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void playSound(BlockPointer pointer) {
/* 50 */     pointer.world().syncWorldEvent(this.projectileSettings.overrideDispenseEvent().orElse(1002), pointer.pos(), 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\ProjectileDispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */