/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CampfireBlock;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.chunk.ChunkCache;
/*     */ 
/*     */ public abstract class PathNodeMaker {
/*     */   protected PathContext context;
/*     */   protected MobEntity entity;
/*     */   protected final Int2ObjectMap<PathNode> pathNodeCache = (Int2ObjectMap<PathNode>)new Int2ObjectOpenHashMap();
/*     */   protected int entityBlockXSize;
/*     */   protected int entityBlockYSize;
/*     */   protected int entityBlockZSize;
/*     */   protected boolean canEnterOpenDoors = true;
/*     */   protected boolean canOpenDoors;
/*     */   protected boolean canSwim;
/*     */   protected boolean canWalkOverFences;
/*     */   
/*     */   public void init(ChunkCache cachedWorld, MobEntity entity) {
/*  28 */     this.context = new PathContext((CollisionView)cachedWorld, entity);
/*  29 */     this.entity = entity;
/*  30 */     this.pathNodeCache.clear();
/*  31 */     this.entityBlockXSize = MathHelper.floor(entity.getWidth() + 1.0F);
/*  32 */     this.entityBlockYSize = MathHelper.floor(entity.getHeight() + 1.0F);
/*  33 */     this.entityBlockZSize = MathHelper.floor(entity.getWidth() + 1.0F);
/*     */   }
/*     */   
/*     */   public void clear() {
/*  37 */     this.context = null;
/*  38 */     this.entity = null;
/*     */   }
/*     */   
/*     */   protected PathNode getNode(BlockPos pos) {
/*  42 */     return getNode(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   protected PathNode getNode(int x, int y, int z) {
/*  46 */     return (PathNode)this.pathNodeCache.computeIfAbsent(PathNode.hash(x, y, z), l -> new PathNode(i, j, k));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected TargetPathNode createNode(double x, double y, double z) {
/*  54 */     return new TargetPathNode(getNode(MathHelper.floor(x), MathHelper.floor(y), MathHelper.floor(z)));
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
/*     */   public PathNodeType getDefaultNodeType(MobEntity entity, BlockPos pos) {
/*  70 */     return getDefaultNodeType(new PathContext((CollisionView)entity.getWorld(), entity), pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public void setCanEnterOpenDoors(boolean canEnterOpenDoors) {
/*  74 */     this.canEnterOpenDoors = canEnterOpenDoors;
/*     */   }
/*     */   
/*     */   public void setCanOpenDoors(boolean canOpenDoors) {
/*  78 */     this.canOpenDoors = canOpenDoors;
/*     */   }
/*     */   
/*     */   public void setCanSwim(boolean canSwim) {
/*  82 */     this.canSwim = canSwim;
/*     */   }
/*     */   
/*     */   public void setCanWalkOverFences(boolean canWalkOverFences) {
/*  86 */     this.canWalkOverFences = canWalkOverFences;
/*     */   }
/*     */   
/*     */   public boolean canEnterOpenDoors() {
/*  90 */     return this.canEnterOpenDoors;
/*     */   }
/*     */   
/*     */   public boolean canOpenDoors() {
/*  94 */     return this.canOpenDoors;
/*     */   }
/*     */   
/*     */   public boolean canSwim() {
/*  98 */     return this.canSwim;
/*     */   }
/*     */   
/*     */   public boolean canWalkOverFences() {
/* 102 */     return this.canWalkOverFences;
/*     */   }
/*     */   
/*     */   public static boolean isFireDamaging(BlockState state) {
/* 106 */     return (state.isIn(BlockTags.FIRE) || state
/* 107 */       .isOf(Blocks.LAVA) || state
/* 108 */       .isOf(Blocks.MAGMA_BLOCK) || 
/* 109 */       CampfireBlock.isLitCampfire(state) || state
/* 110 */       .isOf(Blocks.LAVA_CAULDRON));
/*     */   }
/*     */   
/*     */   public abstract PathNode getStart();
/*     */   
/*     */   public abstract TargetPathNode getNode(double paramDouble1, double paramDouble2, double paramDouble3);
/*     */   
/*     */   public abstract int getSuccessors(PathNode[] paramArrayOfPathNode, PathNode paramPathNode);
/*     */   
/*     */   public abstract PathNodeType getNodeType(PathContext paramPathContext, int paramInt1, int paramInt2, int paramInt3, MobEntity paramMobEntity);
/*     */   
/*     */   public abstract PathNodeType getDefaultNodeType(PathContext paramPathContext, int paramInt1, int paramInt2, int paramInt3);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\PathNodeMaker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */