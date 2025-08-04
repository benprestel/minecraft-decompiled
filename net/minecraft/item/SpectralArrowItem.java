/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.entity.projectile.SpectralArrowEntity;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SpectralArrowItem extends ArrowItem {
/*    */   public SpectralArrowItem(Item.Settings settings) {
/* 14 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public PersistentProjectileEntity createArrow(World world, ItemStack stack, LivingEntity shooter, @Nullable ItemStack shotFrom) {
/* 19 */     return (PersistentProjectileEntity)new SpectralArrowEntity(world, shooter, stack.copyWithCount(1), shotFrom);
/*    */   }
/*    */ 
/*    */   
/*    */   public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
/* 24 */     SpectralArrowEntity spectralArrowEntity = new SpectralArrowEntity(world, pos.getX(), pos.getY(), pos.getZ(), stack.copyWithCount(1), null);
/* 25 */     spectralArrowEntity.pickupType = PersistentProjectileEntity.PickupPermission.ALLOWED;
/* 26 */     return (ProjectileEntity)spectralArrowEntity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\SpectralArrowItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */