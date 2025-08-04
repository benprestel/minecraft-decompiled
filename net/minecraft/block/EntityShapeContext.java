/*    */ package net.minecraft.block;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.CollisionView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EntityShapeContext implements ShapeContext {
/* 16 */   protected static final ShapeContext ABSENT = new EntityShapeContext(false, false, -1.7976931348623157E308D, ItemStack.EMPTY, fluidState -> false, null)
/*    */     {
/*    */       public boolean isAbove(VoxelShape shape, BlockPos pos, boolean defaultValue) {
/* 19 */         return defaultValue;
/*    */       }
/*    */     };
/*    */ 
/*    */   
/*    */   private final boolean descending;
/*    */   private final double minY;
/*    */   private final boolean placement;
/*    */   private final ItemStack heldItem;
/*    */   private final Predicate<FluidState> walkOnFluidPredicate;
/*    */   @Nullable
/*    */   private final Entity entity;
/*    */   
/*    */   protected EntityShapeContext(boolean descending, boolean placement, double minY, ItemStack heldItem, Predicate<FluidState> walkOnFluidPredicate, @Nullable Entity entity) {
/* 33 */     this.descending = descending;
/* 34 */     this.placement = placement;
/* 35 */     this.minY = minY;
/* 36 */     this.heldItem = heldItem;
/* 37 */     this.walkOnFluidPredicate = walkOnFluidPredicate;
/* 38 */     this.entity = entity;
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   protected EntityShapeContext(Entity entity, boolean collidesWithFluid, boolean placement) {
/* 43 */     this(entity
/* 44 */         .isDescending(), placement, entity
/*    */         
/* 46 */         .getY(), 
/* 47 */         (entity instanceof LivingEntity) ? livingEntity.getMainHandStack() : ItemStack.EMPTY, 
/* 48 */         collidesWithFluid ? (state -> true) : ((entity instanceof LivingEntity) ? (state -> livingEntity.canWalkOnFluid(state)) : (state -> false)), entity);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isHolding(Item item) {
/* 55 */     return this.heldItem.isOf(item);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canWalkOnFluid(FluidState stateAbove, FluidState state) {
/* 60 */     return (this.walkOnFluidPredicate.test(state) && !stateAbove.getFluid().matchesType(state.getFluid()));
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape getCollisionShape(BlockState state, CollisionView world, BlockPos pos) {
/* 65 */     return state.getCollisionShape((BlockView)world, pos, this);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isDescending() {
/* 70 */     return this.descending;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isAbove(VoxelShape shape, BlockPos pos, boolean defaultValue) {
/* 75 */     return (this.minY > pos.getY() + shape.getMax(Direction.Axis.Y) - 9.999999747378752E-6D);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Entity getEntity() {
/* 80 */     return this.entity;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isPlacement() {
/* 85 */     return this.placement;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EntityShapeContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */