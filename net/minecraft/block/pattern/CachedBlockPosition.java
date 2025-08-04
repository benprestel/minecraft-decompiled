/*    */ package net.minecraft.block.pattern;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CachedBlockPosition {
/*    */   private final WorldView world;
/*    */   private final BlockPos pos;
/*    */   private final boolean forceLoad;
/*    */   @Nullable
/*    */   private BlockState state;
/*    */   @Nullable
/*    */   private BlockEntity blockEntity;
/*    */   private boolean cachedEntity;
/*    */   
/*    */   public CachedBlockPosition(WorldView world, BlockPos pos, boolean forceLoad) {
/* 21 */     this.world = world;
/* 22 */     this.pos = pos.toImmutable();
/* 23 */     this.forceLoad = forceLoad;
/*    */   }
/*    */   
/*    */   public BlockState getBlockState() {
/* 27 */     if (this.state == null && (this.forceLoad || this.world.isChunkLoaded(this.pos))) {
/* 28 */       this.state = this.world.getBlockState(this.pos);
/*    */     }
/*    */     
/* 31 */     return this.state;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity getBlockEntity() {
/* 36 */     if (this.blockEntity == null && !this.cachedEntity) {
/* 37 */       this.blockEntity = this.world.getBlockEntity(this.pos);
/* 38 */       this.cachedEntity = true;
/*    */     } 
/*    */     
/* 41 */     return this.blockEntity;
/*    */   }
/*    */   
/*    */   public WorldView getWorld() {
/* 45 */     return this.world;
/*    */   }
/*    */   
/*    */   public BlockPos getBlockPos() {
/* 49 */     return this.pos;
/*    */   }
/*    */   
/*    */   public static Predicate<CachedBlockPosition> matchesBlockState(Predicate<BlockState> state) {
/* 53 */     return pos -> (pos != null && predicate.test(pos.getBlockState()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\pattern\CachedBlockPosition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */