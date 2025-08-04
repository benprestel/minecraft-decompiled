/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.AdvancementProgress;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ enum Operation
/*     */ {
/*     */   GRANT("grant")
/*     */   {
/*     */     protected boolean processEach(ServerPlayerEntity player, AdvancementEntry advancement) {
/* 384 */       AdvancementProgress advancementProgress = player.getAdvancementTracker().getProgress(advancement);
/* 385 */       if (advancementProgress.isDone()) {
/* 386 */         return false;
/*     */       }
/* 388 */       for (String string : advancementProgress.getUnobtainedCriteria()) {
/* 389 */         player.getAdvancementTracker().grantCriterion(advancement, string);
/*     */       }
/*     */       
/* 392 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected boolean processEachCriterion(ServerPlayerEntity player, AdvancementEntry advancement, String criterion) {
/* 398 */       return player.getAdvancementTracker().grantCriterion(advancement, criterion);
/*     */     }
/*     */   },
/*     */   REVOKE("revoke")
/*     */   {
/*     */     protected boolean processEach(ServerPlayerEntity player, AdvancementEntry advancement) {
/* 404 */       AdvancementProgress advancementProgress = player.getAdvancementTracker().getProgress(advancement);
/* 405 */       if (!advancementProgress.isAnyObtained()) {
/* 406 */         return false;
/*     */       }
/* 408 */       for (String string : advancementProgress.getObtainedCriteria()) {
/* 409 */         player.getAdvancementTracker().revokeCriterion(advancement, string);
/*     */       }
/*     */       
/* 412 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected boolean processEachCriterion(ServerPlayerEntity player, AdvancementEntry advancement, String criterion) {
/* 418 */       return player.getAdvancementTracker().revokeCriterion(advancement, criterion);
/*     */     }
/*     */   };
/*     */   
/*     */   private final String commandPrefix;
/*     */   
/*     */   Operation(String name) {
/* 425 */     this.commandPrefix = "commands.advancement." + name;
/*     */   }
/*     */   
/*     */   public int processAll(ServerPlayerEntity player, Iterable<AdvancementEntry> advancements, boolean skipSync) {
/* 429 */     int i = 0;
/* 430 */     if (!skipSync) {
/* 431 */       player.getAdvancementTracker().sendUpdate(player, true);
/*     */     }
/*     */     
/* 434 */     for (AdvancementEntry advancementEntry : advancements) {
/* 435 */       if (processEach(player, advancementEntry)) {
/* 436 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 440 */     if (!skipSync) {
/* 441 */       player.getAdvancementTracker().sendUpdate(player, false);
/*     */     }
/*     */     
/* 444 */     return i;
/*     */   }
/*     */   
/*     */   protected abstract boolean processEach(ServerPlayerEntity paramServerPlayerEntity, AdvancementEntry paramAdvancementEntry);
/*     */   
/*     */   protected abstract boolean processEachCriterion(ServerPlayerEntity paramServerPlayerEntity, AdvancementEntry paramAdvancementEntry, String paramString);
/*     */   
/*     */   protected String getCommandPrefix() {
/* 452 */     return this.commandPrefix;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\AdvancementCommand$Operation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */