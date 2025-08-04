/*    */ package net.minecraft.entity.passive;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class CodEntity extends SchoolingFishEntity {
/*    */   public CodEntity(EntityType<? extends CodEntity> entityType, World world) {
/* 13 */     super((EntityType)entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getBucketItem() {
/* 18 */     return new ItemStack((ItemConvertible)Items.COD_BUCKET);
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAmbientSound() {
/* 23 */     return SoundEvents.ENTITY_COD_AMBIENT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getDeathSound() {
/* 28 */     return SoundEvents.ENTITY_COD_DEATH;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 33 */     return SoundEvents.ENTITY_COD_HURT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getFlopSound() {
/* 38 */     return SoundEvents.ENTITY_COD_FLOP;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CodEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */