/*    */ package net.minecraft.entity.decoration;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class GlowItemFrameEntity extends ItemFrameEntity {
/*    */   public GlowItemFrameEntity(EntityType<? extends ItemFrameEntity> entityType, World world) {
/* 14 */     super(entityType, world);
/*    */   }
/*    */   
/*    */   public GlowItemFrameEntity(World world, BlockPos blockPos, Direction direction) {
/* 18 */     super(EntityType.GLOW_ITEM_FRAME, world, blockPos, direction);
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent getRemoveItemSound() {
/* 23 */     return SoundEvents.ENTITY_GLOW_ITEM_FRAME_REMOVE_ITEM;
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent getBreakSound() {
/* 28 */     return SoundEvents.ENTITY_GLOW_ITEM_FRAME_BREAK;
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent getPlaceSound() {
/* 33 */     return SoundEvents.ENTITY_GLOW_ITEM_FRAME_PLACE;
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent getAddItemSound() {
/* 38 */     return SoundEvents.ENTITY_GLOW_ITEM_FRAME_ADD_ITEM;
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent getRotateItemSound() {
/* 43 */     return SoundEvents.ENTITY_GLOW_ITEM_FRAME_ROTATE_ITEM;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack getAsItemStack() {
/* 48 */     return new ItemStack((ItemConvertible)Items.GLOW_ITEM_FRAME);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\GlowItemFrameEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */