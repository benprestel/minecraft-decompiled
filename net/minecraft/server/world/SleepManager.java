/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SleepManager
/*    */ {
/*    */   private int total;
/*    */   private int sleeping;
/*    */   
/*    */   public boolean canSkipNight(int percentage) {
/* 33 */     return (this.sleeping >= getNightSkippingRequirement(percentage));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean canResetTime(int percentage, List<ServerPlayerEntity> players) {
/* 46 */     int i = (int)players.stream().filter(PlayerEntity::canResetTimeBySleeping).count();
/* 47 */     return (i >= getNightSkippingRequirement(percentage));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getNightSkippingRequirement(int percentage) {
/* 57 */     return Math.max(1, MathHelper.ceil((this.total * percentage) / 100.0F));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void clearSleeping() {
/* 64 */     this.sleeping = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getSleeping() {
/* 71 */     return this.sleeping;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean update(List<ServerPlayerEntity> players) {
/* 83 */     int i = this.total;
/* 84 */     int j = this.sleeping;
/* 85 */     this.total = 0;
/* 86 */     this.sleeping = 0;
/*    */     
/* 88 */     for (ServerPlayerEntity serverPlayerEntity : players) {
/* 89 */       if (!serverPlayerEntity.isSpectator()) {
/* 90 */         this.total++;
/* 91 */         if (serverPlayerEntity.isSleeping()) {
/* 92 */           this.sleeping++;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 97 */     return ((j > 0 || this.sleeping > 0) && (i != this.total || j != this.sleeping));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\SleepManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */