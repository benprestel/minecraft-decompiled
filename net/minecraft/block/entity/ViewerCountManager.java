/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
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
/*     */ public abstract class ViewerCountManager
/*     */ {
/*     */   private static final int SCHEDULE_TICK_DELAY = 5;
/*     */   private int viewerCount;
/*     */   private double maxBlockInteractionRange;
/*     */   
/*     */   protected abstract void onContainerOpen(World paramWorld, BlockPos paramBlockPos, BlockState paramBlockState);
/*     */   
/*     */   protected abstract void onContainerClose(World paramWorld, BlockPos paramBlockPos, BlockState paramBlockState);
/*     */   
/*     */   protected abstract void onViewerCountUpdate(World paramWorld, BlockPos paramBlockPos, BlockState paramBlockState, int paramInt1, int paramInt2);
/*     */   
/*     */   protected abstract boolean isPlayerViewing(PlayerEntity paramPlayerEntity);
/*     */   
/*     */   public void openContainer(PlayerEntity player, World world, BlockPos pos, BlockState state) {
/*  43 */     int i = this.viewerCount++;
/*  44 */     if (i == 0) {
/*  45 */       onContainerOpen(world, pos, state);
/*  46 */       world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.CONTAINER_OPEN, pos);
/*  47 */       scheduleBlockTick(world, pos, state);
/*     */     } 
/*     */     
/*  50 */     onViewerCountUpdate(world, pos, state, i, this.viewerCount);
/*  51 */     this.maxBlockInteractionRange = Math.max(player.getBlockInteractionRange(), this.maxBlockInteractionRange);
/*     */   }
/*     */   
/*     */   public void closeContainer(PlayerEntity player, World world, BlockPos pos, BlockState state) {
/*  55 */     int i = this.viewerCount--;
/*  56 */     if (this.viewerCount == 0) {
/*  57 */       onContainerClose(world, pos, state);
/*  58 */       world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.CONTAINER_CLOSE, pos);
/*  59 */       this.maxBlockInteractionRange = 0.0D;
/*     */     } 
/*     */     
/*  62 */     onViewerCountUpdate(world, pos, state, i, this.viewerCount);
/*     */   }
/*     */   
/*     */   private List<PlayerEntity> getViewingPlayers(World world, BlockPos pos) {
/*  66 */     double d = this.maxBlockInteractionRange + 4.0D;
/*  67 */     Box box = (new Box(pos)).expand(d);
/*  68 */     return world.getEntitiesByType(TypeFilter.instanceOf(PlayerEntity.class), box, this::isPlayerViewing);
/*     */   }
/*     */   
/*     */   public void updateViewerCount(World world, BlockPos pos, BlockState state) {
/*  72 */     List<PlayerEntity> list = getViewingPlayers(world, pos);
/*  73 */     this.maxBlockInteractionRange = 0.0D;
/*     */     
/*  75 */     for (PlayerEntity playerEntity : list) {
/*  76 */       this.maxBlockInteractionRange = Math.max(playerEntity.getBlockInteractionRange(), this.maxBlockInteractionRange);
/*     */     }
/*     */     
/*  79 */     int i = list.size();
/*  80 */     int j = this.viewerCount;
/*  81 */     if (j != i) {
/*  82 */       boolean bl = (i != 0);
/*  83 */       boolean bl2 = (j != 0);
/*  84 */       if (bl && !bl2) {
/*  85 */         onContainerOpen(world, pos, state);
/*  86 */         world.emitGameEvent(null, (RegistryEntry)GameEvent.CONTAINER_OPEN, pos);
/*  87 */       } else if (!bl) {
/*  88 */         onContainerClose(world, pos, state);
/*  89 */         world.emitGameEvent(null, (RegistryEntry)GameEvent.CONTAINER_CLOSE, pos);
/*     */       } 
/*     */       
/*  92 */       this.viewerCount = i;
/*     */     } 
/*     */     
/*  95 */     onViewerCountUpdate(world, pos, state, j, i);
/*  96 */     if (i > 0) {
/*  97 */       scheduleBlockTick(world, pos, state);
/*     */     }
/*     */   }
/*     */   
/*     */   public int getViewerCount() {
/* 102 */     return this.viewerCount;
/*     */   }
/*     */   
/*     */   private static void scheduleBlockTick(World world, BlockPos pos, BlockState state) {
/* 106 */     world.scheduleBlockTick(pos, state.getBlock(), 5);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\ViewerCountManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */