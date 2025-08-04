/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ 
/*     */ public class MobNavigation extends EntityNavigation {
/*     */   private boolean avoidSunlight;
/*     */   
/*     */   public MobNavigation(MobEntity mobEntity, World world) {
/*  19 */     super(mobEntity, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected PathNodeNavigator createPathNodeNavigator(int range) {
/*  24 */     this.nodeMaker = new LandPathNodeMaker();
/*  25 */     return new PathNodeNavigator(this.nodeMaker, range);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isAtValidPosition() {
/*  30 */     return (this.entity.isOnGround() || this.entity.isInFluid() || this.entity.hasVehicle());
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getPos() {
/*  35 */     return new Vec3d(this.entity.getX(), getPathfindingY(), this.entity.getZ());
/*     */   }
/*     */   
/*     */   public Path findPathTo(BlockPos target, int distance) {
/*     */     BlockPos.Mutable mutable;
/*  40 */     WorldChunk worldChunk = this.world.getChunkManager().getWorldChunk(ChunkSectionPos.getSectionCoord(target.getX()), ChunkSectionPos.getSectionCoord(target.getZ()));
/*     */ 
/*     */     
/*  43 */     if (worldChunk == null) {
/*  44 */       return null;
/*     */     }
/*  46 */     if (worldChunk.getBlockState(target).isAir()) {
/*  47 */       BlockPos.Mutable mutable1 = target.mutableCopy().move(Direction.DOWN);
/*     */       
/*  49 */       while (mutable1.getY() >= this.world.getBottomY() && worldChunk.getBlockState((BlockPos)mutable1).isAir()) {
/*  50 */         mutable1.move(Direction.DOWN);
/*     */       }
/*     */       
/*  53 */       if (mutable1.getY() >= this.world.getBottomY()) {
/*  54 */         return super.findPathTo(mutable1.up(), distance);
/*     */       }
/*     */       
/*  57 */       mutable1.setY(target.getY() + 1);
/*     */       
/*  59 */       while (mutable1.getY() <= this.world.getTopYInclusive() && worldChunk.getBlockState((BlockPos)mutable1).isAir()) {
/*  60 */         mutable1.move(Direction.UP);
/*     */       }
/*     */       
/*  63 */       mutable = mutable1;
/*     */     } 
/*     */     
/*  66 */     if (worldChunk.getBlockState((BlockPos)mutable).isSolid()) {
/*     */ 
/*     */       
/*  69 */       BlockPos.Mutable mutable1 = mutable.mutableCopy().move(Direction.UP);
/*     */       
/*  71 */       while (mutable1.getY() <= this.world.getTopYInclusive() && worldChunk.getBlockState((BlockPos)mutable1).isSolid()) {
/*  72 */         mutable1.move(Direction.UP);
/*     */       }
/*     */       
/*  75 */       return super.findPathTo(mutable1.toImmutable(), distance);
/*     */     } 
/*     */     return super.findPathTo((BlockPos)mutable, distance);
/*     */   }
/*     */ 
/*     */   
/*     */   public Path findPathTo(Entity entity, int distance) {
/*  82 */     return findPathTo(entity.getBlockPos(), distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int getPathfindingY() {
/*  89 */     if (!this.entity.isTouchingWater() || !canSwim())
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
/* 103 */       return MathHelper.floor(this.entity.getY() + 0.5D); }  int i = this.entity.getBlockY(); BlockState blockState = this.world.getBlockState(BlockPos.ofFloored(this.entity.getX(), i, this.entity.getZ())); int j = 0;
/*     */     while (blockState.isOf(Blocks.WATER)) {
/*     */       blockState = this.world.getBlockState(BlockPos.ofFloored(this.entity.getX(), ++i, this.entity.getZ()));
/*     */       if (++j > 16)
/*     */         return this.entity.getBlockY(); 
/*     */     } 
/* 109 */     return i; } protected void adjustPath() { super.adjustPath();
/* 110 */     if (this.avoidSunlight) {
/* 111 */       if (this.world.isSkyVisible(BlockPos.ofFloored(this.entity.getX(), this.entity.getY() + 0.5D, this.entity.getZ()))) {
/*     */         return;
/*     */       }
/*     */       
/* 115 */       for (int i = 0; i < this.currentPath.getLength(); i++) {
/* 116 */         PathNode pathNode = this.currentPath.getNode(i);
/* 117 */         if (this.world.isSkyVisible(new BlockPos(pathNode.x, pathNode.y, pathNode.z))) {
/* 118 */           this.currentPath.setLength(i);
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }  }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canControlOpeningDoors() {
/* 127 */     return true;
/*     */   }
/*     */   
/*     */   protected boolean canWalkOnPath(PathNodeType pathType) {
/* 131 */     if (pathType == PathNodeType.WATER) {
/* 132 */       return false;
/*     */     }
/* 134 */     return (pathType == PathNodeType.LAVA) ? false : (!(pathType == PathNodeType.OPEN));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAvoidSunlight(boolean avoidSunlight) {
/* 139 */     this.avoidSunlight = avoidSunlight;
/*     */   }
/*     */   
/*     */   public void setCanWalkOverFences(boolean canWalkOverFences) {
/* 143 */     this.nodeMaker.setCanWalkOverFences(canWalkOverFences);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\MobNavigation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */