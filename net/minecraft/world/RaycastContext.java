/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.ShapeContext;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ 
/*    */ public class RaycastContext {
/*    */   private final Vec3d start;
/*    */   private final Vec3d end;
/*    */   private final ShapeType shapeType;
/*    */   private final FluidHandling fluid;
/*    */   private final ShapeContext shapeContext;
/*    */   
/*    */   public RaycastContext(Vec3d start, Vec3d end, ShapeType shapeType, FluidHandling fluidHandling, Entity entity) {
/* 24 */     this(start, end, shapeType, fluidHandling, ShapeContext.of(entity));
/*    */   }
/*    */   
/*    */   public RaycastContext(Vec3d start, Vec3d end, ShapeType shapeType, FluidHandling fluidHandling, ShapeContext shapeContext) {
/* 28 */     this.start = start;
/* 29 */     this.end = end;
/* 30 */     this.shapeType = shapeType;
/* 31 */     this.fluid = fluidHandling;
/* 32 */     this.shapeContext = shapeContext;
/*    */   }
/*    */   
/*    */   public Vec3d getEnd() {
/* 36 */     return this.end;
/*    */   }
/*    */   
/*    */   public Vec3d getStart() {
/* 40 */     return this.start;
/*    */   }
/*    */   
/*    */   public VoxelShape getBlockShape(BlockState state, BlockView world, BlockPos pos) {
/* 44 */     return this.shapeType.get(state, world, pos, this.shapeContext);
/*    */   }
/*    */   
/*    */   public VoxelShape getFluidShape(FluidState state, BlockView world, BlockPos pos) {
/* 48 */     return this.fluid.handled(state) ? state.getShape(world, pos) : VoxelShapes.empty();
/*    */   }
/*    */   public static interface ShapeProvider {
/*    */     VoxelShape get(BlockState param1BlockState, BlockView param1BlockView, BlockPos param1BlockPos, ShapeContext param1ShapeContext); }
/* 52 */   public enum FluidHandling { NONE((String)(state -> false)), SOURCE_ONLY((String)FluidState::isStill), ANY((String)FluidState::isStill), WATER((String)FluidState::isStill); private final Predicate<FluidState> predicate;
/*    */     static {
/* 54 */       ANY = new FluidHandling("ANY", 2, state -> !state.isEmpty());
/* 55 */       WATER = new FluidHandling("WATER", 3, state -> state.isIn(FluidTags.WATER));
/*    */     }
/*    */ 
/*    */     
/*    */     FluidHandling(Predicate<FluidState> predicate) {
/* 60 */       this.predicate = predicate;
/*    */     }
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public boolean handled(FluidState state)
/*    */     {
/* 86 */       return this.predicate.test(state); } } public enum ShapeType implements ShapeProvider { public VoxelShape get(BlockState blockState, BlockView blockView, BlockPos blockPos, ShapeContext shapeContext) { return this.provider.get(blockState, blockView, blockPos, shapeContext); }
/*    */ 
/*    */     
/*    */     COLLIDER((String)AbstractBlock.AbstractBlockState::getCollisionShape),
/*    */     OUTLINE((String)AbstractBlock.AbstractBlockState::getOutlineShape),
/*    */     VISUAL((String)AbstractBlock.AbstractBlockState::getCameraCollisionShape),
/*    */     FALLDAMAGE_RESETTING((String)AbstractBlock.AbstractBlockState::getCameraCollisionShape);
/*    */     private final RaycastContext.ShapeProvider provider;
/*    */     
/*    */     ShapeType(RaycastContext.ShapeProvider provider) {
/*    */       this.provider = provider;
/*    */     }
/*    */     
/*    */     static {
/*    */       FALLDAMAGE_RESETTING = new ShapeType("FALLDAMAGE_RESETTING", 3, (state, world, pos, context) -> state.isIn(BlockTags.FALL_DAMAGE_RESETTING) ? VoxelShapes.fullCube() : VoxelShapes.empty());
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\RaycastContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */