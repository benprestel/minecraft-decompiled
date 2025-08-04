/*    */ package net.minecraft.entity.vehicle;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.EntityDimensions;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class ChestBoatEntity extends AbstractChestBoatEntity {
/*    */   public ChestBoatEntity(EntityType<? extends ChestBoatEntity> entityType, World world, Supplier<Item> supplier) {
/* 11 */     super((EntityType)entityType, world, supplier);
/*    */   }
/*    */ 
/*    */   
/*    */   protected double getPassengerAttachmentY(EntityDimensions dimensions) {
/* 16 */     return (dimensions.height() / 3.0F);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\ChestBoatEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */