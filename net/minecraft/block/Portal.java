/*    */ package net.minecraft.block;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.TeleportTarget;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface Portal {
/*    */   default int getPortalDelay(ServerWorld world, Entity entity) {
/* 11 */     return 0;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   TeleportTarget createTeleportTarget(ServerWorld paramServerWorld, Entity paramEntity, BlockPos paramBlockPos);
/*    */   
/*    */   default Effect getPortalEffect() {
/* 18 */     return Effect.NONE;
/*    */   }
/*    */   
/*    */   public enum Effect {
/*    */     CONFUSION, NONE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Portal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */