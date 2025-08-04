/*    */ package net.minecraft.block;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.CollisionView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface ShapeContext
/*    */ {
/*    */   static ShapeContext absent() {
/* 17 */     return EntityShapeContext.ABSENT;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static ShapeContext of(Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: dup
/*    */     //   2: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   5: pop
/*    */     //   6: astore_1
/*    */     //   7: iconst_0
/*    */     //   8: istore_2
/*    */     //   9: aload_1
/*    */     //   10: iload_2
/*    */     //   11: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*    */     //   16: lookupswitch default -> 76, 0 -> 36
/*    */     //   36: aload_1
/*    */     //   37: checkcast net/minecraft/entity/vehicle/AbstractMinecartEntity
/*    */     //   40: astore_3
/*    */     //   41: aload_3
/*    */     //   42: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*    */     //   45: invokestatic areMinecartImprovementsEnabled : (Lnet/minecraft/world/World;)Z
/*    */     //   48: ifeq -> 63
/*    */     //   51: new net/minecraft/block/ExperimentalMinecartShapeContext
/*    */     //   54: dup
/*    */     //   55: aload_3
/*    */     //   56: iconst_0
/*    */     //   57: invokespecial <init> : (Lnet/minecraft/entity/vehicle/AbstractMinecartEntity;Z)V
/*    */     //   60: goto -> 86
/*    */     //   63: new net/minecraft/block/EntityShapeContext
/*    */     //   66: dup
/*    */     //   67: aload_0
/*    */     //   68: iconst_0
/*    */     //   69: iconst_0
/*    */     //   70: invokespecial <init> : (Lnet/minecraft/entity/Entity;ZZ)V
/*    */     //   73: goto -> 86
/*    */     //   76: new net/minecraft/block/EntityShapeContext
/*    */     //   79: dup
/*    */     //   80: aload_0
/*    */     //   81: iconst_0
/*    */     //   82: iconst_0
/*    */     //   83: invokespecial <init> : (Lnet/minecraft/entity/Entity;ZZ)V
/*    */     //   86: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #21	-> 0
/*    */     //   #22	-> 36
/*    */     //   #22	-> 41
/*    */     //   #23	-> 51
/*    */     //   #24	-> 63
/*    */     //   #25	-> 76
/*    */     //   #21	-> 86
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	87	0	entity	Lnet/minecraft/entity/Entity;
/*    */     //   41	35	3	abstractMinecartEntity	Lnet/minecraft/entity/vehicle/AbstractMinecartEntity;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   static ShapeContext of(Entity entity, boolean collidesWithFluid) {
/* 30 */     return new EntityShapeContext(entity, collidesWithFluid, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static ShapeContext ofPlacement(@Nullable PlayerEntity player) {
/* 38 */     PlayerEntity playerEntity2 = player;
/* 39 */     PlayerEntity playerEntity1 = player; return new EntityShapeContext((player != null) ? player.isDescending() : false, true, (player != null) ? player.getY() : -1.7976931348623157E308D, (player instanceof LivingEntity) ? playerEntity2.getMainHandStack() : ItemStack.EMPTY, (player instanceof LivingEntity) ? (state -> livingEntity.canWalkOnFluid(state)) : (state -> false), (Entity)player);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static ShapeContext ofCollision(@Nullable Entity entity, double y) {
/* 49 */     LivingEntity livingEntity = (LivingEntity)entity;
/* 50 */     livingEntity = (LivingEntity)entity; return new EntityShapeContext((entity != null) ? entity.isDescending() : false, true, (entity != null) ? y : -1.7976931348623157E308D, (entity instanceof LivingEntity) ? livingEntity.getMainHandStack() : ItemStack.EMPTY, (entity instanceof LivingEntity) ? (state -> livingEntity.canWalkOnFluid(state)) : (state -> false), entity);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default boolean isPlacement() {
/* 66 */     return false;
/*    */   }
/*    */   
/*    */   boolean isDescending();
/*    */   
/*    */   boolean isAbove(VoxelShape paramVoxelShape, BlockPos paramBlockPos, boolean paramBoolean);
/*    */   
/*    */   boolean isHolding(Item paramItem);
/*    */   
/*    */   boolean canWalkOnFluid(FluidState paramFluidState1, FluidState paramFluidState2);
/*    */   
/*    */   VoxelShape getCollisionShape(BlockState paramBlockState, CollisionView paramCollisionView, BlockPos paramBlockPos);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ShapeContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */