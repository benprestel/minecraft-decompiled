/*    */ package net.minecraft.world.dimension;
/*    */ 
/*    */ import net.minecraft.block.Portal;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.TeleportTarget;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PortalManager {
/*    */   private final Portal portal;
/*    */   private BlockPos pos;
/*    */   private int ticksInPortal;
/*    */   private boolean inPortal;
/*    */   
/*    */   public PortalManager(Portal portal, BlockPos pos) {
/* 17 */     this.portal = portal;
/* 18 */     this.pos = pos;
/* 19 */     this.inPortal = true;
/*    */   }
/*    */   
/*    */   public boolean tick(ServerWorld world, Entity entity, boolean canUsePortals) {
/* 23 */     if (this.inPortal) {
/*    */ 
/*    */ 
/*    */       
/* 27 */       this.inPortal = false;
/* 28 */       return (canUsePortals && this.ticksInPortal++ >= this.portal.getPortalDelay(world, entity));
/*    */     } 
/*    */     decayTicksInPortal();
/*    */     return false;
/*    */   } @Nullable
/*    */   public TeleportTarget createTeleportTarget(ServerWorld world, Entity entity) {
/* 34 */     return this.portal.createTeleportTarget(world, entity, this.pos);
/*    */   }
/*    */   
/*    */   public Portal.Effect getEffect() {
/* 38 */     return this.portal.getPortalEffect();
/*    */   }
/*    */   
/*    */   private void decayTicksInPortal() {
/* 42 */     this.ticksInPortal = Math.max(this.ticksInPortal - 4, 0);
/*    */   }
/*    */   
/*    */   public boolean hasExpired() {
/* 46 */     return (this.ticksInPortal <= 0);
/*    */   }
/*    */   
/*    */   public BlockPos getPortalPos() {
/* 50 */     return this.pos;
/*    */   }
/*    */   
/*    */   public void setPortalPos(BlockPos pos) {
/* 54 */     this.pos = pos;
/*    */   }
/*    */   
/*    */   public int getTicksInPortal() {
/* 58 */     return this.ticksInPortal;
/*    */   }
/*    */   
/*    */   public boolean isInPortal() {
/* 62 */     return this.inPortal;
/*    */   }
/*    */   
/*    */   public void setInPortal(boolean inPortal) {
/* 66 */     this.inPortal = inPortal;
/*    */   }
/*    */   
/*    */   public boolean portalMatches(Portal portal) {
/* 70 */     return (this.portal == portal);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\dimension\PortalManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */