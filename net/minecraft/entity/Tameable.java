/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArraySet;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.entity.EntityQueriable;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface Tameable {
/*    */   @Nullable
/*    */   LazyEntityReference<LivingEntity> getOwnerReference();
/*    */   
/*    */   World getWorld();
/*    */   
/*    */   @Nullable
/*    */   default LivingEntity getOwner() {
/* 16 */     return LazyEntityReference.<LivingEntity>resolve(getOwnerReference(), (EntityQueriable<? super LivingEntity>)getWorld(), LivingEntity.class);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   default LivingEntity getTopLevelOwner() {
/* 21 */     ObjectArraySet<Tameable> objectArraySet = new ObjectArraySet();
/* 22 */     LivingEntity livingEntity = getOwner();
/* 23 */     objectArraySet.add(this);
/*    */     
/* 25 */     while (livingEntity instanceof Tameable) { Tameable tameable = (Tameable)livingEntity;
/*    */       
/* 27 */       LivingEntity livingEntity2 = tameable.getOwner();
/* 28 */       if (objectArraySet.contains(livingEntity2)) {
/* 29 */         return null;
/*    */       }
/*    */       
/* 32 */       objectArraySet.add(livingEntity);
/* 33 */       livingEntity = tameable.getOwner(); }
/*    */ 
/*    */     
/* 36 */     return livingEntity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\Tameable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */