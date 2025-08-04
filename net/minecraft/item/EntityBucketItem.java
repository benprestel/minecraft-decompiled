/*    */ package net.minecraft.item;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.NbtComponent;
/*    */ import net.minecraft.entity.Bucketable;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EntityBucketItem extends BucketItem {
/*    */   private final EntityType<? extends MobEntity> entityType;
/*    */   
/*    */   public EntityBucketItem(EntityType<? extends MobEntity> type, Fluid fluid, SoundEvent emptyingSound, Item.Settings settings) {
/* 25 */     super(fluid, settings);
/* 26 */     this.entityType = type;
/* 27 */     this.emptyingSound = emptyingSound;
/*    */   }
/*    */   private final SoundEvent emptyingSound;
/*    */   
/*    */   public void onEmptied(@Nullable LivingEntity user, World world, ItemStack stack, BlockPos pos) {
/* 32 */     if (world instanceof ServerWorld) {
/* 33 */       spawnEntity((ServerWorld)world, stack, pos);
/* 34 */       world.emitGameEvent((Entity)user, (RegistryEntry)GameEvent.ENTITY_PLACE, pos);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void playEmptyingSound(@Nullable LivingEntity user, WorldAccess world, BlockPos pos) {
/* 40 */     world.playSound((Entity)user, pos, this.emptyingSound, SoundCategory.NEUTRAL, 1.0F, 1.0F);
/*    */   }
/*    */   
/*    */   private void spawnEntity(ServerWorld world, ItemStack stack, BlockPos pos) {
/* 44 */     MobEntity mobEntity = (MobEntity)this.entityType.create(world, EntityType.copier((World)world, stack, null), pos, SpawnReason.BUCKET, true, false);
/* 45 */     if (mobEntity instanceof Bucketable) { Bucketable bucketable = (Bucketable)mobEntity;
/* 46 */       NbtComponent nbtComponent = (NbtComponent)stack.getOrDefault(DataComponentTypes.BUCKET_ENTITY_DATA, NbtComponent.DEFAULT);
/* 47 */       bucketable.copyDataFromNbt(nbtComponent.copyNbt());
/* 48 */       bucketable.setFromBucket(true); }
/*    */ 
/*    */     
/* 51 */     if (mobEntity != null) {
/* 52 */       world.spawnEntityAndPassengers((Entity)mobEntity);
/* 53 */       mobEntity.playAmbientSound();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\EntityBucketItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */