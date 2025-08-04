/*    */ package net.minecraft.entity.projectile.thrown;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.FlyingItemEntity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.data.DataTracker;
/*    */ import net.minecraft.entity.data.TrackedData;
/*    */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class ThrownItemEntity extends ThrownEntity implements FlyingItemEntity {
/*    */   public ThrownItemEntity(EntityType<? extends ThrownItemEntity> entityType, World world) {
/* 19 */     super((EntityType)entityType, world);
/*    */   }
/*    */   private static final TrackedData<ItemStack> ITEM = DataTracker.registerData(ThrownItemEntity.class, TrackedDataHandlerRegistry.ITEM_STACK);
/*    */   public ThrownItemEntity(EntityType<? extends ThrownItemEntity> type, double x, double y, double z, World world, ItemStack stack) {
/* 23 */     super((EntityType)type, x, y, z, world);
/* 24 */     setItem(stack);
/*    */   }
/*    */   
/*    */   public ThrownItemEntity(EntityType<? extends ThrownItemEntity> type, LivingEntity owner, World world, ItemStack stack) {
/* 28 */     this(type, owner.getX(), owner.getEyeY() - 0.10000000149011612D, owner.getZ(), world, stack);
/* 29 */     setOwner((Entity)owner);
/*    */   }
/*    */   
/*    */   public void setItem(ItemStack stack) {
/* 33 */     getDataTracker().set(ITEM, stack.copyWithCount(1));
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract Item getDefaultItem();
/*    */   
/*    */   public ItemStack getStack() {
/* 40 */     return (ItemStack)getDataTracker().get(ITEM);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void initDataTracker(DataTracker.Builder builder) {
/* 45 */     builder.add(ITEM, new ItemStack((ItemConvertible)getDefaultItem()));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeCustomData(WriteView view) {
/* 50 */     super.writeCustomData(view);
/* 51 */     view.put("Item", ItemStack.CODEC, getStack());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void readCustomData(ReadView view) {
/* 56 */     super.readCustomData(view);
/* 57 */     setItem(view.read("Item", ItemStack.CODEC).orElseGet(() -> new ItemStack((ItemConvertible)getDefaultItem())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\ThrownItemEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */