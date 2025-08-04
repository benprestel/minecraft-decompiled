/*    */ package net.minecraft.entity.player;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class BlockBreakingInfo implements Comparable<BlockBreakingInfo> {
/*    */   private final int actorNetworkId;
/*    */   private final BlockPos pos;
/*    */   private int stage;
/*    */   private int lastUpdateTick;
/*    */   
/*    */   public BlockBreakingInfo(int breakingEntityId, BlockPos pos) {
/* 12 */     this.actorNetworkId = breakingEntityId;
/* 13 */     this.pos = pos;
/*    */   }
/*    */   
/*    */   public int getActorId() {
/* 17 */     return this.actorNetworkId;
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 21 */     return this.pos;
/*    */   }
/*    */   
/*    */   public void setStage(int stage) {
/* 25 */     if (stage > 10) {
/* 26 */       stage = 10;
/*    */     }
/*    */     
/* 29 */     this.stage = stage;
/*    */   }
/*    */   
/*    */   public int getStage() {
/* 33 */     return this.stage;
/*    */   }
/*    */   
/*    */   public void setLastUpdateTick(int lastUpdateTick) {
/* 37 */     this.lastUpdateTick = lastUpdateTick;
/*    */   }
/*    */   
/*    */   public int getLastUpdateTick() {
/* 41 */     return this.lastUpdateTick;
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 45 */     if (this == o)
/* 46 */       return true; 
/* 47 */     if (o == null || getClass() != o.getClass())
/*    */     {
/*    */ 
/*    */       
/* 51 */       return false; } 
/*    */     BlockBreakingInfo blockBreakingInfo = (BlockBreakingInfo)o;
/*    */     return (this.actorNetworkId == blockBreakingInfo.actorNetworkId);
/*    */   }
/*    */   public int hashCode() {
/* 56 */     return Integer.hashCode(this.actorNetworkId);
/*    */   }
/*    */   
/*    */   public int compareTo(BlockBreakingInfo blockBreakingInfo) {
/* 60 */     if (this.stage != blockBreakingInfo.stage)
/* 61 */       return Integer.compare(this.stage, blockBreakingInfo.stage); 
/* 62 */     return Integer.compare(this.actorNetworkId, blockBreakingInfo.actorNetworkId);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\BlockBreakingInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */