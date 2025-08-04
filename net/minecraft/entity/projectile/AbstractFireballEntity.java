/*    */ package net.minecraft.entity.projectile;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.FlyingItemEntity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.data.DataTracker;
/*    */ import net.minecraft.entity.data.TrackedData;
/*    */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*    */ import net.minecraft.inventory.StackReference;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class AbstractFireballEntity extends ExplosiveProjectileEntity implements FlyingItemEntity {
/*    */   private static final float MAX_RENDER_DISTANCE_WHEN_NEWLY_SPAWNED = 12.25F;
/*    */   
/*    */   public AbstractFireballEntity(EntityType<? extends AbstractFireballEntity> entityType, World world) {
/* 22 */     super((EntityType)entityType, world);
/*    */   }
/*    */   private static final TrackedData<ItemStack> ITEM = DataTracker.registerData(AbstractFireballEntity.class, TrackedDataHandlerRegistry.ITEM_STACK);
/*    */   public AbstractFireballEntity(EntityType<? extends AbstractFireballEntity> entityType, double d, double e, double f, Vec3d vec3d, World world) {
/* 26 */     super((EntityType)entityType, d, e, f, vec3d, world);
/*    */   }
/*    */   
/*    */   public AbstractFireballEntity(EntityType<? extends AbstractFireballEntity> entityType, LivingEntity livingEntity, Vec3d vec3d, World world) {
/* 30 */     super((EntityType)entityType, livingEntity, vec3d, world);
/*    */   }
/*    */   
/*    */   public void setItem(ItemStack stack) {
/* 34 */     if (stack.isEmpty()) {
/* 35 */       getDataTracker().set(ITEM, getItem());
/*    */     } else {
/* 37 */       getDataTracker().set(ITEM, stack.copyWithCount(1));
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void playExtinguishSound() {}
/*    */ 
/*    */   
/*    */   public ItemStack getStack() {
/* 47 */     return (ItemStack)getDataTracker().get(ITEM);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void initDataTracker(DataTracker.Builder builder) {
/* 52 */     builder.add(ITEM, getItem());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeCustomData(WriteView view) {
/* 57 */     super.writeCustomData(view);
/* 58 */     view.put("Item", ItemStack.CODEC, getStack());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void readCustomData(ReadView view) {
/* 63 */     super.readCustomData(view);
/* 64 */     setItem(view.read("Item", ItemStack.CODEC).orElse(getItem()));
/*    */   }
/*    */   
/*    */   private ItemStack getItem() {
/* 68 */     return new ItemStack((ItemConvertible)Items.FIRE_CHARGE);
/*    */   }
/*    */ 
/*    */   
/*    */   public StackReference getStackReference(int mappedIndex) {
/* 73 */     return (mappedIndex == 0) ? StackReference.of(this::getStack, this::setItem) : super.getStackReference(mappedIndex);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRender(double distance) {
/* 78 */     return (this.age < 2 && distance < 12.25D) ? false : super.shouldRender(distance);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\AbstractFireballEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */