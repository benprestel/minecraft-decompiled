/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.DoorBlock;
/*     */ import net.minecraft.block.FenceGateBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.chunk.ChunkCache;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class LandPathNodeMaker
/*     */   extends PathNodeMaker
/*     */ {
/*     */   public static final double Y_OFFSET = 0.5D;
/*     */   private static final double MIN_STEP_HEIGHT = 1.125D;
/*     */   private final Long2ObjectMap<PathNodeType> nodeTypes = (Long2ObjectMap<PathNodeType>)new Long2ObjectOpenHashMap();
/*     */   private final Object2BooleanMap<Box> collidedBoxes = (Object2BooleanMap<Box>)new Object2BooleanOpenHashMap();
/*     */   private final PathNode[] successors = new PathNode[Direction.Type.HORIZONTAL.getFacingCount()];
/*     */   
/*     */   public void init(ChunkCache cachedWorld, MobEntity entity) {
/*  42 */     super.init(cachedWorld, entity);
/*  43 */     entity.onStartPathfinding();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  48 */     this.entity.onFinishPathfinding();
/*  49 */     this.nodeTypes.clear();
/*  50 */     this.collidedBoxes.clear();
/*  51 */     super.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PathNode getStart() {
/*     */     // Byte code:
/*     */     //   0: new net/minecraft/util/math/BlockPos$Mutable
/*     */     //   3: dup
/*     */     //   4: invokespecial <init> : ()V
/*     */     //   7: astore_2
/*     */     //   8: aload_0
/*     */     //   9: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   12: invokevirtual getBlockY : ()I
/*     */     //   15: istore_1
/*     */     //   16: aload_0
/*     */     //   17: getfield context : Lnet/minecraft/entity/ai/pathing/PathContext;
/*     */     //   20: aload_2
/*     */     //   21: aload_0
/*     */     //   22: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   25: invokevirtual getX : ()D
/*     */     //   28: iload_1
/*     */     //   29: i2d
/*     */     //   30: aload_0
/*     */     //   31: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   34: invokevirtual getZ : ()D
/*     */     //   37: invokevirtual set : (DDD)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   40: invokevirtual getBlockState : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;
/*     */     //   43: astore_3
/*     */     //   44: aload_0
/*     */     //   45: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   48: aload_3
/*     */     //   49: invokevirtual getFluidState : ()Lnet/minecraft/fluid/FluidState;
/*     */     //   52: invokevirtual canWalkOnFluid : (Lnet/minecraft/fluid/FluidState;)Z
/*     */     //   55: ifeq -> 112
/*     */     //   58: aload_0
/*     */     //   59: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   62: aload_3
/*     */     //   63: invokevirtual getFluidState : ()Lnet/minecraft/fluid/FluidState;
/*     */     //   66: invokevirtual canWalkOnFluid : (Lnet/minecraft/fluid/FluidState;)Z
/*     */     //   69: ifeq -> 106
/*     */     //   72: iinc #1, 1
/*     */     //   75: aload_0
/*     */     //   76: getfield context : Lnet/minecraft/entity/ai/pathing/PathContext;
/*     */     //   79: aload_2
/*     */     //   80: aload_0
/*     */     //   81: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   84: invokevirtual getX : ()D
/*     */     //   87: iload_1
/*     */     //   88: i2d
/*     */     //   89: aload_0
/*     */     //   90: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   93: invokevirtual getZ : ()D
/*     */     //   96: invokevirtual set : (DDD)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   99: invokevirtual getBlockState : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;
/*     */     //   102: astore_3
/*     */     //   103: goto -> 58
/*     */     //   106: iinc #1, -1
/*     */     //   109: goto -> 319
/*     */     //   112: aload_0
/*     */     //   113: invokevirtual canSwim : ()Z
/*     */     //   116: ifeq -> 193
/*     */     //   119: aload_0
/*     */     //   120: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   123: invokevirtual isTouchingWater : ()Z
/*     */     //   126: ifeq -> 193
/*     */     //   129: aload_3
/*     */     //   130: getstatic net/minecraft/block/Blocks.WATER : Lnet/minecraft/block/Block;
/*     */     //   133: invokevirtual isOf : (Lnet/minecraft/block/Block;)Z
/*     */     //   136: ifne -> 153
/*     */     //   139: aload_3
/*     */     //   140: invokevirtual getFluidState : ()Lnet/minecraft/fluid/FluidState;
/*     */     //   143: getstatic net/minecraft/fluid/Fluids.WATER : Lnet/minecraft/fluid/FlowableFluid;
/*     */     //   146: iconst_0
/*     */     //   147: invokevirtual getStill : (Z)Lnet/minecraft/fluid/FluidState;
/*     */     //   150: if_acmpne -> 187
/*     */     //   153: iinc #1, 1
/*     */     //   156: aload_0
/*     */     //   157: getfield context : Lnet/minecraft/entity/ai/pathing/PathContext;
/*     */     //   160: aload_2
/*     */     //   161: aload_0
/*     */     //   162: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   165: invokevirtual getX : ()D
/*     */     //   168: iload_1
/*     */     //   169: i2d
/*     */     //   170: aload_0
/*     */     //   171: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   174: invokevirtual getZ : ()D
/*     */     //   177: invokevirtual set : (DDD)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   180: invokevirtual getBlockState : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;
/*     */     //   183: astore_3
/*     */     //   184: goto -> 129
/*     */     //   187: iinc #1, -1
/*     */     //   190: goto -> 319
/*     */     //   193: aload_0
/*     */     //   194: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   197: invokevirtual isOnGround : ()Z
/*     */     //   200: ifeq -> 221
/*     */     //   203: aload_0
/*     */     //   204: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   207: invokevirtual getY : ()D
/*     */     //   210: ldc2_w 0.5
/*     */     //   213: dadd
/*     */     //   214: invokestatic floor : (D)I
/*     */     //   217: istore_1
/*     */     //   218: goto -> 319
/*     */     //   221: aload_2
/*     */     //   222: aload_0
/*     */     //   223: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   226: invokevirtual getX : ()D
/*     */     //   229: aload_0
/*     */     //   230: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   233: invokevirtual getY : ()D
/*     */     //   236: dconst_1
/*     */     //   237: dadd
/*     */     //   238: aload_0
/*     */     //   239: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   242: invokevirtual getZ : ()D
/*     */     //   245: invokevirtual set : (DDD)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   248: pop
/*     */     //   249: aload_2
/*     */     //   250: invokevirtual getY : ()I
/*     */     //   253: aload_0
/*     */     //   254: getfield context : Lnet/minecraft/entity/ai/pathing/PathContext;
/*     */     //   257: invokevirtual getWorld : ()Lnet/minecraft/world/CollisionView;
/*     */     //   260: invokeinterface getBottomY : ()I
/*     */     //   265: if_icmple -> 319
/*     */     //   268: aload_2
/*     */     //   269: invokevirtual getY : ()I
/*     */     //   272: istore_1
/*     */     //   273: aload_2
/*     */     //   274: aload_2
/*     */     //   275: invokevirtual getY : ()I
/*     */     //   278: iconst_1
/*     */     //   279: isub
/*     */     //   280: invokevirtual setY : (I)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   283: pop
/*     */     //   284: aload_0
/*     */     //   285: getfield context : Lnet/minecraft/entity/ai/pathing/PathContext;
/*     */     //   288: aload_2
/*     */     //   289: invokevirtual getBlockState : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;
/*     */     //   292: astore #4
/*     */     //   294: aload #4
/*     */     //   296: invokevirtual isAir : ()Z
/*     */     //   299: ifne -> 316
/*     */     //   302: aload #4
/*     */     //   304: getstatic net/minecraft/entity/ai/pathing/NavigationType.LAND : Lnet/minecraft/entity/ai/pathing/NavigationType;
/*     */     //   307: invokevirtual canPathfindThrough : (Lnet/minecraft/entity/ai/pathing/NavigationType;)Z
/*     */     //   310: ifne -> 316
/*     */     //   313: goto -> 319
/*     */     //   316: goto -> 249
/*     */     //   319: aload_0
/*     */     //   320: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   323: invokevirtual getBlockPos : ()Lnet/minecraft/util/math/BlockPos;
/*     */     //   326: astore #4
/*     */     //   328: aload_0
/*     */     //   329: aload_2
/*     */     //   330: aload #4
/*     */     //   332: invokevirtual getX : ()I
/*     */     //   335: iload_1
/*     */     //   336: aload #4
/*     */     //   338: invokevirtual getZ : ()I
/*     */     //   341: invokevirtual set : (III)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   344: invokevirtual canPathThrough : (Lnet/minecraft/util/math/BlockPos;)Z
/*     */     //   347: ifne -> 457
/*     */     //   350: aload_0
/*     */     //   351: getfield entity : Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   354: invokevirtual getBoundingBox : ()Lnet/minecraft/util/math/Box;
/*     */     //   357: astore #5
/*     */     //   359: aload_0
/*     */     //   360: aload_2
/*     */     //   361: aload #5
/*     */     //   363: getfield minX : D
/*     */     //   366: iload_1
/*     */     //   367: i2d
/*     */     //   368: aload #5
/*     */     //   370: getfield minZ : D
/*     */     //   373: invokevirtual set : (DDD)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   376: invokevirtual canPathThrough : (Lnet/minecraft/util/math/BlockPos;)Z
/*     */     //   379: ifne -> 451
/*     */     //   382: aload_0
/*     */     //   383: aload_2
/*     */     //   384: aload #5
/*     */     //   386: getfield minX : D
/*     */     //   389: iload_1
/*     */     //   390: i2d
/*     */     //   391: aload #5
/*     */     //   393: getfield maxZ : D
/*     */     //   396: invokevirtual set : (DDD)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   399: invokevirtual canPathThrough : (Lnet/minecraft/util/math/BlockPos;)Z
/*     */     //   402: ifne -> 451
/*     */     //   405: aload_0
/*     */     //   406: aload_2
/*     */     //   407: aload #5
/*     */     //   409: getfield maxX : D
/*     */     //   412: iload_1
/*     */     //   413: i2d
/*     */     //   414: aload #5
/*     */     //   416: getfield minZ : D
/*     */     //   419: invokevirtual set : (DDD)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   422: invokevirtual canPathThrough : (Lnet/minecraft/util/math/BlockPos;)Z
/*     */     //   425: ifne -> 451
/*     */     //   428: aload_0
/*     */     //   429: aload_2
/*     */     //   430: aload #5
/*     */     //   432: getfield maxX : D
/*     */     //   435: iload_1
/*     */     //   436: i2d
/*     */     //   437: aload #5
/*     */     //   439: getfield maxZ : D
/*     */     //   442: invokevirtual set : (DDD)Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   445: invokevirtual canPathThrough : (Lnet/minecraft/util/math/BlockPos;)Z
/*     */     //   448: ifeq -> 457
/*     */     //   451: aload_0
/*     */     //   452: aload_2
/*     */     //   453: invokevirtual getStart : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/entity/ai/pathing/PathNode;
/*     */     //   456: areturn
/*     */     //   457: aload_0
/*     */     //   458: new net/minecraft/util/math/BlockPos
/*     */     //   461: dup
/*     */     //   462: aload #4
/*     */     //   464: invokevirtual getX : ()I
/*     */     //   467: iload_1
/*     */     //   468: aload #4
/*     */     //   470: invokevirtual getZ : ()I
/*     */     //   473: invokespecial <init> : (III)V
/*     */     //   476: invokevirtual getStart : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/entity/ai/pathing/PathNode;
/*     */     //   479: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #56	-> 0
/*     */     //   #57	-> 8
/*     */     //   #58	-> 16
/*     */     //   #59	-> 44
/*     */     //   #84	-> 58
/*     */     //   #85	-> 72
/*     */     //   #85	-> 75
/*     */     //   #88	-> 106
/*     */     //   #60	-> 112
/*     */     //   #62	-> 129
/*     */     //   #67	-> 153
/*     */     //   #67	-> 156
/*     */     //   #63	-> 187
/*     */     //   #69	-> 193
/*     */     //   #70	-> 203
/*     */     //   #72	-> 221
/*     */     //   #74	-> 249
/*     */     //   #75	-> 268
/*     */     //   #76	-> 273
/*     */     //   #77	-> 284
/*     */     //   #78	-> 294
/*     */     //   #91	-> 319
/*     */     //   #92	-> 328
/*     */     //   #93	-> 350
/*     */     //   #94	-> 359
/*     */     //   #95	-> 396
/*     */     //   #96	-> 419
/*     */     //   #97	-> 442
/*     */     //   #98	-> 451
/*     */     //   #102	-> 457
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	480	0	this	Lnet/minecraft/entity/ai/pathing/LandPathNodeMaker;
/*     */     //   8	472	2	mutable	Lnet/minecraft/util/math/BlockPos$Mutable;
/*     */     //   16	464	1	i	I
/*     */     //   44	436	3	blockState	Lnet/minecraft/block/BlockState;
/*     */     //   294	22	4	blockState2	Lnet/minecraft/block/BlockState;
/*     */     //   328	152	4	blockPos	Lnet/minecraft/util/math/BlockPos;
/*     */     //   359	98	5	box	Lnet/minecraft/util/math/Box;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected PathNode getStart(BlockPos pos) {
/* 106 */     PathNode pathNode = getNode(pos);
/* 107 */     pathNode.type = getNodeType(pathNode.x, pathNode.y, pathNode.z);
/* 108 */     pathNode.penalty = this.entity.getPathfindingPenalty(pathNode.type);
/* 109 */     return pathNode;
/*     */   }
/*     */   
/*     */   protected boolean canPathThrough(BlockPos pos) {
/* 113 */     PathNodeType pathNodeType = getNodeType(pos.getX(), pos.getY(), pos.getZ());
/* 114 */     return (pathNodeType != PathNodeType.OPEN && this.entity.getPathfindingPenalty(pathNodeType) >= 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public TargetPathNode getNode(double x, double y, double z) {
/* 119 */     return createNode(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSuccessors(PathNode[] successors, PathNode node) {
/* 124 */     int i = 0;
/* 125 */     int j = 0;
/* 126 */     PathNodeType pathNodeType = getNodeType(node.x, node.y + 1, node.z);
/* 127 */     PathNodeType pathNodeType2 = getNodeType(node.x, node.y, node.z);
/* 128 */     if (this.entity.getPathfindingPenalty(pathNodeType) >= 0.0F && pathNodeType2 != PathNodeType.STICKY_HONEY) {
/* 129 */       j = MathHelper.floor(Math.max(1.0F, this.entity.getStepHeight()));
/*     */     }
/*     */     
/* 132 */     double d = getFeetY(new BlockPos(node.x, node.y, node.z));
/*     */     
/* 134 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 135 */       PathNode pathNode = getPathNode(node.x + direction.getOffsetX(), node.y, node.z + direction.getOffsetZ(), j, d, direction, pathNodeType2);
/* 136 */       this.successors[direction.getHorizontalQuarterTurns()] = pathNode;
/* 137 */       if (isValidAdjacentSuccessor(pathNode, node)) {
/* 138 */         successors[i++] = pathNode;
/*     */       }
/*     */     } 
/*     */     
/* 142 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 143 */       Direction direction2 = direction.rotateYClockwise();
/* 144 */       if (isValidDiagonalSuccessor(node, this.successors[direction.getHorizontalQuarterTurns()], this.successors[direction2.getHorizontalQuarterTurns()])) {
/* 145 */         PathNode pathNode2 = getPathNode(node.x + direction.getOffsetX() + direction2.getOffsetX(), node.y, node.z + direction.getOffsetZ() + direction2.getOffsetZ(), j, d, direction, pathNodeType2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 154 */         if (isValidDiagonalSuccessor(pathNode2)) {
/* 155 */           successors[i++] = pathNode2;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 160 */     return i;
/*     */   }
/*     */   
/*     */   protected boolean isValidAdjacentSuccessor(@Nullable PathNode node, PathNode successor) {
/* 164 */     return (node != null && !node.visited && (node.penalty >= 0.0F || successor.penalty < 0.0F));
/*     */   }
/*     */   
/*     */   protected boolean isValidDiagonalSuccessor(PathNode xNode, @Nullable PathNode zNode, @Nullable PathNode xDiagNode) {
/* 168 */     if (xDiagNode == null || zNode == null || xDiagNode.y > xNode.y || zNode.y > xNode.y)
/* 169 */       return false; 
/* 170 */     if (zNode.type == PathNodeType.WALKABLE_DOOR || xDiagNode.type == PathNodeType.WALKABLE_DOOR)
/*     */     {
/*     */ 
/*     */       
/* 174 */       return false; } 
/*     */     boolean bl = (xDiagNode.type == PathNodeType.FENCE && zNode.type == PathNodeType.FENCE && this.entity.getWidth() < 0.5D);
/*     */     return ((xDiagNode.y < xNode.y || xDiagNode.penalty >= 0.0F || bl) && (zNode.y < xNode.y || zNode.penalty >= 0.0F || bl));
/*     */   }
/*     */   protected boolean isValidDiagonalSuccessor(@Nullable PathNode node) {
/* 179 */     if (node == null || node.visited) {
/* 180 */       return false;
/*     */     }
/* 182 */     return (node.type == PathNodeType.WALKABLE_DOOR) ? false : ((node.penalty >= 0.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isBlocked(PathNodeType nodeType) {
/* 187 */     return (nodeType == PathNodeType.FENCE || nodeType == PathNodeType.DOOR_WOOD_CLOSED || nodeType == PathNodeType.DOOR_IRON_CLOSED);
/*     */   }
/*     */   
/*     */   private boolean isBlocked(PathNode node) {
/* 191 */     Box box = this.entity.getBoundingBox();
/*     */ 
/*     */ 
/*     */     
/* 195 */     Vec3d vec3d = new Vec3d(node.x - this.entity.getX() + box.getLengthX() / 2.0D, node.y - this.entity.getY() + box.getLengthY() / 2.0D, node.z - this.entity.getZ() + box.getLengthZ() / 2.0D);
/*     */     
/* 197 */     int i = MathHelper.ceil(vec3d.length() / box.getAverageSideLength());
/* 198 */     vec3d = vec3d.multiply((1.0F / i));
/*     */     
/* 200 */     for (int j = 1; j <= i; j++) {
/* 201 */       box = box.offset(vec3d);
/* 202 */       if (checkBoxCollision(box)) {
/* 203 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 207 */     return true;
/*     */   }
/*     */   
/*     */   protected double getFeetY(BlockPos pos) {
/* 211 */     CollisionView collisionView = this.context.getWorld();
/* 212 */     return ((canSwim() || isAmphibious()) && collisionView.getFluidState(pos).isIn(FluidTags.WATER)) ? (pos.getY() + 0.5D) : getFeetY((BlockView)collisionView, pos);
/*     */   }
/*     */   
/*     */   public static double getFeetY(BlockView world, BlockPos pos) {
/* 216 */     BlockPos blockPos = pos.down();
/* 217 */     VoxelShape voxelShape = world.getBlockState(blockPos).getCollisionShape(world, blockPos);
/* 218 */     return blockPos.getY() + (voxelShape.isEmpty() ? 0.0D : voxelShape.getMax(Direction.Axis.Y));
/*     */   }
/*     */   
/*     */   protected boolean isAmphibious() {
/* 222 */     return false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected PathNode getPathNode(int x, int y, int z, int maxYStep, double lastFeetY, Direction direction, PathNodeType nodeType) {
/* 227 */     PathNode pathNode = null;
/* 228 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 229 */     double d = getFeetY((BlockPos)mutable.set(x, y, z));
/* 230 */     if (d - lastFeetY > getStepHeight()) {
/* 231 */       return null;
/*     */     }
/* 233 */     PathNodeType pathNodeType = getNodeType(x, y, z);
/* 234 */     float f = this.entity.getPathfindingPenalty(pathNodeType);
/* 235 */     if (f >= 0.0F) {
/* 236 */       pathNode = getNodeWith(x, y, z, pathNodeType, f);
/*     */     }
/*     */     
/* 239 */     if (isBlocked(nodeType) && pathNode != null && pathNode.penalty >= 0.0F && !isBlocked(pathNode)) {
/* 240 */       pathNode = null;
/*     */     }
/*     */     
/* 243 */     if (pathNodeType == PathNodeType.WALKABLE || (isAmphibious() && pathNodeType == PathNodeType.WATER))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 261 */       return pathNode; }  if ((pathNode == null || pathNode.penalty < 0.0F) && maxYStep > 0 && (pathNodeType != PathNodeType.FENCE || canWalkOverFences()) && pathNodeType != PathNodeType.UNPASSABLE_RAIL && pathNodeType != PathNodeType.TRAPDOOR && pathNodeType != PathNodeType.POWDER_SNOW) { pathNode = getJumpOnTopNode(x, y, z, maxYStep, lastFeetY, direction, nodeType, mutable); }
/*     */     else if (!isAmphibious() && pathNodeType == PathNodeType.WATER && !canSwim()) { pathNode = getNonWaterNodeBelow(x, y, z, pathNode); }
/*     */     else if (pathNodeType == PathNodeType.OPEN)
/*     */     { pathNode = getOpenNode(x, y, z); }
/*     */     else if (isBlocked(pathNodeType) && pathNode == null)
/*     */     { pathNode = getNodeWith(x, y, z, pathNodeType); }
/* 267 */      return pathNode; } private double getStepHeight() { return Math.max(1.125D, this.entity.getStepHeight()); }
/*     */ 
/*     */   
/*     */   private PathNode getNodeWith(int x, int y, int z, PathNodeType type, float penalty) {
/* 271 */     PathNode pathNode = getNode(x, y, z);
/* 272 */     pathNode.type = type;
/* 273 */     pathNode.penalty = Math.max(pathNode.penalty, penalty);
/* 274 */     return pathNode;
/*     */   }
/*     */   
/*     */   private PathNode getBlockedNode(int x, int y, int z) {
/* 278 */     PathNode pathNode = getNode(x, y, z);
/* 279 */     pathNode.type = PathNodeType.BLOCKED;
/* 280 */     pathNode.penalty = -1.0F;
/* 281 */     return pathNode;
/*     */   }
/*     */   
/*     */   private PathNode getNodeWith(int x, int y, int z, PathNodeType type) {
/* 285 */     PathNode pathNode = getNode(x, y, z);
/* 286 */     pathNode.visited = true;
/* 287 */     pathNode.type = type;
/* 288 */     pathNode.penalty = type.getDefaultPenalty();
/* 289 */     return pathNode;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private PathNode getJumpOnTopNode(int x, int y, int z, int maxYStep, double lastFeetY, Direction direction, PathNodeType nodeType, BlockPos.Mutable mutablePos) {
/* 294 */     PathNode pathNode = getPathNode(x, y + 1, z, maxYStep - 1, lastFeetY, direction, nodeType);
/* 295 */     if (pathNode == null)
/* 296 */       return null; 
/* 297 */     if (this.entity.getWidth() >= 1.0F)
/* 298 */       return pathNode; 
/* 299 */     if (pathNode.type != PathNodeType.OPEN && pathNode.type != PathNodeType.WALKABLE) {
/* 300 */       return pathNode;
/*     */     }
/* 302 */     double d = (x - direction.getOffsetX()) + 0.5D;
/* 303 */     double e = (z - direction.getOffsetZ()) + 0.5D;
/* 304 */     double f = this.entity.getWidth() / 2.0D;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 310 */     Box box = new Box(d - f, getFeetY((BlockPos)mutablePos.set(d, (y + 1), e)) + 0.001D, e - f, d + f, this.entity.getHeight() + getFeetY((BlockPos)mutablePos.set(pathNode.x, pathNode.y, pathNode.z)) - 0.002D, e + f);
/*     */ 
/*     */     
/* 313 */     return checkBoxCollision(box) ? null : pathNode;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private PathNode getNonWaterNodeBelow(int x, int y, int z, @Nullable PathNode node) {
/* 319 */     for (; --y > this.entity.getWorld().getBottomY(); y--) {
/*     */ 
/*     */       
/* 322 */       PathNodeType pathNodeType = getNodeType(x, y, z);
/* 323 */       if (pathNodeType == PathNodeType.WATER) {
/*     */ 
/*     */ 
/*     */         
/* 327 */         node = getNodeWith(x, y, z, pathNodeType, this.entity.getPathfindingPenalty(pathNodeType));
/*     */       } else {
/*     */         return node;
/*     */       } 
/* 331 */     }  return node;
/*     */   }
/*     */   
/*     */   private PathNode getOpenNode(int x, int y, int z) {
/* 335 */     for (int i = y - 1; i >= this.entity.getWorld().getBottomY(); i--) {
/* 336 */       if (y - i > this.entity.getSafeFallDistance()) {
/* 337 */         return getBlockedNode(x, i, z);
/*     */       }
/*     */       
/* 340 */       PathNodeType pathNodeType = getNodeType(x, i, z);
/* 341 */       float f = this.entity.getPathfindingPenalty(pathNodeType);
/* 342 */       if (pathNodeType != PathNodeType.OPEN) {
/* 343 */         if (f >= 0.0F) {
/* 344 */           return getNodeWith(x, i, z, pathNodeType, f);
/*     */         }
/*     */         
/* 347 */         return getBlockedNode(x, i, z);
/*     */       } 
/*     */     } 
/*     */     
/* 351 */     return getBlockedNode(x, y, z);
/*     */   }
/*     */   
/*     */   private boolean checkBoxCollision(Box box) {
/* 355 */     return this.collidedBoxes.computeIfAbsent(box, box2 -> !this.context.getWorld().isSpaceEmpty((Entity)this.entity, box));
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNodeType getNodeType(int x, int y, int z) {
/* 360 */     return (PathNodeType)this.nodeTypes.computeIfAbsent(BlockPos.asLong(x, y, z), l -> getNodeType(this.context, i, j, k, this.entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNodeType getNodeType(PathContext context, int x, int y, int z, MobEntity mob) {
/* 365 */     Set<PathNodeType> set = getCollidingNodeTypes(context, x, y, z);
/* 366 */     if (set.contains(PathNodeType.FENCE))
/* 367 */       return PathNodeType.FENCE; 
/* 368 */     if (set.contains(PathNodeType.UNPASSABLE_RAIL)) {
/* 369 */       return PathNodeType.UNPASSABLE_RAIL;
/*     */     }
/* 371 */     PathNodeType pathNodeType = PathNodeType.BLOCKED;
/*     */     
/* 373 */     for (PathNodeType pathNodeType2 : set) {
/* 374 */       if (mob.getPathfindingPenalty(pathNodeType2) < 0.0F) {
/* 375 */         return pathNodeType2;
/*     */       }
/*     */       
/* 378 */       if (mob.getPathfindingPenalty(pathNodeType2) >= mob.getPathfindingPenalty(pathNodeType)) {
/* 379 */         pathNodeType = pathNodeType2;
/*     */       }
/*     */     } 
/*     */     
/* 383 */     if (this.entityBlockXSize <= 1 && pathNodeType != PathNodeType.OPEN && mob.getPathfindingPenalty(pathNodeType) == 0.0F && getDefaultNodeType(context, x, y, z) == PathNodeType.OPEN)
/*     */     {
/*     */ 
/*     */       
/* 387 */       return PathNodeType.OPEN; } 
/* 388 */     return pathNodeType;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<PathNodeType> getCollidingNodeTypes(PathContext context, int x, int y, int z) {
/* 393 */     EnumSet<PathNodeType> enumSet = EnumSet.noneOf(PathNodeType.class);
/*     */     
/* 395 */     for (int i = 0; i < this.entityBlockXSize; i++) {
/* 396 */       for (int j = 0; j < this.entityBlockYSize; j++) {
/* 397 */         for (int k = 0; k < this.entityBlockZSize; k++) {
/* 398 */           int l = i + x;
/* 399 */           int m = j + y;
/* 400 */           int n = k + z;
/* 401 */           PathNodeType pathNodeType = getDefaultNodeType(context, l, m, n);
/* 402 */           BlockPos blockPos = this.entity.getBlockPos();
/* 403 */           boolean bl = canEnterOpenDoors();
/* 404 */           if (pathNodeType == PathNodeType.DOOR_WOOD_CLOSED && canOpenDoors() && bl) {
/* 405 */             pathNodeType = PathNodeType.WALKABLE_DOOR;
/*     */           }
/*     */           
/* 408 */           if (pathNodeType == PathNodeType.DOOR_OPEN && !bl) {
/* 409 */             pathNodeType = PathNodeType.BLOCKED;
/*     */           }
/*     */           
/* 412 */           if (pathNodeType == PathNodeType.RAIL && getDefaultNodeType(context, blockPos.getX(), blockPos.getY(), blockPos.getZ()) != PathNodeType.RAIL && getDefaultNodeType(context, blockPos.getX(), blockPos.getY() - 1, blockPos.getZ()) != PathNodeType.RAIL)
/*     */           {
/*     */             
/* 415 */             pathNodeType = PathNodeType.UNPASSABLE_RAIL;
/*     */           }
/*     */           
/* 418 */           enumSet.add(pathNodeType);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 423 */     return enumSet;
/*     */   }
/*     */ 
/*     */   
/*     */   public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) {
/* 428 */     return getLandNodeType(context, new BlockPos.Mutable(x, y, z));
/*     */   }
/*     */   
/*     */   public static PathNodeType getLandNodeType(MobEntity entity, BlockPos pos) {
/* 432 */     return getLandNodeType(new PathContext((CollisionView)entity.getWorld(), entity), pos.mutableCopy());
/*     */   }
/*     */   
/*     */   public static PathNodeType getLandNodeType(PathContext context, BlockPos.Mutable pos) {
/* 436 */     int i = pos.getX();
/* 437 */     int j = pos.getY();
/* 438 */     int k = pos.getZ();
/* 439 */     PathNodeType pathNodeType = context.getNodeType(i, j, k);
/* 440 */     if (pathNodeType != PathNodeType.OPEN || j < context.getWorld().getBottomY() + 1)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 452 */       return pathNodeType; }  switch (null.field_47414[context.getNodeType(i, j - 1, k).ordinal()]) { case 1: case 2: case 3: case 4: case 5: 
/*     */       case 6: 
/*     */       case 7: 
/*     */       case 8: 
/*     */       case 9: 
/* 457 */       case 10:  }  return getNodeTypeFromNeighbors(context, i, j, k, PathNodeType.WALKABLE); } public static PathNodeType getNodeTypeFromNeighbors(PathContext context, int x, int y, int z, PathNodeType fallback) { for (int i = -1; i <= 1; i++) {
/* 458 */       for (int j = -1; j <= 1; j++) {
/* 459 */         for (int k = -1; k <= 1; k++) {
/* 460 */           if (i != 0 || k != 0) {
/* 461 */             PathNodeType pathNodeType = context.getNodeType(x + i, y + j, z + k);
/* 462 */             if (pathNodeType == PathNodeType.DAMAGE_OTHER) {
/* 463 */               return PathNodeType.DANGER_OTHER;
/*     */             }
/*     */             
/* 466 */             if (pathNodeType == PathNodeType.DAMAGE_FIRE || pathNodeType == PathNodeType.LAVA) {
/* 467 */               return PathNodeType.DANGER_FIRE;
/*     */             }
/*     */             
/* 470 */             if (pathNodeType == PathNodeType.WATER) {
/* 471 */               return PathNodeType.WATER_BORDER;
/*     */             }
/*     */             
/* 474 */             if (pathNodeType == PathNodeType.DAMAGE_CAUTIOUS) {
/* 475 */               return PathNodeType.DAMAGE_CAUTIOUS;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 482 */     return fallback; }
/*     */ 
/*     */   
/*     */   protected static PathNodeType getCommonNodeType(BlockView world, BlockPos pos) {
/* 486 */     BlockState blockState = world.getBlockState(pos);
/* 487 */     Block block = blockState.getBlock();
/* 488 */     if (blockState.isAir())
/* 489 */       return PathNodeType.OPEN; 
/* 490 */     if (blockState.isIn(BlockTags.TRAPDOORS) || blockState.isOf(Blocks.LILY_PAD) || blockState.isOf(Blocks.BIG_DRIPLEAF))
/* 491 */       return PathNodeType.TRAPDOOR; 
/* 492 */     if (blockState.isOf(Blocks.POWDER_SNOW))
/* 493 */       return PathNodeType.POWDER_SNOW; 
/* 494 */     if (blockState.isOf(Blocks.CACTUS) || blockState.isOf(Blocks.SWEET_BERRY_BUSH))
/* 495 */       return PathNodeType.DAMAGE_OTHER; 
/* 496 */     if (blockState.isOf(Blocks.HONEY_BLOCK))
/* 497 */       return PathNodeType.STICKY_HONEY; 
/* 498 */     if (blockState.isOf(Blocks.COCOA))
/* 499 */       return PathNodeType.COCOA; 
/* 500 */     if (blockState.isOf(Blocks.WITHER_ROSE) || blockState.isOf(Blocks.POINTED_DRIPSTONE))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 528 */       return PathNodeType.DAMAGE_CAUTIOUS; }  FluidState fluidState = blockState.getFluidState(); if (fluidState.isIn(FluidTags.LAVA)) return PathNodeType.LAVA;  if (isFireDamaging(blockState)) return PathNodeType.DAMAGE_FIRE;  if (block instanceof DoorBlock) { DoorBlock doorBlock = (DoorBlock)block; if (((Boolean)blockState.get((Property)DoorBlock.OPEN)).booleanValue()) return PathNodeType.DOOR_OPEN;  return doorBlock.getBlockSetType().canOpenByHand() ? PathNodeType.DOOR_WOOD_CLOSED : PathNodeType.DOOR_IRON_CLOSED; }  if (block instanceof net.minecraft.block.AbstractRailBlock) return PathNodeType.RAIL;  if (block instanceof net.minecraft.block.LeavesBlock) return PathNodeType.LEAVES;  if (blockState.isIn(BlockTags.FENCES) || blockState.isIn(BlockTags.WALLS) || (block instanceof FenceGateBlock && !((Boolean)blockState.get((Property)FenceGateBlock.OPEN)).booleanValue())) return PathNodeType.FENCE;  if (!blockState.canPathfindThrough(NavigationType.LAND)) return PathNodeType.BLOCKED;  if (fluidState.isIn(FluidTags.WATER)) return PathNodeType.WATER;  return PathNodeType.OPEN;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\LandPathNodeMaker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */