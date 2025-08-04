/*    */ package net.minecraft.entity.ai.pathing;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.CollisionView;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PathContext {
/*    */   private final CollisionView world;
/*    */   @Nullable
/*    */   private final PathNodeTypeCache nodeTypeCache;
/*    */   
/*    */   public PathContext(CollisionView world, MobEntity entity) {
/* 18 */     this.lastNodePos = new BlockPos.Mutable(); this.world = world;
/* 19 */     World world1 = entity.getWorld(); if (world1 instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world1;
/* 20 */       this.nodeTypeCache = serverWorld.getPathNodeTypeCache(); }
/*    */     else
/* 22 */     { this.nodeTypeCache = null; }
/*    */ 
/*    */     
/* 25 */     this.entityPos = entity.getBlockPos();
/*    */   }
/*    */   private final BlockPos entityPos; private final BlockPos.Mutable lastNodePos;
/*    */   public PathNodeType getNodeType(int x, int y, int z) {
/* 29 */     BlockPos.Mutable mutable = this.lastNodePos.set(x, y, z);
/* 30 */     return (this.nodeTypeCache == null) ? LandPathNodeMaker.getCommonNodeType((BlockView)this.world, (BlockPos)mutable) : this.nodeTypeCache.add((BlockView)this.world, (BlockPos)mutable);
/*    */   }
/*    */   
/*    */   public BlockState getBlockState(BlockPos pos) {
/* 34 */     return this.world.getBlockState(pos);
/*    */   }
/*    */   
/*    */   public CollisionView getWorld() {
/* 38 */     return this.world;
/*    */   }
/*    */   
/*    */   public BlockPos getEntityPos() {
/* 42 */     return this.entityPos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\PathContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */