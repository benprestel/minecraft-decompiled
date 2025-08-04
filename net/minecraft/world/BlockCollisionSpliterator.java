/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.google.common.collect.AbstractIterator;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.ShapeContext;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.util.CuboidBlockIterator;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockCollisionSpliterator<T>
/*     */   extends AbstractIterator<T> {
/*     */   private final Box box;
/*     */   private final ShapeContext context;
/*     */   private final CuboidBlockIterator blockIterator;
/*     */   private final BlockPos.Mutable pos;
/*     */   private final VoxelShape boxShape;
/*     */   private final CollisionView world;
/*     */   private final boolean forEntity;
/*     */   @Nullable
/*     */   private BlockView chunk;
/*     */   private long chunkPos;
/*     */   private final BiFunction<BlockPos.Mutable, VoxelShape, T> resultFunction;
/*     */   
/*     */   public BlockCollisionSpliterator(CollisionView world, @Nullable Entity entity, Box box, boolean forEntity, BiFunction<BlockPos.Mutable, VoxelShape, T> resultFunction) {
/*  36 */     this(world, (entity == null) ? ShapeContext.absent() : ShapeContext.of(entity), box, forEntity, resultFunction);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockCollisionSpliterator(CollisionView world, ShapeContext context, Box box, boolean forEntity, BiFunction<BlockPos.Mutable, VoxelShape, T> resultFunction) {
/*  42 */     this.context = context;
/*  43 */     this.pos = new BlockPos.Mutable();
/*  44 */     this.boxShape = VoxelShapes.cuboid(box);
/*  45 */     this.world = world;
/*  46 */     this.box = box;
/*  47 */     this.forEntity = forEntity;
/*  48 */     this.resultFunction = resultFunction;
/*  49 */     int i = MathHelper.floor(box.minX - 1.0E-7D) - 1;
/*  50 */     int j = MathHelper.floor(box.maxX + 1.0E-7D) + 1;
/*  51 */     int k = MathHelper.floor(box.minY - 1.0E-7D) - 1;
/*  52 */     int l = MathHelper.floor(box.maxY + 1.0E-7D) + 1;
/*  53 */     int m = MathHelper.floor(box.minZ - 1.0E-7D) - 1;
/*  54 */     int n = MathHelper.floor(box.maxZ + 1.0E-7D) + 1;
/*  55 */     this.blockIterator = new CuboidBlockIterator(i, k, m, j, l, n);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private BlockView getChunk(int x, int z) {
/*  60 */     int i = ChunkSectionPos.getSectionCoord(x);
/*  61 */     int j = ChunkSectionPos.getSectionCoord(z);
/*  62 */     long l = ChunkPos.toLong(i, j);
/*  63 */     if (this.chunk != null && this.chunkPos == l) {
/*  64 */       return this.chunk;
/*     */     }
/*  66 */     BlockView blockView = this.world.getChunkAsView(i, j);
/*  67 */     this.chunk = blockView;
/*  68 */     this.chunkPos = l;
/*  69 */     return blockView;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected T computeNext() {
/*  75 */     while (this.blockIterator.step()) {
/*  76 */       int i = this.blockIterator.getX();
/*  77 */       int j = this.blockIterator.getY();
/*  78 */       int k = this.blockIterator.getZ();
/*  79 */       int l = this.blockIterator.getEdgeCoordinatesCount();
/*  80 */       if (l == 3)
/*  81 */         continue;  BlockView blockView = getChunk(i, k);
/*  82 */       if (blockView == null)
/*  83 */         continue;  this.pos.set(i, j, k);
/*  84 */       BlockState blockState = blockView.getBlockState((BlockPos)this.pos);
/*  85 */       if ((this.forEntity && !blockState.shouldSuffocate(blockView, (BlockPos)this.pos)) || (
/*  86 */         l == 1 && !blockState.exceedsCube()) || (
/*  87 */         l == 2 && !blockState.isOf(Blocks.MOVING_PISTON)))
/*  88 */         continue;  VoxelShape voxelShape = this.context.getCollisionShape(blockState, this.world, (BlockPos)this.pos);
/*  89 */       if (voxelShape == VoxelShapes.fullCube()) {
/*  90 */         if (this.box.intersects(i, j, k, i + 1.0D, j + 1.0D, k + 1.0D))
/*  91 */           return this.resultFunction.apply(this.pos, voxelShape.offset((Vec3i)this.pos)); 
/*     */         continue;
/*     */       } 
/*  94 */       VoxelShape voxelShape2 = voxelShape.offset((Vec3i)this.pos);
/*  95 */       if (!voxelShape2.isEmpty() && VoxelShapes.matchesAnywhere(voxelShape2, this.boxShape, BooleanBiFunction.AND)) {
/*  96 */         return this.resultFunction.apply(this.pos, voxelShape2);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 104 */     return (T)endOfData();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\BlockCollisionSpliterator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */